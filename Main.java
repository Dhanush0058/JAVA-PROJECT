import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        new LoginFrame();

        Scanner sc = new Scanner(System.in);

        while(true) {

            System.out.println("\n===== QUIZ SYSTEM =====");

            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Admin Login");
            System.out.println("4. Exit");

            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            sc.nextLine();

            switch(choice) {

                case 1:

                    RegisterUser.register();

                    break;

                case 2:

                    String username =
                    LoginUser.login();

                    if(username != null) {

                        Quiz.startQuiz(username);

                        Leaderboard.showLeaderboard();
                    }

                    break;

                case 3:

                    Admin.adminLogin();

                    break;

                case 4:

                    System.exit(0);

                default:

                    System.out.println("Invalid Choice!");
            }
        }
    }
}