package manualtestannotation;

public class Main {

    public static void main(String[] args) {
        TestPlanScanner.buildPlan(Checklist.class);

        System.out.println();

        TestPlanScanner.buildPlan(EmptyChecklist.class);
    }
}
