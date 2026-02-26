package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import java.lang.ref.WeakReference;

/* renamed from: androidx.appcompat.widget.n0 */
/* loaded from: classes.dex */
public class C0661n0 extends AbstractC0647g0 {

    /* renamed from: b */
    public final WeakReference f2428b;

    public C0661n0(Context context, Resources resources) {
        super(resources);
        this.f2428b = new WeakReference(context);
    }

    @Override // android.content.res.Resources
    public Drawable getDrawable(int i11) {
        Drawable drawableM2264a = m2264a(i11);
        Context context = (Context) this.f2428b.get();
        if (drawableM2264a != null && context != null) {
            C0645f0.m2216h().m2237x(context, i11, drawableM2264a);
        }
        return drawableM2264a;
    }
}
