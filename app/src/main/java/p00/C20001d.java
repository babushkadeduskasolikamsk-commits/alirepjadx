package p00;

import android.content.Context;

/* renamed from: p00.d */
/* loaded from: classes.dex */
public class C20001d {

    /* renamed from: b */
    public static final C20001d f58721b = new C20001d();

    /* renamed from: a */
    public C20000c f58722a = null;

    /* renamed from: a */
    public static C20000c m64268a(Context context) {
        return f58721b.m64269b(context);
    }

    /* renamed from: b */
    public final synchronized C20000c m64269b(Context context) {
        try {
            if (this.f58722a == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                this.f58722a = new C20000c(context);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f58722a;
    }
}
