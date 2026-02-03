interface Camera {
    void takePhoto();
}

interface MusicPlayer {
    void playMusic();
}

class SmartPhone implements Camera, MusicPlayer {
    public void takePhoto() {
        System.out.println("SmartPhone: Taking photo");
    }
    public void playMusic() {
        System.out.println("SmartPhone: Playing music");
    }
}

public class SmartPhoneDemo {
    public static void main(String[] args) {
        SmartPhone sp = new SmartPhone();
        sp.takePhoto();
        sp.playMusic();
    }
}