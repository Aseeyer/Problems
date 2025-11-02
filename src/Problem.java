class Problem {
    private final String name;
    private final String type;
    private boolean isSolved;

    public Problem(String name, String type) {
        this.name = name;
        this.type = type;
        this.isSolved = false;
    }

    public void markAsSolved() {
        this.isSolved = true;
    }

    public String getName() {
        return name;
    }

    public boolean isSolved() {
        return isSolved;
    }

    @Override
    public String toString() {
        String status = isSolved ? "Solved" : "Unsolved";
        return name + " (" + type + ") - " + status;
    }
}



