package models.attacks;

import enums.AttackType;
import models.entities.BaseEntity;

public class BasicAttack extends BaseAttack {
    @Override
    public int getStaminaCost() {
        return 5;
    }

    @Override
    public int getDamage() {
        return 15;
    }

    @Override
    public AttackType getType() {
        return AttackType.BASIC;
    }

    @Override
    public void execute(BaseEntity entity, BaseEntity target) {
        if(!this.canAttack(entity)) return;
        target.health -= this.getDamage();
    }
}
