package models.entities;

import enums.EntityType;
import utils.EntityNameProvider;

public class UndeadEntity extends BaseEntity {
    public UndeadEntity() {
        super(0, 100, 100, EntityNameProvider.getRandomName(EntityType.UNDEAD));
    }

    @Override
    public EntityType getType() {
        return EntityType.UNDEAD;
    }
}
