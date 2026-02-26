package za;

import android.content.Context;
import lb.InterfaceC18907b;
import p015ab.C0170f;
import p015ab.C0171g;
import p015ab.InterfaceC0165a;
import vn.C22564i;

/* renamed from: za.a */
/* loaded from: classes.dex */
public abstract class AbstractC23377a {

    /* renamed from: a */
    public static boolean f69645a;

    /* renamed from: b */
    public static final Object f69646b = new Object();

    /* renamed from: a */
    public static void m73998a(Context context, InterfaceC18907b interfaceC18907b, InterfaceC0165a interfaceC0165a) {
        if (f69645a) {
            return;
        }
        synchronized (f69646b) {
            try {
                if (!f69645a) {
                    C0171g.m589c().m594f(interfaceC18907b);
                    C0171g.m589c().m592d(interfaceC0165a);
                    C0170f.m558k(context);
                    C22564i.m71930i(context);
                    f69645a = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
