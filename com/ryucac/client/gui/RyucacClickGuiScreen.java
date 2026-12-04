package com.ryucac.client.gui;

import com.ryucac.client.config.ConfigManager;
import com.ryucac.client.module.Category;
import com.ryucac.client.module.ClientModules;
import com.ryucac.client.module.Module;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import net.minecraft.class_11909;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_437;

/** Responsive, scrollable ClickGUI for Ryucac Client. */
public final class RyucacClickGuiScreen extends class_437 {
    private static final int PANEL_W = 178;
    private static final int HEADER_H = 22;
    private static final int ROW_H = 16;
    private static final int GAP = 8;
    private static final int TOP = 34;
    private static final int FOOTER_H = 20;

    private static final int ACCENT = 0xFFB77CFF;
    private static final int ACCENT_SOFT = 0xFF7650A8;
    private static final int BACKDROP = 0xB8070610;
    private static final int HEADER_BG = 0xF01B1428;
    private static final int PANEL_BG = 0xE90E0B16;
    private static final int ROW_OFF = 0xA51A1523;
    private static final int ROW_ON = 0xD0372450;
    private static final int ROW_HOVER = 0x35FFFFFF;
    private static final int TEXT = 0xFFF4EFFA;
    private static final int MUTED = 0xFF9E93AD;
    private static final int DISABLED = 0xFF746C7D;

    private static final Map<Category, PanelState> STATE = new EnumMap<>(Category.class);
    private PanelState dragging;
    private int columns = 1;
    private int panelHeight = 150;
    private int visibleRows = 1;

    public RyucacClickGuiScreen() {
        super(class_2561.method_43470("Ryucac Client"));
    }

    @Override
    protected void method_25426() {
        int usable = Math.max(1, field_22789 - 20);
        columns = Math.max(1, Math.min(4, (usable + GAP) / (PANEL_W + GAP)));
        int rows = (Category.values().length + columns - 1) / columns;
        int availableHeight = Math.max(HEADER_H + ROW_H + 2,
                field_22790 - TOP - FOOTER_H - 12 - (rows - 1) * GAP);
        panelHeight = Math.max(HEADER_H + ROW_H + 2, Math.min(availableHeight / rows, 300));
        visibleRows = Math.max(1, (panelHeight - HEADER_H - 2) / ROW_H);

        Category[] categories = Category.values();
        for (int i = 0; i < categories.length; i++) {
            int col = i % columns;
            int row = i / columns;
            int x = 10 + col * (PANEL_W + GAP);
            int y = TOP + row * (panelHeight + GAP);
            PanelState panel = STATE.computeIfAbsent(categories[i], c -> new PanelState(x, y));
            panel.x = clamp(panel.x, 4, Math.max(4, field_22789 - PANEL_W - 4));
            panel.y = clamp(panel.y, TOP, Math.max(TOP, field_22790 - FOOTER_H - HEADER_H - 4));
            clampScroll(panel, categories[i]);
        }
    }

    @Override
    public void method_25394(class_332 context, int mouseX, int mouseY, float delta) {
        super.method_25394(context, mouseX, mouseY, delta);
        context.method_25294(0, 0, field_22789, field_22790, BACKDROP);

        // Small title strip.
        context.method_25294(10, 9, Math.min(field_22789 - 10, 238), 28, 0xD51A1326);
        context.method_25294(10, 9, 12, 28, ACCENT);
        context.method_27535(field_22793, class_2561.method_43470("RYUCAC CLIENT"), 19, 15, TEXT);
        context.method_27535(field_22793, class_2561.method_43470("1.21.11  •  MODULES"), 132, 15, MUTED);

        Module hovered = null;
        for (Category category : Category.values()) {
            PanelState panel = STATE.get(category);
            if (panel == null) continue;
            List<Module> modules = ClientModules.inCategory(category);
            clampScroll(panel, category);
            int enabled = (int) modules.stream().filter(Module::isEnabled).count();
            int bottom = panel.open
                    ? panel.y + HEADER_H + Math.min(modules.size(), visibleRows) * ROW_H + 2
                    : panel.y + HEADER_H;

            context.method_25294(panel.x + 2, panel.y + 3, panel.x + PANEL_W + 2, bottom + 3, 0x55000000);
            context.method_25294(panel.x, panel.y, panel.x + PANEL_W, bottom, PANEL_BG);
            context.method_25294(panel.x, panel.y, panel.x + PANEL_W, panel.y + HEADER_H, HEADER_BG);
            context.method_25294(panel.x, panel.y + HEADER_H - 2, panel.x + PANEL_W, panel.y + HEADER_H, ACCENT_SOFT);
            context.method_27535(field_22793, class_2561.method_43470(category.displayName().toUpperCase()),
                    panel.x + 8, panel.y + 7, TEXT);
            String count = enabled + "/" + modules.size();
            int countWidth = field_22793.method_1727(count);
            context.method_25294(panel.x + PANEL_W - countWidth - 25, panel.y + 4,
                    panel.x + PANEL_W - 19, panel.y + 18, 0xFF2B203B);
            context.method_27535(field_22793, class_2561.method_43470(count),
                    panel.x + PANEL_W - countWidth - 22, panel.y + 7, ACCENT);
            context.method_27535(field_22793, class_2561.method_43470(panel.open ? "−" : "+"),
                    panel.x + PANEL_W - 12, panel.y + 7, MUTED);

            if (!panel.open) continue;
            int start = panel.scroll;
            int end = Math.min(modules.size(), start + visibleRows);
            int y = panel.y + HEADER_H;
            for (int i = start; i < end; i++) {
                Module module = modules.get(i);
                boolean over = inside(mouseX, mouseY, panel.x, y, panel.x + PANEL_W, y + ROW_H);
                boolean implemented = module.isImplemented();
                context.method_25294(panel.x, y, panel.x + PANEL_W, y + ROW_H,
                        module.isEnabled() ? ROW_ON : ROW_OFF);
                if (over) {
                    context.method_25294(panel.x, y, panel.x + PANEL_W, y + ROW_H, ROW_HOVER);
                    hovered = module;
                }
                if (module.isEnabled()) context.method_25294(panel.x, y, panel.x + 2, y + ROW_H, ACCENT);
                String label = trimToWidth(module.name(), PANEL_W - 52);
                context.method_27535(field_22793, class_2561.method_43470(label),
                        panel.x + 8, y + 5, !implemented ? DISABLED : (module.isEnabled() ? TEXT : MUTED));
                String state = !implemented ? "SOON" : (module.isEnabled() ? "ON" : "OFF");
                int stateWidth = field_22793.method_1727(state);
                int stateColor = !implemented ? DISABLED : (module.isEnabled() ? ACCENT : MUTED);
                context.method_27535(field_22793, class_2561.method_43470(state),
                        panel.x + PANEL_W - stateWidth - 7, y + 5, stateColor);
                y += ROW_H;
            }

            // Scroll position indicator.
            if (modules.size() > visibleRows) {
                int trackX = panel.x + PANEL_W - 3;
                int trackTop = panel.y + HEADER_H + 2;
                int trackBottom = Math.max(trackTop + 2, bottom - 2);
                context.method_25294(trackX, trackTop, trackX + 1, trackBottom, 0xFF30283A);
                int thumbH = Math.max(8, (trackBottom - trackTop) * visibleRows / modules.size());
                int maxScroll = Math.max(1, modules.size() - visibleRows);
                int thumbY = trackTop + (trackBottom - trackTop - thumbH) * panel.scroll / maxScroll;
                context.method_25294(trackX - 1, thumbY, trackX + 2, thumbY + thumbH, ACCENT);
            }
        }

        if (hovered != null) {
            String tip = hovered.description();
            String display = trimToWidth(tip, Math.max(80, field_22789 - 32));
            int w = field_22793.method_1727(display);
            int tx = Math.max(8, Math.min(field_22789 - w - 8, mouseX + 12));
            int ty = Math.max(32, Math.min(field_22790 - 34, mouseY + 12));
            context.method_25294(tx - 5, ty - 4, tx + w + 5, ty + 13, 0xF01A1425);
            context.method_25294(tx - 5, ty - 4, tx + w + 5, ty - 3, ACCENT);
            context.method_27535(field_22793, class_2561.method_43470(display), tx, ty, TEXT);
        }

        int footerY = field_22790 - 19;
        context.method_25294(10, footerY, Math.max(11, field_22789 - 10), field_22790 - 6, 0xC9110D19);
        context.method_27535(field_22793,
                class_2561.method_43470("LMB Toggle  •  RMB Header Collapse  •  Drag Header Move  •  Wheel Scroll  •  ESC Close"),
                16, footerY + 6, 0xFFD0C5DF);
    }

    @Override
    public boolean method_25402(class_11909 click, boolean doubled) {
        double mx = click.comp_4798();
        double my = click.comp_4799();
        int button = click.method_74245();

        for (Category category : Category.values()) {
            PanelState panel = STATE.get(category);
            if (panel == null) continue;
            if (inside(mx, my, panel.x, panel.y, panel.x + PANEL_W, panel.y + HEADER_H)) {
                if (button == 0) dragging = panel;
                else if (button == 1) panel.open = !panel.open;
                return true;
            }
            if (!panel.open || button != 0) continue;
            List<Module> modules = ClientModules.inCategory(category);
            int start = panel.scroll;
            int end = Math.min(modules.size(), start + visibleRows);
            int y = panel.y + HEADER_H;
            for (int i = start; i < end; i++) {
                Module module = modules.get(i);
                if (inside(mx, my, panel.x, y, panel.x + PANEL_W, y + ROW_H)) {
                    if (module.isImplemented()) {
                        module.toggle();
                        ConfigManager.save();
                    }
                    return true;
                }
                y += ROW_H;
            }
        }
        return super.method_25402(click, doubled);
    }

    @Override
    public boolean method_25403(class_11909 click, double offsetX, double offsetY) {
        if (dragging != null && click.method_74245() == 0) {
            dragging.x = clamp(dragging.x + (int) Math.round(offsetX), 4, Math.max(4, field_22789 - PANEL_W - 4));
            dragging.y = clamp(dragging.y + (int) Math.round(offsetY), TOP, Math.max(TOP, field_22790 - FOOTER_H - HEADER_H));
            return true;
        }
        return super.method_25403(click, offsetX, offsetY);
    }

    @Override
    public boolean method_25406(class_11909 click) {
        dragging = null;
        return super.method_25406(click);
    }

    @Override
    public boolean method_25401(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
        if (verticalAmount == 0) return super.method_25401(mouseX, mouseY, horizontalAmount, verticalAmount);
        for (Category category : Category.values()) {
            PanelState panel = STATE.get(category);
            if (panel == null || !panel.open) continue;
            List<Module> modules = ClientModules.inCategory(category);
            int bottom = panel.y + HEADER_H + Math.min(modules.size(), visibleRows) * ROW_H + 2;
            if (inside(mouseX, mouseY, panel.x, panel.y, panel.x + PANEL_W, bottom)) {
                panel.scroll = clamp(panel.scroll - (int) Math.signum(verticalAmount) * 3,
                        0, Math.max(0, modules.size() - visibleRows));
                return true;
            }
        }
        return super.method_25401(mouseX, mouseY, horizontalAmount, verticalAmount);
    }

    @Override
    public void method_25432() {
        dragging = null;
        ConfigManager.save();
        super.method_25432();
    }

    @Override
    public boolean method_25421() { return false; }

    private void clampScroll(PanelState panel, Category category) {
        panel.scroll = clamp(panel.scroll, 0,
                Math.max(0, ClientModules.inCategory(category).size() - visibleRows));
    }

    private String trimToWidth(String text, int maxWidth) {
        if (field_22793.method_1727(text) <= maxWidth) return text;
        String value = text;
        while (!value.isEmpty() && field_22793.method_1727(value + "…") > maxWidth) {
            value = value.substring(0, value.length() - 1);
        }
        return value + "…";
    }

    private static boolean inside(double mx, double my, int left, int top, int right, int bottom) {
        return mx >= left && mx <= right && my >= top && my <= bottom;
    }

    private static int clamp(int value, int min, int max) {
        return Math.max(min, Math.min(max, value));
    }

    private static final class PanelState {
        int x;
        int y;
        int scroll;
        boolean open = true;
        PanelState(int x, int y) { this.x = x; this.y = y; }
    }
}
