package com.relootmod.data;

public class LootEntry {
    private String itemId;
    private int minCount;
    private int maxCount;
    private String customName;
    private RarityTier rarity;
    private String nbt;

    public LootEntry(String itemId, int minCount, int maxCount, String customName, RarityTier rarity) {
        this(itemId, minCount, maxCount, customName, rarity, null);
    }

    public LootEntry(String itemId, int minCount, int maxCount, String customName, RarityTier rarity, String nbt) {
        this.nbt = nbt;
        this.itemId = itemId;
        this.minCount = minCount;
        this.maxCount = maxCount;
        this.customName = customName;
        this.rarity = rarity;
    }

    public String getItemId() {
        return itemId;
    }

    public int getMinCount() {
        return minCount;
    }

    public int getMaxCount() {
        return maxCount;
    }

    public String getCustomName() {
        return customName;
    }

    public RarityTier getRarity() {
        return rarity;
    }

    public String getNbt() {
        return nbt;
    }
}
