import java.lang.Math;
public class FibFormula implements FindFib{
    @Override
    public int calculate_fib(int number){
        double squareRootFive=Math.sqrt(5);

        //addition and subtraction
        double addition= 1+squareRootFive;
        double subtraction=1-squareRootFive;

        //to the power of number
        double addToThePower=Math.pow((addition/2), number);
        double subtractToThePower=Math.pow((subtraction/2),number);

        //divided by square root of 5
        double binetFormula=(addToThePower - subtractToThePower)/squareRootFive;

        //convert to integer
        int fromFormula= (int) binetFormula;

        return fromFormula;
    }
}
