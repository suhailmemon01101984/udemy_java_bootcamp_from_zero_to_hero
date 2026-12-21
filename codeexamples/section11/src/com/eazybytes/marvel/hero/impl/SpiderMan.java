package com.eazybytes.marvel.hero.impl;

import com.eazybytes.marvel.hero.SuperHero;

public class SpiderMan implements SuperHero {
    @Override
    public String usePower() {
        return "spider man using his power";
    }

    @Override
    public String stopVillain(char c) {
        if(c=='Y') {
            return "spider man killed the villain";
        } else {
            return "spider man stopped the villain";
        }
    }

    //overriding the default method created inside the interface
    @Override
    public String trackLiveLocation() {
        String liveLocation = "MEXICO";
        System.out.println("I am in: "+liveLocation);
        return liveLocation;
    }

    public static String commonCharacteristics() {
        return "spiderman's superhuman abilities, willingness to sacrifice!";
    }

}
