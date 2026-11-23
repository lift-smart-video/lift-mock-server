// SPDX-FileCopyrightText: 2026 Ericsson AB
//
// SPDX-License-Identifier: MIT

package org.none.lift.mock.exception;


/**
 * The exception when a evaluation fails.
 * 
 * 
 */
public class EvaluationFailedException extends Exception {

	/** The serial version for the class. */
	private static final long serialVersionUID = 1L;

	/**
	 * The constructor.
	 * 
	 * @param messageToSet
	 *            The detail message.
	 */
	public EvaluationFailedException(final String messageToSet) {
		super(messageToSet);
	}

	/**
	 * The constructor.
	 * 
	 * @param messageToSet
	 *            The detail message.
	 * @param causeToSet The cause of the exception.
	 */
	public EvaluationFailedException(final String messageToSet, final Exception causeToSet) {
		super(messageToSet, causeToSet);
	}


}
