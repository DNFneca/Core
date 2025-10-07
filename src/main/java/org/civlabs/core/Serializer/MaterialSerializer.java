package org.civlabs.core.Serializer;

import com.google.gson.*;
import org.bukkit.Material;

import java.lang.reflect.Type;

public class MaterialSerializer extends CustomSerializer<Material> {
    public MaterialSerializer() {
        super(Material.class);
    }

    @Override
    public JsonElement serialize(Material src, Type typeOfSrc, JsonSerializationContext context) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("material", src.name());
        return jsonObject;
    }
}
