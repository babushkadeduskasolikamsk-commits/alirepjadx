package cc;

import android.os.Handler;
import android.os.Looper;
import p513qb.InterfaceC20439a;
import p513qb.InterfaceC20440b;
import p513qb.InterfaceC20441c;

/* renamed from: cc.e */
/* loaded from: classes4.dex */
public abstract class AbstractC3652e {

    /* renamed from: a */
    public static Handler f12505a = new Handler(Looper.getMainLooper());

    /* renamed from: c */
    public static void m15842c(final InterfaceC20439a interfaceC20439a, final Object obj, final Object obj2) {
        if (interfaceC20439a != null) {
            f12505a.post(new Runnable() { // from class: cc.c
                @Override // java.lang.Runnable
                public final void run() {
                    interfaceC20439a.mo15108a(obj, obj2);
                }
            });
        }
    }

    /* renamed from: d */
    public static void m15843d(final InterfaceC20440b interfaceC20440b, final Object obj) {
        if (interfaceC20440b != null) {
            f12505a.post(new Runnable() { // from class: cc.d
                @Override // java.lang.Runnable
                public final void run() {
                    interfaceC20440b.mo596a(obj);
                }
            });
        }
    }

    /* renamed from: e */
    public static void m15844e(final InterfaceC20441c interfaceC20441c) {
        if (interfaceC20441c != null) {
            f12505a.post(new Runnable() { // from class: cc.b
                @Override // java.lang.Runnable
                public final void run() {
                    interfaceC20441c.execute();
                }
            });
        }
    }
}
