package com.gildedrose.domain;

import com.gildedrose.Item;

class NormalItem extends ShelfItem {
    NormalItem(Item item) {
        super(item);
    }

    @Override
    protected void updateQuality() {
        if (hasPassedSellByDate()) {
            decreaseQuality(2);
        } else {
            decreaseQuality(1);
        }
    }
}
