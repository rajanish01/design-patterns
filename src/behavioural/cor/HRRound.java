package behavioural.cor;

import java.util.Scanner;

public class HRRound extends InterviewRound {

    @Override
    public void hire(Candidate candidate) {
        System.out.println("Enter HR round score for " + candidate.getName() + ": ");
        Scanner input = new Scanner(System.in);
        int score = input.nextInt();

        if (score > 75) {
            System.out.println("HR Round: Candidate " + candidate.getName() + " cleared HR Round.");
            callNext(candidate);
        } else {
            System.out.println("HR Round: Candidate " + candidate.getName() + " rejected in HR Round.");
        }
    }

}
