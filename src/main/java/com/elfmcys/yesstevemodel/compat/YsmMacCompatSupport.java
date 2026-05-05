package com.elfmcys.yesstevemodel.compat;

import com.elfmcys.yesstevemodel.YesSteveModel;
import com.elfmcys.yesstevemodel.ooO0Oooo0oo0O00oOOooO00O;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;
import net.minecraft.network.Connection;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

public final class YsmMacCompatSupport {
    private static final String FORCE_PROPERTY = "yesstevemodel.forceJavaCompat";
    private static final String FORCE_ENV = "YSM_FORCE_JAVA_COMPAT";
    private static final int PREVIEW_BYTES = 24;
    private static final ResourceLocation FALLBACK_TEXTURE =
        new ResourceLocation("minecraft", "textures/entity/player/wide/steve.png");
    private static final AtomicInteger IGNORED_PACKETS = new AtomicInteger();
    private static final AtomicInteger RAW_PACKETS = new AtomicInteger();
    private static final AtomicInteger CACHE_PACKETS = new AtomicInteger();
    private static final AtomicInteger OPAQUE_PACKETS = new AtomicInteger();
    private static final Set<String> LOGGED_SIGNATURES = ConcurrentHashMap.newKeySet();
    private static final WeakHashMap<ooO0Oooo0oo0O00oOOooO00O, Object> WATCHERS = new WeakHashMap<>();

    private static volatile boolean initialized;
    private static volatile boolean compatibilityMode;
    private static volatile String statusMessage = "YSM macOS compatibility runtime unavailable";
    private static volatile Component statusComponent = Component.literal(statusMessage);
    private static volatile Connection lastConnection;

    private YsmMacCompatSupport() {
    }

    public static synchronized void initialize() {
        if (initialized) {
            return;
        }

        compatibilityMode = shouldEnableCompatibilityMode();
        if (compatibilityMode) {
            updateStatus("YSM macOS compatibility mode active; native sync packets fail soft.");
        } else {
            updateStatus(
                "This YSM compatibility build only enables the Java fail-soft path on macOS. "
                    + "Set -D"
                    + FORCE_PROPERTY
                    + "=true to exercise it elsewhere."
            );
        }
        initialized = true;
    }

    public static boolean isRuntimeAvailable() {
        initialize();
        return compatibilityMode;
    }

    public static boolean isCompatibilityMode() {
        initialize();
        return compatibilityMode;
    }

    public static Component statusComponent() {
        initialize();
        return statusComponent;
    }

    public static String statusMessage() {
        initialize();
        return statusMessage;
    }

    public static ResourceLocation fallbackTexture() {
        return FALLBACK_TEXTURE;
    }

    public static int ignoredPacketCount() {
        return IGNORED_PACKETS.get();
    }

    public static void registerWatcher(ooO0Oooo0oo0O00oOOooO00O watcher) {
        synchronized (WATCHERS) {
            WATCHERS.put(watcher, null);
        }
    }

    public static void unregisterWatcher(ooO0Oooo0oo0O00oOOooO00O watcher) {
        synchronized (WATCHERS) {
            WATCHERS.remove(watcher);
        }
    }

    public static void recordClientPayload(Connection connection, ByteBuffer payload) {
        initialize();
        lastConnection = connection;
        if (!compatibilityMode) {
            return;
        }

        byte[] bytes = snapshot(payload);
        PayloadCategory category = classify(bytes);
        int ignored = IGNORED_PACKETS.incrementAndGet();
        switch (category) {
            case RAW_PACK_CONTAINER -> RAW_PACKETS.incrementAndGet();
            case CACHE_DERIVED_STATE -> CACHE_PACKETS.incrementAndGet();
            case OPAQUE_SYNC -> OPAQUE_PACKETS.incrementAndGet();
        }

        String preview = preview(bytes);
        if (LOGGED_SIGNATURES.add(category.name() + ":" + preview)) {
            YesSteveModel.Oooo0O0oo000OoOoO0ooooOo.warn(
                "macOS compatibility ignored YSM client payload: category={} bytes={} preview={}",
                category,
                bytes.length,
                preview
            );
        }

        updateStatus(
            "YSM macOS compatibility mode active; ignored "
                + ignored
                + " native sync packet(s) [raw="
                + RAW_PACKETS.get()
                + ", cache="
                + CACHE_PACKETS.get()
                + ", opaque="
                + OPAQUE_PACKETS.get()
                + "]"
        );
        notifyWatchers();
    }

    public static Connection lastConnection() {
        return lastConnection;
    }

    private static boolean shouldEnableCompatibilityMode() {
        String osName = System.getProperty("os.name", "").toLowerCase(Locale.ROOT);
        if (osName.contains("mac")) {
            return true;
        }
        if (Boolean.getBoolean(FORCE_PROPERTY)) {
            return true;
        }
        String env = System.getenv(FORCE_ENV);
        return env != null && !env.isBlank() && !"0".equals(env);
    }

    private static byte[] snapshot(ByteBuffer payload) {
        if (payload == null) {
            return new byte[0];
        }
        ByteBuffer copy = payload.duplicate();
        if (copy.position() > 0) {
            copy.flip();
        }
        byte[] bytes = new byte[copy.remaining()];
        copy.get(bytes);
        return bytes;
    }

    private static PayloadCategory classify(byte[] bytes) {
        if (bytes.length == 0) {
            return PayloadCategory.OPAQUE_SYNC;
        }
        if (hasPrefix(bytes, 0x50, 0x4b, 0x03, 0x04)
            || hasPrefix(bytes, 0x59, 0x53, 0x47, 0x50)
            || hasPrefix(bytes, 0xef, 0xbb, 0xbf)
            || containsAscii(bytes, "ysm.json")
            || containsAscii(bytes, "main.json")
            || containsAscii(bytes, "minecraft:geometry")
            || containsAscii(bytes, "textures/")
            || containsAscii(bytes, "animations/")) {
            return PayloadCategory.RAW_PACK_CONTAINER;
        }

        int zeroBytes = 0;
        int binaryishBytes = 0;
        for (byte value : bytes) {
            int unsigned = value & 0xff;
            if (unsigned == 0) {
                zeroBytes++;
            }
            if (unsigned < 0x09 || (unsigned > 0x0d && unsigned < 0x20)) {
                binaryishBytes++;
            }
        }
        if (bytes.length >= 192 && (zeroBytes > bytes.length / 16 || binaryishBytes > bytes.length / 3)) {
            return PayloadCategory.CACHE_DERIVED_STATE;
        }
        return PayloadCategory.OPAQUE_SYNC;
    }

    private static boolean hasPrefix(byte[] bytes, int... prefix) {
        if (bytes.length < prefix.length) {
            return false;
        }
        for (int index = 0; index < prefix.length; index++) {
            if ((bytes[index] & 0xff) != prefix[index]) {
                return false;
            }
        }
        return true;
    }

    private static boolean containsAscii(byte[] bytes, String needle) {
        String text = new String(bytes, 0, Math.min(bytes.length, 512), StandardCharsets.ISO_8859_1);
        return text.contains(needle);
    }

    private static String preview(byte[] bytes) {
        if (bytes.length == 0) {
            return "empty";
        }
        StringBuilder builder = new StringBuilder();
        int count = Math.min(bytes.length, PREVIEW_BYTES);
        for (int index = 0; index < count; index++) {
            if (index > 0) {
                builder.append(' ');
            }
            builder.append(String.format(Locale.ROOT, "%02x", bytes[index] & 0xff));
        }
        if (bytes.length > PREVIEW_BYTES) {
            builder.append(" ...");
        }
        return builder.toString();
    }

    private static void updateStatus(String message) {
        statusMessage = message;
        statusComponent = Component.literal(message);
    }

    private static void notifyWatchers() {
        broadcast(watcher -> watcher.Ooo0oOo0oo0ooO0OO0oo000o(statusComponent));
        broadcast(watcher -> watcher.Ooo0oOo0oo0ooO0OO0oo000o(ignoredPacketCount(), 0));
    }

    private static void broadcast(Consumer<ooO0Oooo0oo0O00oOOooO00O> callback) {
        synchronized (WATCHERS) {
            for (ooO0Oooo0oo0O00oOOooO00O watcher : WATCHERS.keySet()) {
                try {
                    callback.accept(watcher);
                } catch (Throwable throwable) {
                    YesSteveModel.Oooo0O0oo000OoOoO0ooooOo.debug("Ignored watcher callback failure", throwable);
                }
            }
        }
    }

    public enum PayloadCategory {
        RAW_PACK_CONTAINER,
        CACHE_DERIVED_STATE,
        OPAQUE_SYNC
    }
}
