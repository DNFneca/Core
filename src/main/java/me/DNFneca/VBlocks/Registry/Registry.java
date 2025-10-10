package me.DNFneca.VBlocks.Registry;

import org.bukkit.NamespacedKey;

import java.util.*;

public interface Registry<T> {
    NamespacedKey key();
    RegistryReference<T> register(String id, T value);
    T get(NamespacedKey key);
    Optional<T> getOptional(NamespacedKey key);
    Set<Map.Entry<NamespacedKey, T>> entrySet();
    boolean contains(NamespacedKey key);
    Collection<T> values();
}