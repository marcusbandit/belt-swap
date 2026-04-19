package bandit.beltswap;

import arc.*;
import arc.input.*;
import arc.math.geom.*;
import arc.struct.*;
import arc.util.*;
import mindustry.*;
import mindustry.core.*;
import mindustry.entities.units.*;
import mindustry.game.*;
import mindustry.gen.*;
import mindustry.mod.*;
import mindustry.world.*;
import mindustry.world.blocks.distribution.*;

public class BeltSwapMod extends Mod {

    private static final String BIND_NAME = "belt-swap-hold";
    private static final String BIND_CATEGORY = "Belt Swap";
    private static final KeyCode DEFAULT_KEY = KeyCode.c;

    private KeyBind swapBind;

    @Override
    public void init() {
        swapBind = KeyBind.add(BIND_NAME, DEFAULT_KEY, BIND_CATEGORY);

        Events.on(EventType.ClientLoadEvent.class, e -> {
            Core.input.addProcessor(new SwapInput());
            Log.info("[belt-swap] loaded. Rebind under Controls -> Belt Swap.");
        });
    }

    private boolean isBelt(Block b) {
        return b instanceof Conveyor;
    }

    private void trySwap(int tx, int ty) {
        Player p = Vars.player;
        if (p == null || p.unit() == null || Vars.world == null) return;

        Tile clicked = Vars.world.tile(tx, ty);
        if (clicked == null || clicked.build == null) return;

        Block original = clicked.block();
        if (!isBelt(original)) return;

        Block target = Vars.control.input.block;
        if (target == null || !isBelt(target) || target == original) return;

        Unit unit = p.unit();

        ObjectSet<Tile> visited = new ObjectSet<>();
        Seq<Tile> queue = new Seq<>();
        queue.add(clicked);
        visited.add(clicked);

        while (!queue.isEmpty()) {
            Tile t = queue.pop();
            if (t.block() != original || t.build == null) continue;

            int rot = t.build.rotation;

            unit.addBuild(new BuildPlan(t.x, t.y));
            unit.addBuild(new BuildPlan(t.x, t.y, rot, target));

            Tile fwd = t.nearby(rot);
            if (fwd != null && fwd.block() == original && !visited.contains(fwd)) {
                visited.add(fwd);
                queue.add(fwd);
            }

            for (int i = 0; i < 4; i++) {
                Tile back = t.nearby(i);
                if (back == null || back.block() != original || back.build == null) continue;
                if (visited.contains(back)) continue;
                if (back.nearby(back.build.rotation) == t) {
                    visited.add(back);
                    queue.add(back);
                }
            }
        }
    }

    private class SwapInput implements InputProcessor {
        @Override
        public boolean touchDown(int screenX, int screenY, int pointer, KeyCode button) {
            if (button != KeyCode.mouseLeft) return false;
            if (swapBind == null || !Core.input.keyDown(swapBind)) return false;

            Vec2 world = Core.input.mouseWorld(screenX, screenY);
            int tx = World.toTile(world.x);
            int ty = World.toTile(world.y);
            trySwap(tx, ty);
            return true;
        }
    }
}
