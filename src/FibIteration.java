public class FibIteration implements FindFib{
    @Override
    public int calculate_fib(int number) {
        if (number<=2){
            return 1;
        }
        int firstNum=1; //First number of sequence is 1
        int secondNum=1; //Second number of sequence is 1 as well
        int temporaryHolder=0;
        for(int index=3;index<=number;index++){
            temporaryHolder=firstNum+secondNum;
            secondNum=firstNum;
            firstNum=temporaryHolder;
        }
        return temporaryHolder;
    }
}
