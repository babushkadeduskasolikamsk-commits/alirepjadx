package af0;

import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: af0.b */
/* loaded from: classes6.dex */
public final class C0208b {

    /* renamed from: a */
    public static final C0208b f504a = new C0208b();

    /* renamed from: a */
    public final Pair m682a(String holderName) {
        Intrinsics.checkNotNullParameter(holderName, "holderName");
        return TuplesKt.m57998to(StringsKt.substringAfter$default(holderName, " ", (String) null, 2, (Object) null), StringsKt.substringBefore$default(holderName, " ", (String) null, 2, (Object) null));
    }
}
