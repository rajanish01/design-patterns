package behavioural.cor;

import java.util.Scanner;

public class TechnicalRound extends InterviewRound {

    @Override
    public void hire(Candidate candidate) {
        System.out.println("Enter technical round score for " + candidate.getName() + ": ");
        Scanner input = new Scanner(System.in);
        int score = input.nextInt();

        if (score > 75) {
            System.out.println(candidate.getName() + " cleared the technical round with score: " + score);
            callNext(candidate);
        }else {
            System.out.println(candidate.getName() + " failed in technical round !");
        }
    }

}
