// SPDX-FileCopyrightText: 2026 Ericsson AB
//
// SPDX-License-Identifier: MIT

package org.none.lift.mock.parser;

import org.none.lift.mock.exception.EvaluationFailedException;
import org.none.lift.mock.util.ClassUtil;
import org.none.lift.mock.util.CommandParameterDataType;
import org.none.lift.mock.util.Primitives;
import org.none.lift.mock.util.StringUtil;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.XML;
import org.springframework.stereotype.Component;

import java.util.*;

@Component
public class EP5GJsonParser extends AbstractXmlParser{

    public static Map<String, String> fromAirXmlToParameters(final String outputParam)
            throws EvaluationFailedException {
        final Map<String, String>  outputParams = new LinkedHashMap<String, String>();
        final List<String> pathList = new ArrayList<String>();
        try {
            final JSONObject xmlJSONObj = XML.toJSONObject(outputParam);
            final JSONObject methodResponse = (JSONObject) xmlJSONObj.get("methodCall");
            final JSONObject params = (JSONObject) methodResponse.get("params");
            final JSONObject param = (JSONObject) params.get("param");
            final JSONObject value = (JSONObject) param.get("value");
            fromXmlToParameters(outputParams, pathList, value);
        } catch (final JSONException e) {
            throw new EvaluationFailedException("The input xml is not valid.", e);
        }
        return outputParams;
    }
    public static void fromXmlToParameters(
            final Map<String, String> outputParams,
            final List<String> pathList, final JSONObject value)
            throws JSONException, EvaluationFailedException {
        @SuppressWarnings("rawtypes") final Iterator iterator = value.keys();
        // System.out.println("inside fromXmlToParameters :: "+outputParams);
        while (iterator.hasNext()) {
            final String paramType = (String) iterator.next();
            if (paramType.equalsIgnoreCase(CommandParameterDataType.ARRAY
                    .getValue())) {
                fromXmltoArrayParam(outputParams, pathList, value, paramType);
            } else if (paramType
                    .equalsIgnoreCase(CommandParameterDataType.STRUCT
                            .getValue())) {
                fromXmlToStructParam(outputParams, pathList, value, paramType);
            } else {
                fromXmlToPrimitiveParam(outputParams, pathList, value,
                        paramType);
            }
        }
    }

    private static void fromXmltoArrayParam(
            final Map<String, String> outputParams,
            final List<String> pathList, final JSONObject value,
            final String paramType) throws JSONException,
            EvaluationFailedException {
        final JSONObject arrayList = (JSONObject) value.get(paramType);
        final JSONObject name = (JSONObject) arrayList.get("data");
        final Object object = name.has("value") ? name.get("value") : null;
        if (object instanceof JSONObject) {
            fromXmlToArrayPrimitiveParam(outputParams, pathList,
                    (JSONObject) object);
        }
        if (object instanceof JSONArray) {
            fromXmlToArrayStructParam(outputParams, pathList,
                    (JSONArray) object);
        }
    }

    private static void fromXmlToArrayPrimitiveParam(
            final Map<String, String> outputParams,
            final List<String> pathList, final JSONObject jsonObjects)
            throws JSONException, EvaluationFailedException {
        pathList.add(String.valueOf(0));
        fromXmlToParameters(outputParams, pathList, jsonObjects);
        pathList.remove(pathList.size() - 1);
    }

    private static void fromXmlToArrayStructParam(
            final Map<String, String> outputParams,
            final List<String> pathList, final JSONArray jsonArray)
            throws JSONException, EvaluationFailedException {
        for (int arrayIndex = 0; arrayIndex < jsonArray.length(); arrayIndex++) {
            final JSONObject arrayObject = (JSONObject) jsonArray
                    .get(arrayIndex);
            pathList.add(String.valueOf(arrayIndex));
            fromXmlToParameters(outputParams, pathList, arrayObject);
            pathList.remove(pathList.size() - 1);
        }
    }

    private static void fromXmlToStructParam(
            final Map<String, String> outputParams,
            final List<String> pathList, final JSONObject value,
            final String paramType) throws JSONException,
            EvaluationFailedException {
        final JSONObject arrayList = (JSONObject) value.get(paramType);
        final Object objectForMember = arrayList.get("member");
        if (objectForMember instanceof JSONArray) {
            final JSONArray jsonArray = (JSONArray) objectForMember;
            for (int arrayIndex = 0; arrayIndex < jsonArray.length(); arrayIndex++) {
                final JSONObject arrayObject = (JSONObject) jsonArray
                        .get(arrayIndex);
                pathList.add((String) arrayObject.get("name"));
                /*
                 * if(((String)
                 * arrayObject.get("name")).equalsIgnoreCase("offerID")){
                 * //System.out.println("offer Id found :: "+(JSONObject)
                 * arrayObject.get("value")); } if(((String)
                 * arrayObject.get("name"
                 * )).equalsIgnoreCase("offerInformationList")){
                 * System.out.println("offer information found"); }
                 */
                fromXmlToParameters(outputParams, pathList,
                        (JSONObject) arrayObject.get("value"));
                pathList.remove(pathList.size() - 1);
            }
        } else if (objectForMember instanceof JSONObject) {
            final JSONObject arrayObject = (JSONObject) objectForMember;
            pathList.add((String) arrayObject.get("name"));
            /*Object val = arrayObject.get("value");
            new JSONObject().put(val);*/


            if(arrayObject.get("value") instanceof JSONObject)
              fromXmlToParameters(outputParams, pathList, (JSONObject) arrayObject.get("value"));
            else{
                Long val = (Long) arrayObject.get("value");
                JSONObject object = new JSONObject(val.toString());
                fromXmlToParameters(outputParams, pathList, object);
            }
            pathList.remove(pathList.size() - 1);
        }
    }
    private static void fromXmlToPrimitiveParam(
            final Map<String, String> outputParams,
            final List<String> pathList, final JSONObject value,
            final String paramType) throws JSONException,
            EvaluationFailedException {
        final StringBuffer commandOutput = createOutputParameter(
                paramType, value);
        if (commandOutput != null) {
            final String path = StringUtil.toStringFromList(pathList,".");
            outputParams.put(path.toLowerCase(), commandOutput.toString());
            //commandOutput.setName(path);
        } else {
            throw new EvaluationFailedException(
                    "The param type is not defined.");
        }
    }

    private static StringBuffer createOutputParameter(
            final String outputVariable, final JSONObject value)
            throws JSONException, EvaluationFailedException {
        StringBuffer fdpCommandParamOutput = null;
        for (final Primitives primitive : Primitives.values()) {
            if (outputVariable.contains(primitive.getValue())) {
                fdpCommandParamOutput = new StringBuffer();
                final Object valueObject = value.get(outputVariable);
                final Object valueFound = ClassUtil.getPrimitiveValue(
                        valueObject, primitive.getClazz());
                if (valueFound == null) {

                    fdpCommandParamOutput.append(primitive.getClazz().cast(
                            valueObject));
                } else {
                    fdpCommandParamOutput.append(valueFound);
                }
                break;
            }
        }
        return fdpCommandParamOutput;
    }
}
