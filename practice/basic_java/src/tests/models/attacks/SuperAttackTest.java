package tests.models.attacks;
import enums.AttackType;
import models.attacks.SuperAttack;
import models.entities.HumanEntity;
import models.entities.UndeadEntity;
import org.junit.*;

import static org.junit.jupiter.api.Assertions.*;

public class SuperAttackTest {
    private  SuperAttack superAttack;
    private HumanEntity human;
    private UndeadEntity undead;

    @Before
    public void setUp(){
        superAttack = new SuperAttack();
        human = new HumanEntity();
        undead = new UndeadEntity();
    }


    @Test
    public void shouldReturnExpectedAttackStaminaCost(){
        int staminaCost = superAttack.getStaminaCost();
        assertEquals(30, staminaCost);
    }

    @Test
    public void shouldReturnAttackDamage(){
        int damage = superAttack.getDamage();
        assertEquals(60, damage);
    }

    @Test
    public void shouldReturnSuperAttackType(){
        AttackType attackType = superAttack.getType();
        assertEquals(AttackType.SUPER, attackType);
    }

    @Test
    public void doesExecuteAndReduceTargetHealth(){
        superAttack.execute(human, undead);
        assertEquals(40, undead.health);
    }

    @Test
    public void doesNotExecuteWhenCannotAttack(){
        superAttack.execute(undead, human);
        assertEquals(100, human.health);
    }
}
