package com.google.android.gms.measurement.internal;

/* renamed from: com.google.android.gms.measurement.internal.w4 */
/* loaded from: classes5.dex */
public final class C10718w4 {

    /* renamed from: g */
    public static final Object f32277g = new Object();

    /* renamed from: a */
    public final String f32278a;

    /* renamed from: b */
    public final InterfaceC10506j0 f32279b;

    /* renamed from: c */
    public final Object f32280c;

    /* renamed from: d */
    public final Object f32281d = new Object();

    /* renamed from: e */
    public volatile Object f32282e = null;

    /* renamed from: f */
    public volatile Object f32283f = null;

    public /* synthetic */ C10718w4(String str, Object obj, Object obj2, InterfaceC10506j0 interfaceC10506j0, byte[] bArr) {
        this.f32278a = str;
        this.f32280c = obj;
        this.f32279b = interfaceC10506j0;
    }

    /* renamed from: a */
    public final String m37655a() {
        return this.f32278a;
    }

    /* renamed from: b */
    public final Object m37656b(Object obj) {
        synchronized (this.f32281d) {
        }
        if (obj != null) {
            return obj;
        }
        if (AbstractC10638r4.f32098a == null) {
            return this.f32280c;
        }
        synchronized (f32277g) {
            try {
                if (C10441f.m36931a()) {
                    return this.f32283f == null ? this.f32280c : this.f32283f;
                }
                try {
                    for (C10718w4 c10718w4 : AbstractC10734x4.f32372a) {
                        if (C10441f.m36931a()) {
                            throw new IllegalStateException("Refreshing flag cache must be done on a worker thread.");
                        }
                        Object objZza = null;
                        try {
                            InterfaceC10506j0 interfaceC10506j0 = c10718w4.f32279b;
                            if (interfaceC10506j0 != null) {
                                objZza = interfaceC10506j0.zza();
                            }
                        } catch (IllegalStateException unused) {
                        }
                        synchronized (f32277g) {
                            c10718w4.f32283f = objZza;
                        }
                    }
                } catch (SecurityException unused2) {
                }
                InterfaceC10506j0 interfaceC10506j02 = this.f32279b;
                if (interfaceC10506j02 != null) {
                    try {
                        return interfaceC10506j02.zza();
                    } catch (IllegalStateException | SecurityException unused3) {
                    }
                }
                return this.f32280c;
            } finally {
            }
        }
    }
}
