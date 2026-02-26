package p687vv;

import android.content.Context;
import android.text.TextUtils;
import cw.C13848a;
import p169dw.C14091d;
import p722wv.InterfaceC22838b;
import p759xv.C23041a;

/* renamed from: vv.a */
/* loaded from: classes4.dex */
public abstract class AbstractC22590a {

    /* renamed from: a */
    public static C22591b f67187a;

    /* renamed from: a */
    public static InterfaceC22838b m71990a(Context context) {
        return new C13848a(context, new C23041a(context, f67187a), new C14091d(context, f67187a), 2);
    }

    /* renamed from: b */
    public static InterfaceC22838b m71991b(Context context, int i11) {
        return new C13848a(context, new C23041a(context, f67187a), new C14091d(context, f67187a), i11);
    }

    /* renamed from: c */
    public static boolean m71992c(C22591b c22591b) {
        if (c22591b == null || TextUtils.isEmpty(c22591b.f67188a)) {
            return false;
        }
        f67187a = c22591b;
        return true;
    }
}
