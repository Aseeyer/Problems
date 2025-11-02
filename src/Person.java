import java.util.ArrayList;
import java.util.List;

class Person {
    private final String name;
    private final List<Problem> problems;



    public Person(String name) {
        this.name = name;
        this.problems = new ArrayList<>();
    }



    public void addProblem(String name, String type) {
        Problem problem = new Problem(name, type);
        problems.add(problem);
    }

    public void solveProblem(String problemName) {
        for (Problem problem : problems) {
            if (problem.getName().equalsIgnoreCase(problemName)) {
                problem.markAsSolved();
                System.out.println("Problem '" + problemName + "' solved!");
                return;
            }
        }
        System.out.println("No problem found with name: " + problemName);
    }


    
    public void tellProblems() {
        boolean hasUnsolved = false;
        System.out.println(name + "'s Unsolved Problems:");
        for (Problem problem : problems) {
            if (!problem.isSolved()) {
                System.out.println("- " + problem);
                hasUnsolved = true;
            }
        }
        if (!hasUnsolved) {
            System.out.println("No unsolved problems!");
        }
    }
}