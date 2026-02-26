package pa;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import java.util.ArrayList;
import java.util.List;
import p454oa.AbstractC19611a;
import p620t9.AbstractC21813f;

/* renamed from: pa.c */
/* loaded from: classes4.dex */
public abstract class AbstractC20114c {
    /* renamed from: a */
    public static double m64511a(double d11, double d12, double d13) {
        return Math.min(Math.max(d11, d12), d13);
    }

    /* renamed from: b */
    public static float m64512b(Context context, float f11) {
        return TypedValue.applyDimension(1, f11, context.getResources().getDisplayMetrics());
    }

    /* renamed from: c */
    public static List m64513c() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C20112a(AbstractC21813f.f64388p, AbstractC21813f.f64387o, 0));
        arrayList.add(new C20112a(AbstractC21813f.f64390r, AbstractC21813f.f64389q, 1));
        return arrayList;
    }

    /* renamed from: d */
    public static double m64514d(double d11, double d12, double d13, double d14, double d15) {
        return d14 + (((d11 - d12) / (d13 - d12)) * (d15 - d14));
    }

    /* renamed from: e */
    public static Drawable m64515e(Context context, Drawable drawable, int i11, int i12) {
        if (!(drawable instanceof BitmapDrawable)) {
            return drawable;
        }
        return new BitmapDrawable(context.getResources(), AbstractC19611a.m62623a(context, ((BitmapDrawable) drawable).getBitmap(), i11, i12, true));
    }
}
