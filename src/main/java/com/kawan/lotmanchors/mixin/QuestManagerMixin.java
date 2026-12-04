package com.kawan.lotmanchors.mixin;

import com.kawan.lotmanchors.event.QuestAnchorHandler;

import de.jakob.lotm.beyonders.quest.QuestManager;

import net.minecraft.server.level.ServerPlayer;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(QuestManager.class)
public abstract class QuestManagerMixin {
    @org.spongepowered.asm.mixin.injection.Redirect(method = {"acceptQuestInternal", "completeQuest", "discardQuest"},
            at = @At(value = "INVOKE", target = "Lnet/minecraft/server/level/ServerPlayer;sendSystemMessage(Lnet/minecraft/network/chat/Component;)V"))
    private static void lotmAnchors$churchFeedback(ServerPlayer recipient, net.minecraft.network.chat.Component message, ServerPlayer actor, String questId) {
        if (com.kawan.lotmanchors.church.ChurchMissionQuest.known(questId)) com.kawan.lotmanchors.network.ChurchNoticeNetwork.send(recipient,message);
        else recipient.sendSystemMessage(message);
    }
    @Inject(method = "acceptQuestInternal", at = @At("HEAD"), cancellable = true)
    private static void lotmAnchors$validateChurchAcceptance(ServerPlayer player, String questId, CallbackInfoReturnable<Boolean> ci) {
        if (com.kawan.lotmanchors.church.ChurchMissionQuest.known(questId)
                && !com.kawan.lotmanchors.church.ChurchMissionService.canAccept(player, questId)) ci.setReturnValue(false);
    }

    @Inject(method = "completeQuest", at = @At("HEAD"), cancellable = true)
    private static void lotmAnchors$validateChurchCompletion(ServerPlayer player, String questId, CallbackInfo ci) {
        if (com.kawan.lotmanchors.church.ChurchMissionQuest.known(questId)
                && !com.kawan.lotmanchors.church.ChurchMissionService.authorizeCompletion(player, questId)) ci.cancel();
    }

    @Inject(method = "discardQuest", at = @At("TAIL"))
    private static void lotmAnchors$discardChurchContract(ServerPlayer player, String questId, CallbackInfo ci) {
        var data = com.kawan.lotmanchors.church.ChurchMissionQuest.known(questId)
                ? com.kawan.lotmanchors.church.ChurchMissionData.get(player.server) : null;
        if (data != null && data.contract(player.getUUID()) != null && data.contract(player.getUUID()).quest().equals(questId)) data.cancel(player.getUUID());
    }

    @Inject(method = "completeQuest", at = @At("TAIL"))
    private static void lotmAnchors$onQuestCompleted(
            ServerPlayer player,
            String questId,
            CallbackInfo ci) {

        QuestAnchorHandler.rewardCompletedQuestFromMixin(player, questId);
    }
}
