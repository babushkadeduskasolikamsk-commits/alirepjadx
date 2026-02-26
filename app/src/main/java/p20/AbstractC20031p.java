package p20;

import android.content.Context;

/* renamed from: p20.p */
/* loaded from: classes5.dex */
public abstract class AbstractC20031p {

    /* renamed from: a */
    public static C20029n f58757a;

    /* renamed from: a */
    public static synchronized C20029n m64317a(Context context) {
        try {
            if (f58757a == null) {
                C20027l c20027l = new C20027l(null);
                Context applicationContext = context.getApplicationContext();
                if (applicationContext != null) {
                    context = applicationContext;
                }
                c20027l.m64314a(context);
                f58757a = c20027l.mo64315b();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f58757a;
    }
}
