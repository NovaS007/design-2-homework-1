import java.util.Arrays;

public abstract class HorrorCharacter {
    private String name;
    private int health;
    private Vulnerability[] vulnerabilities;

    public HorrorCharacter(String name, int health, Vulnerability[] vulnerabilities){
        this.name = name;
        this.health = health;
        this.vulnerabilities = vulnerabilities;
    }

    public void attack(){
    }

    public void flee(){
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public Vulnerability[] getVulnerabilities(){
        return vulnerabilities;
    }

    public void setVulnerabilities(Vulnerability[] vulnerabilities) {
        this.vulnerabilities = vulnerabilities;
    }

    @Override
    public String toString() {
        return "HorrorCharacter{" + '\n' +
                "Name: " + name + '\n' +
                "Health: " + health + '\n' +
                "Vulnerabilities" + Arrays.toString(vulnerabilities) + '\n' +
                '}';
    }
}
