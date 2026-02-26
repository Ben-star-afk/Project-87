class Wonder {
    public void display() {
        System.out.println("Seven Wonders of the World");
    }
}

// 1. Taj Mahal
class TajMahal extends Wonder {
    public void display() {
        System.out.println("Taj Mahal - Agra, India");
    }
}

// 2. Great Wall of China
class GreatWall extends Wonder {
    public void display() {
        System.out.println("Great Wall of China - China");
    }
}

// 3. Christ the Redeemer
class ChristRedeemer extends Wonder {
    public void display() {
        System.out.println("Christ the Redeemer - Rio de Janeiro, Brazil");
    }
}

// 4. Colosseum
class Colosseum extends Wonder {
    public void display() {
        System.out.println("Colosseum - Rome, Italy");
    }
}

// 5. Machu Picchu
class MachuPicchu extends Wonder {
    public void display() {
        System.out.println("Machu Picchu - Peru");
    }
}

// 6. Petra
class Petra extends Wonder {
    public void display() {
        System.out.println("Petra - Jordan");
    }
}

// 7. Chichen Itza
class ChichenItza extends Wonder {
    public void display() {
        System.out.println("Chichen Itza - Mexico");
    }
}

// Main Class
public class SevenWonders {
    public static void main(String[] args) {

        Wonder[] wonders = new Wonder[7];

        wonders[0] = new TajMahal();
        wonders[1] = new GreatWall();
        wonders[2] = new ChristRedeemer();
        wonders[3] = new Colosseum();
        wonders[4] = new MachuPicchu();
        wonders[5] = new Petra();
        wonders[6] = new ChichenItza();

        System.out.println("Seven Wonders of the World:\n");

        for (Wonder w : wonders) {
            w.display();  // Polymorphism in action
        }
    }
}