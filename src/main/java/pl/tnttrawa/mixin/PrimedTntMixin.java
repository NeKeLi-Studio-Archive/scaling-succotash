package pl.tnttrawa.mixin;

import net.minecraft.world.entity.item.PrimedTnt;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PrimedTnt.class)
public class PrimedTntMixin {
	// Anuluje sam wybuch - zapalone TNT po prostu znika.
	@Inject(method = "explode", at = @At("HEAD"), cancellable = true)
	private void tnttrawa$brakWybuchu(CallbackInfo ci) {
		ci.cancel();
	}
}
