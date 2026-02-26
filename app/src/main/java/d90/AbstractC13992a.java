package d90;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import androidx.core.content.res.AbstractC1576a;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: d90.a */
/* loaded from: classes4.dex */
public abstract class AbstractC13992a {
    /* renamed from: a */
    public static final Drawable m49548a(Context context, int i11) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return AbstractC1576a.m7004f(context.getResources(), i11, context.getTheme());
    }

    /* renamed from: b */
    public static final float m49549b(Number number) {
        Intrinsics.checkNotNullParameter(number, "<this>");
        return number.floatValue() / Resources.getSystem().getDisplayMetrics().density;
    }

    /* renamed from: c */
    public static final int m49550c(Number number) {
        Intrinsics.checkNotNullParameter(number, "<this>");
        return (int) TypedValue.applyDimension(1, number.floatValue(), Resources.getSystem().getDisplayMetrics());
    }

    /* renamed from: d */
    public static final int m49551d(Resources resources) {
        Intrinsics.checkNotNullParameter(resources, "<this>");
        return resources.getConfiguration().uiMode & 48;
    }

    /* renamed from: e */
    public static final boolean m49552e(Resources resources) {
        Intrinsics.checkNotNullParameter(resources, "<this>");
        return m49551d(resources) == 32;
    }
}
