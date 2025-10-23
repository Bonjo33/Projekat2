package project;

public class Enemy {

    // Atributi
    private String type;
    private int x;
    private int y;
    private int w;
    private int h;
    private int dmg;

    // Konstruktor
    public Enemy(String type, int x, int y, int w, int h, int dmg) {
        setType(type);
        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;
        setDamage(dmg);
    }

    // Setter za tip
    public void setType(String type) {
        if (type == null || type.trim().isEmpty()) {
            this.type = "Tip neprijatelja je nepoznat";
        } else {
            this.type = type.trim().replaceAll("\\s+", " ").toLowerCase();
        }
    }

    // Setter za damage
    public void setDamage(int dmg) {
        if (dmg < 0) dmg = 0;
        if (dmg > 100) dmg = 100;
        this.dmg = dmg;
    }

    // Getter za tip
    public String getType() {
        return type;
    }

    // Getter za damage
    public int getDamage() {
        return dmg;
    }

    // toString metoda
    @Override
    public String toString() {
        return "Enemy[" + type + "] @ (" + x + "," + y + ") " + w + "x" + h + " Damage=" + dmg;
    }

    // main metoda za testiranje
    public static void main(String[] args) {
        Enemy e1 = new Enemy("  goblin  ", 15, 10, 32, 32, 50);
        System.out.println(e1);

        if (e1.getType().contains("gob")) {
            System.out.println("Pronađen neprijatelj tipa 'gob'");
        }
    }
}
