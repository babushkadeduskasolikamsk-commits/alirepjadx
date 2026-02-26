package com.google.android.gms.internal.mlkit_common;

import com.taobao.orange.OConstant;
import d00.AbstractC13910m;
import g40.C14746d;
import java.io.UnsupportedEncodingException;

/* renamed from: com.google.android.gms.internal.mlkit_common.qc */
/* loaded from: classes5.dex */
public final class C9893qc implements InterfaceC9718ec {

    /* renamed from: a */
    public final C9931t8 f30125a;

    /* renamed from: b */
    public C9672bb f30126b = new C9672bb();

    public C9893qc(C9931t8 c9931t8, int i11) {
        this.f30125a = c9931t8;
        C9659ad.m36255a();
    }

    /* renamed from: f */
    public static InterfaceC9718ec m36380f(C9931t8 c9931t8) {
        return new C9893qc(c9931t8, 0);
    }

    /* renamed from: g */
    public static InterfaceC9718ec m36381g() {
        return new C9893qc(new C9931t8(), 0);
    }

    @Override // com.google.android.gms.internal.mlkit_common.InterfaceC9718ec
    /* renamed from: a */
    public final InterfaceC9718ec mo36331a(zzkc zzkcVar) {
        this.f30125a.m36403f(zzkcVar);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_common.InterfaceC9718ec
    /* renamed from: b */
    public final byte[] mo36332b(int i11, boolean z11) {
        this.f30126b.m36277f(Boolean.valueOf(1 == (i11 ^ 1)));
        this.f30126b.m36276e(Boolean.FALSE);
        this.f30125a.m36406i(this.f30126b.m36284m());
        try {
            C9659ad.m36255a();
            if (i11 == 0) {
                return new C14746d().m51881j(C9653a7.f29531a).m51882k(true).m51880i().mo50071b(this.f30125a.m36407j()).getBytes(OConstant.UTF_8);
            }
            C9959v8 c9959v8M36407j = this.f30125a.m36407j();
            C9661b0 c9661b0 = new C9661b0();
            C9653a7.f29531a.configure(c9661b0);
            return c9661b0.m36257b().m36298a(c9959v8M36407j);
        } catch (UnsupportedEncodingException e11) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e11);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_common.InterfaceC9718ec
    /* renamed from: c */
    public final InterfaceC9718ec mo36333c(C9672bb c9672bb) {
        this.f30126b = c9672bb;
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_common.InterfaceC9718ec
    /* renamed from: d */
    public final String mo36334d() {
        C9702db c9702dbM36416f = this.f30125a.m36407j().m36416f();
        return (c9702dbM36416f == null || AbstractC9705e.m36330c(c9702dbM36416f.m36320k())) ? "NA" : (String) AbstractC13910m.m49335l(c9702dbM36416f.m36320k());
    }

    @Override // com.google.android.gms.internal.mlkit_common.InterfaceC9718ec
    /* renamed from: e */
    public final InterfaceC9718ec mo36335e(C10001y8 c10001y8) {
        this.f30125a.m36405h(c10001y8);
        return this;
    }
}
