package behavioural.cor;

public class InterviewProcess {

    private InterviewRound chain;

    public InterviewProcess() {
        this.chain = new TechnicalRound();
        this.chain.setNext(new BehaviouralRound())
                .setNext(new HRRound());
    }

    public void startInterview(Candidate candidate) {
        chain.hire(candidate);
    }

}
