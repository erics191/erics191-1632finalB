import java.util.ArrayList;
import java.util.List;

class StateNode {
    CalculationState state;
    char startDigit;
    List<Edge> previousStates;

    StateNode(CalculationState state, char startDigit) {
        this.state = state;
        this.startDigit = startDigit;
        previousStates = new ArrayList<>();
    }
}
