package org.civlabs.core.Serializer;

import com.google.gson.*;
import org.bukkit.NamespacedKey;
import org.bukkit.Registry;
import org.civlabs.core.Core;

import java.lang.reflect.Type;
import java.util.List;

public class NamespacedKeyDeserializer extends CustomDeserializer<NamespacedKey> {
    public NamespacedKeyDeserializer() {
        super(NamespacedKey.class);
    }

    @Override
    public NamespacedKey deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException {
        JsonObject obj = json.getAsJsonObject();
        if (obj.get("namespace") == null) return null;
        return NamespacedKey.fromString(obj.get("namespace").getAsString());
    }
}
