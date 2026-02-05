package model.value;

import model.type.RefType;
import model.type.Type;

public class RefValue implements Value {
    private final int address;
    private final Type locationType;

    public RefValue(int address, Type locationType) {
        this.address = address;
        this.locationType = locationType;
    }

    public int getAddr() {
        return address;
    }

    public Type getType() {
        return new RefType(locationType);
    }

    public Type getLocationType() {
        return locationType;
    }

    @Override
    public String toString() {
        return "(" + address + ", " + locationType.toString() + ")";
    }

    @Override
    public boolean equals(Object another) {
        // Two RefValues are equal if they have the same address and same locationType
        if (another instanceof RefValue) {
            return address == ((RefValue) another).getAddr() &&
                    locationType.equals(((RefValue) another).getLocationType());
        }
        return false;
    }
}