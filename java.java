interface GPS {
    void Navigation();
}

interface MusicPlayer {
    void playmusic();
}

class Car implements GPS, MusicPlayer {
    public void Navigation() {
        System.out.println("GPS Navigation Started.");
    }

    public void playmusic() {
        System.out.println("Music Started");
    }
}

public class java {
    public static void main(String[] args) {
        Car a = new Car();
        a.Navigation();
        a.playmusic();
    }
} 