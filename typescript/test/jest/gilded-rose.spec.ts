import { Item, GildedRose } from '@/gilded-rose';

const BRIE = 'Aged Brie';
const BACKSTAGE = 'Backstage passes to a TAFKAL80ETC concert';
const SULFURAS = 'Sulfuras, Hand of Ragnaros';
const NORMAL = '+5 Dexterity Vest';

function afterOneDay(name: string, sellIn: number, quality: number): Item {
  const items = [new Item(name, sellIn, quality)];
  new GildedRose(items).updateQuality();
  return items[0];
}

type Case = [string, string, number, number, number, number];

const cases: Case[] = [
  ['normal item loses one quality per day', NORMAL, 10, 20, 9, 19],
  ['normal item loses two quality after sell date', NORMAL, 0, 20, -1, 18],
  ['normal item quality is never negative', NORMAL, 10, 0, 9, 0],
  ['normal item with quality 1 stops at 0 after sell date', NORMAL, 0, 1, -1, 0],
  ['brie gains one per day', BRIE, 10, 20, 9, 21],
  ['brie never exceeds 50', BRIE, 10, 50, 9, 50],
  ['brie gains two after sell date', BRIE, 0, 20, -1, 22],
  ['brie is capped at 50 on the second increase', BRIE, 0, 49, -1, 50],
  ['backstage gains one with 11 days left', BACKSTAGE, 11, 20, 10, 21],
  ['backstage gains two with 10 days left', BACKSTAGE, 10, 20, 9, 22],
  ['backstage gains two with 6 days left', BACKSTAGE, 6, 20, 5, 22],
  ['backstage gains three with 5 days left', BACKSTAGE, 5, 20, 4, 23],
  ['backstage never exceeds 50', BACKSTAGE, 10, 49, 9, 50],
  ['backstage drops to 0 after the concert', BACKSTAGE, 0, 20, -1, 0],
  ['sulfuras never changes', SULFURAS, 0, 80, 0, 80],
  ['sulfuras never changes after sell date', SULFURAS, -1, 80, -1, 80],
];

describe('Gilded Rose characterization', () => {
  test.each(cases)('%s', (_label, name, sellIn, quality, expectedSellIn, expectedQuality) => {
    const item = afterOneDay(name, sellIn, quality);
    expect(item.sellIn).toBe(expectedSellIn);
    expect(item.quality).toBe(expectedQuality);
  });
});

describe('Gilded Rose conjured items', () => {
  const CONJURED = 'Conjured Mana Cake';

  test.each([
    ['conjured loses two quality per day', 3, 6, 2, 4],
    ['conjured loses four quality after sell date', 0, 6, -1, 2],
    ['conjured quality is never negative', 3, 1, 2, 0],
    ['conjured at quality 0 stays at 0', 3, 0, 2, 0],
    ['conjured after sell date stops at 0', 0, 3, -1, 0],
  ])('%s', (_label, sellIn, quality, expectedSellIn, expectedQuality) => {
    const item = afterOneDay(CONJURED, sellIn, quality);
    expect(item.sellIn).toBe(expectedSellIn);
    expect(item.quality).toBe(expectedQuality);
  });
});
