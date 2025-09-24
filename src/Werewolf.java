public class Werewolf extends HorrorCharacter implements Transformable{
    private boolean isTransformed;

    public Werewolf(String name, int health, Vulnerability[] vulnerabilities){
        super(name, health, vulnerabilities);
        isTransformed = false;
    }

    @Override
    public void attack() {
        if (!isTransformed)
            System.out.println("The werewolf attacks!");
        else
            System.out.println("The human attacks!");
    }

    @Override
    public void flee() {
        if (!isTransformed)
            System.out.println("The werewolf flees!");
        else
            System.out.println("The human flees!");
    }

    @Override
    public void transform() {
        isTransformed = !isTransformed;
    }

    @Override
    public String toString() {
        return "Werewolf{" +
                "isTransformed=" + isTransformed +
                super.toString() +
                '}';
    }
}
