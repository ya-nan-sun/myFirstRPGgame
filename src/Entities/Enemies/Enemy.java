package Entities.Enemies;
import Entities.Entity;
public class Enemy extends Entity {
    private static int baseHp = 200, baseDamage = 5;

    Enemy(String name, double hpScale, double damageScale) {
        super(name, (int)(baseHp*hpScale), (int)(baseDamage*damageScale));
    }

}
