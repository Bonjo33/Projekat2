package project;

import java.util.ArrayList;
import java.util.List;

class Player {
    private String name;
    private int x, y, w, h, hp;

    public Player(String name, int x, int y, int w, int h, int hp) {
        setName(name);
        this.x = x; this.y = y; this.w = w; this.h = h;
        setHealth(hp);
    }

    private void setName(String name) {
        if (name == null || name.isBlank()) name = "Nepoznato";
        name = name.trim().replaceAll("\\s+", " ");
        String[] parts = name.split(" ");
        for (int i = 0; i < parts.length; i++)
            parts[i] = parts[i].substring(0,1).toUpperCase() + parts[i].substring(1).toLowerCase();
        this.name = String.join(" ", parts);
    }

    public void setHealth(int hp) { this.hp = Math.min(100, Math.max(0, hp)); }
    public String getName() { return name; }
    public int getHealth() { return hp; }
    public int getX() { return x; }
    public int getY() { return y; }
    public int getWidth() { return w; }
    public int getHeight() { return h; }

    @Override
    public String toString() {
        return "Player[" + name + "] @ (" + x + "," + y + ") " + w + "x" + h + " HP=" + hp;
    }
}

class Enemy {
    private String type;
    private int x, y, w, h, dmg;

    public Enemy(String type, int x, int y, int w, int h, int dmg) {
        setType(type);
        this.x = x; this.y = y; this.w = w; this.h = h;
        setDamage(dmg);
    }

    public void setType(String type) {
        if (type == null || type.isBlank()) type = "Nepoznat";
        this.type = type.trim().replaceAll("\\s+", " ").toLowerCase();
    }

    public void setDamage(int dmg) { this.dmg = Math.min(100, Math.max(0, dmg)); }
    public String getType() { return type; }
    public int getDamage() { return dmg; }
    public int getX() { return x; }
    public int getY() { return y; }
    public int getWidth() { return w; }
    public int getHeight() { return h; }

    @Override
    public String toString() {
        return "Enemy[" + type + "] @ (" + x + "," + y + ") " + w + "x" + h + " Damage=" + dmg;
    }
}

public class Game {
    private Player player;
    private List<Enemy> enemies = new ArrayList<>();
    private List<String> eventLog = new ArrayList<>();

    public Game(Player player) { this.player = player; }

    public void addEnemy(Enemy e) {
        enemies.add(e);
        log("Added enemy: " + e.getType());
    }

    public boolean checkCollision(Player p, Enemy e) {
        return p.getX() < e.getX() + e.getWidth() &&
               p.getX() + p.getWidth() > e.getX() &&
               p.getY() < e.getY() + e.getHeight() &&
               p.getY() + p.getHeight() > e.getY();
    }

    public void decreaseHealth(Player p, Enemy e) {
        int oldHP = p.getHealth();
        p.setHealth(oldHP - e.getDamage());
        log("HIT: Player by " + e.getType() + " for " + e.getDamage() +
            " -> HP " + oldHP + " -> " + p.getHealth());
    }

    public List<Enemy> findByType(String query) {
        List<Enemy> result = new ArrayList<>();
        String q = query.toLowerCase();
        for (Enemy e : enemies) {
            if (e.getType().contains(q)) result.add(e);
        }
        return result;
    }

    public List<Enemy> collidingWithPlayer() {
        List<Enemy> result = new ArrayList<>();
        for (Enemy e : enemies) {
            if (checkCollision(player, e)) result.add(e);
        }
        return result;
    }

    public void resolveCollisions() {
        for (Enemy e : collidingWithPlayer()) decreaseHealth(player, e);
    }

    private void log(String msg) { eventLog.add(msg); }

    public Player getPlayer() { return player; }
    public List<Enemy> getEnemies() { return enemies; }
    public List<String> getEventLog() { return eventLog; }

    public static void main(String[] args) {
        Player p = new Player("Marko Peric", 10, 5, 32, 32, 85);
        Game game = new Game(p);

        game.addEnemy(new Enemy("Goblin", 12, 5, 16, 16, 20));
        String input = "Ork;15,8;20x20;40";
        String[] parts = input.split(";");
        String[] pos = parts[1].split(",");
        String[] size = parts[2].split("x");
        game.addEnemy(new Enemy(parts[0],
                                Integer.parseInt(pos[0].trim()),
                                Integer.parseInt(pos[1].trim()),
                                Integer.parseInt(size[0].trim()),
                                Integer.parseInt(size[1].trim()),
                                Integer.parseInt(parts[3].trim())));

        System.out.println("\n--- Svi neprijatelji ---");
        for (Enemy e : game.getEnemies()) System.out.println(e);

        System.out.println("\n--- Pronađeni neprijatelji s 'gob' ---");
        for (Enemy e : game.findByType("gob")) System.out.println(e);

        System.out.println("\nPlayer HP prije kolizija: " + game.getPlayer().getHealth());
        game.resolveCollisions();
        System.out.println("Player HP poslije kolizija: " + game.getPlayer().getHealth());

        System.out.println("\n--- Event Log ---");
        for (String log : game.getEventLog()) System.out.println(log);
    }
    
    
    // Projekat uradili: Stefan Ljiljanic 23/002, Bogdan Jovovic 24/033
}
