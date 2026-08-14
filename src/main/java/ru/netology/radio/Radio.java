package ru.netology.radio;

public class Radio {
    private int minStation;
    private int maxStation = 9;
    private int quantityStations = 10;
    private int currentStation = minStation;

    private int minVolume;
    private int maxVolume = 100;
    private int currentVolume = minVolume;

    public int getCurrentStation() {
        return currentStation;
    }

    public int getMaxStation() {
        return maxStation;
    }

    public Radio(int quantityStations){
        this.quantityStations = quantityStations;
        maxStation = minStation + quantityStations - 1;
    }

    public Radio(){
        this(10);
    }

    public void setCurrentStation(int newStation) {
        if (newStation < minStation) {
            return;
        }
        if (newStation > maxStation) {
            return;
        }
        currentStation = newStation;
    }

    public void next() {
        if (currentStation < maxStation) {
            currentStation = currentStation + 1;
        } else {
            currentStation = minStation;
        }
    }

    public void prev() {
        if (currentStation > minStation) {
            currentStation = currentStation - 1;
        } else {
            currentStation = maxStation;
        }
    }

    public int getCurrentVolume() {
        return currentVolume;
    }

    public void increaseVolume() {
        if (currentVolume < maxVolume) {
            currentVolume = currentVolume + 1;
        }
    }

    public void decreaseVolume() {
        if (currentVolume > minVolume) {
            currentVolume = currentVolume - 1;
        }
    }


}