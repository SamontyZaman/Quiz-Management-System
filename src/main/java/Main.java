import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        User user = AuthService.login(sc);

        if(user==null){
            System.out.println("Invalid login.");
            return;
        }

        if(user.role.equals("admin")){
            while(true){
                System.out.print("Enter question (or q to quit): ");
                String q = sc.nextLine();
                if(q.equalsIgnoreCase("q")) break;

                String[] ops = new String[4];
                for(int i=0;i<4;i++){
                    System.out.print("Option "+(i+1)+": ");
                    ops[i]=sc.nextLine();
                }

                System.out.print("Answer key: ");
                int ans = Integer.parseInt(sc.nextLine());

                FileService.saveQuestion(new Question(q, ops, ans));
                System.out.println("Saved successfully!");
            }
        }
        else {
            QuizService.startQuiz();
        }
    }
}
