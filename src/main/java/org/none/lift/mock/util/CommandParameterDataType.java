// SPDX-FileCopyrightText: 2026 Ericsson AB
//
// SPDX-License-Identifier: MIT

package org.none.lift.mock.util;

import java.math.BigInteger;
import java.util.Date;

/**
 * The Enum CommandParameterDataType.
 *
 */
public enum CommandParameterDataType {

    /**
     * The string.
     */
    STRING("String", String.class),
    /**
     * The integer.
     */
    INTEGER("Integer", Integer.class),
    /**
     * The long.
     */
    LONG("Long", Long.class),
    /**
     * The boolean.
     */
    BOOLEAN("Boolean", Boolean.class),
    /**
     * The array.
     */
    ARRAY("Array", null),
    /**
     * The struct.
     */
    STRUCT("Struct", null),
    /**
     * The date.
     */
    DATE("Date", Date.class),
    /**
     * The datetime.
     */
    DATETIME("DateTime", Date.class),
    /**
     * The biginteger.
     */
    BIGINTEGER("BigInteger", BigInteger.class),

    DOUBLE("Double", Double.class);

    /**
     * The value.
     */
    private String value;

    /**
     * The clazz.
     */
    private Class<?> clazz;

    /**
     * Instantiates a new command parameter data type.
     *
     * @param value the value
     * @param clazz the clazz
     */
    private CommandParameterDataType(final String value, final Class<?> clazz) {
        setValue(value);
        this.clazz = clazz;
    }

    /**
     * Gets the value.
     *
     * @return the value
     */
    public String getValue() {
        return value;
    }

    /**
     * Sets the value.
     *
     * @param value the new value
     */
    public void setValue(final String value) {
        this.value = value;
    }

    /**
     * This method is used to get the class associated with the command
     * parameter data type.
     *
     * @return The class associated.
     */
    public Class<?> getClazz() {
        return clazz;
    }

    /**
     * Gets the value.
     *
     * @param dataType the data type
     * @return the value
     */
    public static CommandParameterDataType getValue(final String dataType) {
        for (final CommandParameterDataType type : values()) {
            if (type.toString().equalsIgnoreCase(dataType)) {
                return type;
            }
        }
        return null;
    }
}
