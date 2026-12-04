package hr.obskc.pziher.rpg;

public final class Knight extends Warrior { // klasa se ne može više nasljeđivati -> final

    private int armor;

    public Knight(String name, int level, int strenght, int armor) {
        super(name, level, strenght);
        this.armor = armor;
    }

    public int getArmor() {
        return armor;
    }

    @Override
    public double defense() {
        return super.defense() + armor;
    }

    @Override
    public String toString() {
        return "Vitez[ime=" + getName() + ", razina=" + getLevel() + ", snaga=" + getStrength() + ", oklop=" + armor + "]";
    }

}
