package tests.models.attacks;

import enums.AttackType;
import models.attacks.BasicAttack;
import models.entities.HumanEntity;
import models.entities.UndeadEntity;
import org.junit.*;
import static org.junit.jupiter.api.Assertions.*;

public class BasicAttackTest {
    private  BasicAttack basicAttack;
    private HumanEntity human;

    private UndeadEntity undead;

    @Before
    public void setUp(){
        basicAttack = new BasicAttack();
        human = new HumanEntity();
        undead = new UndeadEntity();
    }

    @Test
    public void doesReturnExpectedStaminaCost(){
        var staminaCost = basicAttack.getStaminaCost();
        assertEquals(5, staminaCost);
    }

    @Test
    public void doesReturnExpectedDamage(){
        var damage = basicAttack.getDamage();
        assertEquals(15, damage);
    }

    @Test
    public void doesReturnBasicAttackType(){
        var attackType = basicAttack.getType();
        assertEquals(AttackType.BASIC, attackType);
    }

    @Test
    public void doesExecuteAndReduceTargetHealth(){
        basicAttack.execute(human, undead);
        assertEquals(85, undead.health);
    }

    @Test
    public void shouldCanAttack(){
        assertTrue(basicAttack.canAttack(human));
    }

    @Test
    public void doesNotExecuteWhenCannotAttack(){
        basicAttack.execute(undead, human);
        assertEquals(100, human.health);
    }
}