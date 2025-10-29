package com.example.messagemod;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.util.Identifier;
import com.example.messagemod.network.MessagePacket;
import com.example.messagemod.network.NetworkHandler;
import com.example.messagemod.database.DatabaseService;
import com.example.messagemod.gui.MessageScreen;

public class MessageMod implements ModInitializer {
    public static final String MOD_ID = "message_mod";
    private static DatabaseService databaseService;

    @Override
    public void onInitialize() {
        System.out.println("Initializing Message Mod");

        // Инициализация базы данных
        DatabaseService.initialize();

        // Инициализация сетевого обработчика
        NetworkHandler.initialize();

        System.out.println("Message Mod initialized successfully");
    }

    // Метод для отправки сообщения с клиента на сервер
    public static void sendMessageToServer(String text) {
        MessagePacket packet = new MessagePacket(text);
        var buf = PacketByteBufs.create();
        packet.write(buf);

        ClientPlayNetworking.send(NetworkHandler.MESSAGE_PACKET_ID, buf);
    }

    // Метод для открытия GUI (вызывается с клиента)
    public static void openMessageScreen() {
        // Этот метод будет вызван из клиентской части
    }

    public static DatabaseService getDatabaseService() {
        return databaseService;
    }
}