package coil.size;

import android.view.View;

/* renamed from: coil.size.j */
/* loaded from: classes3.dex */
public abstract class AbstractC3816j {
    /* renamed from: a */
    public static final ViewSizeResolver m16493a(View view, boolean z11) {
        return new C3812f(view, z11);
    }

    /* renamed from: b */
    public static /* synthetic */ ViewSizeResolver m16494b(View view, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = true;
        }
        return m16493a(view, z11);
    }
}
