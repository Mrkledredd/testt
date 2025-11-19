/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.test.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.level.block.Block;

import net.mcreator.test.block.TestloxBlock;
import net.mcreator.test.block.BbBlock;
import net.mcreator.test.TestMod;

public class TestModBlocks {
	public static final DeferredRegister<Block> REGISTRY = DeferredRegister.create(ForgeRegistries.BLOCKS, TestMod.MODID);
	public static final RegistryObject<Block> BB;
	public static final RegistryObject<Block> TESTLOX;
	static {
		BB = REGISTRY.register("bb", BbBlock::new);
		TESTLOX = REGISTRY.register("testlox", TestloxBlock::new);
	}
	// Start of user code block custom blocks
	// End of user code block custom blocks
}