package manualtestannotation;

public class Checklist {

    @TestId(value = "TC-104", order = 4)
    void checkLogout() {
    }

    // Не аннотирован — в план прогона попасть не должен.
    void helperResetState() {
    }

    @TestId(value = "TC-102", order = 2)
    void checkTaskCreated() {
    }

    @TestId(value = "TC-101", order = 1)
    void checkLogin() {
    }

    @TestId(value = "TC-103", order = 3)
    void checkCommentAdded() {
    }
}
