public class Hero {
    int damage;
    int energy;
    int health;
    String name;
    Hero(String name,int energy, int health, int damage){
        this.name = name;
        this.health = health;
        this.damage = damage;
    }
    void attackMonster(Monster m){
        m.health -= this.damage;
        System.out.println(this.name + " attacks " + m.name + " for " + this.damage + " damage!");
    }
    void displayStatus(){
        System.out.println(this.name + " - Health: " + this.health + ", Damage: " + this.damage);
    }   
    void getDamaged(int damage){
        this.health -= damage;
        System.out.println(this.name + " takes " + damage + " damage!");
        if(this.health <= 0){
            System.out.println(this.name + " has been defeated!");
        }
    }
    void heal (int healAmount){
        this.health += healAmount;
        System.out.println(this.name + " heals for " + healAmount + " health!");
    }
    void powerUp(int damageIncrease){
        this.damage += damageIncrease;
        System.out.println(this.name + " increases damage by " + damageIncrease + "!");
    }
    void energyUse(int energyCost){
        this.energy -= energyCost;
        System.out.println(this.name + " uses " + energyCost + " energy!");
    }


    
}
