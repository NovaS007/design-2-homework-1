package app;

import abilities.Transformable;
import abilities.Vulnerability;
import characters.HorrorCharacter;
import characters.Vampire;
import characters.Werewolf;
import characters.Zombie;

import java.util.ArrayList;

/** Application class to demonstrate the functionality of different horror characters.*/
public class HorrorCharacterApp {
    public static void main(String[] args) {

        ArrayList<HorrorCharacter> characters = new ArrayList <> ();

        Vulnerability[] basicVampireVulnerabilities = {
                Vulnerability.GARLIC,
                Vulnerability.FIRE,
                Vulnerability.SUNLIGHT
        };

        Vulnerability[] basicZombieVulnerabilities = {
                Vulnerability.FIRE,
                Vulnerability.HOLY_WATER
        };

        Vulnerability[] basicWerewolfVulnerabilities = {
                Vulnerability.SILVER,
                Vulnerability.SUNLIGHT
        };


        HorrorCharacter basicVampire = new Vampire("characters.Vampire", 50, basicVampireVulnerabilities);
        HorrorCharacter basicWerewolf = new Werewolf("Wolf", 100, basicWerewolfVulnerabilities);
        HorrorCharacter basicZombie = new Zombie("characters.Zombie", 20, basicZombieVulnerabilities);

        characters.add(basicVampire);
        characters.add(basicWerewolf);
        characters.add(basicZombie);


        for (HorrorCharacter currentCharacter : characters) {
            System.out.println(currentCharacter);
            currentCharacter.attack();
            currentCharacter.flee();
            System.out.println("---");


            if (currentCharacter instanceof Transformable) {
                ((Transformable) currentCharacter).transform();

                if (currentCharacter instanceof Vampire) {
                    basicVampire.setName("Bat");
                    basicVampire.setHealth(30);
                }

                if (currentCharacter instanceof Werewolf) {
                    basicWerewolf.setName("Human");
                    basicWerewolf.setHealth(80);
                }

                System.out.println(currentCharacter);
                currentCharacter.attack();
                currentCharacter.flee();
                System.out.println("---");
            }
        }
    }
}