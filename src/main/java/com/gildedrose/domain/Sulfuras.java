package com.gildedrose.domain;

import com.gildedrose.Item;

class Sulfuras extends ShelfItem {

    public static final String NAME = "Sulfuras, Hand of Ragnaros";

    Sulfuras(Item item) {
        super(item);
    }

    @Override
    public void endOfDay() {
        //Nothung happens to the sword at the end of the day
    }

    @Override
    protected void updateQuality() {
        //The quality of Sulfuras sword does not change
    }
}
