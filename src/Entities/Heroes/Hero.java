package Entities.Heroes;
import Entities.Entity;

public class Hero extends Entity {
    private static int baseHp = 100, baseDamage = 10;
    public int maxHp;

    Hero(String name, double hpScale, double damageScale) {
        super(name, (int)(hpScale*baseHp), (int)(damageScale*baseDamage));
        this.maxHp = (int)(hpScale*baseHp);
    }

    public void useSpecialSkill(Entity target) {
        System.out.println("This hero has no defined special abilities.");
    }
}