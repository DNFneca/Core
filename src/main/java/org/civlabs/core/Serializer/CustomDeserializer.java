package org.civlabs.core.Serializer;

import com.google.gson.JsonDeserializer;
import org.civlabs.core.Registry.SerializerRegistry;

import java.lang.reflect.Type;

public abstract class CustomDeserializer<T> implements JsonDeserializer<T> {
    public CustomDeserializer(Type tClass) {
        SerializerRegistry.put(tClass, this);
    }
}
