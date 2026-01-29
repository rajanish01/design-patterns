package behavioural.cor;

public class ChainOfResponsibilityMain {

    public static void main(String[] args) {
        InterviewProcess newInterviewProcess = new InterviewProcess();

        Candidate candidate = new Candidate("John Doe");
        newInterviewProcess.startInterview(candidate);
    }

}
