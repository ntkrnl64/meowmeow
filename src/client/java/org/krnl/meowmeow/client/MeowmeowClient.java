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

            MeowmeowConfig config = MeowmeowConfig.getInstance();
            String skipMarker = config.skipMarker;

            if (skipMarker != null && !skipMarker.isEmpty() && message.endsWith(skipMarker)) {
                return message.substring(0, message.length() - skipMarker.length());
            }

            if (!message.startsWith("/")) {
                return appendEnding(message, config);
            }

            if (message.startsWith("/say ")) {
                String content = message.substring(5);
                return "/say " + appendEnding(content, config);
            }

            if (message.startsWith("/me ")) {
                String content = message.substring(4);
                return "/me " + appendEnding(content, config);
            }

            return message;
        });
    }

    private static String appendEnding(String message, MeowmeowConfig config) {
        String ending = config.customEnding;

        if (ending == null || ending.isEmpty()) {
            return message;
        }

        if (message.endsWith(ending)) {
            return message;
        }

        if (message.isEmpty()) {
            return message;
        }

        String tailSymbols = "。！？!?.,，；;：:()（）[]【】{}《》\u201C\u201D\"'";

        int end = message.length();

        while (end > 0 && tailSymbols.indexOf(message.charAt(end - 1)) != -1) {
            end--;
        }

        if (end == message.length()) {
            return message + ending;
        }

        return message.substring(0, end) + ending + message.substring(end);
    }
}
