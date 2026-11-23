// SPDX-FileCopyrightText: 2026 Ericsson AB
//
// SPDX-License-Identifier: MIT

package org.none.lift.mock.util;

import java.util.Date;

/**
 * This class is used to define the primitive types supported. This stores the
 * primitive java object class and the value to be used for the primitive.
 * 
 */
public enum Primitives {

	/**
	 * The primitive type boolean.
	 */
	BOOLEAN(Boolean.class, "boolean", "BOOLEAN"),
	/**
	 * The primitive type integer.
	 */
	INTEGER(Integer.class, "i4", "INTEGER"),
	/**
	 * The primitive type string.
	 */
	STRING(String.class, "string", "STRING"),

	/** The long. */
	LONG(Long.class, "long", "LONG"),
	/**
	 * The primitive type date time.
	 */
	DATETIME(Date.class, "dateTime.iso8601", "DATETIME.ISO8601"),
	
	//added for CRM Change bill cycle use case
	INT(Integer.class, "int", "INTEGER"),

	DOUBLE(Double.class, "double", "DOUBLE")
	;

	/** The java class corresponding to the primitive type. */
	private Class<?> clazz;
	/** The value of the primitive type. */
	private String value;

	/** The db name. */
	private String dbName;

	/**
	 * The constructor to create primitive types.
	 * 
	 * @param clazzToSet
	 *            The class of the primitive type.
	 * @param valueToSet
	 *            The value of the primitive type.
	 * @param dbName
	 *            the db name
	 */
	private Primitives(final Class<?> clazzToSet, final String valueToSet, final String dbName) {
		this.clazz = clazzToSet;
		this.value = valueToSet;
		this.dbName = dbName;
	}

	/**
	 * Gets the value.
	 * 
	 * @return value.
	 */
	public String getValue() {
		return value;
	}

	/**
	 * Gets the clazz.
	 * 
	 * @return clazz
	 */
	public Class<?> getClazz() {
		return clazz;
	}

	/**
	 * Gets the value.
	 * 
	 * @param xmlElementFormat
	 *            the xml element format
	 * @return the value
	 */
	public static Primitives getValue(final String xmlElementFormat) {
		for (final Primitives type : values()) {
			if (type.dbName.equalsIgnoreCase(xmlElementFormat)) {
				return type;
			}
		}
		return null;
	}

}
