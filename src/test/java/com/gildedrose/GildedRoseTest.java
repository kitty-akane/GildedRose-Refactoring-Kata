package com.gildedrose;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GildedRoseTest {

    private static final String BRIE = "Aged Brie";
    private static final String BACKSTAGE = "Backstage passes to a TAFKAL80ETC concert";
    private static final String SULFURAS = "Sulfuras, Hand of Ragnaros";

    private Item updateOnce(String name, int sellIn, int quality) {
        Item[] items = { new Item(name, sellIn, quality) };
        new GildedRose(items).updateQuality();
        return items[0];
    }

    private void assertAfterOneDay(Item item, int expectedSellIn, int expectedQuality) {
        assertEquals(expectedSellIn, item.sellIn);
        assertEquals(expectedQuality, item.quality);
    }

    @Test
    void normal_item_loses_one_quality_per_day() {
        assertAfterOneDay(updateOnce("+5 Dexterity Vest", 10, 20), 9, 19);
    }

    @Test
    void normal_item_loses_two_quality_once_sell_date_has_passed() {
        assertAfterOneDay(updateOnce("+5 Dexterity Vest", 0, 20), -1, 18);
    }

    @Test
    void normal_item_quality_is_never_negative() {
        assertAfterOneDay(updateOnce("+5 Dexterity Vest", 10, 0), 9, 0);
    }

    @Test
    void normal_item_with_quality_one_after_sell_date_stops_at_zero() {
        assertAfterOneDay(updateOnce("+5 Dexterity Vest", 0, 1), -1, 0);
    }

    @Test
    void brie_gains_one_quality_per_day() {
        assertAfterOneDay(updateOnce(BRIE, 10, 20), 9, 21);
    }

    @Test
    void brie_quality_never_exceeds_fifty() {
        assertAfterOneDay(updateOnce(BRIE, 10, 50), 9, 50);
    }

    @Test
    void brie_gains_two_after_sell_date() {
        assertAfterOneDay(updateOnce(BRIE, 0, 20), -1, 22);
    }

    @Test
    void brie_is_capped_at_fifty_on_the_second_increase() {
        assertAfterOneDay(updateOnce(BRIE, 0, 49), -1, 50);
    }

    @Test
    void backstage_gains_one_when_eleven_days_left() {
        assertAfterOneDay(updateOnce(BACKSTAGE, 11, 20), 10, 21);
    }

    @Test
    void backstage_gains_two_when_ten_days_or_less() {
        assertAfterOneDay(updateOnce(BACKSTAGE, 10, 20), 9, 22);
    }

    @Test
    void backstage_gains_two_when_six_days_left() {
        assertAfterOneDay(updateOnce(BACKSTAGE, 6, 20), 5, 22);
    }

    @Test
    void backstage_gains_three_when_five_days_or_less() {
        assertAfterOneDay(updateOnce(BACKSTAGE, 5, 20), 4, 23);
    }

    @Test
    void backstage_quality_never_exceeds_fifty() {
        assertAfterOneDay(updateOnce(BACKSTAGE, 10, 49), 9, 50);
    }

    @Test
    void backstage_drops_to_zero_after_the_concert() {
        assertAfterOneDay(updateOnce(BACKSTAGE, 0, 20), -1, 0);
    }

    @Test
    void sulfuras_never_changes() {
        assertAfterOneDay(updateOnce(SULFURAS, 0, 80), 0, 80);
    }

    @Test
    void sulfuras_never_changes_after_sell_date() {
        assertAfterOneDay(updateOnce(SULFURAS, -1, 80), -1, 80);
    }
}
