package org.civlabs.core.Scheduler;

import org.bukkit.Bukkit;
import org.civlabs.core.Core;

public final class Scheduler {

    private static final boolean isFolia = Bukkit.getVersion().contains("Folia");

    public static void runTask(Runnable runnable) {
        if (isFolia) {
            Bukkit.getGlobalRegionScheduler().execute(Core.getInstance(), runnable);
        } else {
            Bukkit.getScheduler().runTask(Core.getInstance(), runnable);
        }
    }

    public static void runTaskAsynchronously(Runnable runnable) {
        if (isFolia) {
            Bukkit.getAsyncScheduler().runNow(Core.getInstance(), scheduledTask -> runnable.run());
        } else {
            Bukkit.getScheduler().runTaskAsynchronously(Core.getInstance(), runnable);
        }
    }

    public static void runTaskAfter(Runnable runnable, int ticks) {
        if (isFolia) {
            Bukkit.getGlobalRegionScheduler().runDelayed(Core.getInstance(), scheduledTask -> runnable.run(), ticks);
        } else {
            Bukkit.getScheduler().runTaskLater(Core.getInstance(), runnable, ticks);
        }
    }

}
