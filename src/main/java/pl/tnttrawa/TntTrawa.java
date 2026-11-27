package pl.tnttrawa;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;

public class TntTrawa implements ModInitializer {
	private static final float SILA_WYBUCHU = 4.0F; // tyle co zwykle TNT

	@Override
	public void onInitialize() {
		UseBlockCallback.EVENT.register((player, level, hand, hit) -> {
			BlockPos pos = hit.getBlockPos();
			ItemStack stack = player.getItemInHand(hand);
			boolean zapalniczka = stack.is(Items.FLINT_AND_STEEL) || stack.is(Items.FIRE_CHARGE);

			if (player.isSpectator() || !zapalniczka || !level.getBlockState(pos).is(Blocks.GRASS_BLOCK)) {
				return InteractionResult.PASS;
			}

			if (!level.isClientSide()) {
				if (!level.mayInteract(player, pos)) {
					return InteractionResult.PASS;
				}
				level.removeBlock(pos, false);
				level.explode(null, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5,
						SILA_WYBUCHU, Level.ExplosionInteraction.TNT);
			}
			return InteractionResult.SUCCESS;
		});
	}
}
