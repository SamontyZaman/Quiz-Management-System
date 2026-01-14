import java.util.*;

public class QuizService {

    public static void startQuiz() {
        Scanner sc = new Scanner(System.in);
        List<Question> qs = FileService.loadQuestions();

        if(qs.size()==0){
            System.out.println("No questions available.");
            return;
        }

        System.out.println("Press 's' to start quiz");
        if(!sc.nextLine().equalsIgnoreCase("s")) return;

        int score = 0;
        Random r = new Random();

        for(int i=1;i<=10;i++){
            Question q = qs.get(r.nextInt(qs.size()));

            System.out.println("\nQ"+i+": "+q.question);
            for(int j=0;j<4;j++)
                System.out.println((j+1)+". "+q.options[j]);

            int ans = Integer.parseInt(sc.nextLine());
            if(ans == q.answerKey) score++;
        }

        System.out.println("\nScore: "+score+"/10");
        if(score>=8) System.out.println("Excellent!");
        else if(score>=5) System.out.println("Good.");
        else if(score>=3) System.out.println("Very poor!");
        else System.out.println("Failed.");
    }
}
