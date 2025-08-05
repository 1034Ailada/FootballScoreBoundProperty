import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LiveScoreBean scoreBean = new LiveScoreBean();

        // สมัคร Listener
        LiveScoreDisplay d1 = new LiveScoreDisplay();
        LiveScoreDisplay d2 = new LiveScoreDisplay();
        scoreBean.addPropertyChangeListener(d1);
        scoreBean.addPropertyChangeListener(d2);

        while (true) {
            System.out.print("Enter Score ");
            String input = scanner.nextLine();

            if (input.trim().isEmpty())
                break;

            System.out.println("Enter Score " + input + " <- User");
            scoreBean.setScoreLine(input);
        }

        scanner.close();
    }
}
