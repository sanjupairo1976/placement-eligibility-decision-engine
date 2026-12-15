import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
       
        Scanner scanner = new Scanner(System.in);
        String name = scanner.next();
        double percentage = scanner.nextDouble();
        int backlogs = scanner.nextInt();
        int graduationYear = scanner.nextInt();

        Candidate candidate = new Candidate (
            name,
            percentage,
            backlogs,
            graduationYear
        );

        Job job = new Job (
            "Infosys",
            "Java Developer",
            65.4,
            0,
            2026
        );

        boolean percentagepass = candidate.getPercentage() >= job.getMinimumPercentage();
        boolean backlogpass = candidate.getBacklog() <= job.getMaximumBacklogs();
        boolean yearpass = candidate.getGraduationYear() == job.getrequiredGraduationYear();
        boolean eligible = percentagepass && backlogpass && yearpass;

        System.out.println("=============================");
        System.out.println("PLACEMENT ELIGIBILITY RESULT");
        System.out.println("=============================");
        System.out.println();
        System.out.println("Candidate: " + candidate.getName());
        System.out.println("Company: " + job.getCompany());
        System.out.println("Role: " + job.getRole());
        System.out.println();

        if(percentagepass) {
            System.out.println("Percentage : PASS");
        } else {
            System.out.println("Percentage : FAIL");
        }

        if(backlogpass) {
            System.out.println("Backlogs : PASS");
        } else {
            System.out.println("Backlogs : FAIL");
        }

        if(yearpass) {
            System.out.println("Graduation Year : PASS");
        } else {
            System.out.println("Graduation Year : FAIL");
        }

        if(eligible) {
            System.out.println("Final Result : ELIGIBLE");
        } else {
            System.out.println("Final Result : NOT ELIGIBLE");
        }

        System.out.println("=============================");


        scanner.close();
    

    }

}
