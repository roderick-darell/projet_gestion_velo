package state;

import java.util.ArrayList;
import java.util.List;

public class compositionState implements state {

    private int nbIntervalState;
    private boolean value;
    private java.util.List<state> states;

    public compositionState() {
        this.states = new ArrayList<>();
    }

    public int getNbIntervalState() {
        return nbIntervalState;
    }

    public void setNbIntervalState(int nbIntervalState) {
        this.nbIntervalState = nbIntervalState;
    }

    public boolean isValue() {
        return value;
    }

    public void setValue(boolean value) {
        this.value = value;
    }

    public List<state> getStates() {
        return states;
    }

    public void setStates(List<state> states) {
        this.states = states;
    }

    public void addState(state s) {
        if (states == null) {
            states = new ArrayList<>();
        }
        states.add(s);
    }

    @Override
    public void incremente() {
    }

    @Override
    public void misZero() {
    }

    public int getInterval() {
        return nbIntervalState;
    }

    public String getName() {
        return "compositionState";
    }

    public String getId() {
        return null;
    }

    @Override
    public String toString() {
        return super.toString();
    }
}
