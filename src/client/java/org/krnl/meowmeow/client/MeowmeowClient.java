package org.krnl.meowmeow.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.message.v1.ClientSendMessageEvents;

public class MeowmeowClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        ClientSendMessageEvents.MODIFY_CHAT.register(message -> {

            if (message == null || message.isBlank()) {
                return message;
            }

            if (!message.startsWith("/")) {
                return appendMeow(message);
            }

            if (message.startsWith("/say ")) {
                String content = message.substring(5);
                return "/say " + appendMeow(content);
            }

            if (message.startsWith("/me ")) {
                String content = message.substring(4);
                return "/me " + appendMeow(content);
            }

            return message;
        });
    }

    private static String appendMeow(String message) {
        if (message.endsWith("喵")) {
            return message;
        }

        if (message.isEmpty()) {
            return message;
        }

        String tailSymbols = "。！？!?.,，；;：:()（）[]【】{}《》“”\"'";

        int end = message.length();

        while (end > 0 && tailSymbols.indexOf(message.charAt(end - 1)) != -1) {
            end--;
        }

        if (end == message.length()) {
            return message + "喵";
        }

        return message.substring(0, end)
                + "喵"
                + message.substring(end);
    }

}
