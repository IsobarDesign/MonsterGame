public class Main {
    
    public static void main(String[] args){
        Monster goblin = new Monster("Goblin", 30, 5);
        Monster orc = new Monster("Orc", 50, 10);
        Monster dragon = new BossMonster("Dragon", 100, 20);
        Hero hero1 = new Hero("Archer", 100, 80, 15);
        Hero hero2 = new Hero("Warrior", 100, 100, 10);
        hero1.displayStatus();
        hero2.displayStatus();
        hero1.attackMonster(goblin);
        goblin.displayStatus();
        orc.displayStatus();
        dragon.displayStatus();
        hero1.attackMonster(goblin);
        goblin.attack(hero2);
        hero2.getDamaged(goblin.attackPower);    
        hero2.heal(10);
        hero2.powerUp(5);
        hero2.energyUse(20);
        orc.attack(hero1);
        dragon.attack(hero2);  
        hero1.getDamaged(orc.attackPower);
        hero2.getDamaged(dragon.attackPower);  
        hero2.displayStatus();
        goblin.displayStatus();
        orc.displayStatus();
        dragon.displayStatus(); 
        hero1.attackMonster(orc);
        hero1.attackMonster(dragon);
        hero2.attackMonster(orc);
        hero2.attackMonster(dragon);
        orc.getDamaged(hero1.damage);
        orc.getDamaged(hero2.damage);
        dragon.getDamaged(hero1.damage);
        dragon.getDamaged(hero2.damage);
        hero1.displayStatus(); 
        orc.displayStatus();
        dragon.displayStatus(); 
        hero2.displayStatus();
    
    }
    
}
