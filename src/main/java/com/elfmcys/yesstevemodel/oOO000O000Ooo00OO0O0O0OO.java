package com.elfmcys.yesstevemodel;

import com.elfmcys.yesstevemodel.compat.YsmMacCompatSupport;
import java.io.IOException;
import net.minecraft.network.chat.Component;
import net.minecraftforge.fml.ModLoadingWarning;

public final class oOO000O000Ooo00OO0O0O0OO {
    private static volatile boolean initialized;

    private oOO000O000Ooo00OO0O0O0OO() {
    }

    public static synchronized void Ooo0oOo0oo0ooO0OO0oo000o() throws IOException {
        if (initialized) {
            return;
        }
        YsmMacCompatSupport.initialize();
        initialized = true;
    }

    public static boolean Oooo0O0oo000OoOoO0ooooOo() {
        YsmMacCompatSupport.initialize();
        return YsmMacCompatSupport.isRuntimeAvailable();
    }

    public static boolean Ooo0oooO0oOOo0o0o0oO0O0o() {
        YsmMacCompatSupport.initialize();
        return YsmMacCompatSupport.isCompatibilityMode();
    }

    public static Component oo00OO0o0oo00oO0O00ooooo() {
        return YsmMacCompatSupport.statusComponent();
    }

    public static String o0OoO0O0OoO0oOoOO0oOooO0() {
        return YsmMacCompatSupport.statusMessage();
    }

    public static ModLoadingWarning ooOo0O0oooO00OoO0ooOO0O0() {
        return null;
    }
}
