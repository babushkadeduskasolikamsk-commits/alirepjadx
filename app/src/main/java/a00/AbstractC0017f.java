package a00;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;

/* renamed from: a00.f */
/* loaded from: classes5.dex */
public abstract class AbstractC0017f extends AbstractC0019g {

    /* renamed from: f */
    public static final int f25f = AbstractC0019g.f27a;

    /* renamed from: f */
    public static Resources m40f(Context context) {
        return AbstractC0019g.m51f(context);
    }

    /* renamed from: h */
    public static int m41h(Context context) {
        return AbstractC0019g.m53h(context);
    }

    /* renamed from: l */
    public static boolean m42l(int i11) {
        return AbstractC0019g.m57l(i11);
    }

    /* renamed from: o */
    public static Dialog m43o(int i11, Activity activity, int i12) {
        return m44p(i11, activity, i12, null);
    }

    /* renamed from: p */
    public static Dialog m44p(int i11, Activity activity, int i12, DialogInterface.OnCancelListener onCancelListener) {
        if (true == AbstractC0019g.m55j(activity, i11)) {
            i11 = 18;
        }
        return C0013d.m8p().m15n(activity, i11, i12, onCancelListener);
    }
}
