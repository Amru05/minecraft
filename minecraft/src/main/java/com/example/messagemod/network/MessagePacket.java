package com.example.messagemod.network;

import com.google.protobuf.InvalidProtocolBufferException;
import net.minecraft.network.PacketByteBuf;

public class MessagePacket {
    private final String text;

    public MessagePacket(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }

    public void write(PacketByteBuf buf) {
        MessageProto.Message message = MessageProto.Message.newBuilder()
                .setText(text)
                .build();
        buf.writeByteArray(message.toByteArray());
    }

    public static MessagePacket read(PacketByteBuf buf) {
        try {
            MessageProto.Message message = MessageProto.Message.parseFrom(
                    buf.readByteArray()
            );
            return new MessagePacket(message.getText());
        } catch (InvalidProtocolBufferException e) {
            throw new RuntimeException("Failed to parse message", e);
        }
    }
}