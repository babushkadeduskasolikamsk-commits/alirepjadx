package p796yx;

import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: yx.c */
/* loaded from: classes.dex */
public abstract class AbstractC23267c {
    /* renamed from: a */
    public static final String m73636a(String str) {
        ArrayList arrayList = new ArrayList(str.length());
        for (int i11 = 0; i11 < str.length(); i11++) {
            char cCharAt = str.charAt(i11);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(cCharAt);
            sb2.append(cCharAt);
            arrayList.add(sb2.toString());
        }
        return CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, null, 62, null);
    }

    /* renamed from: b */
    public static final String m73637b(String str) {
        if (str.length() != 4 && str.length() != 5) {
            return str;
        }
        return StringsKt.first(str) + m73636a(StringsKt.drop(str, 1));
    }

    /* renamed from: c */
    public static final long m73638c(String colorString, long j11) {
        Intrinsics.checkNotNullParameter(colorString, "colorString");
        if (colorString.length() != 0 && colorString.charAt(0) == '#') {
            String strM73637b = m73637b(colorString);
            Long longOrNull = StringsKt.toLongOrNull(StringsKt.drop(strM73637b, 1), 16);
            if (longOrNull != null) {
                long jLongValue = longOrNull.longValue();
                int length = strM73637b.length();
                if (length == 7) {
                    return (-16777216) | jLongValue;
                }
                if (length == 9) {
                    return jLongValue;
                }
            }
        }
        return j11;
    }

    /* renamed from: d */
    public static /* synthetic */ long m73639d(String str, long j11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            j11 = 0;
        }
        return m73638c(str, j11);
    }
}
