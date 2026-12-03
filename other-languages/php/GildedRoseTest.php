<?php

declare(strict_types=1);

namespace Tests;

use GildedRose\GildedRose;
use GildedRose\Item;
use PHPUnit\Framework\TestCase;

class GildedRoseTest extends TestCase
{
    private const BRIE = 'Aged Brie';
    private const BACKSTAGE = 'Backstage passes to a TAFKAL80ETC concert';
    private const SULFURAS = 'Sulfuras, Hand of Ragnaros';
    private const NORMAL = '+5 Dexterity Vest';

    /**
     * @dataProvider cases
     */
    public function testAfterOneDay(string $name, int $sellIn, int $quality, int $expectedSellIn, int $expectedQuality): void
    {
        $items = [new Item($name, $sellIn, $quality)];
        (new GildedRose($items))->updateQuality();

        $this->assertSame($expectedSellIn, $items[0]->sellIn);
        $this->assertSame($expectedQuality, $items[0]->quality);
    }

    public static function cases(): array
    {
        return [
            'normal loses one per day' => [self::NORMAL, 10, 20, 9, 19],
            'normal loses two after sell date' => [self::NORMAL, 0, 20, -1, 18],
            'normal never negative' => [self::NORMAL, 10, 0, 9, 0],
            'normal quality 1 stops at 0 after sell date' => [self::NORMAL, 0, 1, -1, 0],
            'brie gains one per day' => [self::BRIE, 10, 20, 9, 21],
            'brie never exceeds 50' => [self::BRIE, 10, 50, 9, 50],
            'brie gains two after sell date' => [self::BRIE, 0, 20, -1, 22],
            'brie capped at 50 on second increase' => [self::BRIE, 0, 49, -1, 50],
            'backstage gains one with 11 days' => [self::BACKSTAGE, 11, 20, 10, 21],
            'backstage gains two with 10 days' => [self::BACKSTAGE, 10, 20, 9, 22],
            'backstage gains two with 6 days' => [self::BACKSTAGE, 6, 20, 5, 22],
            'backstage gains three with 5 days' => [self::BACKSTAGE, 5, 20, 4, 23],
            'backstage never exceeds 50' => [self::BACKSTAGE, 10, 49, 9, 50],
            'backstage drops to 0 after concert' => [self::BACKSTAGE, 0, 20, -1, 0],
            'sulfuras never changes' => [self::SULFURAS, 0, 80, 0, 80],
            'sulfuras never changes after sell date' => [self::SULFURAS, -1, 80, -1, 80],
        ];
    }
}
