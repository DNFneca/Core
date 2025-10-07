package org.civlabs.core.CustomPlayer.Option;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.google.gson.reflect.TypeToken;
import lombok.Getter;
import lombok.Setter;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.civlabs.core.Core;
import org.civlabs.core.Registry.SerializerRegistry;

import java.lang.reflect.Type;

@Setter
public class PlayerOption {
    private String value;

    public PlayerOption(Object value) {
        setValue(value);
    }

    public void setValue(Object value) {
        this.value = SerializerRegistry.getGson().toJson(value, value.getClass());
    }

    public <C> C getValue(Type type) {
        return SerializerRegistry.getGson().fromJson(value, type);
    }
}
