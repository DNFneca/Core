package org.civlabs.core.Registry;

import org.bukkit.NamespacedKey;

import java.util.Collection;
import java.util.Collections;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public abstract class Registry<T> {
    private final Map<NamespacedKey, T> entries = new ConcurrentHashMap<>();

    public void register(NamespacedKey key, T value) {
        entries.put(key, value);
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

    public void clear() {
        entries.clear();
    }
}
