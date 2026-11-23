// SPDX-FileCopyrightText: 2026 Ericsson AB
//
// SPDX-License-Identifier: MIT

package org.none.lift.mock.util;


import org.none.lift.mock.constants.Constant;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;

/**
 * This class is a utility class that works on string manipulation.
 *
 */
public final class StringUtil {

    /**
     * Instantiates a new string util.
     */
    private StringUtil() {

    }

    /**
     * This method is used to create a string from the provided list using the
     * provided delimiter.
     *
     * @param list      The list of string.
     * @param delimiter The delimiter to be used.
     * @return The string representation of the list.
     */
    public static String toStringFromList(final List<String> list, final String delimiter) {
        String stringOfList = "";
        if (!list.isEmpty()) {
            final StringBuilder path = new StringBuilder();
            for (final String pathVal : list) {
                path.append(pathVal).append(delimiter);
            }
            stringOfList = path.substring(0, path.length() - 1).toString();
        }
        return stringOfList;
    }

    /**
     * This method is used to tokenize string based on a delimiter (similar to
     * the split function).
     *
     * @param headers   The string which is to be tokenized
     * @param delimiter The delimiter used to tokenize
     * @return The tokenized string array
     */
    public static List<String> exportHeaders(final String headers, final String delimiter) {
        final List<String> headerList = new ArrayList<String>();
        final StringTokenizer tokenizer = new StringTokenizer(headers, delimiter);

        while (tokenizer.hasMoreElements()) {
            headerList.add(tokenizer.nextToken());
        }
        return headerList;
    }

    /**
     * Gets the like search string.
     *
     * @param parameter the parameter
     * @return the like search string
     */
    public static String getLikeSearchString(final String parameter) {
        final StringBuilder sb = new StringBuilder(Constant.PERCENTAGE_SIGN);
        if (parameter != null && !parameter.isEmpty()) {
            sb.append(parameter).append(Constant.PERCENTAGE_SIGN);
        }
        return sb.toString();
    }

    /**
     * This method is used to convert map to string with key value value
     * delimiter.
     *
     * @param productMetaData the map to be converted to string.
     * @param delimiter       the delimiter to be used.
     * @return the string formed.
     */
    public static String convertMapToStringWithDelimiter(final Map<String, String> productMetaData,
                                                         final String delimiter) {
        final StringBuffer mapToString = new StringBuffer();
        if (productMetaData != null && !productMetaData.isEmpty()) {
            for (final Map.Entry<String, String> entrySet : productMetaData.entrySet()) {
                mapToString.append(entrySet.getKey()).append(delimiter).append(entrySet.getValue());
            }
        }
        return mapToString.toString();
    }

    /**
     * Checks if is null or empty.
     *
     * @param param the param
     * @return true, if is null or empty
     */
    public static boolean isNullOrEmpty(final String param) {
        return null == param || Constant.EMPTY_STRING.equals(param.trim());
    }

    /**
     * Concat.
     *
     * @param values the values
     * @return the string
     */
    public static String concat(final Object... values) {
        final StringBuilder result = new StringBuilder();
        if (values != null && values.length > 0) {
            for (final Object val : values) {
                result.append(val.toString());
            }
        }
        return result.toString();
    }

    /**
     * This method will check if input is Integer.
     *
     * @param input
     * @return
     */
    public static boolean isStringIntegerType(final String input) {
        boolean isIntType = false;
        try {
            Integer.parseInt(input);
            isIntType = true;
        } catch (final Exception exception) {
            isIntType = false;
        }
        return isIntType;
    }

    /**
     * This method will check if input is Integer.
     *
     * @param input
     * @return
     */
    public static boolean isStringDoubleType(final String input) {
        boolean isDoubleType = false;
        try {
            Double.parseDouble(input);
            isDoubleType = true;
        } catch (final Exception exception) {
            isDoubleType = false;
        }
        return isDoubleType;
    }

    /**
     * This method works like valueOf in String class but in case of a null object it returns null instead of "null" string
     */
    public static String valueOf(final Object param) {
        return (param != null) ? param.toString() : null;
    }

    /**
     * This method tokenize the passed parameter using delimiter.
     *
     * @param param
     * @param delimiter
     * @return
     */
    public static List<String> tokenizeString(String param, String delimiter) {
        List<String> paramList = new ArrayList<String>();
        if (!StringUtils.isEmpty(param)) {
            String[] paramArr = param.split(delimiter);
            for (String paramStr : paramArr) {
                paramList.add(paramStr);
            }
        }
        return paramList;
    }

}
