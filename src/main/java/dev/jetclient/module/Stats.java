package dev.jetclient.module;

import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;

/** Data bersama antar modul (combo, reach, pop, waypoint). */
public final class Stats {
    public static int combo, myPops, theirPops;
    public static long lastHit, reachAt;
    public static double reach;
    public static boolean wpSet;
    public static double wx, wy, wz;

    public static void onAttack(PlayerEntity p, Entity e) {
        long n = System.currentTimeMillis();
        combo = (n - lastHit < 2000) ? combo + 1 : 1;
        lastHit = n;
        Vec3d eye = p.getEyePos();
        Vec3d end = eye.add(p.getRotationVec(1f).multiply(8));
        reach = e.getBoundingBox().raycast(eye, end).map(eye::distanceTo).orElse(Math.sqrt(p.squaredDistanceTo(e)));
        reachAt = n;
    }
}
