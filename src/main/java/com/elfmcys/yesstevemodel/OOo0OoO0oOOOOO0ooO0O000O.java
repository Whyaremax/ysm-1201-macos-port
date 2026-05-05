package com.elfmcys.yesstevemodel;

import com.elfmcys.yesstevemodel.compat.YsmMacCompatSupport;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Map;
import java.util.Optional;
import net.minecraft.network.Connection;
import net.minecraft.resources.ResourceLocation;

public final class OOo0OoO0oOOOOO0ooO0O000O {
    private static final Map<String, O0OOO0oo00oOoOoo0oooOO0O> MODELS = Collections.emptyMap();
    private static final Map<String, o0OOoooOO00ooO0oOoOO0o0o> DESCRIPTORS = Collections.emptyMap();
    private static final Ooo0oOo0oo0ooO0OO0oo000o OOOooO000o00O0O0O00oO000 = new Ooo0oOo0oo0ooO0OO0oo000o();
    private static volatile O0OOO0oo00oOoOoo0oooOO0O Ooo0oooO0oOOo0o0o0oO0O0o;

    private OOo0OoO0oOOOOO0ooO0O000O() {
    }

    public static Ooo0oOo0oo0ooO0OO0oo000o Ooo0oOo0oo0ooO0OO0oo000o() {
        return OOOooO000o00O0O0O00oO000;
    }

    public static Map<String, O0OOO0oo00oOoOoo0oooOO0O> Oooo0O0oo000OoOoO0ooooOo() {
        return MODELS;
    }

    public static Map<String, o0OOoooOO00ooO0oOoOO0o0o> Ooo0oooO0oOOo0o0o0oO0O0o() {
        return DESCRIPTORS;
    }

    public static Optional<O0OOO0oo00oOoOoo0oooOO0O> Ooo0oOo0oo0ooO0OO0oo000o(String modelId) {
        return Optional.ofNullable(MODELS.get(modelId));
    }

    public static O0OOO0oo00oOoOoo0oooOO0O oo00OO0o0oo00oO0O00ooooo() {
        return Ooo0oooO0oOOo0o0o0oO0O0o;
    }

    public static ResourceLocation o0OoO0O0OoO0oOoOO0oOooO0() {
        return YsmMacCompatSupport.fallbackTexture();
    }

    public static <T extends ooO0Oooo0oo0O00oOOooO00O> T Ooo0oOo0oo0ooO0OO0oo000o(T watcher) {
        YsmMacCompatSupport.registerWatcher(watcher);
        watcher.Ooo0oOo0oo0ooO0OO0oo000o(YsmMacCompatSupport.statusComponent());
        watcher.Ooo0oOo0oo0ooO0OO0oo000o(MODELS);
        watcher.Ooo0oOo0oo0ooO0OO0oo000o(OOOooO000o00O0O0O00oO000.Oooo0O0oo000OoOoO0ooooOo(), OOOooO000o00O0O0O00oO000.Ooo0oooO0oOOo0o0o0oO0O0o());
        return watcher;
    }

    public static void Oooo0O0oo000OoOoO0ooooOo(ooO0Oooo0oo0O00oOOooO00O watcher) {
        YsmMacCompatSupport.unregisterWatcher(watcher);
    }

    public static void ooOo0O0oooO00OoO0ooOO0O0() {
        YsmMacCompatSupport.initialize();
        OOOooO000o00O0O0O00oO000.Ooo0oOo0oo0ooO0OO0oo000o(OOo0OoO0oOOOOO0ooO0O000O.Oooo0O0oo000OoOoO0ooooOo.Oooo0O0oo000OoOoO0ooooOo);
    }

    public static void Ooo0oOo0oo0ooO0OO0oo000o(Connection connection, ByteBuffer payload) {
        YsmMacCompatSupport.recordClientPayload(connection, payload);
        OOOooO000o00O0O0O00oO000.Ooo0oOo0oo0ooO0OO0oo000o(YsmMacCompatSupport.ignoredPacketCount());
    }

    public static void OoOoo0oOOoo0oO00OOo00ooo() {
        YsmMacCompatSupport.initialize();
        OOOooO000o00O0O0O00oO000.Ooo0oOo0oo0ooO0OO0oo000o(OOo0OoO0oOOOOO0ooO0O000O.Oooo0O0oo000OoOoO0ooooOo.Ooo0oooO0oOOo0o0o0oO0O0o);
    }

    public static void OOOooO000o00O0O0O00oO000() {
        YsmMacCompatSupport.initialize();
    }

    public static void o00oo0OO0OOOOO0OOo0oOOoO() {
        OOOooO000o00O0O0O00oO000.Ooo0oOo0oo0ooO0OO0oo000o(OOo0OoO0oOOOOO0ooO0O000O.Oooo0O0oo000OoOoO0ooooOo.Ooo0oOo0oo0ooO0OO0oo000o);
    }

    public static int oOOOO0O0OO0o0OOo0ooo0ooo() {
        return YsmMacCompatSupport.ignoredPacketCount();
    }

    public enum Oooo0O0oo000OoOoO0ooooOo {
        Ooo0oOo0oo0ooO0OO0oo000o,
        Oooo0O0oo000OoOoO0ooooOo,
        Ooo0oooO0oOOo0o0o0oO0O0o,
        oo00OO0o0oo00oO0O00ooooo,
        o0OoO0O0OoO0oOoOO0oOooO0
    }

    public static class Ooo0oOo0oo0ooO0OO0oo000o {
        private OOo0OoO0oOOOOO0ooO0O000O.Oooo0O0oo000OoOoO0ooooOo Ooo0oOo0oo0ooO0OO0oo000o =
            OOo0OoO0oOOOOO0ooO0O000O.Oooo0O0oo000OoOoO0ooooOo.Ooo0oOo0oo0ooO0OO0oo000o;
        private int Oooo0O0oo000OoOoO0ooooOo = -1;
        private int Ooo0oooO0oOOo0o0o0oO0O0o = -1;

        public OOo0OoO0oOOOOO0ooO0O000O.Oooo0O0oo000OoOoO0ooooOo Ooo0oOo0oo0ooO0OO0oo000o() {
            return Ooo0oOo0oo0ooO0OO0oo000o;
        }

        public int Oooo0O0oo000OoOoO0ooooOo() {
            return Ooo0oooO0oOOo0o0o0oO0O0o;
        }

        public int Ooo0oooO0oOOo0o0o0oO0O0o() {
            return Oooo0O0oo000OoOoO0ooooOo;
        }

        public void Ooo0oOo0oo0ooO0OO0oo000o(OOo0OoO0oOOOOO0ooO0O000O.Oooo0O0oo000OoOoO0ooooOo state) {
            Ooo0oOo0oo0ooO0OO0oo000o = state;
            Oooo0O0oo000OoOoO0ooooOo = -1;
            Ooo0oooO0oOOo0o0o0oO0O0o = -1;
        }

        public void Ooo0oOo0oo0ooO0OO0oo000o(int value) {
            Ooo0oOo0oo0ooO0OO0oo000o = OOo0OoO0oOOOOO0ooO0O000O.Oooo0O0oo000OoOoO0ooooOo.o0OoO0O0OoO0oOoOO0oOooO0;
            Oooo0O0oo000OoOoO0ooooOo = value;
            Ooo0oooO0oOOo0o0o0oO0O0o = 0;
        }
    }
}
