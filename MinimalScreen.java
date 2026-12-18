package pl.minimalclient;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.text.Text;

public final class MinimalScreen extends Screen {
    private TextFieldWidget urlField;

    public MinimalScreen() {
        super(Text.literal("MinimalClient"));
    }

    @Override
    protected void init() {
        int cx = width / 2;
        int top = height / 2 - 88;

        addDrawableChild(ButtonWidget.builder(
                Text.literal("FastPlace: " + (Config.fastPlaceEnabled ? "ON" : "OFF")),
                button -> {
                    Config.fastPlaceEnabled = !Config.fastPlaceEnabled;
                    Config.save();
                    button.setMessage(Text.literal("FastPlace: " + (Config.fastPlaceEnabled ? "ON" : "OFF")));
                }).dimensions(cx - 100, top, 200, 20).build());

        addDrawableChild(ButtonWidget.builder(
                Text.literal("Opóźnienie: " + Config.fastPlaceDelay + " tick(s)"),
                button -> {
                    Config.fastPlaceDelay = Config.fastPlaceDelay >= 10 ? 1 : Config.fastPlaceDelay + 1;
                    Config.save();
                    button.setMessage(Text.literal("Opóźnienie: " + Config.fastPlaceDelay + " tick(s)"));
                }).dimensions(cx - 100, top + 26, 200, 20).build());

        urlField = new TextFieldWidget(textRenderer, cx - 100, top + 66, 200, 20, Text.literal("URL obrazka"));
        urlField.setMaxLength(512);
        urlField.setText(Config.imageUrl);
        urlField.setPlaceholder(Text.literal("https://.../obraz.png"));
        addDrawableChild(urlField);

        addDrawableChild(ButtonWidget.builder(Text.literal("Zapisz URL"), button -> {
            Config.imageUrl = urlField.getText().trim();
            Config.save();
        }).dimensions(cx - 100, top + 92, 200, 20).build());

        addDrawableChild(ButtonWidget.builder(Text.literal("Zamknij"), button -> close())
                .dimensions(cx - 100, top + 126, 200, 20).build());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context, mouseX, mouseY, delta);
        int cx = width / 2;
        context.drawCenteredTextWithShadow(textRenderer, title, cx, height / 2 - 112, 0xFFFFFF);
        context.drawCenteredTextWithShadow(textRenderer,
                Text.literal("Konfiguracja i prototyp — część funkcji wymaga implementacji serwerowej"),
                cx, height / 2 + 76, 0xAAAAAA);
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
