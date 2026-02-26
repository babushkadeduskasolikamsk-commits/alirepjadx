package com.google.android.gms.internal.mlkit_vision_common;

import com.taobao.orange.OConstant;
import d00.AbstractC13910m;
import g40.C14746d;
import java.io.UnsupportedEncodingException;

/* renamed from: com.google.android.gms.internal.mlkit_vision_common.nb */
/* loaded from: classes5.dex */
public final class C10203nb implements InterfaceC10086eb {

    /* renamed from: a */
    public final C10355z7 f30820a;

    /* renamed from: b */
    public C10072da f30821b = new C10072da();

    public C10203nb(C10355z7 c10355z7, int i11) {
        this.f30820a = c10355z7;
        C10346yb.m36599a();
    }

    /* renamed from: e */
    public static InterfaceC10086eb m36570e(C10355z7 c10355z7) {
        return new C10203nb(c10355z7, 0);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.InterfaceC10086eb
    /* renamed from: a */
    public final InterfaceC10086eb mo36528a(zziv zzivVar) {
        this.f30820a.m36603c(zzivVar);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.InterfaceC10086eb
    /* renamed from: b */
    public final byte[] mo36529b(int i11, boolean z11) {
        this.f30821b.m36514f(Boolean.valueOf(1 == (i11 ^ 1)));
        this.f30821b.m36513e(Boolean.FALSE);
        this.f30820a.m36605e(this.f30821b.m36521m());
        try {
            C10346yb.m36599a();
            if (i11 == 0) {
                return new C14746d().m51881j(C10146j6.f30704a).m51882k(true).m51880i().mo50071b(this.f30820a.m36606f()).getBytes(OConstant.UTF_8);
            }
            C10043b8 c10043b8M36606f = this.f30820a.m36606f();
            C10152k c10152k = new C10152k();
            C10146j6.f30704a.configure(c10152k);
            return c10152k.m36562b().m36563a(c10043b8M36606f);
        } catch (UnsupportedEncodingException e11) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e11);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.InterfaceC10086eb
    /* renamed from: c */
    public final String mo36530c() {
        C10098fa c10098faM36487c = this.f30820a.m36606f().m36487c();
        return (c10098faM36487c == null || AbstractC10067d5.m36496b(c10098faM36487c.m36544k())) ? "NA" : (String) AbstractC13910m.m49335l(c10098faM36487c.m36544k());
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.InterfaceC10086eb
    /* renamed from: d */
    public final InterfaceC10086eb mo36531d(C10072da c10072da) {
        this.f30821b = c10072da;
        return this;
    }
}
