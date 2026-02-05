package model.value;

import model.type.StringType;
import model.type.Type;

import java.util.Objects;

public class StringValue implements Value {
    private final String val;

    public StringValue(String v) {
        val = v;
    }

    public String getVal() {
        return val;
    }

    @Override
    public String toString() {
        return val;
    }

    @Override
    public Type getType() {
        return new StringType();
    }

    @Override
    public boolean equals(Object another) {
        if (!(another instanceof StringValue))
            return false;
        StringValue castOther = (StringValue) another;
        return Objects.equals(this.val, castOther.val);
    }

    @Override
    public int hashCode() {
        return Objects.hash(val);
    }
}