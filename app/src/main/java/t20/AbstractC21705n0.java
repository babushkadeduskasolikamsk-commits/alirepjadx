package t20;

import android.content.Context;
import com.google.android.play.core.splitinstall.internal.AbstractC11183i0;

/* renamed from: t20.n0 */
/* loaded from: classes5.dex */
public abstract class AbstractC21705n0 {

    /* renamed from: a */
    public static InterfaceC21695i0 f64098a;

    /* renamed from: a */
    public static synchronized InterfaceC21695i0 m69507a(Context context) {
        try {
            if (f64098a == null) {
                C21718w c21718w = new C21718w(null);
                c21718w.m69520a(new C21692h(AbstractC11183i0.m40484a(context)));
                f64098a = c21718w.m69521b();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f64098a;
    }
}
