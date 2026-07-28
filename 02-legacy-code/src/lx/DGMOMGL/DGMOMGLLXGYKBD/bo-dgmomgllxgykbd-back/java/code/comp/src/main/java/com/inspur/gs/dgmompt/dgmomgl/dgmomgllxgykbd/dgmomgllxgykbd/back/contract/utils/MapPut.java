package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.utils;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;

/**
 * @author pjw
 * @date 2022/4/8
 */
public interface MapPut<K, V> {

    void putImpl(K key, V value);

    default MapPut<K, V> put(K key, V value) {
        putImpl(key, value);
        return this;
    }

    static Map<String, Object> get(Consumer<MapPut<String, Object>> mp) {
        Map<String, Object> map = new HashMap<>(64);
        mp.accept(map::put);
        return map;
    }

}
