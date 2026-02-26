package p649uj;

import android.content.Context;
import android.content.res.Resources;
import android.util.TypedValue;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: uj.e */
/* loaded from: classes.dex */
public abstract class AbstractC22253e {
    /* renamed from: a */
    public static final float m70895a(float f11) {
        return f11 * Resources.getSystem().getDisplayMetrics().density;
    }

    /* renamed from: b */
    public static final float m70896b(int i11) {
        return i11 * Resources.getSystem().getDisplayMetrics().density;
    }

    /* renamed from: c */
    public static final int m70897c(float f11) {
        return (int) (f11 * Resources.getSystem().getDisplayMetrics().density);
    }

    /* renamed from: d */
    public static final int m70898d(int i11) {
        return (int) (i11 * Resources.getSystem().getDisplayMetrics().density);
    }

    /* renamed from: e */
    public static final int m70899e(int i11, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (int) TypedValue.applyDimension(1, i11, context.getResources().getDisplayMetrics());
    }
}
