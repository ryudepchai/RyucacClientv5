package com.ryucac.client;

import com.ryucac.client.config.ConfigManager;
import com.ryucac.client.gui.RyucacClickGuiScreen;
import com.ryucac.client.module.ClientModules;
import com.ryucac.client.module.Module;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.class_2561;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_3675;
import net.minecraft.class_640;
import org.lwjgl.glfw.GLFW;

import java.time.LocalTime;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayDeque;
import java.util.Deque;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/** Clean-room client starter with local HUD utilities. */
public final class RyucacClient implements ClientModInitializer {
    private static final int HUD_COLOR = 0xFFE8D6FF;
    private static final int ACCENT = 0xFFB56CFF;

    private static class_304 clickGuiKey;
    private static final Deque<Long> LEFT_CLICKS = new ArrayDeque<>();
    private static final Deque<Long> RIGHT_CLICKS = new ArrayDeque<>();
    private static boolean wasLeftDown;
    private static boolean wasRightDown;
    private static final DateTimeFormatter CLOCK_FORMAT = DateTimeFormatter.ofPattern("HH:mm:ss");
    private static final DateTimeFormatter CLOCK_12_FORMAT = DateTimeFormatter.ofPattern("hh:mm:ss a");
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private static final long SESSION_STARTED = System.currentTimeMillis();
    private static double previousX, previousY, previousZ;
    private static double horizontalSpeed, verticalSpeed, totalSpeed;
    private static double deltaX, deltaY, deltaZ;
    private static long previousSpeedSample;
    private static boolean hasSpeedSample;

    @Override
    public void onInitializeClient() {
        ConfigManager.load();

        clickGuiKey = KeyBindingHelper.registerKeyBinding(new class_304(
                "key.ryucacclient.click_gui", class_3675.class_307.field_1668,
                GLFW.GLFW_KEY_RIGHT_SHIFT, class_304.class_11900.field_62556));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (clickGuiKey.method_1436()) {
                if (client.field_1755 == null) client.method_1507(new RyucacClickGuiScreen());
            }
        });

        HudRenderCallback.EVENT.register((drawContext, tickCounter) -> {
            class_310 client = class_310.method_1551();
            if (client.field_1724 == null || client.field_1690.field_1842) return;
            updateClickCounters();
            updateMovementMetrics(client);
            renderLeftHud(drawContext, client);
            renderKeystrokes(drawContext, client);
            renderArrayList(drawContext, client);
        });
    }

    private static void renderLeftHud(class_332 ctx, class_310 client) {
        int y = 8;
        if (ClientModules.WATERMARK.isEnabled()) {
            ctx.method_27535(client.field_1772, class_2561.method_43470("Ryucac Client"), 8, y, ACCENT);
            y += 14;
        }
        if (ClientModules.COORDINATES.isEnabled()) {
            String xyz = String.format("XYZ: %.1f / %.1f / %.1f",
                    client.field_1724.method_23317(), client.field_1724.method_23318(), client.field_1724.method_23321());
            ctx.method_27535(client.field_1772, class_2561.method_43470(xyz), 8, y, HUD_COLOR);
            y += 12;
        }
        if (ClientModules.FPS.isEnabled()) {
            ctx.method_27535(client.field_1772, class_2561.method_43470("FPS: " + client.method_47599()), 8, y, HUD_COLOR);
            y += 12;
        }
        if (ClientModules.PING.isEnabled()) {
            class_640 entry = client.method_1562() == null
                    ? null : client.method_1562().method_2871(client.field_1724.method_5667());
            String ping = entry == null ? "Ping: --" : "Ping: " + entry.method_2959() + " ms";
            ctx.method_27535(client.field_1772, class_2561.method_43470(ping), 8, y, HUD_COLOR);
            y += 12;
        }
        if (ClientModules.DIRECTION.isEnabled()) {
            float yaw = client.field_1724.method_36454() % 360.0F;
            if (yaw < 0) yaw += 360.0F;
            String[] directions = {"South", "South-West", "West", "North-West", "North", "North-East", "East", "South-East"};
            int index = Math.round(yaw / 45.0F) % 8;
            ctx.method_27535(client.field_1772, class_2561.method_43470("Facing: " + directions[index]), 8, y, HUD_COLOR);
            y += 12;
        }
        if (ClientModules.CPS.isEnabled()) {
            ctx.method_27535(client.field_1772, class_2561.method_43470("CPS: " + LEFT_CLICKS.size() + " | " + RIGHT_CLICKS.size()), 8, y, HUD_COLOR);
            y += 12;
        }
        if (ClientModules.CLOCK.isEnabled()) {
            ctx.method_27535(client.field_1772, class_2561.method_43470("Time: " + LocalTime.now().format(CLOCK_FORMAT)), 8, y, HUD_COLOR);
            y += 12;
        }
        renderExtraHud(ctx, client, y);
    }

    private static void updateMovementMetrics(class_310 client) {
        double x = client.field_1724.method_23317();
        double y = client.field_1724.method_23318();
        double z = client.field_1724.method_23321();
        long now = System.currentTimeMillis();
        if (hasSpeedSample) {
            double seconds = Math.max(0.001, (now - previousSpeedSample) / 1000.0);
            deltaX = x - previousX;
            deltaY = y - previousY;
            deltaZ = z - previousZ;
            horizontalSpeed = Math.sqrt(deltaX * deltaX + deltaZ * deltaZ) / seconds;
            verticalSpeed = deltaY / seconds;
            totalSpeed = Math.sqrt(deltaX * deltaX + deltaY * deltaY + deltaZ * deltaZ) / seconds;
        }
        previousX = x; previousY = y; previousZ = z;
        previousSpeedSample = now;
        hasSpeedSample = true;
    }

    private static void renderExtraHud(class_332 ctx, class_310 client, int y) {
        long window = GLFW.glfwGetCurrentContext();
        boolean w = keyDown(window, GLFW.GLFW_KEY_W);
        boolean a = keyDown(window, GLFW.GLFW_KEY_A);
        boolean s = keyDown(window, GLFW.GLFW_KEY_S);
        boolean d = keyDown(window, GLFW.GLFW_KEY_D);
        boolean jump = keyDown(window, GLFW.GLFW_KEY_SPACE);
        boolean sneak = keyDown(window, GLFW.GLFW_KEY_LEFT_SHIFT);
        boolean sprint = keyDown(window, GLFW.GLFW_KEY_LEFT_CONTROL);
        double x = client.field_1724.method_23317();
        double py = client.field_1724.method_23318();
        double z = client.field_1724.method_23321();
        float yaw = client.field_1724.method_36454();
        // Pitch is read reflectively to avoid relying on a version-specific mapped accessor.
        float pitch = readPitch(client.field_1724);
        float normalizedYaw = yaw % 360.0F;
        if (normalizedYaw < 0) normalizedYaw += 360.0F;
        long elapsed = Math.max(0L, System.currentTimeMillis() - SESSION_STARTED);
        String movement = (w ? "W" : "") + (a ? "A" : "") + (s ? "S" : "") + (d ? "D" : "");
        if (movement.isEmpty()) movement = "Idle";
        int mx = window == 0L ? 0 : GLFW.glfwGetMouseButton(window, GLFW.GLFW_MOUSE_BUTTON_LEFT);
        int rx = window == 0L ? 0 : GLFW.glfwGetMouseButton(window, GLFW.GLFW_MOUSE_BUTTON_RIGHT);
        boolean focused = window != 0L && GLFW.glfwGetWindowAttrib(window, GLFW.GLFW_FOCUSED) == GLFW.GLFW_TRUE;
        String serverType = client.method_1562() == null ? "Singleplayer / Offline" : "Multiplayer";

        y = drawExtra(ctx, client, ClientModules.PITCH, "Pitch: " + String.format("%.1f", pitch), y);
        y = drawExtra(ctx, client, ClientModules.CHUNK_COORDS, "Chunk: " + ((int)Math.floor(x) >> 4) + ", " + ((int)Math.floor(z) >> 4), y);
        y = drawExtra(ctx, client, ClientModules.BLOCK_COORDS, "Block: " + (int)Math.floor(x) + ", " + (int)Math.floor(py) + ", " + (int)Math.floor(z), y);
        y = drawExtra(ctx, client, ClientModules.HORIZONTAL_SPEED, String.format("H-Speed: %.2f b/s", horizontalSpeed), y);
        y = drawExtra(ctx, client, ClientModules.VERTICAL_SPEED, String.format("V-Speed: %.2f b/s", verticalSpeed), y);
        y = drawExtra(ctx, client, ClientModules.TOTAL_SPEED, String.format("Speed: %.2f b/s", totalSpeed), y);
        y = drawExtra(ctx, client, ClientModules.MOVEMENT_STATE, "Movement: " + movement, y);
        y = drawExtra(ctx, client, ClientModules.MOUSE_BUTTONS, "Mouse: L" + (mx == GLFW.GLFW_PRESS ? " down" : " up") + " / R" + (rx == GLFW.GLFW_PRESS ? " down" : " up"), y);
        y = drawExtra(ctx, client, ClientModules.WINDOW_RESOLUTION, "Resolution: " + client.method_22683().method_4486() + "x" + client.method_22683().method_4502(), y);
        y = drawExtra(ctx, client, ClientModules.SCREEN_STATE, "Screen: " + (client.field_1755 == null ? "Gameplay" : "Menu / GUI"), y);
        y = drawExtra(ctx, client, ClientModules.SESSION_TIMER, "Session: " + formatDuration(elapsed), y);
        y = drawExtra(ctx, client, ClientModules.DATE, "Date: " + LocalDate.now().format(DATE_FORMAT), y);
        y = drawExtra(ctx, client, ClientModules.SERVER_INFO, "Server: " + serverType, y);
        y = drawExtra(ctx, client, ClientModules.CONNECTION_STATUS, "Connection: " + (client.method_1562() == null ? "Offline" : "Connected"), y);
        y = drawExtra(ctx, client, ClientModules.FACING_DEGREES, String.format("Facing: %.1f°", normalizedYaw), y);
        y = drawExtra(ctx, client, ClientModules.JUMP_STATE, "Jump: " + (jump ? "Pressed" : "Released"), y);
        y = drawExtra(ctx, client, ClientModules.SNEAK_STATE, "Sneak: " + (sneak ? "Pressed" : "Released"), y);
        y = drawExtra(ctx, client, ClientModules.SPRINT_STATE, "Sprint key: " + (sprint ? "Pressed" : "Released"), y);
        y = drawExtra(ctx, client, ClientModules.FORWARD_INPUT, "Forward: " + (w ? "W" : s ? "S" : "None"), y);
        y = drawExtra(ctx, client, ClientModules.STRAFE_INPUT, "Strafe: " + (a ? "Left" : d ? "Right" : "None"), y);
        y = drawExtra(ctx, client, ClientModules.POSITION_DELTA, String.format("Delta: %.2f / %.2f / %.2f", deltaX, deltaY, deltaZ), y);
        y = drawExtra(ctx, client, ClientModules.CLOCK_12H, "Time: " + LocalTime.now().format(CLOCK_12_FORMAT), y);
        y = drawExtra(ctx, client, ClientModules.YAW, String.format("Yaw: %.1f°", yaw), y);
        String[] compass = {"S", "SW", "W", "NW", "N", "NE", "E", "SE"};
        y = drawExtra(ctx, client, ClientModules.DIRECTION_ARROW, "Compass: " + compass[Math.round(normalizedYaw / 45.0F) % 8], y);
        y = drawExtra(ctx, client, ClientModules.PLAYER_HEIGHT, String.format("Height Y: %.2f", py), y);
        y = drawExtra(ctx, client, ClientModules.X_COORDINATE, String.format("X: %.2f", x), y);
        y = drawExtra(ctx, client, ClientModules.Z_COORDINATE, String.format("Z: %.2f", z), y);
        y = drawExtra(ctx, client, ClientModules.COORDINATE_FRACTION, String.format("XYZ precise: %.3f / %.3f / %.3f", x, py, z), y);
        y = drawExtra(ctx, client, ClientModules.WINDOW_FOCUS, "Window: " + (focused ? "Focused" : "Unfocused"), y);
        drawExtra(ctx, client, ClientModules.INPUT_SUMMARY, "Input: " + movement + (jump ? " + Jump" : ""), y);
        int bx = (int) Math.floor(x), by = (int) Math.floor(py), bz = (int) Math.floor(z);
        int chunkX = bx >> 4, chunkZ = bz >> 4;
        int localX = Math.floorMod(bx, 16), localZ = Math.floorMod(bz, 16);
        int regionX = Math.floorDiv(chunkX, 32), regionZ = Math.floorDiv(chunkZ, 32);
        String cardinal = compass[Math.round(normalizedYaw / 90.0F) % 4 * 2];
        String pitchDirection = pitch < -1.0F ? "Up" : pitch > 1.0F ? "Down" : "Level";
        String quadrant = normalizedYaw < 90 ? "I" : normalizedYaw < 180 ? "II" : normalizedYaw < 270 ? "III" : "IV";
        double originHorizontal = Math.sqrt(x * x + z * z);
        double origin3d = Math.sqrt(x * x + py * py + z * z);
        String altitude = py < 0 ? "Below Y0" : py < 64 ? "Low" : py < 128 ? "Mid" : "High";
        int fps = client.method_47599();
        long pingValue = -1L;
        class_640 pingEntry = client.method_1562() == null ? null : client.method_1562().method_2871(client.field_1724.method_5667());
        if (pingEntry != null) pingValue = pingEntry.method_2959();
        long elapsedMinutes = elapsed / 60000L;
        LocalDateTime nowLocal = LocalDateTime.now();
        y = drawExtra(ctx, client, ClientModules.BLOCK_X, "Block X: " + bx, y);
        y = drawExtra(ctx, client, ClientModules.BLOCK_Y, "Block Y: " + by, y);
        y = drawExtra(ctx, client, ClientModules.BLOCK_Z, "Block Z: " + bz, y);
        y = drawExtra(ctx, client, ClientModules.CHUNK_X, "Chunk X: " + chunkX, y);
        y = drawExtra(ctx, client, ClientModules.CHUNK_Z, "Chunk Z: " + chunkZ, y);
        y = drawExtra(ctx, client, ClientModules.REGION_X, "Region X: " + regionX, y);
        y = drawExtra(ctx, client, ClientModules.REGION_Z, "Region Z: " + regionZ, y);
        y = drawExtra(ctx, client, ClientModules.LOCAL_CHUNK_X, "Local Chunk X: " + localX, y);
        y = drawExtra(ctx, client, ClientModules.LOCAL_CHUNK_Z, "Local Chunk Z: " + localZ, y);
        y = drawExtra(ctx, client, ClientModules.YAW_CARDINAL, "Cardinal: " + cardinal, y);
        y = drawExtra(ctx, client, ClientModules.PITCH_DIRECTION, "Look: " + pitchDirection, y);
        y = drawExtra(ctx, client, ClientModules.CAMERA_QUADRANT, "Yaw Quadrant: " + quadrant, y);
        y = drawExtra(ctx, client, ClientModules.ORIGIN_DISTANCE, String.format("Origin 2D: %.1f", originHorizontal), y);
        y = drawExtra(ctx, client, ClientModules.ORIGIN_DISTANCE_3D, String.format("Origin 3D: %.1f", origin3d), y);
        y = drawExtra(ctx, client, ClientModules.ALTITUDE_BAND, "Altitude: " + altitude, y);
        y = drawExtra(ctx, client, ClientModules.HEIGHT_ABOVE_ZERO, String.format("Above Y0: %.2f", Math.max(0, py)), y);
        y = drawExtra(ctx, client, ClientModules.HEIGHT_BELOW_ZERO, String.format("Below Y0: %.2f", Math.max(0, -py)), y);
        y = drawExtra(ctx, client, ClientModules.DIAGONAL_INPUT, "Diagonal: " + (((w || s) && (a || d)) ? "Yes" : "No"), y);
        y = drawExtra(ctx, client, ClientModules.FORWARD_BACK_INPUT, "Forward/Back: " + (w ? "W" : "-") + "/" + (s ? "S" : "-"), y);
        y = drawExtra(ctx, client, ClientModules.LEFT_RIGHT_INPUT, "Left/Right: " + (a ? "A" : "-") + "/" + (d ? "D" : "-"), y);
        y = drawExtra(ctx, client, ClientModules.FPS_FRAME_TIME, "Frame Time: " + (fps > 0 ? String.format("%.2f ms", 1000.0 / fps) : "--"), y);
        y = drawExtra(ctx, client, ClientModules.FPS_STATUS, "FPS Status: " + (fps >= 120 ? "Smooth" : fps >= 60 ? "Good" : fps >= 30 ? "Low" : "Very Low"), y);
        y = drawExtra(ctx, client, ClientModules.PING_STATUS, "Ping Status: " + (pingValue < 0 ? "Unavailable" : pingValue < 80 ? "Good" : pingValue < 160 ? "Fair" : "High"), y);
        y = drawExtra(ctx, client, ClientModules.SESSION_MINUTES, "Session Minutes: " + elapsedMinutes, y);
        y = drawExtra(ctx, client, ClientModules.SESSION_HOURS, String.format("Session Hours: %.2f", elapsed / 3600000.0), y);
        y = drawExtra(ctx, client, ClientModules.SYSTEM_HOUR, "Hour: " + nowLocal.getHour(), y);
        y = drawExtra(ctx, client, ClientModules.SYSTEM_MINUTE, "Minute: " + nowLocal.getMinute(), y);
        y = drawExtra(ctx, client, ClientModules.SYSTEM_SECOND, "Second: " + nowLocal.getSecond(), y);
        y = drawExtra(ctx, client, ClientModules.YAW_SIGN, "Yaw Sign: " + (yaw >= 0 ? "+" : "-") + String.format("%.1f", normalizedYaw), y);
        y = drawExtra(ctx, client, ClientModules.PITCH_SIGN, "Pitch Sign: " + (pitch >= 0 ? "+" : "") + String.format("%.1f", pitch), y);\n    }

    private static int drawExtra(class_332 ctx, class_310 client, Module module, String text, int y) {
        if (!module.isEnabled()) return y;
        ctx.method_27535(client.field_1772, class_2561.method_43470(text), 8, y, HUD_COLOR);
        return y + 12;
    }

    private static boolean keyDown(long window, int key) {
        return window != 0L && GLFW.glfwGetKey(window, key) == GLFW.GLFW_PRESS;
    }

    private static String formatDuration(long millis) {
        long seconds = millis / 1000L;
        return String.format("%02d:%02d", seconds / 60L, seconds % 60L);
    }

    private static float readPitch(Object entity) {
        try {
            return ((Number) entity.getClass().getMethod("method_36455").invoke(entity)).floatValue();
        } catch (ReflectiveOperationException | RuntimeException ignored) {
            return 0.0F;
        }
    }

    private static void updateClickCounters() {
        long window = GLFW.glfwGetCurrentContext();
        if (window == 0L) return;
        boolean left = GLFW.glfwGetMouseButton(window, GLFW.GLFW_MOUSE_BUTTON_LEFT) == GLFW.GLFW_PRESS;
        boolean right = GLFW.glfwGetMouseButton(window, GLFW.GLFW_MOUSE_BUTTON_RIGHT) == GLFW.GLFW_PRESS;
        long now = System.currentTimeMillis();
        if (left && !wasLeftDown) LEFT_CLICKS.addLast(now);
        if (right && !wasRightDown) RIGHT_CLICKS.addLast(now);
        wasLeftDown = left;
        wasRightDown = right;
        trimClicks(LEFT_CLICKS, now);
        trimClicks(RIGHT_CLICKS, now);
    }

    private static void trimClicks(Deque<Long> clicks, long now) {
        while (!clicks.isEmpty() && now - clicks.peekFirst() > 1000L) clicks.removeFirst();
    }

    private static void renderKeystrokes(class_332 ctx, class_310 client) {
        if (!ClientModules.KEYSTROKES.isEnabled()) return;
        long window = GLFW.glfwGetCurrentContext();
        if (window == 0L) return;
        int x = 8;
        int y = client.method_22683().method_4502() - 52;
        drawKey(ctx, client, window, "W", GLFW.GLFW_KEY_W, x + 22, y);
        drawKey(ctx, client, window, "A", GLFW.GLFW_KEY_A, x, y + 18);
        drawKey(ctx, client, window, "S", GLFW.GLFW_KEY_S, x + 22, y + 18);
        drawKey(ctx, client, window, "D", GLFW.GLFW_KEY_D, x + 44, y + 18);
        drawKey(ctx, client, window, "J", GLFW.GLFW_KEY_SPACE, x + 22, y + 36);
    }

    private static void drawKey(class_332 ctx, class_310 client, long window, String label, int key, int x, int y) {
        boolean down = GLFW.glfwGetKey(window, key) == GLFW.GLFW_PRESS;
        ctx.method_25294(x, y, x + 20, y + 16, down ? 0xE05A397E : 0xB0181422);
        ctx.method_27535(client.field_1772, class_2561.method_43470(label), x + 6, y + 4,
                down ? 0xFFFFFFFF : HUD_COLOR);
    }

    private static void renderArrayList(class_332 ctx, class_310 client) {
        if (!ClientModules.ARRAY_LIST.isEnabled()) return;

        List<Module> active = new ArrayList<>();
        for (Module module : ClientModules.ALL) {
            if (module.isEnabled()) active.add(module);
        }
        active.sort(Comparator.comparingInt((Module m) -> client.field_1772.method_1727(m.name())).reversed());

        int screenW = client.method_22683().method_4486();
        int y = 4;
        for (Module module : active) {
            int w = client.field_1772.method_1727(module.name());
            int x = screenW - w - 8;
            ctx.method_25294(x - 3, y - 1, screenW - 2, y + 10, 0x90121020);
            ctx.method_25294(screenW - 4, y - 1, screenW - 2, y + 10, ACCENT);
            ctx.method_27535(client.field_1772, class_2561.method_43470(module.name()), x, y + 1, HUD_COLOR);
            y += 11;
        }
    }
}
