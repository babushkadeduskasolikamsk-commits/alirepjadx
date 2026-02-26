package p394ll;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: ll.h */
/* loaded from: classes4.dex */
public abstract class AbstractC18950h {
    /* renamed from: a */
    public static final String m60859a(String str, int i11) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return str.length() - i11 > i11 ? StringsKt.replaceRange((CharSequence) str, i11, str.length() - i11, (CharSequence) StringsKt.repeat("*", str.length() - (i11 * 2))).toString() : str;
    }
}
