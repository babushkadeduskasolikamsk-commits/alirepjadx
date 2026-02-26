package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson.parser.JSONLexer;
import com.alibaba.fastjson.parser.JSONToken;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import com.alibaba.wireless.security.SecExceptionCode;
import java.io.IOException;
import java.lang.reflect.Type;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

/* loaded from: classes.dex */
public final class DateCodec implements ObjectSerializer, ObjectDeserializer {
    public static final DateCodec instance = new DateCodec();

    private DateCodec() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v8, types: [T, java.util.Calendar] */
    public <T> T cast(DefaultJSONParser defaultJSONParser, Type type, Object obj, Object obj2, String str) {
        if (obj2 == 0) {
            return null;
        }
        if (obj2 instanceof Date) {
            return obj2;
        }
        if (obj2 instanceof Number) {
            return (T) new Date(((Number) obj2).longValue());
        }
        if (!(obj2 instanceof String)) {
            throw new JSONException("parse error");
        }
        String str2 = (String) obj2;
        if (str2.length() == 0) {
            return null;
        }
        JSONLexer jSONLexer = new JSONLexer(str2);
        try {
            if (jSONLexer.scanISO8601DateIfMatch(false)) {
                ?? r32 = (T) jSONLexer.calendar;
                return type == Calendar.class ? r32 : (T) r32.getTime();
            }
            jSONLexer.close();
            if ("0000-00-00".equals(str2) || "0000-00-00T00:00:00".equalsIgnoreCase(str2) || "0001-01-01T00:00:00+08:00".equalsIgnoreCase(str2)) {
                return null;
            }
            try {
                return (T) (str != null ? new SimpleDateFormat(str) : defaultJSONParser.getDateFormat()).parse(str2);
            } catch (ParseException unused) {
                return (T) new Date(Long.parseLong(str2));
            }
        } finally {
            jSONLexer.close();
        }
    }

    @Override // com.alibaba.fastjson.parser.deserializer.ObjectDeserializer
    public <T> T deserialze(DefaultJSONParser defaultJSONParser, Type type, Object obj) {
        return (T) deserialze(defaultJSONParser, type, obj, null);
    }

    @Override // com.alibaba.fastjson.serializer.ObjectSerializer
    public void write(JSONSerializer jSONSerializer, Object obj, Object obj2, Type type) throws IOException {
        char[] charArray;
        SerializeWriter serializeWriter = jSONSerializer.out;
        if (obj == null) {
            serializeWriter.writeNull();
            return;
        }
        if ((serializeWriter.features & SerializerFeature.WriteClassName.mask) != 0 && obj.getClass() != type) {
            if (obj.getClass() == Date.class) {
                serializeWriter.write("new Date(");
                serializeWriter.writeLong(((Date) obj).getTime());
                serializeWriter.write(41);
                return;
            }
            serializeWriter.write(SecExceptionCode.SEC_ERROR_INIT_INCORRECT_DATA_FILE);
            serializeWriter.writeFieldName(JSON.DEFAULT_TYPE_KEY, false);
            jSONSerializer.write(obj.getClass().getName());
            serializeWriter.write(44);
            serializeWriter.writeFieldName("val", false);
            serializeWriter.writeLong(((Date) obj).getTime());
            serializeWriter.write(SecExceptionCode.SEC_ERROR_INIT_PARSE_USER_CONFIG_ERROR);
            return;
        }
        Date time = obj instanceof Calendar ? ((Calendar) obj).getTime() : (Date) obj;
        if ((serializeWriter.features & SerializerFeature.WriteDateUseDateFormat.mask) != 0) {
            DateFormat dateFormat = jSONSerializer.getDateFormat();
            if (dateFormat == null) {
                dateFormat = new SimpleDateFormat(JSON.DEFFAULT_DATE_FORMAT, jSONSerializer.locale);
                dateFormat.setTimeZone(jSONSerializer.timeZone);
            }
            serializeWriter.writeString(dateFormat.format(time));
            return;
        }
        long time2 = time.getTime();
        int i11 = serializeWriter.features;
        if ((SerializerFeature.UseISO8601DateFormat.mask & i11) == 0) {
            serializeWriter.writeLong(time2);
            return;
        }
        SerializerFeature serializerFeature = SerializerFeature.UseSingleQuotes;
        if ((i11 & serializerFeature.mask) != 0) {
            serializeWriter.write(39);
        } else {
            serializeWriter.write(34);
        }
        Calendar calendar = Calendar.getInstance(jSONSerializer.timeZone, jSONSerializer.locale);
        calendar.setTimeInMillis(time2);
        int i12 = calendar.get(1);
        int i13 = calendar.get(2) + 1;
        int i14 = calendar.get(5);
        int i15 = calendar.get(11);
        int i16 = calendar.get(12);
        int i17 = calendar.get(13);
        int i18 = calendar.get(14);
        if (i18 != 0) {
            charArray = "0000-00-00T00:00:00.000".toCharArray();
            SerializeWriter.getChars(i18, 23, charArray);
            SerializeWriter.getChars(i17, 19, charArray);
            SerializeWriter.getChars(i16, 16, charArray);
            SerializeWriter.getChars(i15, 13, charArray);
            SerializeWriter.getChars(i14, 10, charArray);
            SerializeWriter.getChars(i13, 7, charArray);
            SerializeWriter.getChars(i12, 4, charArray);
        } else if (i17 == 0 && i16 == 0 && i15 == 0) {
            charArray = "0000-00-00".toCharArray();
            SerializeWriter.getChars(i14, 10, charArray);
            SerializeWriter.getChars(i13, 7, charArray);
            SerializeWriter.getChars(i12, 4, charArray);
        } else {
            charArray = "0000-00-00T00:00:00".toCharArray();
            SerializeWriter.getChars(i17, 19, charArray);
            SerializeWriter.getChars(i16, 16, charArray);
            SerializeWriter.getChars(i15, 13, charArray);
            SerializeWriter.getChars(i14, 10, charArray);
            SerializeWriter.getChars(i13, 7, charArray);
            SerializeWriter.getChars(i12, 4, charArray);
        }
        serializeWriter.write(charArray);
        if ((serializeWriter.features & serializerFeature.mask) != 0) {
            serializeWriter.write(39);
        } else {
            serializeWriter.write(34);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v9, types: [T, java.util.Calendar] */
    /* JADX WARN: Type inference failed for: r1v18, types: [T, java.util.Calendar] */
    public <T> T deserialze(DefaultJSONParser defaultJSONParser, Type type, Object obj, String str) throws NumberFormatException {
        DateCodec dateCodec;
        DefaultJSONParser defaultJSONParser2;
        Type type2;
        Object obj2;
        String str2;
        Object obj3;
        T t11;
        Object obj4;
        JSONLexer jSONLexer = defaultJSONParser.lexer;
        int i11 = jSONLexer.token();
        if (i11 == 2) {
            Long lValueOf = Long.valueOf(jSONLexer.longValue());
            jSONLexer.nextToken(16);
            obj4 = lValueOf;
        } else if (i11 == 4) {
            String strStringVal = jSONLexer.stringVal();
            jSONLexer.nextToken(16);
            obj4 = strStringVal;
            if ((jSONLexer.features & Feature.AllowISO8601DateFormat.mask) != 0) {
                JSONLexer jSONLexer2 = new JSONLexer(strStringVal);
                Object time = strStringVal;
                if (jSONLexer2.scanISO8601DateIfMatch(true)) {
                    ?? r12 = (T) jSONLexer2.calendar;
                    if (type == Calendar.class) {
                        jSONLexer2.close();
                        return r12;
                    }
                    time = r12.getTime();
                }
                jSONLexer2.close();
                obj4 = time;
            }
        } else {
            if (i11 == 8) {
                jSONLexer.nextToken();
                dateCodec = this;
                defaultJSONParser2 = defaultJSONParser;
                type2 = type;
                obj2 = obj;
                str2 = str;
                obj3 = null;
                t11 = (T) dateCodec.cast(defaultJSONParser2, type2, obj2, obj3, str2);
                if (type2 != Calendar.class && !(t11 instanceof Calendar)) {
                    Date date = (Date) t11;
                    if (date == null) {
                        return null;
                    }
                    ?? r13 = (T) Calendar.getInstance(jSONLexer.timeZone, jSONLexer.locale);
                    r13.setTime(date);
                    return r13;
                }
            }
            if (i11 == 12) {
                jSONLexer.nextToken();
                if (jSONLexer.token() != 4) {
                    throw new JSONException("syntax error");
                }
                if (JSON.DEFAULT_TYPE_KEY.equals(jSONLexer.stringVal())) {
                    jSONLexer.nextToken();
                    defaultJSONParser.accept(17);
                    Class<?> clsCheckAutoType = defaultJSONParser.config.checkAutoType(jSONLexer.stringVal(), null, jSONLexer.features);
                    if (clsCheckAutoType != null) {
                        type = clsCheckAutoType;
                    }
                    defaultJSONParser.accept(4);
                    defaultJSONParser.accept(16);
                }
                jSONLexer.nextTokenWithChar(':');
                int i12 = jSONLexer.token();
                if (i12 != 2) {
                    throw new JSONException("syntax error : " + JSONToken.name(i12));
                }
                long jLongValue = jSONLexer.longValue();
                jSONLexer.nextToken();
                Long lValueOf2 = Long.valueOf(jLongValue);
                defaultJSONParser.accept(13);
                obj4 = lValueOf2;
            } else if (defaultJSONParser.resolveStatus == 2) {
                defaultJSONParser.resolveStatus = 0;
                defaultJSONParser.accept(16);
                if (jSONLexer.token() != 4) {
                    throw new JSONException("syntax error");
                }
                if (!"val".equals(jSONLexer.stringVal())) {
                    throw new JSONException("syntax error");
                }
                jSONLexer.nextToken();
                defaultJSONParser.accept(17);
                Object obj5 = defaultJSONParser.parse();
                defaultJSONParser.accept(13);
                obj4 = obj5;
            } else {
                obj4 = defaultJSONParser.parse();
            }
        }
        dateCodec = this;
        defaultJSONParser2 = defaultJSONParser;
        type2 = type;
        obj2 = obj;
        str2 = str;
        obj3 = obj4;
        t11 = (T) dateCodec.cast(defaultJSONParser2, type2, obj2, obj3, str2);
        return type2 != Calendar.class ? t11 : t11;
    }
}
