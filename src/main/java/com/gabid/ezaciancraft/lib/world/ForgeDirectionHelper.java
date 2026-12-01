package com.gabid.ezaciancraft.lib.world;

import net.minecraftforge.common.util.ForgeDirection;

public class ForgeDirectionHelper {

    // some methods from thaumic additions?
    public static int getForgeDirectionXApplyed(ForgeDirection dir) {
        if (dir == ForgeDirection.WEST) {
            return -1;
        } else {
            return dir == ForgeDirection.EAST ? 1 : 0;
        }
    }

    public static int getForgeDirectionYApplyed(ForgeDirection dir) {
        if (dir == ForgeDirection.DOWN) {
            return -1;
        } else {
            return dir == ForgeDirection.UP ? 1 : 0;
        }
    }

    public static int getForgeDirectionZApplyed(ForgeDirection dir) {
        if (dir == ForgeDirection.NORTH) {
            return -1;
        } else {
            return dir == ForgeDirection.SOUTH ? 1 : 0;
        }
    }
}
