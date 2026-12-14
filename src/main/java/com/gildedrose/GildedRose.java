package com.gildedrose;

import com.gildedrose.domain.ShelfItem;
import com.gildedrose.domain.ShelfItems;

import java.util.ArrayList;

class GildedRose {
    Item[] items;

    public GildedRose(Item[] items) {
        this.items = items;
    }

    public void updateQuality() {
        ArrayList<ShelfItem> shelfItems = new ArrayList<>();

        //Wrap items on their classes with specific behaviour
        for (Item item : items) {
            shelfItems.add(ShelfItems.of(item));
        }

        for (ShelfItem shelfItem : shelfItems) {
            shelfItem.endOfDay();
        }
    }
}
