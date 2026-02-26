package com.google.android.gms.internal.measurement;

import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.u6 */
/* loaded from: classes.dex */
public final class C9556u6 extends AbstractC9458oa implements InterfaceC9425mb {
    private static final C9556u6 zzh;
    private int zzb;
    private InterfaceC9560ua zzd = AbstractC9458oa.m35332y();
    private String zze = "";
    private String zzf = "";
    private int zzg;

    static {
        C9556u6 c9556u6 = new C9556u6();
        zzh = c9556u6;
        AbstractC9458oa.m35326s(C9556u6.class, c9556u6);
    }

    /* renamed from: J */
    public static C9505r6 m35620J() {
        return (C9505r6) zzh.m35341o();
    }

    /* renamed from: K */
    public static C9505r6 m35621K(C9556u6 c9556u6) {
        AbstractC9424ma abstractC9424maM35341o = zzh.m35341o();
        abstractC9424maM35341o.m35210s(c9556u6);
        return (C9505r6) abstractC9424maM35341o;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9458oa
    /* renamed from: B */
    public final Object mo34707B(int i11, Object obj, Object obj2) {
        int i12 = i11 - 1;
        if (i12 == 0) {
            return (byte) 1;
        }
        if (i12 == 2) {
            return AbstractC9458oa.m35327t(zzh, "\u0004\u0004\u0000\u0001\u0001\t\u0004\u0000\u0001\u0000\u0001\u001b\u0007ဈ\u0000\bဈ\u0001\t᠌\u0002", new Object[]{"zzb", "zzd", C9588w6.class, "zze", "zzf", "zzg", C9539t6.f29325a});
        }
        if (i12 == 3) {
            return new C9556u6();
        }
        byte[] bArr = null;
        if (i12 == 4) {
            return new C9505r6(bArr);
        }
        if (i12 == 5) {
            return zzh;
        }
        throw null;
    }

    /* renamed from: C */
    public final List m35623C() {
        return this.zzd;
    }

    /* renamed from: D */
    public final int m35624D() {
        return this.zzd.size();
    }

    /* renamed from: E */
    public final C9588w6 m35625E(int i11) {
        return (C9588w6) this.zzd.get(i11);
    }

    /* renamed from: F */
    public final boolean m35626F() {
        return (this.zzb & 1) != 0;
    }

    /* renamed from: G */
    public final String m35627G() {
        return this.zze;
    }

    /* renamed from: H */
    public final boolean m35628H() {
        return (this.zzb & 2) != 0;
    }

    /* renamed from: I */
    public final String m35629I() {
        return this.zzf;
    }

    /* renamed from: L */
    public final /* synthetic */ void m35630L(int i11, C9588w6 c9588w6) {
        c9588w6.getClass();
        m35636S();
        this.zzd.set(i11, c9588w6);
    }

    /* renamed from: M */
    public final /* synthetic */ void m35631M(C9588w6 c9588w6) {
        c9588w6.getClass();
        m35636S();
        this.zzd.add(c9588w6);
    }

    /* renamed from: N */
    public final /* synthetic */ void m35632N(Iterable iterable) {
        m35636S();
        AbstractC9356i9.m35035g(iterable, this.zzd);
    }

    /* renamed from: O */
    public final /* synthetic */ void m35633O() {
        this.zzd = AbstractC9458oa.m35332y();
    }

    /* renamed from: P */
    public final /* synthetic */ void m35634P(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zze = str;
    }

    /* renamed from: Q */
    public final /* synthetic */ void m35635Q(String str) {
        str.getClass();
        this.zzb |= 2;
        this.zzf = str;
    }

    /* renamed from: S */
    public final void m35636S() {
        InterfaceC9560ua interfaceC9560ua = this.zzd;
        if (interfaceC9560ua.zza()) {
            return;
        }
        this.zzd = AbstractC9458oa.m35333z(interfaceC9560ua);
    }
}
