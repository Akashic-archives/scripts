import java.util.Scanner;
import java.util.ArrayList;

public class Main {
  public static void main(String[] args) {
    System.out.println("Enter the target for Van Eck's sequence:");
    Scanner sc = new Scanner(System.in);

    int limit = sc.nextInt();
    int size = 0;

    ArrayList<Integer> numberArray = new ArrayList<Integer>();

    numberArray.add(0);
    numberArray.add(0);
    System.out.print("0");

    do {
      
      boolean added = false;
      size = numberArray.size() - 1;

      for (int i = size -1; i > 0; i--) {
        if (numberArray.get(i).equals(numberArray.get(size))) {
          added = true;
          numberArray.add(size-i);
          break;
        }
      }

      if (!added) {
        numberArray.add(0);
      }

      System.out.print(" -> " + numberArray.get(size + 1));
      
    } while (numberArray.get(size +1) != limit);

    System.out.println("\n" + (size + 1));

  }
} 

