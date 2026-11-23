// SPDX-FileCopyrightText: 2026 Ericsson AB
//
// SPDX-License-Identifier: MIT

package org.none.lift.mock.exception;

/**
 * The exception when a execution fails.
 * 
 */
public class ExecutionFailedException extends Exception {

	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = -7778055276163254842L;

	/**
	 * The constructor.
	 * 
	 * @param message
	 *            The detail message.
	 */
	public ExecutionFailedException(final String message) {
		super(message);
	}

	/**
	 * The constructor.
	 * 
	 * @param messageToSet
	 *            The detail message.
	 * @param causeToSet
	 *            The cause of the exception.
	 */
	public ExecutionFailedException(final String messageToSet, final Exception causeToSet) {
		super(messageToSet, causeToSet);
	}

}
