package com.eazybytes.marvel.hero.impl;

import com.eazybytes.marvel.hero.SuperHero;

//any class that implements an interface is called an interface implementation class for example this class ironman is an interface implementation class of the interface superhero
public class IronMan implements SuperHero {

    @Override
    public String usePower() {
        System.out.println(UNIVERSE_NAME);
        return "iron using his power";
    }

    @Override
    public String stopVillain(char c) {
        if(c=='Y') {
            return "iron man killed the villain";
        } else {
         return "iron man stopped the villain";
        }
    }
}
