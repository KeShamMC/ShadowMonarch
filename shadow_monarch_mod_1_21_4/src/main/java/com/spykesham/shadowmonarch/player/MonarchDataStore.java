package com.spykesham.shadowmonarch.player;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class MonarchDataStore {
    private static final Map<UUID, MonarchData> DATA = new HashMap<>();

    public static MonarchData get(UUID uuid) {
        return DATA.computeIfAbsent(uuid, id -> new MonarchData());
    }
}
