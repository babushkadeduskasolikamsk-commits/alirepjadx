package p414mb;

import android.support.v4.media.AbstractC0272a;
import java.util.HashMap;
import p455ob.InterfaceC19623a;

/* renamed from: mb.a */
/* loaded from: classes4.dex */
public abstract class AbstractC19081a {

    /* renamed from: a */
    public static HashMap f55561a = new HashMap();

    /* renamed from: a */
    public static InterfaceC19623a m61180a(long j11) {
        if (f55561a == null) {
            return null;
        }
        AbstractC0272a.m854a(f55561a.get(String.valueOf(j11)));
        return null;
    }

    /* renamed from: b */
    public static void m61181b(long j11) {
        synchronized (AbstractC19081a.class) {
            try {
                if (f55561a != null) {
                    f55561a.remove(String.valueOf(j11));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
