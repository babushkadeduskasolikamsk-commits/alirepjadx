package com.alibaba.fastjson.parser;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import java.lang.reflect.Type;
import java.util.Arrays;

/* loaded from: classes4.dex */
public class EnumDeserializer implements ObjectDeserializer {
    private final Class<?> enumClass;
    protected long[] enumNameHashCodes;
    protected final Enum[] enums;
    protected final Enum[] ordinalEnums;

    public EnumDeserializer(Class<?> cls) {
        this.enumClass = cls;
        Enum[] enumArr = (Enum[]) cls.getEnumConstants();
        this.ordinalEnums = enumArr;
        int length = enumArr.length;
        long[] jArr = new long[length];
        this.enumNameHashCodes = new long[enumArr.length];
        int i11 = 0;
        while (true) {
            Enum[] enumArr2 = this.ordinalEnums;
            if (i11 >= enumArr2.length) {
                break;
            }
            long jCharAt = -3750763034362895579L;
            for (int i12 = 0; i12 < enumArr2[i11].name().length(); i12++) {
                jCharAt = (jCharAt ^ r3.charAt(i12)) * 1099511628211L;
            }
            jArr[i11] = jCharAt;
            this.enumNameHashCodes[i11] = jCharAt;
            i11++;
        }
        Arrays.sort(this.enumNameHashCodes);
        this.enums = new Enum[this.ordinalEnums.length];
        for (int i13 = 0; i13 < this.enumNameHashCodes.length; i13++) {
            int i14 = 0;
            while (true) {
                if (i14 >= length) {
                    break;
                }
                if (this.enumNameHashCodes[i13] == jArr[i14]) {
                    this.enums[i13] = this.ordinalEnums[i14];
                    break;
                }
                i14++;
            }
        }
    }

    @Override // com.alibaba.fastjson.parser.deserializer.ObjectDeserializer
    public <T> T deserialze(DefaultJSONParser defaultJSONParser, Type type, Object obj) {
        try {
            JSONLexer jSONLexer = defaultJSONParser.lexer;
            int i11 = jSONLexer.token;
            if (i11 == 2) {
                int iIntValue = jSONLexer.intValue();
                jSONLexer.nextToken(16);
                if (iIntValue >= 0) {
                    Object[] objArr = this.ordinalEnums;
                    if (iIntValue <= objArr.length) {
                        return (T) objArr[iIntValue];
                    }
                }
                throw new JSONException("parse enum " + this.enumClass.getName() + " error, value : " + iIntValue);
            }
            if (i11 != 4) {
                if (i11 == 8) {
                    jSONLexer.nextToken(16);
                    return null;
                }
                throw new JSONException("parse enum " + this.enumClass.getName() + " error, value : " + defaultJSONParser.parse());
            }
            String strStringVal = jSONLexer.stringVal();
            jSONLexer.nextToken(16);
            if (strStringVal.length() == 0) {
                return null;
            }
            long jCharAt = -3750763034362895579L;
            for (int i12 = 0; i12 < strStringVal.length(); i12++) {
                jCharAt = (jCharAt ^ strStringVal.charAt(i12)) * 1099511628211L;
            }
            int iBinarySearch = Arrays.binarySearch(this.enumNameHashCodes, jCharAt);
            if (iBinarySearch < 0) {
                return null;
            }
            return (T) this.enums[iBinarySearch];
        } catch (JSONException e11) {
            throw e11;
        } catch (Exception e12) {
            throw new JSONException(e12.getMessage(), e12);
        }
    }
}
