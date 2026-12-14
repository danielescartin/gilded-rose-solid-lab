package com.gildedrose.domain;

import com.gildedrose.Item;

public abstract class ShelfItem {

    protected static final int MAX_QUALITY = 50;
    protected static final int MIN_QUALITY = 0;

    protected final Item item;

    ShelfItem(Item item) {
        this.item = item;
    }

    public boolean isLegendary(Item item) {
        return item.name.equals(Sulfuras.NAME);
    }


    public void endOfDay() {
        updateQuality();
        item.sellIn = item.sellIn - 1;
    }

    protected abstract void updateQuality();

    protected void increaseQuality(int amount) {
        item.quality = Math.min(MAX_QUALITY, item.quality + amount);
    }

    protected void decreaseQuality(int amount) {
        item.quality = Math.max(MIN_QUALITY, item.quality - amount);
    }

    protected boolean hasPassedSellByDate() {
        return item.sellIn <= 0;
    }
}
