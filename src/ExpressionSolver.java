import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

class ExpressionSolver {
    private final String digits;
    ExpressionSolver(String digits) {
        this.digits = digits;
    }

    public Set<String> solve() {
        Map<CalculationState, StateNode> currentStates = new HashMap<>();

        long firstDigit = digits.charAt(0) - '0';

        CalculationState startingState = new CalculationState(0, 1, firstDigit);

        StateNode startingNode = new StateNode(startingState, digits.charAt(0));

        currentStates.put(startingState, startingNode);

        // process each remaining digit
        for (int i = 1; i < digits.length(); i++) {
            char digitChar = digits.charAt(i);
            long digit = digitChar - '0';

            Map<CalculationState, StateNode> nextStates = new HashMap<>();

            for (StateNode node : currentStates.values()) {
                CalculationState state = node.state;

                // opt 1: attach the digit to the current num
                // don't allow a num to begin with 0
                if (state.number != 0) {
                    CalculationState next = new CalculationState(state.total, state.term, state.number * 10 + digit);
                    addState(nextStates, next, node, String.valueOf(digitChar));
                }

                // opt 2: multiply
                CalculationState multiply = new CalculationState(state.total, state.term * state.number, digit);
                addState(nextStates, multiply, node, "*" + digitChar);

                // opt 3: add
                CalculationState addition = new CalculationState(state.total + state.term * state.number, 1, digit);
                addState(nextStates, addition, node, "+" + digitChar);

                // opt 4: subtract.
                CalculationState subtraction = new CalculationState(state.total + state.term * state.number, -1, digit);
                addState(nextStates, subtraction, node, "-" + digitChar);
            }
            currentStates = nextStates;
        }

        // find all final states with a value of 2000
        Set<String> solutions = new HashSet<>();

        for (StateNode node : currentStates.values()) {
            CalculationState state = node.state;
            long value = state.total + state.term * state.number;

            if (value == 2000) {
                reconstruct(node, "", solutions);
            }
        }
        return solutions;
    }

    // merge states that have identical calculation values
    private void addState(Map<CalculationState, StateNode> states, CalculationState state, StateNode previous, String addedPart) {
        StateNode node = states.computeIfAbsent(state, s -> new StateNode(s, '\0'));
        node.previousStates.add(new Edge(previous, addedPart));
    }

    // rebuild every expression that gets a successful state
    private void reconstruct(StateNode node, String suffix, Set<String> solutions) {
        if (node.previousStates.isEmpty()) {
            solutions.add(node.startDigit + suffix + "=");
            return;
        }

        for (Edge edge : node.previousStates) {
            reconstruct(edge.previous, edge.addedPart + suffix, solutions);
        }
    }
}
