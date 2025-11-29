public class TestBall {
    public static void main(String[] args) {
        Ball ball = new Ball(100.0, 100.0);
        System.out.println("Начальная позиция: " + ball);

        ball.move(30.0, 15.0);
        System.out.println("После перемещения: " + ball);

        ball.setXY(50.0, 200.0);
        System.out.println("После setXY: " + ball);

        ball.move(-10.0, 20.0);
        ball.move(5.0, -5.0);
        System.out.println("После двух перемещений: " + ball);

        System.out.println("Координата X: " + ball.getX());
        System.out.println("Координата Y: " + ball.getY());
    }
}