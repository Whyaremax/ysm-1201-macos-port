package com.elfmcys.yesstevemodel;

import com.elfmcys.yesstevemodel.compat.YsmMacCompatSupport;
import java.io.File;
import java.io.IOException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.ModLoadingWarning;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLEnvironment;
import net.minecraftforge.fml.loading.FMLPaths;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod(YesSteveModel.Ooo0oOo0oo0ooO0OO0oo000o)
public class YesSteveModel {
    public static final String Ooo0oOo0oo0ooO0OO0oo000o = "yes_steve_model";
    public static final Logger Oooo0O0oo000OoOoO0ooooOo = LogManager.getLogger(Ooo0oOo0oo0ooO0OO0oo000o);

    public YesSteveModel() throws IOException {
        oOO000O000Ooo00OO0O0O0OO.Ooo0oOo0oo0ooO0OO0oo000o();
        if (!oOO000O000Ooo00OO0O0O0OO.Oooo0O0oo000OoOoO0ooooOo()) {
            Oooo0O0oo000OoOoO0ooooOo.error(o0OoO0O0OoO0oOoOO0oOooO0());
            return;
        }
        ooOo0O0oooO00OoO0ooOO0O0();
    }

    private static void ooOo0O0oooO00OoO0ooOO0O0() {
        File commonConfig = FMLPaths.CONFIGDIR.get().resolve("yes_steve_model-common.toml").toFile();
        if (commonConfig.isFile()) {
            File clientConfig = FMLPaths.CONFIGDIR.get().resolve("yes_steve_model-client.toml").toFile();
            if (!clientConfig.isFile()) {
                commonConfig.renameTo(clientConfig);
            } else {
                commonConfig.delete();
            }
        }

        ModLoadingContext.get().registerConfig(ModConfig.Type.CLIENT, o00oO00OOO00OOOOo00Oo00O.Ooo0oOo0oo0ooO0OO0oo000o());
        ModLoadingContext.get().registerConfig(ModConfig.Type.SERVER, OOOoooooO0OoO00o0000O000.Ooo0oOo0oo0ooO0OO0oo000o());

        if (FMLEnvironment.dist == Dist.CLIENT) {
            o00o0OoOO00oO0Oo0ooOo0OO.Ooo0oOo0oo0ooO0OO0oo000o.register(
                FMLJavaModLoadingContext.get().getModEventBus()
            );
        }
    }

    public static boolean isAvailable() {
        return oOO000O000Ooo00OO0O0O0OO.Oooo0O0oo000OoOoO0ooooOo();
    }

    public static boolean Ooo0oOo0oo0ooO0OO0oo000o() {
        return oOO000O000Ooo00OO0O0O0OO.Ooo0oooO0oOOo0o0o0oO0O0o();
    }

    public static void Oooo0O0oo000OoOoO0ooooOo() {
        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer player = minecraft.player;
        if (player != null) {
            player.sendSystemMessage(oo00OO0o0oo00oO0O00ooooo());
        }
    }

    public static ModLoadingWarning Ooo0oooO0oOOo0o0o0oO0O0o() {
        return oOO000O000Ooo00OO0O0O0OO.ooOo0O0oooO00OoO0ooOO0O0();
    }

    public static Component oo00OO0o0oo00oO0O00ooooo() {
        return YsmMacCompatSupport.statusComponent();
    }

    public static String o0OoO0O0OoO0oOoOO0oOooO0() {
        return oOO000O000Ooo00OO0O0O0OO.o0OoO0O0OoO0oOoOO0oOooO0();
    }
}
