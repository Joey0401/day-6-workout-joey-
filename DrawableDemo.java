interface Drawable {
    void draw();
}

class Circle implements Drawable {
    public void draw() {
        System.out.println("Drawing Circle");
    }
}

class Triangle implements Drawable {
    public void draw() {
        System.out.println("Drawing Triangle");
    }
}

public class DrawableDemo {
    public static void main(String[] args) {
        Drawable d1 = new Circle();
        Drawable d2 = new Triangle();
        d1.draw();
        d2.draw();
    }
}