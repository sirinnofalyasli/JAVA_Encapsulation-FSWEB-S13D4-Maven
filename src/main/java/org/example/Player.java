package org.example;


public class Player {
    public String name;
    public int healthPercentage ;
    public Weapon weapon;

    public Player(String name, int healthPercentage, Weapon weapon){
        this.name = name;
        this.weapon = weapon;

        if(healthPercentage > 100){
            this.healthPercentage = 100;
        } else if(healthPercentage < 0){
            this.healthPercentage = 0;
        }
    }
    public int healthRemaining(){
        return (this.healthPercentage);
    }
    public void loseHealth(int damage){
        this.healthPercentage -= damage;
        if(healthPercentage < 0){
            this.healthPercentage = 0;
            System.out.println(name + " player has been knocked out of game");
        }
    }
    public void restoreHealth(int healthPotion){
        this.healthPercentage += healthPotion;
        if(healthPercentage > 100){
            this.healthPercentage = 100;
        }
    }

    public int getHealthPercentage () {
        return healthPercentage ;
    }


}
