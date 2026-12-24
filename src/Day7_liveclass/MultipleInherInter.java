package Day7_liveclass;

interface Phone {
    void call(String number);
}

interface Camera {
    void takePicture();
}

interface MusicPlayer {
    void playMusic(String song);
}

class Smartphone implements Phone, Camera, MusicPlayer {

    @Override
    public void call(String number) {
        System.out.println("Calling " + number);
    }

    @Override
    public void takePicture() {
        System.out.println("Taking a picture...");
    }

    @Override
    public void playMusic(String song) {
        System.out.println("Playing " + song);
    }
}

public class MultipleInherInter {
    public static void main(String[] args) {

        Smartphone sm = new Smartphone();

        Camera cam = sm;

        cam.takePicture();
        sm.call("0010");
        sm.playMusic("Ninne Tanaka.....");
    }
}
