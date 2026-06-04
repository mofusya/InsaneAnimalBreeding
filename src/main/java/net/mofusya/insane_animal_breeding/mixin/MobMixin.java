package net.mofusya.insane_animal_breeding.mixin;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({Mob.class})
public class MobMixin {

    @Inject(method = "mobInteract", at = @At("HEAD"), cancellable = true)
    private void mobInteract(Player player, InteractionHand hand, CallbackInfoReturnable<InteractionResult> cir) {
        Mob mob = (Mob) (Object) this;

        if (mob instanceof Animal self) {
            ItemStack itemstack = player.getItemInHand(hand);
            if (!itemstack.isEmpty()) {
                int i = self.getAge();
                if (!self.level().isClientSide && i == 0 && self.canFallInLove()) {
                    this.insaneAnimalBreeding$usePlayerItem(player, hand, itemstack);
                    self.setInLove(player);
                    cir.setReturnValue(InteractionResult.SUCCESS);
                }

                if (self.isBaby()) {
                    this.insaneAnimalBreeding$usePlayerItem(player, hand, itemstack);
                    self.ageUp(AgeableMob.getSpeedUpSecondsWhenFeeding(-i), true);
                    cir.setReturnValue(InteractionResult.sidedSuccess(self.level().isClientSide));
                }

                if (self.level().isClientSide) {
                    cir.setReturnValue(InteractionResult.CONSUME);
                }
            }
        }
    }

    @Unique
    private void insaneAnimalBreeding$usePlayerItem(Player player, InteractionHand hand, ItemStack itemStack) {
        if (!player.getAbilities().instabuild) {
            itemStack.shrink(1);
        }
    }
}
