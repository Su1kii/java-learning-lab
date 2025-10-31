interface A {
  void show();
}

public class Main {
    public static void main(String[] args) {
      
      QuesitonService service = new QuesitonService(); 
      service.displayQuestions();
      service.printScore();

      A obj = () -> System.out.println("Hello World");
      obj.show();


      try {
        int a = 5/0;
      } catch (Exception e) {
        System.out.println("Exception caught: " + e.getMessage());
      } finally {
        System.out.println("Finally block executed");
      }
      
    }
}
