package org.civlabs.core.Registry;

import org.bukkit.NamespacedKey;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public abstract class Registry<T> {
    private final Map<NamespacedKey, T> entries = new ConcurrentHashMap<>();

    public NamespacedKey register(NamespacedKey key, T value) {
        entries.put(key, value);
        return key;
    }

    public T get(NamespacedKey key) {
        return entries.get(key);
    }

    public boolean unregister(NamespacedKey key) {
        return entries.remove(key) != null;
    }

    public Collection<T> all() {
        return Collections.unmodifiableCollection(entries.values());
    }

    public Set<Map.Entry<NamespacedKey, T>> entrySet() {
        return Collections.unmodifiableMap(entries).entrySet();
    }

    public void clear() {
        entries.clear();
    }
}
