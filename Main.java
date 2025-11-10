public class Main {

   public static void main(String []args) {
      System.out.println("I'm a Magic 8 Ball!! 🔮 Ask a question, I'll probably have an answer...");

      // Generate a random integer btwn 1-10
      int num = (int) (Math.random() * 10 + 1);
      System.out.println(num);

      // Conditional block to test the value of NUM
      if ( num == 10 ) {
         System.out.println("Doubtful...");
      }

      else if ( num == 9) {
         System.out.println("Prolly not.");
      }

      else if ( num == 8 ) {
         System.out.println("Ask again later..");
      }

      else if ( num == 7 ) {
         System.out.println("Not gonna happen bud.");
      }

      else if ( num == 6 ) {
         System.out.println("Most definitely.");
      }

      else if ( num == 5 ) {
         System.out.println("I guess, idk.");
      }

      else if ( num == 4 ) {
         System.out.println("to be determined.");
      }

      else if ( num == 3 ) {
         System.out.println("i literally do not care whatsoever.");
      }

      else if ( num == 2 ) {
         System.out.println("No... BUT, good fortune is on it's way.");
      }

      else if ( num == 1 ) {
         System.out.println("Do I look like a genie to you my guy.");
      }

      else if ( num == 0 ) {
         System.out.println("Yes... BUT, not how you'll expect.");
      }


   }  // close main method
} // close class
