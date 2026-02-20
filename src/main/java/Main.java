import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Race race = new Race();

        for (int i = 1; i <= 3; i++) {
            System.out.println("Введите название машины №" + i + ":");
            String name = scanner.nextLine().trim();

            while (name.isEmpty()) {
                System.out.println("Название не может быть пустым. Введите название машины №" + i + ":");
                name = scanner.nextLine().trim();
            }

            int speed = 0;
            boolean validSpeed = false;

            while (!validSpeed) {
                try {
                    System.out.println("Введите скорость машины №" + i + ":");
                    speed = scanner.nextInt();
                    scanner.nextLine();

                    if (speed > 0 && speed <= 250) {
                        validSpeed = true;
                    } else {
                        System.out.println("Неправильная скорость. Скорость должна быть от 1 до 250 км/ч.");
                    }
                } catch (Exception e) {
                    System.out.println("Ошибка: введите целое число.");
                    scanner.nextLine();
                }
            }

            Car car = new Car(name, speed);
            race.updateLeader(car);
        }

        System.out.println("Самая быстрая машина: " + race.getLeaderName());
        scanner.close();
    }
}