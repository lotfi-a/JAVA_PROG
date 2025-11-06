package models.entities;

import enums.EntityType;
import utils.EntityNameProvider;

public class OgreEntity extends BaseEntity {
    public OgreEntity() {
        super(200, 300, 0,  EntityNameProvider.getRandomName(EntityType.OGRE));
    }

    @Override
    public EntityType getType() {
        return EntityType.OGRE;
    }
}
