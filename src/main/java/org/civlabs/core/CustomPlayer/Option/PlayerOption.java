package org.civlabs.core.CustomPlayer.Option;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.google.gson.reflect.TypeToken;
import lombok.Getter;
import lombok.Setter;
import net.minecraft.core.Registry;
import org.bukkit.Keyed;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.civlabs.core.Core;
import org.civlabs.core.Registry.PlayerOptionRegistry;
import org.civlabs.core.Registry.SerializerRegistry;
import org.civlabs.core.Util.Pair;
import org.jetbrains.annotations.NotNull;

import java.lang.reflect.Type;

@Setter
public class PlayerOption {
    @NotNull private String value;
    @Getter
    @NotNull private transient Type type;

    public PlayerOption(@NotNull Object value, @NotNull Type type) {
        this.type = type;
        setValue(value);
    }

    public void setValue(@NotNull Object value) {
        this.value = SerializerRegistry.getGson().toJson(value, type);
    }

    public <C> C getValue() {
        return SerializerRegistry.getGson().fromJson(value, type);
    }
}
