package coil.util;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import coil.request.C3789a;
import coil.request.C3795g;
import coil.size.C3810d;
import coil.size.Precision;
import coil.size.ViewSizeResolver;
import kotlin.NoWhenBranchMatchedException;
import p410m6.InterfaceC19042b;

/* renamed from: coil.util.h */
/* loaded from: classes3.dex */
public abstract class AbstractC3824h {

    /* renamed from: a */
    public static final C3789a f13107a = new C3789a(null, null, null, null, null, null, null, false, false, null, null, null, null, null, null, 32767, null);

    /* renamed from: coil.util.h$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f13108a;

        static {
            int[] iArr = new int[Precision.values().length];
            iArr[Precision.EXACT.ordinal()] = 1;
            iArr[Precision.INEXACT.ordinal()] = 2;
            iArr[Precision.AUTOMATIC.ordinal()] = 3;
            f13108a = iArr;
        }
    }

    /* renamed from: a */
    public static final boolean m16523a(C3795g c3795g) {
        int i11 = a.f13108a[c3795g.m16402H().ordinal()];
        if (i11 == 1) {
            return false;
        }
        if (i11 == 2) {
            return true;
        }
        if (i11 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        if (c3795g.m16422q().m16380m() == null && (c3795g.m16405K() instanceof C3810d)) {
            return true;
        }
        return (c3795g.m16407M() instanceof InterfaceC19042b) && (c3795g.m16405K() instanceof ViewSizeResolver) && (((InterfaceC19042b) c3795g.m16407M()).getView() instanceof ImageView) && ((InterfaceC19042b) c3795g.m16407M()).getView() == ((ViewSizeResolver) c3795g.m16405K()).getView();
    }

    /* renamed from: b */
    public static final C3789a m16524b() {
        return f13107a;
    }

    /* renamed from: c */
    public static final Drawable m16525c(C3795g c3795g, Drawable drawable, Integer num, Drawable drawable2) {
        if (drawable != null) {
            return drawable;
        }
        if (num == null) {
            return drawable2;
        }
        if (num.intValue() == 0) {
            return null;
        }
        return AbstractC3820d.m16514a(c3795g.m16417l(), num.intValue());
    }
}
