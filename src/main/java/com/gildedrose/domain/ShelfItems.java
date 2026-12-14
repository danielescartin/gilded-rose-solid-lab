package com.gildedrose.domain;

import com.gildedrose.Item;

public class ShelfItems {
    public static ShelfItem of(Item item) {
       if (item.name.equals(AgedBrie.NAME)) return new AgedBrie(item);
       if (item.name.equals(BackstagePass.NAME)) return new BackstagePass(item);
       if (item.name.equals(Sulfuras.NAME)) return new Sulfuras(item);
       if (item.name.startsWith(Conjured.NAME)) return new Conjured(item);

       //Default fallback for unknown item names
       return new NormalItem(item);
    }
}
