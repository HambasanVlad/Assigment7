package model.value;

import model.type.Type;

/**
 * Interface for all Values in the toy language (e.g., IntValue, BoolValue).
 */
public interface Value {
    /**
     * Gets the Type of the Value.
     * @return The Type (e.g., IntType, BoolType).
     */
    Type getType();
}
