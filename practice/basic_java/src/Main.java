import models.entities.HumanEntity;
import models.entities.UndeadEntity;

public class Main {
    public static void main(String[] args) {
        HumanEntity human = new HumanEntity();
        UndeadEntity undead = new UndeadEntity();
        human.attack(undead);
        System.out.print(undead.health);
    }
}