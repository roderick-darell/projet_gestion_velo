package OBSERVER;


import java.util.EventObject;

import MODEL.station;

public class StationEvent extends EventObject {
    // ici on declare les types d'evenement que peut notifier notre station;
    public enum Type {
        DEPOT, RETRAIT, VOL
    }

    private final Type type;
    private final int indexEmplacement;

    public StationEvent(station source, Type type, int indexEmplacement) {
        super(source);
        this.type = type;
        this.indexEmplacement = indexEmplacement;
    }

    @Override
    public station getSource() {
        return (station) super.getSource();
    }

    public Type getType() {
        return type;
    }

    public int getIndexEmplacement() {
        return indexEmplacement;
    }
}
