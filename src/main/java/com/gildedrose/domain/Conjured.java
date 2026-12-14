package com.gildedrose.domain;

import com.gildedrose.Item;

class Conjured extends ShelfItem {
    public static final String NAME = "Conjured";


    Conjured(Item item) {
        super(item);
    }

    @Override
    protected void updateQuality() {
        decreaseQuality(hasPassedSellByDate() ? 4 : 2);
    }
}
