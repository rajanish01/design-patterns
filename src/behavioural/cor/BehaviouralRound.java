package behavioural.cor;

import java.util.Scanner;

public class BehaviouralRound extends InterviewRound{

    @Override
    public void hire(Candidate candidate) {
        System.out.println("Enter behavioural round score for " + candidate.getName() + ": ");
        Scanner input = new Scanner(System.in);
        int score = input.nextInt();

        if(score > 75){
            System.out.println("Behavioural Round cleared for " + candidate.getName());
            callNext(candidate);
        } else {
            System.out.println("Behavioural Round not cleared for " + candidate.getName());
        }
    }

}
