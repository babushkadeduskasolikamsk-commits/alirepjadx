package p649uj;

import android.content.Context;
import android.util.TypedValue;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: uj.a */
/* loaded from: classes4.dex */
public abstract class AbstractC22249a {
    /* renamed from: a */
    public static final int m70889a(Context context, int i11, TypedValue typedValue, boolean z11) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(typedValue, "typedValue");
        context.getTheme().resolveAttribute(i11, typedValue, z11);
        return typedValue.data;
    }

    /* renamed from: b */
    public static /* synthetic */ int m70890b(Context context, int i11, TypedValue typedValue, boolean z11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            typedValue = new TypedValue();
        }
        if ((i12 & 4) != 0) {
            z11 = true;
        }
        return m70889a(context, i11, typedValue, z11);
    }
}
