public class Monster{
    public String name;
    public int health;
    public int attackPower;
    public Monster(String name, int health, int attackPower){
        this.name = name;
        this.health = health;
        this.attackPower = attackPower;
    }
    public void attack(Hero target){
        target.health -= this.attackPower;
        System.out.println(this.name + " attacks " + target.name + " for " + this.attackPower + " damage!");
    }
    public void displayStatus(){
        if (this.health > 0){
        System.out.println(this.name + " - Health: " + this.health + ", Attack Power: " + this.attackPower);
    }else {
        System.out.println("Monster defeated  " + this.name);
    }
    }
    public void getDamaged(int damage){
        this.health -= damage;
        System.out.println(this.name + " takes " + damage + " damage!");
        if(this.health <= 0){
            this.health = 0;
        System.out.println(this.name + " has been defeated!");
        }
    }
}

