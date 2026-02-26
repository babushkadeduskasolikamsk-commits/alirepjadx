package p315j$.time.format;

import java.text.ParsePosition;
import kotlin.jvm.internal.CharCompanionObject;

/* renamed from: j$.time.format.n */
/* loaded from: classes2.dex */
public class C16966n {

    /* renamed from: a */
    public String f49551a;

    /* renamed from: b */
    public String f49552b;

    /* renamed from: c */
    public final char f49553c;

    /* renamed from: d */
    public C16966n f49554d;

    /* renamed from: e */
    public C16966n f49555e;

    /* renamed from: b */
    public boolean mo56184b(char c11, char c12) {
        return c11 == c12;
    }

    public C16966n(String str, String str2, C16966n c16966n) {
        this.f49551a = str;
        this.f49552b = str2;
        this.f49554d = c16966n;
        if (str.isEmpty()) {
            this.f49553c = CharCompanionObject.MAX_VALUE;
        } else {
            this.f49553c = this.f49551a.charAt(0);
        }
    }

    /* renamed from: c */
    public final String m56188c(CharSequence charSequence, ParsePosition parsePosition) {
        int index = parsePosition.getIndex();
        int length = charSequence.length();
        if (!mo56186e(charSequence, index, length)) {
            return null;
        }
        int length2 = this.f49551a.length() + index;
        C16966n c16966n = this.f49554d;
        if (c16966n != null && length2 != length) {
            while (true) {
                if (mo56184b(c16966n.f49553c, charSequence.charAt(length2))) {
                    parsePosition.setIndex(length2);
                    String strM56188c = c16966n.m56188c(charSequence, parsePosition);
                    if (strM56188c != null) {
                        return strM56188c;
                    }
                } else {
                    c16966n = c16966n.f49555e;
                    if (c16966n == null) {
                        break;
                    }
                }
            }
        }
        parsePosition.setIndex(length2);
        return this.f49552b;
    }

    /* renamed from: d */
    public C16966n mo56185d(String str, String str2, C16966n c16966n) {
        return new C16966n(str, str2, c16966n);
    }

    /* renamed from: e */
    public boolean mo56186e(CharSequence charSequence, int i11, int i12) {
        if (charSequence instanceof String) {
            return ((String) charSequence).startsWith(this.f49551a, i11);
        }
        int length = this.f49551a.length();
        if (length > i12 - i11) {
            return false;
        }
        int i13 = 0;
        while (true) {
            int i14 = length - 1;
            if (length <= 0) {
                return true;
            }
            int i15 = i13 + 1;
            int i16 = i11 + 1;
            if (!mo56184b(this.f49551a.charAt(i13), charSequence.charAt(i11))) {
                return false;
            }
            i11 = i16;
            length = i14;
            i13 = i15;
        }
    }

    /* renamed from: a */
    public final boolean m56187a(String str, String str2) {
        int i11 = 0;
        while (i11 < str.length() && i11 < this.f49551a.length() && mo56184b(str.charAt(i11), this.f49551a.charAt(i11))) {
            i11++;
        }
        if (i11 == this.f49551a.length()) {
            if (i11 < str.length()) {
                String strSubstring = str.substring(i11);
                for (C16966n c16966n = this.f49554d; c16966n != null; c16966n = c16966n.f49555e) {
                    if (mo56184b(c16966n.f49553c, strSubstring.charAt(0))) {
                        return c16966n.m56187a(strSubstring, str2);
                    }
                }
                C16966n c16966nMo56185d = mo56185d(strSubstring, str2, null);
                c16966nMo56185d.f49555e = this.f49554d;
                this.f49554d = c16966nMo56185d;
                return true;
            }
            this.f49552b = str2;
            return true;
        }
        C16966n c16966nMo56185d2 = mo56185d(this.f49551a.substring(i11), this.f49552b, this.f49554d);
        this.f49551a = str.substring(0, i11);
        this.f49554d = c16966nMo56185d2;
        if (i11 < str.length()) {
            this.f49554d.f49555e = mo56185d(str.substring(i11), str2, null);
            this.f49552b = null;
            return true;
        }
        this.f49552b = str2;
        return true;
    }
}
