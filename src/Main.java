import java.util.*;
public class Lab6 {
    public static void main(String[]args){
        Scanner scanner=new Scanner(System.in);
        FibIteration iteration=new FibIteration();
        FibFormula formula=new FibFormula();
        System.out.println("Enter the number you want to find the Fibonacci Series for:");
        int userNumber=scanner.nextInt();
        int iterationNumber=iteration.calculate_fib(userNumber);
        int formulaNumber=formula.calculate_fib(userNumber);
        System.out.println("Fib of "+userNumber+" by iteration is: "+iterationNumber);
        System.out.println("Fib of "+userNumber+" by formula is: "+formulaNumber);
    }
}
