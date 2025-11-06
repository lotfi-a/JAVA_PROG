package models.entities;

import enums.EntityType;
import utils.EntityNameProvider;

public class HumanEntity extends BaseEntity {
    public HumanEntity() {
        super(100, 100, 0, EntityNameProvider.getRandomName(EntityType.HUMAN));
    }

    @Override
    public EntityType getType() {
        return EntityType.HUMAN;
    }
}
