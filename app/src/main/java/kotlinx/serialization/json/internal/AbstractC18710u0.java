package kotlinx.serialization.json.internal;

import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.Typography;

/* renamed from: kotlinx.serialization.json.internal.u0 */
/* loaded from: classes3.dex */
public abstract class AbstractC18710u0 {

    /* renamed from: a */
    public static final String[] f54267a;

    /* renamed from: b */
    public static final byte[] f54268b;

    static {
        String[] strArr = new String[93];
        for (int i11 = 0; i11 < 32; i11++) {
            strArr[i11] = "\\u" + m60238e(i11 >> 12) + m60238e(i11 >> 8) + m60238e(i11 >> 4) + m60238e(i11);
        }
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        f54267a = strArr;
        byte[] bArr = new byte[93];
        for (int i12 = 0; i12 < 32; i12++) {
            bArr[i12] = 1;
        }
        bArr[34] = 34;
        bArr[92] = 92;
        bArr[9] = 116;
        bArr[8] = 98;
        bArr[10] = 110;
        bArr[13] = 114;
        bArr[12] = 102;
        f54268b = bArr;
    }

    /* renamed from: a */
    public static final byte[] m60234a() {
        return f54268b;
    }

    /* renamed from: b */
    public static final String[] m60235b() {
        return f54267a;
    }

    /* renamed from: c */
    public static final void m60236c(StringBuilder sb2, String value) {
        Intrinsics.checkNotNullParameter(sb2, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        sb2.append(Typography.quote);
        int length = value.length();
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            char cCharAt = value.charAt(i12);
            String[] strArr = f54267a;
            if (cCharAt < strArr.length && strArr[cCharAt] != null) {
                sb2.append((CharSequence) value, i11, i12);
                sb2.append(strArr[cCharAt]);
                i11 = i12 + 1;
            }
        }
        if (i11 != 0) {
            sb2.append((CharSequence) value, i11, value.length());
        } else {
            sb2.append(value);
        }
        sb2.append(Typography.quote);
    }

    /* renamed from: d */
    public static final Boolean m60237d(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (StringsKt.equals(str, MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES, true)) {
            return Boolean.TRUE;
        }
        if (StringsKt.equals(str, "false", true)) {
            return Boolean.FALSE;
        }
        return null;
    }

    /* renamed from: e */
    public static final char m60238e(int i11) {
        int i12 = i11 & 15;
        return (char) (i12 < 10 ? i12 + 48 : i12 + 87);
    }
}
