package androidx.navigation;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.navigation.p */
/* loaded from: classes3.dex */
public abstract class AbstractC2261p {
    /* renamed from: a */
    public static final C2259n m10849a(Function1 optionsBuilder) {
        Intrinsics.checkNotNullParameter(optionsBuilder, "optionsBuilder");
        C2260o c2260o = new C2260o();
        optionsBuilder.invoke(c2260o);
        return c2260o.m10843b();
    }
}
