package com.example.client.mixin;

import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Minecraft.class)
public class ExampleClientMixin {

    @Inject(
        method = "runTick",
        at = @At("HEAD")
    )
    private void kediClientTick(boolean renderLevel, CallbackInfo ci) {
        // KediClient
    }
}
