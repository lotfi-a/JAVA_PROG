package models.attacks;


import enums.AttackType;
import models.entities.BaseEntity;

public abstract class BaseAttack {
    public BaseAttack(){}
    public boolean canAttack(BaseEntity entity){
        return entity.stamina >= getStaminaCost();
    }
    public abstract int getStaminaCost();
    public abstract int getDamage();
    public abstract AttackType getType();
    public abstract void execute(BaseEntity entity, BaseEntity target);

}
