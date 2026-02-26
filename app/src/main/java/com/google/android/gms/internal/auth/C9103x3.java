package com.google.android.gms.internal.auth;

import java.util.List;

/* renamed from: com.google.android.gms.internal.auth.x3 */
/* loaded from: classes5.dex */
public final class C9103x3 extends AbstractC9086u1 implements InterfaceC9067q2 {
    private static final C9103x3 zzb;
    private InterfaceC9096w1 zzd = AbstractC9086u1.m34574e();

    static {
        C9103x3 c9103x3 = new C9103x3();
        zzb = c9103x3;
        AbstractC9086u1.m34577i(C9103x3.class, c9103x3);
    }

    /* renamed from: m */
    public static C9103x3 m34602m(byte[] bArr) {
        return (C9103x3) AbstractC9086u1.m34573c(zzb, bArr);
    }

    @Override // com.google.android.gms.internal.auth.AbstractC9086u1
    /* renamed from: j */
    public final Object mo34579j(int i11, Object obj, Object obj2) {
        int i12 = i11 - 1;
        if (i12 == 0) {
            return (byte) 1;
        }
        if (i12 == 2) {
            return AbstractC9086u1.m34576h(zzb, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"zzd"});
        }
        if (i12 == 3) {
            return new C9103x3();
        }
        AbstractC9093v3 abstractC9093v3 = null;
        if (i12 == 4) {
            return new C9098w3(abstractC9093v3);
        }
        if (i12 != 5) {
            return null;
        }
        return zzb;
    }

    /* renamed from: n */
    public final List m34603n() {
        return this.zzd;
    }
}
