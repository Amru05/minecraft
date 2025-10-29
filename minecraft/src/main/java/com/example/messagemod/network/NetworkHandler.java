package com.example.messagemod.network;

import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.util.Identifier;
import com.example.messagemod.MessageMod;

public class NetworkHandler {
    public static final Identifier MESSAGE_PACKET_ID = Identifier.of("message_mod", "message");

    public static void initialize() {
        // Регистрация обработчика на сервере
        ServerPlayNetworking.registerGlobalReceiver(MESSAGE_PACKET_ID,
                (server, player, handler, buf, responseSender) -> {
                    MessagePacket packet = MessagePacket.read(buf);

                    server.execute(() -> {
                        // Сохраняем в базу данных
                        MessageMod.getDatabaseService().saveMessage(
                                player.getUuid(),
                                packet.getText()
                        );

                        // Логируем в консоль
                        System.out.println("Received message from " + player.getName().getString() +
                                ": " + packet.getText());
                    });
                });
    }
}