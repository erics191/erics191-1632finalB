import java.util.ArrayList;
import java.util.List;

class CalculationState {
    long total;
    long term;
    long number;

    CalculationState(long total, long term, long number) {
        this.total = total;
        this.term = term;
        this.number = number;
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof CalculationState other)) {
            return false;
        }

        return total == other.total && term == other.term && number == other.number;
    }

    @Override
    public int hashCode() {return java.util.Objects.hash(total, term, number);}
}
