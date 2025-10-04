package Entities.Heroes;

import Entities.Entity;

public class Knight extends Hero {
    private static double hpScale = 1.5, damageScale = 1.0;
    
    public Knight(String name) {
        super(name, hpScale, damageScale);
    }

    @Override
    public void useSpecialSkill(Entity target) {

    }
}
