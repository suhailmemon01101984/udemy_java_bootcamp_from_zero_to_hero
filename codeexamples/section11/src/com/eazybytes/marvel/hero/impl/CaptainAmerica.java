package com.eazybytes.marvel.hero.impl;

import com.eazybytes.marvel.hero.SuperHero;

public class CaptainAmerica implements SuperHero {
    @Override
    public String usePower() {
        return "captain america using his power";
    }

    @Override
    public String stopVillain(char c) {
        if(c=='Y') {
            return "captain america killed the villain";
        } else {
            return "captain america stopped the villain";
        }
    }
}
