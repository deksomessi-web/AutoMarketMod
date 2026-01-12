package pl.automarket;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;

public class AutoMarketMod implements ClientModInitializer {

    private int ticks = 0;

    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player == null) return;

            ticks++;
            if (ticks >= 20) { // raz na sekundę
                ticks = 0;
                client.player.sendMessage(
                        net.minecraft.text.Text.literal("AutoMarket działa"),
                        true
                );
            }
        });
    }
}
