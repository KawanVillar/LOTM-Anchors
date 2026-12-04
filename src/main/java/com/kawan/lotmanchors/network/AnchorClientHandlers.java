package com.kawan.lotmanchors.network;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.network.handling.IPayloadHandler;

/** Common-side factories: client classes are resolved only when a client receives a packet. */
public final class AnchorClientHandlers {
    private AnchorClientHandlers() {}
    public static IPayloadHandler<ChurchManagementNetwork.Snapshot> management(){return (p,c)->{if(FMLEnvironment.dist==Dist.CLIENT)c.enqueueWork(()->com.kawan.lotmanchors.client.AnchorNetworkClient.management(p));};}
    public static IPayloadHandler<ChurchUiNetwork.View> churchView(){return (p,c)->{if(FMLEnvironment.dist==Dist.CLIENT)c.enqueueWork(()->com.kawan.lotmanchors.client.AnchorNetworkClient.churchView(p));};}
    public static IPayloadHandler<ChurchUiNetwork.Invitation> churchInvitation(){return (p,c)->{if(FMLEnvironment.dist==Dist.CLIENT)c.enqueueWork(()->com.kawan.lotmanchors.client.AnchorNetworkClient.churchInvitation(p));};}
    public static IPayloadHandler<ChurchNoticeNetwork.Notice> notice() {
        return (payload,context)->{if(FMLEnvironment.dist==Dist.CLIENT)context.enqueueWork(()->com.kawan.lotmanchors.client.ChurchNoticeClient.receive(payload.text()));};
    }

    public static IPayloadHandler<AnchorNetwork.OpenAnchorInfoPayload> overview() {
        return (payload, context) -> {
            if (FMLEnvironment.dist == Dist.CLIENT) {
                com.kawan.lotmanchors.client.AnchorNetworkClient.handleOpenInfo(payload, context);
            }
        };
    }

    public static IPayloadHandler<AnchorSourcesNetwork.Snapshot> sources() {
        return (payload, context) -> {
            if (FMLEnvironment.dist == Dist.CLIENT) {
                com.kawan.lotmanchors.client.AnchorNetworkClient.handleSources(payload, context);
            }
        };
    }

    public static IPayloadHandler<ChurchStorageNetwork.Snapshot> storage(){return (payload,context)->{if(FMLEnvironment.dist==Dist.CLIENT)com.kawan.lotmanchors.client.AnchorNetworkClient.handleStorage(payload,context);};}
    public static IPayloadHandler<ChurchJournalNetwork.Snapshot> journal(){return (payload,context)->{if(FMLEnvironment.dist==Dist.CLIENT)context.enqueueWork(()->com.kawan.lotmanchors.client.AnchorNetworkClient.handleJournal(payload));};}
    public static IPayloadHandler<ChurchExpeditionNetwork.Snapshot> expeditions(){
        return (payload,context)->{if(FMLEnvironment.dist==Dist.CLIENT)com.kawan.lotmanchors.client.AnchorNetworkClient.handleExpeditions(payload,context);};
    }
    public static IPayloadHandler<ChurchGatheringNetwork.Snapshot> gathering() {
        return (payload, context) -> { if (FMLEnvironment.dist == Dist.CLIENT) com.kawan.lotmanchors.client.AnchorNetworkClient.handleGathering(payload, context); };
    }
    public static IPayloadHandler<ChurchAffiliationNetwork.Info> affiliation() {
        return (payload, context) -> {
            if (FMLEnvironment.dist == Dist.CLIENT) context.enqueueWork(() -> com.kawan.lotmanchors.client.ChurchAffiliationClient.receive(payload));
        };
    }
    public static IPayloadHandler<ChurchAltarNetwork.Snapshot> altar() {
        return (payload, context) -> {
            if (FMLEnvironment.dist == Dist.CLIENT) com.kawan.lotmanchors.client.AnchorNetworkClient.handleAltar(payload, context);
        };
    }

    public static IPayloadHandler<AnchorHistoryNetwork.Snapshot> history() {
        return (payload, context) -> {
            if (FMLEnvironment.dist == Dist.CLIENT) {
                com.kawan.lotmanchors.client.AnchorNetworkClient.handleHistory(payload, context);
            }
        };
    }
}
