package project;

public class Player {

    // Atributi klase
    private String name;
    private int x;
    private int y;
    private int w;
    private int h;
    private int hp;

    // Konstruktor
    public Player(String name, int x, int y, int w, int h, int hp) {
        setName(name);
        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;
        setHealth(hp);
    }

    // Setter za ime
    private void setName(String name) {
        if (name == null || name.trim().equals("")) {
            this.name = "Nepoznato";
        } else {
            name = name.trim();
            // Prvo slovo veliko, ostalo mala
            this.name = name.substring(0, 1).toUpperCase() + name.substring(1).toLowerCase();
        }
    }

    // Setter za health
    public void setHealth(int hp) {
        if (hp < 0) hp = 0;
        if (hp > 100) hp = 100;
        this.hp = hp;
    }

    // Getter za ime
    public String getName() {
        return name;
    }

    // Getter za health
    public int getHealth() {
        return hp;
    }

    // toString metoda
    @Override
    public String toString() {
        return "Player[" + name + "] @ (" + x + "," + y + ") " + w + "x" + h + " HP=" + hp;
    }

    // main metoda za testiranje
    public static void main(String[] args) {
        Player p1 = new Player("marko", 10, 5, 32, 32, 85);
        System.out.println(p1);
    }
}
