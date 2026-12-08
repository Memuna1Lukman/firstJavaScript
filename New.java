import java.util.Scanner;

public class New {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("What is your exam score? ");
        double score = scanner.nextDouble();

        System.out.print("What is your assessment score? ");
        double assessment = scanner.nextDouble();

        System.out.print("How much of the fees did you pay? ");
        int fees = scanner.nextInt();

        boolean passedScore = score >= 25;
        boolean passedAssessment = assessment >= 15;
        double totalGrade = score + assessment;

        // Req. 1: score >= 25 and assessment >= 15
        boolean meetsReq1 = passedScore && passedAssessment;

        // Req. 2: total of 39 via (25 & 14) or (24 & 15)
        boolean meetsReq2 = (totalGrade == 39) && (
            (score == 25 && assessment == 14) || (score == 24 && assessment == 15)
        );

        // Req. 5: Inform the student which component they passed/failed
        if (passedScore) {
            System.out.println("You have passed the exam.");
        } else {
            System.out.println("You have failed the exam.");
        }

        if (passedAssessment) {
            System.out.println("You have passed the assessment.");
        } else {
            System.out.println("You have failed the assessment.");
        }

        // Req. 6: Repeat only if both components are failed
        if (!passedScore && !passedAssessment) {
            System.out.println("You have failed both components. You have been repeated.");
        }

        // Req. 1, 2, 3, and 4: Passing / condoned status, certificate issuance, or failure
        if (meetsReq1) {
            System.out.println("You have met the passing requirement.");
        } else if (meetsReq2) {
            System.out.println("You have been condoned.");
        } else {
            System.out.println("You have failed to meet the passing/condonation requirements.");
        }

        if (meetsReq1 || meetsReq2) {
            if (fees == 100) {
                System.out.println("You have been issued a certificate.");
            } else {
                System.out.println("Certificate withheld: full fees (100) have not been paid.");
            }
        }

        scanner.close();
    }
}