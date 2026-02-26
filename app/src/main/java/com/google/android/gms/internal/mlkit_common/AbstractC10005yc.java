package com.google.android.gms.internal.mlkit_common;

/* renamed from: com.google.android.gms.internal.mlkit_common.yc */
/* loaded from: classes5.dex */
public abstract class AbstractC10005yc {

    /* renamed from: a */
    public static C9991xc f30379a;

    /* renamed from: a */
    public static synchronized C9851nc m36447a(AbstractC9763hc abstractC9763hc) {
        try {
            if (f30379a == null) {
                f30379a = new C9991xc(null);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return (C9851nc) f30379a.m44883b(abstractC9763hc);
    }

    /* renamed from: b */
    public static synchronized C9851nc m36448b(String str) {
        return m36447a(AbstractC9763hc.m36344d("common").mo36342c());
    }
}
