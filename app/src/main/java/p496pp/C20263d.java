package p496pp;

import android.content.Context;
import com.alibaba.wireless.security.open.middletier.p066fc.IFCComponent;
import com.aliexpress.service.app.AbstractC8160a;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* renamed from: pp.d */
/* loaded from: classes4.dex */
public class C20263d {

    /* renamed from: a */
    public static volatile boolean f59600a = false;

    /* renamed from: b */
    public static volatile C20263d f59601b;

    /* renamed from: a */
    public static C20263d m64850a() {
        if (f59601b == null) {
            synchronized (C20263d.class) {
                try {
                    if (f59601b == null) {
                        f59601b = new C20263d();
                    }
                } finally {
                }
            }
        }
        return f59601b;
    }

    /* renamed from: b */
    public void m64851b(IFCComponent iFCComponent, WeakReference weakReference, HashMap map) {
        if (f59600a) {
            return;
        }
        synchronized (this) {
            try {
                if (!f59600a) {
                    f59600a = true;
                    iFCComponent.setUp(weakReference != null ? (Context) weakReference.get() : AbstractC8160a.m30717b(), map);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
