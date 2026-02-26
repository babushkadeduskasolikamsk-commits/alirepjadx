package okhttp3;

import com.alibaba.wireless.security.SecExceptionCode;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: okhttp3.g */
/* loaded from: classes6.dex */
public final class C19695g {

    /* renamed from: a */
    public final Map f57790a;

    /* renamed from: b */
    public final String f57791b;

    public C19695g(String scheme, Map authParams) {
        String lowerCase;
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        Intrinsics.checkNotNullParameter(authParams, "authParams");
        this.f57791b = scheme;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : authParams.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            if (str != null) {
                Locale US = Locale.US;
                Intrinsics.checkNotNullExpressionValue(US, "US");
                lowerCase = str.toLowerCase(US);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
            } else {
                lowerCase = null;
            }
            linkedHashMap.put(lowerCase, str2);
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        Intrinsics.checkNotNullExpressionValue(mapUnmodifiableMap, "unmodifiableMap<String?, String>(newAuthParams)");
        this.f57790a = mapUnmodifiableMap;
    }

    /* renamed from: a */
    public final Charset m62956a() {
        String str = (String) this.f57790a.get("charset");
        if (str != null) {
            try {
                Charset charsetForName = Charset.forName(str);
                Intrinsics.checkNotNullExpressionValue(charsetForName, "Charset.forName(charset)");
                return charsetForName;
            } catch (Exception unused) {
            }
        }
        Charset ISO_8859_1 = StandardCharsets.ISO_8859_1;
        Intrinsics.checkNotNullExpressionValue(ISO_8859_1, "ISO_8859_1");
        return ISO_8859_1;
    }

    /* renamed from: b */
    public final String m62957b() {
        return (String) this.f57790a.get("realm");
    }

    /* renamed from: c */
    public final String m62958c() {
        return this.f57791b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C19695g)) {
            return false;
        }
        C19695g c19695g = (C19695g) obj;
        return Intrinsics.areEqual(c19695g.f57791b, this.f57791b) && Intrinsics.areEqual(c19695g.f57790a, this.f57790a);
    }

    public int hashCode() {
        return ((SecExceptionCode.SEC_ERROR_PKG_VALID_UNKNOWN_ERR + this.f57791b.hashCode()) * 31) + this.f57790a.hashCode();
    }

    public String toString() {
        return this.f57791b + " authParams=" + this.f57790a;
    }
}
