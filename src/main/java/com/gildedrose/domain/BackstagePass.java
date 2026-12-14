package com.gildedrose.domain;

import com.gildedrose.Item;

public class BackstagePass extends ShelfItem {
    public static final String NAME = "Backstage passes to a TAFKAL80ETC concert";

    private static final int BACKSTAGE_DOUBLE_INCREASE_DAYS = 10;
    private static final int BACKSTAGE_TRIPLE_INCREASE_DAYS = 5;


    BackstagePass(Item item) {
        super(item);
    }

    @Override
    protected void updateQuality() {
        if (hasPassedSellByDate()) {
            item.quality = MIN_QUALITY;
            return;
        }
        increaseQuality(backstagePassIncrease(item.sellIn));
    }

    private int backstagePassIncrease(int daysToConcert) {
        if (daysToConcert <= BACKSTAGE_TRIPLE_INCREASE_DAYS) {
            return 3;
        }
        if (daysToConcert <= BACKSTAGE_DOUBLE_INCREASE_DAYS) {
            return 2;
        }
        return 1;
    }
}
