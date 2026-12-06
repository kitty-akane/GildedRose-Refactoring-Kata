<?php

declare(strict_types=1);

namespace Tests;

use GildedRose\GildedRose;
use GildedRose\Item;
use PHPUnit\Framework\TestCase;

class ConjuredTest extends TestCase
{
    /**
     * @dataProvider cases
     */
    public function testConjuredAfterOneDay(int $sellIn, int $quality, int $expectedSellIn, int $expectedQuality): void
    {
        $items = [new Item('Conjured Mana Cake', $sellIn, $quality)];
        (new GildedRose($items))->updateQuality();

        $this->assertSame($expectedSellIn, $items[0]->sellIn);
        $this->assertSame($expectedQuality, $items[0]->quality);
    }

    public static function cases(): array
    {
        return [
            'loses two per day' => [3, 6, 2, 4],
            'loses four after sell date' => [0, 6, -1, 2],
            'never negative' => [3, 1, 2, 0],
            'quality 0 stays 0' => [3, 0, 2, 0],
            'after sell date stops at 0' => [0, 3, -1, 0],
        ];
    }
}
