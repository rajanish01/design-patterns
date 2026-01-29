package behavioural.cor;

public abstract class InterviewRound {

    protected InterviewRound next;

    protected InterviewRound setNext(InterviewRound next){
        this.next = next;
        return next;
    }

    public void callNext(Candidate candidate){
        if(next != null){
            next.hire(candidate);
        }else{
            System.out.println("Candidate " + candidate.getName() + " has cleared all interview rounds and is hired!");
        }
    }

    public abstract void hire(Candidate candidate);

}
