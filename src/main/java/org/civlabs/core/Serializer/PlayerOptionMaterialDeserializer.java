package org.civlabs.core.Serializer;

import com.google.gson.*;
import com.google.gson.reflect.TypeToken;
import org.bukkit.Material;
import org.civlabs.core.CustomPlayer.Option.PlayerOption;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

public class PlayerOptionMaterialDeserializer extends CustomDeserializer<PlayerOption> {

    public PlayerOptionMaterialDeserializer() {
        super(PlayerOption.class);
    }

    @Override
    public PlayerOption deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException {
        JsonObject obj = json.getAsJsonObject();
        JsonObject valueObj = obj.getAsJsonObject("value");
        String materialName = valueObj.getAsJsonObject().get("material").getAsString();
        Material mat = Material.valueOf(materialName);
        return new PlayerOption(mat);
    }
}
