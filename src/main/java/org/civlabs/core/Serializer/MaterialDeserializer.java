package org.civlabs.core.Serializer;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSerializationContext;
import org.bukkit.Material;

import java.lang.reflect.Type;

public class MaterialDeserializer extends CustomDeserializer<Material> {
    public MaterialDeserializer() {
        super(Material.class);
    }

    @Override
    public Material deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException {
        return Material.DIAMOND;
//        return Material.valueOf(json.getAsJsonObject().asMap().get("material").getAsString());
    }
}
