package hr.obskc.pziher.rpg;

import java.util.Objects;

// apstraktna klasa ne može instancirati (odnosno koristiti alate
public abstract class GameCharacter { // implicitno izvedena klasa -> po default nasljeđuje klasu Objekt (dio Jave)

    private String name;
    private int level;

    public GameCharacter(String name, int level) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Ime lika ne smije biti prazno");
        }
        this.name = name;
        this.level = level;
        System.out.println("Pokreće se konstruktor GameCharacter");
    }

    public String getName() {
        return name;
    }

    public int getLevel() {
        return level;
    }

    protected double levelBonus() {
        return level * 1.5;
    }

    // apstraktne medote znače da svaka podklasa MORA imati te metode i MORA dati njihovu implementaciju,
    // međutim metoda definirana kao apstrakcija NE SMIJE (i ne može) imati tijelo.
    public abstract double attackPower();

    public abstract double defense();

    public String summary() {
        return String.format("%s -> napad %.2f, obrana %.2f", this, attackPower(), defense());
    }

    @Override
    public String toString() {
        return "ime=" + name + ", razina=" + level;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        GameCharacter other = (GameCharacter) obj;
        return name.equals((other.name));
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }

}
