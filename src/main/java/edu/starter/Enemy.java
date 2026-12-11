package edu.starter;

public class Enemy{
    private final String name;
    private int HP = 30;
    private int maxHP = 30;

    public Enemy(String name, int maxHP) {
        this.name = name;
        this.maxHP=maxHP;
        this.HP = maxHP;
    }
    
    int getHP(){
        return this.HP;
    }

    String getName(){
        return this.name;
    }
    void takeDamage(int damage){
        this.HP -= damage;
        if (this.HP < 0)
            this.HP = 0;
    }
    void heal(int amount){
        this.HP += amount;
        if (this.HP > maxHP)
            this.HP = maxHP;
    }

    boolean Counterattack(Combatant player){
        if (this.HP <= 0){
            System.out.println("The enemy is defeated!");
        return false;
        }
            if (player.isDefending()){
            System.out.println("You are defending! The enemy's attack was partially blocked!");
            player.setDefense(false);
            player.takeDamage(10 - player.getDefensePower());
        }
        else
            player.takeDamage(10);
        return true;
    }
}
