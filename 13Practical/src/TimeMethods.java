// Code is stored as 13template.java
import java.text.*;

public class TimeMethods{
    public static int N =10;
    public static void main(String args[]){

        DecimalFormat twoD = new DecimalFormat("0.00");
        DecimalFormat fourD = new DecimalFormat("0.0000");
        DecimalFormat fiveD = new DecimalFormat("0.00000");

        long start, finish;
        double runTime = 0, runTime2 = 0, time;
        double totalTime = 0.0;
        int n = N;
        int repetition, repetitions = 30;
        //int [] numbers =

        runTime = 0;
        for(repetition = 0; repetition < repetitions; repetition++) {
            start = System.currentTimeMillis();

            // call the procedures to time here:
            //linearSearch()
            // Figure out how to alter this guideline here,

            finish = System.currentTimeMillis();

            time = (double)(finish - start);
            runTime += time;
            runTime2 += (time*time); }

        double aveRuntime = runTime/repetitions;
        double stdDeviation =
                Math.sqrt(runTime2 - repetitions*aveRuntime*aveRuntime)/(repetitions-1);

        System.out.printf("\n\n\fStatistics\n");
        System.out.println("________________________________________________");
        System.out.println("Total time   =           " + runTime/1000 + "s.");
        System.out.println("Total time\u00b2  =           " + runTime2);
        System.out.println("Average time =           " + fiveD.format(aveRuntime/1000)
                + "s. " + '\u00B1' + " " + fourD.format(stdDeviation) + "ms.");
        System.out.println("Standard deviation =     " + fourD.format(stdDeviation));
        System.out.println("n            =           " + n);
        System.out.println("Average time / run =     " + fiveD.format(aveRuntime/n*1000)
                + '\u00B5' + "s. ");

        System.out.println("Repetitions  =             " + repetitions);
        System.out.println("________________________________________________");
        System.out.println();
        System.out.println(); }
    public static int linearSearch(int[] array , int target){
        for(int i = 0 ;i<array.length-1;i++){
            if(array[i]==target){
                return i;
            }
        }
        return -1;
    }
    public static int binarySearch(int[] array ,int target){
        int left =0;
        int right=array.length-1;
        while(left<=right){
            int middlePosition = (right+left)/2;
            int middleNumber = array[middlePosition];

            if(middleNumber==target){
                return middlePosition;

            }else if(middleNumber<target){
                left = middlePosition+1;

            }else{
                right=middleNumber-1;
            }
        }
        return -1;
    }
}

//static void oneofyourMethods(int n,
                           //  yourMethodParameter1,
                            // yourMethodParameter2, . . . ) {
// The declarations and body of your method / s
// The final statement of this code.} }