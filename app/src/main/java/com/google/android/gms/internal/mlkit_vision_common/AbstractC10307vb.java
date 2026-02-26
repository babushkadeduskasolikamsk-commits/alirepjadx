package com.google.android.gms.internal.mlkit_vision_common;

/* renamed from: com.google.android.gms.internal.mlkit_vision_common.vb */
/* loaded from: classes5.dex */
public abstract class AbstractC10307vb {

    /* renamed from: a */
    public static C10294ub f31149a;

    /* renamed from: a */
    public static synchronized C10190mb m36594a(AbstractC10125hb abstractC10125hb) {
        try {
            if (f31149a == null) {
                f31149a = new C10294ub(null);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return (C10190mb) f31149a.m44883b(abstractC10125hb);
    }

    /* renamed from: b */
    public static synchronized C10190mb m36595b(String str) {
        return m36594a(AbstractC10125hb.m36546d("vision-common").mo36481c());
    }
}
