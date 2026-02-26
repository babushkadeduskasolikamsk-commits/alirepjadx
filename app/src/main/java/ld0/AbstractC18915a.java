package ld0;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: ld0.a */
/* loaded from: classes3.dex */
public abstract class AbstractC18915a {
    /* renamed from: a */
    public static final String m60815a(String str, int i11) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return StringsKt.take(str, i11);
    }

    /* renamed from: b */
    public static /* synthetic */ String m60816b(String str, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = 100;
        }
        return m60815a(str, i11);
    }
}
