import java.util.Scanner;
public class Student {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("How many people are in your class");
        int numPeople = scanner.nextInt();
        int[] indexNum = new int[numPeople];
        double[] finalScore = new double[numPeople];
        double midsem;
        double exam;
        char[] grade = new char[numPeople];
        int count = 0;
        
        while(count < numPeople){
            System.out.println("\n--- Student " + (count + 1) + " ---");
            
            System.out.println("Enter Student Index Number");
            indexNum[count] = scanner.nextInt();
            System.out.println("Enter student midsem score");
            midsem = scanner.nextDouble();
            System.out.println("Enter student exam score");
            exam = scanner.nextDouble();
            double sum = (midsem * 0.3) + (exam * 0.7);
            finalScore[count] = sum;
            if (sum>= 70) {
                grade[count] = 'A';
            } else if (sum>= 60) {
                grade[count] = 'B';
            } else if (sum>= 50) {
                grade[count] = 'C';
            } else if (sum>= 40) {
                grade[count] = 'D';
            } else {
                grade[count] = 'F';
            }

            count++;
        }
        System.out.println("\n/================ Table of Students ================/");
        System.out.println("Index Number\tFinal Score\tGrade");
        System.out.println("-----------------------------------------------------");

        // Simple for-loop to display stored results
        for (int i = 0; i < numPeople; i++) {
            System.out.println(indexNum[i] + "\t\t" + finalScore[i] + "\t\t" + grade[i]);
        }
        System.out.println("-----------------------------------------------------");

        scanner.close();
        
    }
}
