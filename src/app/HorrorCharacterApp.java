package app;

import abilities.Transformable;
import abilities.Vulnerability;
import characters.HorrorCharacter;
import characters.Vampire;
import characters.Werewolf;
import characters.Zombie;
import java.util.ArrayList;
import java.util.List;

/** Application class to demonstrate the functionality of different horror characters.*/
public class HorrorCharacterApp {
    public static void main(String[] args) {

        ArrayList<HorrorCharacter> characters = new ArrayList <> ();

        List<Vulnerability> basicVampireVulnerabilities = new ArrayList<>();
        basicVampireVulnerabilities.add(Vulnerability.GARLIC);
        basicVampireVulnerabilities.add(Vulnerability.FIRE);
        basicVampireVulnerabilities.add(Vulnerability.SUNLIGHT);

        List<Vulnerability> basicZombieVulnerabilities = new ArrayList<>();
        basicZombieVulnerabilities.add(Vulnerability.FIRE);
        basicZombieVulnerabilities.add(Vulnerability.HOLY_WATER);

        List<Vulnerability> basicWerewolfVulnerabilities = new ArrayList<>();
        basicWerewolfVulnerabilities.add(Vulnerability.SILVER);
        basicWerewolfVulnerabilities.add(Vulnerability.SUNLIGHT);


        HorrorCharacter basicVampire = new Vampire("Vampire", 50, basicVampireVulnerabilities);
        HorrorCharacter basicWerewolf = new Werewolf("Wolf", 100, basicWerewolfVulnerabilities);
        HorrorCharacter basicZombie = new Zombie("Zombie", 20, basicZombieVulnerabilities);

        characters.add(basicVampire);
        characters.add(basicWerewolf);
        characters.add(basicZombie);


        for (HorrorCharacter currentCharacter : characters) {
            System.out.println(currentCharacter);
            currentCharacter.attack(currentCharacter);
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
                currentCharacter.attack(currentCharacter);
                currentCharacter.flee();
                System.out.println("---");
            }
        }
    }
}