package org.example;

public enum Weapon {
    SWORD,
    BOW,
    GUN,
    NUCLEAR,
    PICKAXE;

    private int damage;
    private double attackSpeed;

    public int getDamage() {
        return damage;
    }
    public double getAttackSpeed(){
        return attackSpeed;
    }
}



