package com.eazybytes.marvel.hero.app;

import com.eazybytes.marvel.hero.SuperHero;
import com.eazybytes.marvel.hero.impl.CaptainAmerica;
import com.eazybytes.marvel.hero.impl.IronMan;
import com.eazybytes.marvel.hero.impl.SpiderMan;
import jdk.swing.interop.SwingInterOpUtils;

public class MarvelHeroDemo {
    public static void main(String[] args) {
//        IronMan ironMan = new IronMan();
//        System.out.println(ironMan.usePower());
//        System.out.println(ironMan.stopVillain('N'));
//
//        SpiderMan spiderMan = new SpiderMan();
//        System.out.println(spiderMan.usePower());
//        System.out.println(spiderMan.stopVillain('N'));
//
//        CaptainAmerica captainAmerica = new CaptainAmerica();
//        System.out.println(captainAmerica.usePower());
//        System.out.println(captainAmerica.stopVillain('N'));

        //you can run the above code and it will work fine. and below code and it works fine as well. in below code you are create instance
        //of an interface and assigning it a object of ironman or spiderman or captainamerica and calling the invokesuperhero method which takes any object of type Superhero (which ironman, spiderman and captain america are because they each have implemented the superhero interface) which will call
        //the usepower and stopvillain method of the individual subclassess defined in ironman.java, spiderman.java, captainamerica.java (the subclasses that implemented the interface superhero in them)
        //if tomorrow i decide to implement another superhero like superman all i have to do is create superman.java and make sure it implements the superhero interface, implement it's own verison of userpower and stopvillain
        //and then come here and call the same invokesuperhero method but pass object reference of superman to it.
        System.out.println(SuperHero.UNIVERSE_NAME);
        SuperHero ironMan = new IronMan();
        invokeSuperHero(ironMan);

        SuperHero spiderMan = new SpiderMan();
        invokeSuperHero(spiderMan);

        SuperHero captainAmerica = new CaptainAmerica();
        invokeSuperHero(captainAmerica);
    }

    private static void invokeSuperHero(SuperHero superHero) {
        System.out.println(superHero.usePower());
        System.out.println(superHero.stopVillain('N'));
        //after adding new method to interface made changes to below code
        System.out.println(superHero.trackLiveLocation());
        //calling the static method from the interface and from it's implementation class
        System.out.println(SuperHero.commonCharacteristics());
        System.out.println(SpiderMan.commonCharacteristics());
    }
}
