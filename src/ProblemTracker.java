public class ProblemTracker {
    public static void main(String[] args) {
        Person john = new Person("John");
        john.addProblem("Pay school fees", "FINANCIAL");
        john.addProblem("Read Bible", "SPIRITUAL");
        john.tellProblems();
        john.solveProblem("Pay school fees");
        john.tellProblems();
    }
}