package th0;

import android.content.Context;
import bi0.AbstractC3408a;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: th0.l */
/* loaded from: classes6.dex */
public abstract class AbstractC21873l {
    /* renamed from: a */
    public static final InterfaceC21863b m69902a(Context context, String libraryPackageName, int i11) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(libraryPackageName, "libraryPackageName");
        String packageName = context.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "context.packageName");
        return new C21872k(context, AbstractC3408a.m15251a(packageName, libraryPackageName, "1.0.1"), i11, 0, 0, 24, null);
    }
}
