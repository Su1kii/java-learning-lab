import java.util.Scanner;

public class QuesitonService {
  
    Question[] questions = new Question[5];
    String selection[] = new String[5];

    public QuesitonService(){
      questions[0] = new Question(1, "What is the capital of France?", "Berlin", "Madrid", "Paris", "Rome", "Paris");
      questions[1] = new Question(2, "What is 2 + 2?", "3", "4", "5", "6", "4");
      questions[2] = new Question(3, "What is the largest planet in our solar system?", "Earth", "Mars", "Jupiter", "Saturn", "Jupiter");
      questions[3] = new Question(4, "Who wrote 'Hamlet'?", "Charles Dickens", "Mark Twain", "William Shakespeare", "Jane Austen", "William Shakespeare");
      questions[4] = new Question(5, "What is the boiling point of water?", "90°C", "100°C", "110°C", "120°C", "100°C");
    }

    public void displayQuestions(){
      int i = 0;
      for(Question q : questions){
          System.out.println("Question no. : " + q.getId());
          System.out.println(q.getQuestion());
          System.out.println(q.getOpt1());
          System.out.println(q.getOpt2());
          System.out.println(q.getOpt3());
          System.out.println(q.getOpt4());
          Scanner sc = new Scanner(System.in);
          selection[i] = sc.nextLine();
          i++;
      }

      for(String s : selection){
          System.out.println(s);
      }
    }
    
    public void printScore(){
      int score = 0;
      for(int i = 0; i < questions.length; i++){
          Question que = questions[i];
          String actualAnswer = que.getAnswer();
          String userAnswer = selection[i];

          if(actualAnswer.equals(userAnswer)){
              score++;
          }
      }
      System.out.println("Your score is: " + score + " out of " + questions.length);
    }
}
