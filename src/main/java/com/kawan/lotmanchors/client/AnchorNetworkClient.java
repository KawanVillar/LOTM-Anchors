package com.kawan.lotmanchors.client;

import com.kawan.lotmanchors.network.AnchorNetwork;
import net.minecraft.client.Minecraft;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public final class AnchorNetworkClient {
    public static void management(com.kawan.lotmanchors.network.ChurchManagementNetwork.Snapshot snapshot){
        var client=Minecraft.getInstance();if(client.screen instanceof ChurchManagementScreen screen)screen.updated(snapshot);else if(snapshot.opening())client.setScreen(new ChurchManagementScreen(snapshot));
    }
    public static void churchView(com.kawan.lotmanchors.network.ChurchUiNetwork.View view) {
        var client=Minecraft.getInstance();
        if(client.screen instanceof ChurchAltarScreen screen&&screen.shows(view.church()))screen.selectSection(view.tab(),view.page());
    }
    public static void churchInvitation(com.kawan.lotmanchors.network.ChurchUiNetwork.Invitation invite) {
        var client=Minecraft.getInstance();var parent=client.screen;
        client.setScreen(new net.minecraft.client.gui.screens.ConfirmScreen(accepted->{
            net.neoforged.neoforge.network.PacketDistributor.sendToServer(new com.kawan.lotmanchors.network.ChurchUiNetwork.Reply(invite.token(),accepted));
            client.setScreen(parent);
        },net.minecraft.network.chat.Component.literal(invite.church()),net.minecraft.network.chat.Component.literal("Join this faith? Expires in "+invite.seconds()+"s. You can leave later."),net.minecraft.network.chat.Component.literal("Accept"),net.minecraft.network.chat.Component.literal("Decline")));
    }
    public static void handleSources(com.kawan.lotmanchors.network.AnchorSourcesNetwork.Snapshot payload,
                                     IPayloadContext context) {
        context.enqueueWork(() -> {
            Minecraft client = Minecraft.getInstance();
            client.setScreen(client.screen instanceof AnchorSourcesScreen current
                    ? current.updated(payload) : new AnchorSourcesScreen(payload));
        });
    }

    public static void handleHistory(com.kawan.lotmanchors.network.AnchorHistoryNetwork.Snapshot payload, IPayloadContext context) {
        context.enqueueWork(() -> {
            Minecraft client = Minecraft.getInstance();
            // Ignore stale replies after closing Sources or switching inspected players.
            if (client.screen instanceof AnchorSourcesScreen sources && sources.showsOwner(payload.owner())) {
                client.setScreen(new AnchorHistoryScreen(payload, sources));
            }
        });
    }
    public static void handleAltar(com.kawan.lotmanchors.network.ChurchAltarNetwork.Snapshot payload, IPayloadContext context) {
        context.enqueueWork(() -> {
            Minecraft client = Minecraft.getInstance();
            if (client.screen instanceof ChurchAltarScreen current && current.shows(payload.patron())) client.setScreen(current.updated(payload));
            else if (payload.opening()) {
                var next = new ChurchAltarScreen(payload);
                if(client.screen instanceof ChurchExpeditionScreen previous && previous.returningMissions()) next.missions();
                client.setScreen(next);
            }
        });
    }
    public static void handleGathering(com.kawan.lotmanchors.network.ChurchGatheringNetwork.Snapshot payload, IPayloadContext context) {
        context.enqueueWork(() -> {
            var client = Minecraft.getInstance();
            if (client.screen instanceof ChurchGatheringScreen current && current.shows(payload.patron())) client.setScreen(current.updated(payload));
            else if (payload.opening() && client.screen instanceof ChurchAltarScreen altar && altar.shows(payload.patron())) client.setScreen(new ChurchGatheringScreen(payload));
        });
    }
    public static void handleExpeditions(com.kawan.lotmanchors.network.ChurchExpeditionNetwork.Snapshot payload,IPayloadContext context){
        context.enqueueWork(()->{var client=Minecraft.getInstance();
            if(client.screen instanceof ChurchExpeditionScreen current&&current.shows(payload.patron()))client.setScreen(current.updated(payload));
            else if(payload.opening()&&client.screen instanceof ChurchAltarScreen altar&&altar.shows(payload.patron()))client.setScreen(new ChurchExpeditionScreen(payload).expeditionView(altar.expeditionsRequested()));
        });
    }
    public static void handleJournal(com.kawan.lotmanchors.network.ChurchJournalNetwork.Snapshot payload){var client=Minecraft.getInstance();client.setScreen(new ChurchJournalScreen(payload,client.screen));}
    public static void handleStorage(com.kawan.lotmanchors.network.ChurchStorageNetwork.Snapshot payload,IPayloadContext context){
        context.enqueueWork(()->{var client=Minecraft.getInstance();
            if(client.screen instanceof ChurchStorageScreen current&&current.shows(payload.patron())){if(current.accepts(payload.kind()))client.setScreen(current.updated(payload));}
            else if(payload.opening()&&(client.screen instanceof ChurchAltarScreen altar&&altar.shows(payload.patron())||client.screen instanceof ChurchExpeditionScreen expeditions&&expeditions.shows(payload.patron())))client.setScreen(new ChurchStorageScreen(payload,client.screen));
        });
    }
    private AnchorNetworkClient() {
    }

    public static void handleOpenInfo(
            AnchorNetwork.OpenAnchorInfoPayload payload,
            IPayloadContext context) {

        context.enqueueWork(() -> {

            Minecraft minecraft = Minecraft.getInstance();

            minecraft.setScreen(
                    new AnchorInfoScreen(payload)
            );
        });
    }
}
