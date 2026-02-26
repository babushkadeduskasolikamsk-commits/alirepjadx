package com.google.gson.typeadapters;

import com.google.gson.JsonParseException;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;
import p315j$.util.DesugarTimeZone;

/* loaded from: classes5.dex */
public final class UtcDateTypeAdapter extends TypeAdapter {

    /* renamed from: a */
    public final TimeZone f37428a = DesugarTimeZone.getTimeZone("UTC");

    /* renamed from: com.google.gson.typeadapters.UtcDateTypeAdapter$a */
    public static /* synthetic */ class C12453a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f37429a;

        static {
            int[] iArr = new int[JsonToken.values().length];
            f37429a = iArr;
            try {
                iArr[JsonToken.NULL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* renamed from: f */
    public static boolean m44872f(String str, int i11, char c11) {
        return i11 < str.length() && str.charAt(i11) == c11;
    }

    /* renamed from: g */
    public static String m44873g(Date date, boolean z11, TimeZone timeZone) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar(timeZone, Locale.US);
        gregorianCalendar.setTime(date);
        StringBuilder sb2 = new StringBuilder(19 + (z11 ? 4 : 0) + (timeZone.getRawOffset() == 0 ? 1 : 6));
        m44874h(sb2, gregorianCalendar.get(1), 4);
        sb2.append('-');
        m44874h(sb2, gregorianCalendar.get(2) + 1, 2);
        sb2.append('-');
        m44874h(sb2, gregorianCalendar.get(5), 2);
        sb2.append('T');
        m44874h(sb2, gregorianCalendar.get(11), 2);
        sb2.append(':');
        m44874h(sb2, gregorianCalendar.get(12), 2);
        sb2.append(':');
        m44874h(sb2, gregorianCalendar.get(13), 2);
        if (z11) {
            sb2.append('.');
            m44874h(sb2, gregorianCalendar.get(14), 3);
        }
        int offset = timeZone.getOffset(gregorianCalendar.getTimeInMillis());
        if (offset != 0) {
            int i11 = offset / 60000;
            int iAbs = Math.abs(i11 / 60);
            int iAbs2 = Math.abs(i11 % 60);
            sb2.append(offset >= 0 ? '+' : '-');
            m44874h(sb2, iAbs, 2);
            sb2.append(':');
            m44874h(sb2, iAbs2, 2);
        } else {
            sb2.append('Z');
        }
        return sb2.toString();
    }

    /* renamed from: h */
    public static void m44874h(StringBuilder sb2, int i11, int i12) {
        String string = Integer.toString(i11);
        for (int length = i12 - string.length(); length > 0; length--) {
            sb2.append('0');
        }
        sb2.append(string);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:64:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x013d  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.Date m44875i(java.lang.String r17, java.text.ParsePosition r18) throws java.text.ParseException {
        /*
            Method dump skipped, instructions count: 376
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.typeadapters.UtcDateTypeAdapter.m44875i(java.lang.String, java.text.ParsePosition):java.util.Date");
    }

    /* renamed from: j */
    public static int m44876j(String str, int i11, int i12) {
        int i13;
        if (i11 < 0 || i12 > str.length() || i11 > i12) {
            throw new NumberFormatException(str);
        }
        if (i11 < i12) {
            int i14 = i11 + 1;
            int iDigit = Character.digit(str.charAt(i11), 10);
            if (iDigit < 0) {
                throw new NumberFormatException("Invalid number: " + str);
            }
            i13 = -iDigit;
            i11 = i14;
        } else {
            i13 = 0;
        }
        while (i11 < i12) {
            int i15 = i11 + 1;
            int iDigit2 = Character.digit(str.charAt(i11), 10);
            if (iDigit2 < 0) {
                throw new NumberFormatException("Invalid number: " + str);
            }
            i13 = (i13 * 10) - iDigit2;
            i11 = i15;
        }
        return -i13;
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public Date mo21166c(JsonReader jsonReader) throws IOException {
        try {
            if (C12453a.f37429a[jsonReader.peek().ordinal()] != 1) {
                return m44875i(jsonReader.nextString(), new ParsePosition(0));
            }
            jsonReader.nextNull();
            return null;
        } catch (ParseException e11) {
            throw new JsonParseException(e11);
        }
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public void mo21167e(JsonWriter jsonWriter, Date date) throws IOException {
        if (date == null) {
            jsonWriter.nullValue();
        } else {
            jsonWriter.value(m44873g(date, true, this.f37428a));
        }
    }
}
