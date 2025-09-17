public class BossMonster extends Monster{
    public BossMonster(String name, int health, int attackPower){
        super(name, health, attackPower);
    }
    @Override
    public void attack(Hero target){
        int criticalHitChance = (int)(Math.random() * 100);
        int damageDealt = this.attackPower;
        if(criticalHitChance < 20){ // 20% chance for critical hit
            damageDealt *= 2;
            System.out.println(this.name + " lands a CRITICAL HIT!");
        }
        target.health -= damageDealt;
        System.out.println(this.name + " attacks " + target.name + " for " + damageDealt + " damage!");
    }
    
}
