package org.krnl.meowmeow.client;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import me.shedaniel.clothconfig2.api.ConfigBuilder;
import me.shedaniel.clothconfig2.api.ConfigCategory;
import me.shedaniel.clothconfig2.api.ConfigEntryBuilder;
import net.minecraft.text.Text;

public class ModMenuIntegration implements ModMenuApi {
    @Override
    public ConfigScreenFactory<?> getModConfigScreenFactory() {
        return parent -> {
            MeowmeowConfig config = MeowmeowConfig.getInstance();

            ConfigBuilder builder = ConfigBuilder.create()
                    .setParentScreen(parent)
                    .setTitle(Text.literal("MeowMeow Config"))
                    .setSavingRunnable(config::save);

            ConfigEntryBuilder entry = builder.entryBuilder();
            ConfigCategory general = builder.getOrCreateCategory(Text.literal("General"));

            general.addEntry(entry.startStrField(Text.literal("Custom Ending"), config.customEnding)
                    .setDefaultValue("喵")
                    .setTooltip(
                            Text.literal("The text appended to every chat message."),
                            Text.literal("Default: 喵")
                    )
                    .setSaveConsumer(val -> config.customEnding = val)
                    .build());

            general.addEntry(entry.startStrField(Text.literal("Skip Marker"), config.skipMarker)
                    .setDefaultValue("#n")
                    .setTooltip(
                            Text.literal("End your message with this to skip appending the ending."),
                            Text.literal("The marker is stripped before sending."),
                            Text.literal("Leave empty to disable. Default: #n")
                    )
                    .setSaveConsumer(val -> config.skipMarker = val)
                    .build());

            return builder.build();
        };
    }
}
