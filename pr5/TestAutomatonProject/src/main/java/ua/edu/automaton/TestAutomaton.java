package ua.edu.automaton;
public class TestAutomaton {

    private State currentState;
    private final boolean fixedMode;

    public TestAutomaton() {
        this(true);
    }

    public TestAutomaton(boolean fixedMode) {
        this.fixedMode = fixedMode;
        this.currentState = State.S;
    }

    public void reset() {
        this.currentState = State.S;
    }

    /**
     * Повертає поточний стан автомата.
     */
    public State getCurrentState() {
        return currentState;
    }

    public State step(char ch) {
        if (fixedMode) {
            currentState = nextStateFixed(currentState, ch);
        } else {
            currentState = nextStateNaive(currentState, ch);
        }
        return currentState;
    }

    public State evaluateState(String input) {
        reset();
        if (input == null) {
            return currentState;
        }
        for (int i = 0; i < input.length(); i++) {
            step(input.charAt(i));
        }
        return currentState;
    }

c String process(String input) {
        return evaluateState(input).getLabel();
    }

    /**
     * Функція переходів за початковою діаграмою
     */
    private static State nextStateNaive(State state, char ch) {
        switch (state) {
            case S:
                return (ch == 'T') ? State.ONE : State.S;
            case ONE:
                return (ch == 'E') ? State.TWO : State.S;
            case TWO:
                return (ch == 'S') ? State.THREE : State.S;
            case THREE:
                return (ch == 'T') ? State.F : State.S;
            case F:
                return State.F;
            default:
                throw new IllegalStateException("Невідомий стан: " + state);
        }
    }

    private static State nextStateFixed(State state, char ch) {
        switch (state) {
            case S:
                return (ch == 'T') ? State.ONE : State.S;
            case ONE:
                if (ch == 'E') {
                    return State.TWO;
                } else if (ch == 'T') {
                    return State.ONE;
                } else {
                    return State.S;
                }
            case TWO:
                if (ch == 'S') {
                    return State.THREE;
                } else if (ch == 'T') {
                    return State.ONE;
                } else {
                    return State.S;
                }
            case THREE:
                return (ch == 'T') ? State.F : State.S;
            case F:
                return State.F;
            default:
                throw new IllegalStateException("Невідомий стан: " + state);
        }
    }
}
