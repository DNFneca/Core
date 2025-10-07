package org.civlabs.core.Serializer;

import com.google.gson.JsonSerializer;
import org.civlabs.core.Registry.SerializerRegistry;

import java.lang.reflect.Type;

public abstract class CustomSerializer<T> implements JsonSerializer<T> {
    public CustomSerializer(Type tClass) {
        SerializerRegistry.put(tClass, this);
    }
}
