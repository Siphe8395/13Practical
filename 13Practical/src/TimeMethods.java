// Code is stored as 13template.java
import java.text.*;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.FileReader;
import java.util.Random;

public class TimeMethods{
    static class Node {
        int key;
        String data;

        Node(int k, String d) {
            key = k;
            data = d;
        }
    }

    public static void main(String args[])throws IOException{
        String filename = "C:\\Users\\klaas\\IdeaProjects\\13Practical\\src\\ULYSSES.txt";
        Node[] array = readFile(filename);
        int n = array.length;
        DecimalFormat twoD = new DecimalFormat("0.00");
        DecimalFormat fourD = new DecimalFormat("0.0000");
        DecimalFormat fiveD = new DecimalFormat("0.00000");

        long start, finish;
        double runTime = 0, runTime2 = 0, time;
        double totalTime = 0.0;
        //int n = N;
        int repetition, repetitions = 30;

        // Linear search timing variables
        double runTimeLinear = 0;
        double runTime2Linear = 0;

        // Binary search timing variables
        double runTimeBinary = 0;
        double runTime2Binary = 0;
        Random rand = new Random();

        runTime = 0;
        for(repetition = 0; repetition < repetitions; repetition++) {
            start = System.currentTimeMillis();
            int key = rand.nextInt(32654) + 1;

            // call the procedures to time here
            //time LinearSearch
            start = System.currentTimeMillis();
            linearSearch(array, key);
            finish = System.currentTimeMillis();

            time = (double)(finish - start);
            runTimeLinear += time;
            runTime2Linear += time * time;
            //time binarySearch
            start = System.currentTimeMillis();
            binarySearch(array, key);
            finish = System.currentTimeMillis();

            time = (double)(finish - start);
            runTimeBinary += time;
            runTime2Binary += time * time;
            // Figure out how to alter this guideline here,

            finish = System.currentTimeMillis();

            time = (double)(finish - start);
            runTime += time;
            runTime2 += (time*time); }

        // ---- LINEAR STATISTICS ----
        double aveLinear = runTimeLinear / repetitions;
        double stdLinear = Math.sqrt(
                runTime2Linear - repetitions * aveLinear * aveLinear
        ) / (repetitions - 1);

        // ---- BINARY STATISTICS ----
        double aveBinary = runTimeBinary / repetitions;
        double stdBinary = Math.sqrt(
                runTime2Binary - repetitions * aveBinary * aveBinary
        ) / (repetitions - 1);

        //System.out.println(new java.io.File(".").getAbsolutePath());

        System.out.println("\nStatistics");
        System.out.println("____________________________________________");

        System.out.println("LINEAR SEARCH:");
        System.out.println("Average time = " + fiveD.format(aveLinear/1000) + " s");
        System.out.println("Standard deviation = " + fourD.format(stdLinear) + " ms");

        System.out.println();

        System.out.println("BINARY SEARCH:");
        System.out.println("Average time = " + fiveD.format(aveBinary/1000) + " s");
        System.out.println("Standard deviation = " + fourD.format(stdBinary) + " ms");

        System.out.println("____________________________________________");
        System.out.println("n = " + n);
        System.out.println("Repetitions = " + repetitions);
        }
    public static int linearSearch(Node[] array , int key){
        for(int i = 0 ;i<array.length-1;i++){
            if(array[i].key==key){
                return i;
            }
        }
        return -1;
    }
    public static int binarySearch(Node[] array ,int key){
        int left =0;
        int right=array.length-1;
        while(left<=right){
            int middlePosition = (right+left)/2;
            int middleNumber = array[middlePosition].key;

            if(middleNumber==key){
                return middlePosition;

            }else if(middleNumber<key){
                left = middlePosition+1;

            }else{
                right=middleNumber-1;
            }
        }
        return -1;
    }
    static int countLines(String filename) throws IOException {
        BufferedReader br = new BufferedReader(new FileReader(filename));
        int count = 0;
        while (br.readLine() != null) {
            count++;
        }
        br.close();
        return count;
    }
    static Node[] readFile(String filename) throws IOException {

        int size = countLines(filename);
        Node[] arr = new Node[size];

        BufferedReader br = new BufferedReader(new FileReader(filename));

        String line;
        int index = 0;

        while ((line = br.readLine()) != null) {

            // Extract key (first 5 characters)
            int key = Integer.parseInt(line.substring(0, 5));

            // Extract data (rest of line after key + space)
            String data = line.substring(6);

            arr[index] = new Node(key, data);
            index++;
        }

        br.close();
        return arr;
    }
}

//static void oneofyourMethods(int n,
                           //  yourMethodParameter1,
                            // yourMethodParameter2, . . . ) {
// The declarations and body of your method / s
// The final statement of this code.} }