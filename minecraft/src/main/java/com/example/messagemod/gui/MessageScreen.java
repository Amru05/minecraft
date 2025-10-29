package com.example.messagemod.gui;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import com.example.messagemod.MessageMod;

public class MessageScreen extends Screen {
    private static final Identifier BACKGROUND = Identifier.of("message_mod", "textures/gui/background.png");

    private TextFieldWidget textField;
    private ButtonWidget sendButton;

    public MessageScreen() {
        super(Text.literal("Message Sender"));
    }

    @Override
    protected void init() {
        super.init();

        // Поле ввода текста
        this.textField = new TextFieldWidget(
                this.textRenderer,
                this.width / 2 - 100,
                this.height / 2 - 30,
                200, 20,
                Text.literal("Enter message")
        );
        this.textField.setMaxLength(256);
        this.addSelectableChild(this.textField);

        // Кнопка отправки
        this.sendButton = ButtonWidget.builder(
                Text.literal("Send Message"),
                button -> this.sendMessage()
        ).dimensions(this.width / 2 - 100, this.height / 2, 200, 20).build();
        this.addDrawableChild(this.sendButton);

        // Кнопка закрытия
        this.addDrawableChild(ButtonWidget.builder(
                Text.literal("Close"),
                button -> this.close()
        ).dimensions(this.width / 2 - 100, this.height / 2 + 30, 200, 20).build());

        this.setInitialFocus(this.textField);
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        this.renderBackground(context);

        // Заголовок
        context.drawCenteredTextWithShadow(
                this.textRenderer,
                this.title,
                this.width / 2,
                this.height / 2 - 60,
                0xFFFFFF
        );

        // Подпись поля ввода
        context.drawTextWithShadow(
                this.textRenderer,
                Text.literal("Message:"),
                this.width / 2 - 100,
                this.height / 2 - 45,
                0xFFFFFF
        );

        super.render(context, mouseX, mouseY, delta);
    }

    private void sendMessage() {
        String messageText = this.textField.getText().trim();
        if (!messageText.isEmpty()) {
            MessageMod.sendMessageToServer(messageText);
            this.close();
        }
    }

    @Override
    public void close() {
        if (this.client != null) {
            this.client.setScreen(null);
        }
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (keyCode == 256) { // ESC
            this.close();
            return true;
        } else if (keyCode == 257) { // Enter
            this.sendMessage();
            return true;
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }
}