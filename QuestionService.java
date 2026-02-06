import java.util.Scanner;

public class QuestionService {

  private  Question[] questions = new Question[5];
private String inputs[] = new String[5];

 public QuestionService(){
        questions[0] = new Question("1","size of int","2", "6","4", "8", "8" );
        questions[1] = new Question("2","size of int","2", "6","4", "8", "8" );
        questions[2] = new Question("3","size of int","2", "6","4", "8", "8" );
        questions[3] = new Question("4","size of int","2", "6","4", "8", "8" );
        questions[4] = new Question("5","size of int","2", "6","4", "8", "8" );

 }
    public void playQuiz(){
        int i = 0;
        for(Question question : questions){
            System.out.println("Question no" + question.getId());
            System.out.println(question.getQuestion());
            System.out.println(question.getOpt1());
            System.out.println(question.getOpt2());
            System.out.println(question.getOpt3());
            System.out.println(question.getOpt4());
            Scanner sc = new Scanner(System.in);
           inputs[i] = sc.nextLine();
           i++;
        }

        for(String input : inputs){
            System.out.println(input);
        }
        
    }

    public void printScore(){
        int counter = 0;
        for(int i = 0; i< questions.length; i++){
            String actualAnswer = questions[i].getAnswer();
            String userAnswer = inputs[i];
            if(userAnswer.equals(actualAnswer)){
                counter++;
            }  
        }
        System.out.println("your score is: "+counter);
    }
    
}
