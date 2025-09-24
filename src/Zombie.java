public class Zombie extends HorrorCharacter{

    public Zombie(String name, int health, Vulnerability[] vulnerabilities){
        super(name, health, vulnerabilities);
    }

    @Override
    public void attack() {
        System.out.println("The zombie attacks!");
    }

    @Override
    public void flee() {
        System.out.println("The zombie flees!");
    }

    @Override
    public String toString() {
        return "Zombie{" +
                super.toString();
    }
}
