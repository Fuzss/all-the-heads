package fuzs.alltheheads.common.init;

import fuzs.alltheheads.common.AllTheHeads;
import fuzs.alltheheads.common.world.item.component.headtype.HeadType;
import net.minecraft.tags.TagKey;

public class ModTags {
    public static class HeadTypes {
        public static final TagKey<HeadType> VILLAGER_LIKE = register("villager_like");

        private static TagKey<HeadType> register(String name) {
            return TagKey.create(ModRegistry.HEAD_REGISTRY_KEY, AllTheHeads.id(name));
        }
    }
}
