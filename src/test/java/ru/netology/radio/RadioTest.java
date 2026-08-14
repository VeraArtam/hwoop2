package ru.netology.radio;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class RadioTest {
    Radio radio = new Radio();

    @Test
    public void testQuantityStationDefault() {
        Assertions.assertEquals(9, radio.getMaxStation());
    }

    @Test
    public void testQuantityStation() {
        Radio radio = new Radio(5);

        Assertions.assertEquals(4, radio.getMaxStation());
    }

    @Test
    public void testQuantityStation20() {
        Radio radio = new Radio(20);
        radio.setCurrentStation(15);

        Assertions.assertEquals(15, radio.getCurrentStation());
        Assertions.assertEquals(19, radio.getMaxStation());
    }

    @Test
    public void testSetStation() {
        radio.setCurrentStation(5);
        Assertions.assertEquals(5, radio.getCurrentStation());
    }

    @Test
    public void testSetStationBelowZero() {
        radio.setCurrentStation(5);
        radio.setCurrentStation(-1);
        Assertions.assertEquals(5, radio.getCurrentStation());
    }

    @Test
    public void testSetStationAboveNine() {
        radio.setCurrentStation(5);
        radio.setCurrentStation(10);
        Assertions.assertEquals(5, radio.getCurrentStation());
    }

    @Test
    public void testSetStationZero() {
        radio.setCurrentStation(0);
        Assertions.assertEquals(0, radio.getCurrentStation());
    }

    @Test
    public void testSetStationNine() {
        radio.setCurrentStation(9);
        Assertions.assertEquals(9, radio.getCurrentStation());
    }

    @Test
    public void testNextStation() {
        radio.setCurrentStation(5);
        radio.next();
        Assertions.assertEquals(6, radio.getCurrentStation());
    }

    @Test
    public void testNextStationFromNine() {
        radio.setCurrentStation(9);
        radio.next();
        Assertions.assertEquals(0, radio.getCurrentStation());
    }

    @Test
    public void testPrevStation() {
        radio.setCurrentStation(5);
        radio.prev();
        Assertions.assertEquals(4, radio.getCurrentStation());
    }

    @Test
    public void testPrevStationFromZero() {
        radio.setCurrentStation(0);
        radio.prev();
        Assertions.assertEquals(9, radio.getCurrentStation());
    }



    @Test
    public void testIncreaseVolume() {
        radio.increaseVolume();
        Assertions.assertEquals(1, radio.getCurrentVolume());
    }

    @Test
    public void testIncreaseVolumeFromMax() {
        for (int i = 0; i < 100; i++) {
            radio.increaseVolume();
        }
        Assertions.assertEquals(100, radio.getCurrentVolume());
        radio.increaseVolume();
        Assertions.assertEquals(100, radio.getCurrentVolume());
    }

    @Test
    public void testDecreaseVolume() {
        for (int i = 0; i < 10; i++) {
            radio.increaseVolume();
        }
        radio.decreaseVolume();
        Assertions.assertEquals(9, radio.getCurrentVolume());
    }

    @Test
    public void testDecreaseVolumeFromMin() {
        radio.decreaseVolume();
        Assertions.assertEquals(0, radio.getCurrentVolume());
    }

    @Test
    public void testInitialStationIsZero() {
        Assertions.assertEquals(0, radio.getCurrentStation());
    }

    @Test
    public void testInitialVolumeIsZero() {
        Assertions.assertEquals(0, radio.getCurrentVolume());
    }
}
