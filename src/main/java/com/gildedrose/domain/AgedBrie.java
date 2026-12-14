package com.gildedrose.domain;

import com.gildedrose.Item;

class AgedBrie extends ShelfItem {
    public static final String NAME = "Aged Brie";

    AgedBrie(Item item) {
        super(item);
    }

    @Override
    protected void updateQuality() {
        increaseQuality(hasPassedSellByDate() ? 2 : 1);
    }
}
