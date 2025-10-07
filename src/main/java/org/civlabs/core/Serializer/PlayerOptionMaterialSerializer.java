package org.civlabs.core.Serializer;

import com.google.gson.*;
import com.google.gson.reflect.TypeToken;
import org.bukkit.Material;
import org.civlabs.core.CustomPlayer.Option.PlayerOption;
import org.json.simple.JSONObject;

import java.lang.reflect.Type;

public class PlayerOptionMaterialSerializer extends CustomSerializer<PlayerOption> {

    public PlayerOptionMaterialSerializer() {
        super(PlayerOption.class);
    }

    @Override
    public JsonElement serialize(PlayerOption src, Type typeOfSrc, JsonSerializationContext context) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("material", (String) src.getValue(String.class));
        return jsonObject;
    }
}
