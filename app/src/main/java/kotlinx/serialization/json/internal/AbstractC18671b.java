package kotlinx.serialization.json.internal;

/* renamed from: kotlinx.serialization.json.internal.b */
/* loaded from: classes3.dex */
public abstract class AbstractC18671b {
    /* renamed from: a */
    public static final byte m60044a(char c11) {
        if (c11 < '~') {
            return C18693m.f54235c[c11];
        }
        return (byte) 0;
    }

    /* renamed from: b */
    public static final char m60045b(int i11) {
        if (i11 < 117) {
            return C18693m.f54234b[i11];
        }
        return (char) 0;
    }

    /* renamed from: c */
    public static final String m60046c(byte b11) {
        return b11 == 1 ? "quotation mark '\"'" : b11 == 2 ? "string escape sequence '\\'" : b11 == 4 ? "comma ','" : b11 == 5 ? "colon ':'" : b11 == 6 ? "start of the object '{'" : b11 == 7 ? "end of the object '}'" : b11 == 8 ? "start of the array '['" : b11 == 9 ? "end of the array ']'" : b11 == 10 ? "end of the input" : b11 == 127 ? "invalid token" : "valid token";
    }
}
