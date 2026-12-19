public class GraduationYearRule extends EligibilityRule {
    public String getRuleName() {
        return "Graduation Year";
    }

    public boolean check(Candidate candidate,Job job) {
        return candidate.getGraduationYear() == job.getrequiredGraduationYear();
    }
    
}
