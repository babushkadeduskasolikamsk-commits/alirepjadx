package com.google.android.gms.internal.auth;

import android.content.Context;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: com.google.android.gms.internal.auth.p0 */
/* loaded from: classes5.dex */
public abstract class AbstractC9060p0 {

    /* renamed from: h */
    public static volatile AbstractC9050n0 f28690h;

    /* renamed from: a */
    public final C9040l0 f28694a;

    /* renamed from: b */
    public final String f28695b;

    /* renamed from: c */
    public final Object f28696c;

    /* renamed from: d */
    public volatile int f28697d = -1;

    /* renamed from: e */
    public volatile Object f28698e;

    /* renamed from: f */
    public final boolean f28699f;

    /* renamed from: g */
    public static final Object f28689g = new Object();

    /* renamed from: i */
    public static final AtomicReference f28691i = new AtomicReference();

    /* renamed from: j */
    public static final C9070r0 f28692j = new C9070r0(C9010g0.f28629a, null);

    /* renamed from: k */
    public static final AtomicInteger f28693k = new AtomicInteger();

    public /* synthetic */ AbstractC9060p0(C9040l0 c9040l0, String str, Object obj, boolean z11, AbstractC9055o0 abstractC9055o0) {
        if (c9040l0.f28660b == null) {
            throw new IllegalArgumentException("Must pass a valid SharedPreferences file name or ContentProvider URI");
        }
        this.f28694a = c9040l0;
        this.f28695b = str;
        this.f28696c = obj;
        this.f28699f = true;
    }

    /* renamed from: d */
    public static void m34475d() {
        f28693k.incrementAndGet();
    }

    /* renamed from: e */
    public static void m34476e(final Context context) {
        if (f28690h == null) {
            Object obj = f28689g;
            synchronized (obj) {
                try {
                    if (f28690h == null) {
                        synchronized (obj) {
                            AbstractC9050n0 abstractC9050n0 = f28690h;
                            Context applicationContext = context.getApplicationContext();
                            if (applicationContext != null) {
                                context = applicationContext;
                            }
                            if (abstractC9050n0 == null || abstractC9050n0.mo34458a() != context) {
                                C9079t.m34562d();
                                AbstractC9065q0.m34490c();
                                C8974a0.m34362e();
                                f28690h = new C9064q(context, AbstractC9090v0.m34586a(new InterfaceC9080t0() { // from class: com.google.android.gms.internal.auth.f0
                                    @Override // com.google.android.gms.internal.auth.InterfaceC9080t0
                                    public final Object zza() {
                                        Context context2 = context;
                                        Object obj2 = AbstractC9060p0.f28689g;
                                        return AbstractC8980b0.m34374a(context2);
                                    }
                                }));
                                f28693k.incrementAndGet();
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                } finally {
                }
            }
        }
    }

    /* renamed from: a */
    public abstract Object mo34432a(Object obj);

    /* JADX WARN: Removed duplicated region for block: B:29:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007c A[Catch: all -> 0x0054, TryCatch #0 {all -> 0x0054, blocks: (B:12:0x001c, B:14:0x0020, B:16:0x0026, B:18:0x002f, B:20:0x003d, B:26:0x0069, B:28:0x0073, B:44:0x00a4, B:46:0x00b4, B:48:0x00c8, B:49:0x00cb, B:50:0x00cf, B:32:0x007c, B:34:0x0082, B:38:0x0094, B:40:0x009a, B:43:0x00a2, B:37:0x0092, B:24:0x0059, B:51:0x00d4, B:52:0x00d9, B:53:0x00da), top: B:59:0x001c }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b4 A[Catch: all -> 0x0054, TryCatch #0 {all -> 0x0054, blocks: (B:12:0x001c, B:14:0x0020, B:16:0x0026, B:18:0x002f, B:20:0x003d, B:26:0x0069, B:28:0x0073, B:44:0x00a4, B:46:0x00b4, B:48:0x00c8, B:49:0x00cb, B:50:0x00cf, B:32:0x007c, B:34:0x0082, B:38:0x0094, B:40:0x009a, B:43:0x00a2, B:37:0x0092, B:24:0x0059, B:51:0x00d4, B:52:0x00d9, B:53:0x00da), top: B:59:0x001c }] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m34477b() {
        /*
            Method dump skipped, instructions count: 225
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.auth.AbstractC9060p0.m34477b():java.lang.Object");
    }

    /* renamed from: c */
    public final String m34478c() {
        String str = this.f28694a.f28662d;
        return this.f28695b;
    }
}
