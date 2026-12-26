package manualtestannotation;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public final class TestPlanScanner {

    private TestPlanScanner() {
    }


    public static List<TestStep> buildPlan(Class<?> clazz) {
        List<TestStep> plan = new ArrayList<>();

        for (Method method : clazz.getDeclaredMethods()) {
            if (method.isAnnotationPresent(TestId.class)) {
                TestId testId = method.getAnnotation(TestId.class);

                plan.add(new TestStep(
                        testId.value(),
                        method.getName(),
                        testId.order()
                ));
            }
        }

        plan.sort(Comparator
                .comparingInt(TestStep::order)
                .thenComparing(TestStep::methodName));

        printPlan(clazz, plan);

        return List.copyOf(plan);
    }

    private static void printPlan(Class<?> clazz, List<TestStep> plan) {
        if (plan.isEmpty()) {
            System.out.println("Кейсов нет");
            return;
        }

        System.out.println("План прогона для " + clazz.getSimpleName() + ":");
        for (int i = 0; i < plan.size(); i++) {
            TestStep step = plan.get(i);
            System.out.printf("  %d. %s → %s%n",
                    i + 1, step.id(), step.methodName());
        }
    }
}
