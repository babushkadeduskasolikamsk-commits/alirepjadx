package com.google.android.gms.internal.measurement;

import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.extension.UCExtension;
import io.appmetrica.analytics.coreutils.internal.system.ConstantDeviceInfo;
import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.w6 */
/* loaded from: classes.dex */
public final class C9588w6 extends AbstractC9458oa implements InterfaceC9425mb {
    private static final C9588w6 zzat;
    private int zzA;
    private boolean zzD;
    private int zzG;
    private int zzH;
    private int zzI;
    private long zzK;
    private long zzL;
    private int zzO;
    private C9636z6 zzQ;
    private long zzS;
    private long zzT;
    private int zzW;
    private boolean zzX;
    private boolean zzZ;
    private C9488q6 zzaa;
    private long zzae;
    private boolean zzaf;
    private boolean zzah;
    private int zzaj;
    private C9587w5 zzal;
    private int zzam;
    private C9521s5 zzan;
    private C9387k7 zzap;
    private long zzaq;
    private C9319g6 zzas;
    private int zzb;
    private int zzd;
    private int zze;
    private long zzh;
    private long zzi;
    private long zzj;
    private long zzk;
    private long zzl;
    private int zzq;
    private long zzu;
    private long zzv;
    private boolean zzx;
    private long zzz;
    private InterfaceC9560ua zzf = AbstractC9458oa.m35332y();
    private InterfaceC9560ua zzg = AbstractC9458oa.m35332y();
    private String zzm = "";
    private String zzn = "";
    private String zzo = "";
    private String zzp = "";
    private String zzr = "";
    private String zzs = "";
    private String zzt = "";
    private String zzw = "";
    private String zzy = "";
    private String zzB = "";
    private String zzC = "";
    private InterfaceC9560ua zzE = AbstractC9458oa.m35332y();
    private String zzF = "";
    private String zzJ = "";
    private String zzM = "";
    private String zzN = "";
    private String zzP = "";
    private InterfaceC9526sa zzR = AbstractC9458oa.m35329v();
    private String zzU = "";
    private String zzV = "";
    private String zzY = "";
    private String zzab = "";
    private InterfaceC9560ua zzac = AbstractC9458oa.m35332y();
    private String zzad = "";
    private String zzag = "";
    private String zzai = "";
    private String zzak = "";
    private String zzao = "";
    private String zzar = "";

    static {
        C9588w6 c9588w6 = new C9588w6();
        zzat = c9588w6;
        AbstractC9458oa.m35326s(C9588w6.class, c9588w6);
    }

    /* renamed from: h0 */
    public static C9572v6 m35949h0() {
        return (C9572v6) zzat.m35341o();
    }

    /* renamed from: i0 */
    public static C9572v6 m35950i0(C9588w6 c9588w6) {
        AbstractC9424ma abstractC9424maM35341o = zzat.m35341o();
        abstractC9424maM35341o.m35210s(c9588w6);
        return (C9572v6) abstractC9424maM35341o;
    }

    /* renamed from: A0 */
    public final /* synthetic */ void m35952A0(long j11) {
        this.zzb |= 32;
        this.zzl = j11;
    }

    /* renamed from: A1 */
    public final /* synthetic */ void m35953A1(C9521s5 c9521s5) {
        c9521s5.getClass();
        this.zzan = c9521s5;
        this.zzd |= UCExtension.EXTEND_INPUT_TYPE_DIGIT;
    }

    /* renamed from: A2 */
    public final String m35954A2() {
        return this.zzm;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9458oa
    /* renamed from: B */
    public final Object mo34707B(int i11, Object obj, Object obj2) {
        int i12 = i11 - 1;
        if (i12 == 0) {
            return (byte) 1;
        }
        if (i12 == 2) {
            return AbstractC9458oa.m35327t(zzat, "\u0004C\u0000\u0002\u0001VC\u0000\u0005\u0000\u0001င\u0000\u0002\u001b\u0003\u001b\u0004ဂ\u0001\u0005ဂ\u0002\u0006ဂ\u0003\u0007ဂ\u0005\bဈ\u0006\tဈ\u0007\nဈ\b\u000bဈ\t\fင\n\rဈ\u000b\u000eဈ\f\u0010ဈ\r\u0011ဂ\u000e\u0012ဂ\u000f\u0013ဈ\u0010\u0014ဇ\u0011\u0015ဈ\u0012\u0016ဂ\u0013\u0017င\u0014\u0018ဈ\u0015\u0019ဈ\u0016\u001aဂ\u0004\u001cဇ\u0017\u001d\u001b\u001eဈ\u0018\u001fင\u0019 င\u001a!င\u001b\"ဈ\u001c#ဂ\u001d$ဂ\u001e%ဈ\u001f&ဈ 'င!)ဈ\",ဉ#-\u001d.ဂ$/ဂ%2ဈ&4ဈ'5᠌(7ဇ)9ဈ*:ဇ+;ဉ,?ဈ-@\u001aAဈ.Cဂ/Dဇ0Gဈ1Hဇ2Iဈ3Jင4Kဈ5Lဉ6Mင7Oဉ8Pဈ9Qဉ:Rဂ;Sဈ<Vဉ=", new Object[]{"zzb", "zzd", "zze", "zzf", C9386k6.class, "zzg", C9421m7.class, "zzh", "zzi", "zzj", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr", "zzs", "zzt", "zzu", "zzv", "zzw", "zzx", "zzy", "zzz", "zzA", "zzB", "zzC", "zzk", "zzD", "zzE", C9619y5.class, "zzF", "zzG", "zzH", "zzI", "zzJ", "zzK", "zzL", "zzM", "zzN", "zzO", "zzP", "zzQ", "zzR", "zzS", "zzT", "zzU", "zzV", "zzW", C9436n5.f29198a, "zzX", "zzY", "zzZ", "zzaa", "zzab", "zzac", "zzad", "zzae", "zzaf", "zzag", "zzah", "zzai", "zzaj", "zzak", "zzal", "zzam", "zzan", "zzao", "zzap", "zzaq", "zzar", "zzas"});
        }
        if (i12 == 3) {
            return new C9588w6();
        }
        byte[] bArr = null;
        if (i12 == 4) {
            return new C9572v6(bArr);
        }
        if (i12 == 5) {
            return zzat;
        }
        throw null;
    }

    /* renamed from: B0 */
    public final /* synthetic */ void m35955B0() {
        this.zzb &= -33;
        this.zzl = 0L;
    }

    /* renamed from: B2 */
    public final String m35956B2() {
        return this.zzn;
    }

    /* renamed from: C */
    public final String m35957C() {
        return this.zzs;
    }

    /* renamed from: C0 */
    public final /* synthetic */ void m35958C0(String str) {
        this.zzb |= 64;
        this.zzm = ConstantDeviceInfo.APP_PLATFORM;
    }

    /* renamed from: C1 */
    public final /* synthetic */ void m35959C1(C9387k7 c9387k7) {
        this.zzap = c9387k7;
        this.zzd |= 67108864;
    }

    /* renamed from: C2 */
    public final String m35960C2() {
        return this.zzo;
    }

    /* renamed from: D */
    public final String m35961D() {
        return this.zzt;
    }

    /* renamed from: D0 */
    public final /* synthetic */ void m35962D0(String str) {
        str.getClass();
        this.zzb |= 128;
        this.zzn = str;
    }

    /* renamed from: D1 */
    public final /* synthetic */ void m35963D1(long j11) {
        this.zzd |= 134217728;
        this.zzaq = j11;
    }

    /* renamed from: D2 */
    public final String m35964D2() {
        return this.zzp;
    }

    /* renamed from: E */
    public final boolean m35965E() {
        return (this.zzb & 16384) != 0;
    }

    /* renamed from: E0 */
    public final boolean m35966E0() {
        return (this.zzd & 2) != 0;
    }

    /* renamed from: E1 */
    public final /* synthetic */ void m35967E1(String str) {
        this.zzd |= 268435456;
        this.zzar = "";
    }

    /* renamed from: E2 */
    public final boolean m35968E2() {
        return (this.zzb & 1024) != 0;
    }

    /* renamed from: F */
    public final long m35969F() {
        return this.zzu;
    }

    /* renamed from: F0 */
    public final int m35970F0() {
        return this.zzO;
    }

    /* renamed from: F1 */
    public final /* synthetic */ void m35971F1(C9319g6 c9319g6) {
        c9319g6.getClass();
        this.zzas = c9319g6;
        this.zzd |= UCCore.VERIFY_POLICY_PAK_QUICK;
    }

    /* renamed from: F2 */
    public final int m35972F2() {
        return this.zzq;
    }

    /* renamed from: G */
    public final boolean m35973G() {
        return (this.zzb & 32768) != 0;
    }

    /* renamed from: G0 */
    public final boolean m35974G0() {
        return (this.zzd & 16) != 0;
    }

    /* renamed from: G1 */
    public final /* synthetic */ void m35975G1(String str) {
        str.getClass();
        this.zzb |= 256;
        this.zzo = str;
    }

    /* renamed from: G2 */
    public final String m35976G2() {
        return this.zzr;
    }

    /* renamed from: H */
    public final long m35977H() {
        return this.zzv;
    }

    /* renamed from: H0 */
    public final long m35978H0() {
        return this.zzS;
    }

    /* renamed from: H1 */
    public final /* synthetic */ void m35979H1() {
        this.zzb &= -257;
        this.zzo = zzat.zzo;
    }

    /* renamed from: I */
    public final String m35980I() {
        return this.zzw;
    }

    /* renamed from: I0 */
    public final boolean m35981I0() {
        return (this.zzd & 128) != 0;
    }

    /* renamed from: I1 */
    public final /* synthetic */ void m35982I1(String str) {
        str.getClass();
        this.zzb |= 512;
        this.zzp = str;
    }

    /* renamed from: J */
    public final boolean m35983J() {
        return (this.zzb & 131072) != 0;
    }

    /* renamed from: J0 */
    public final String m35984J0() {
        return this.zzV;
    }

    /* renamed from: J1 */
    public final /* synthetic */ void m35985J1(int i11) {
        this.zzb |= 1024;
        this.zzq = i11;
    }

    /* renamed from: K */
    public final boolean m35986K() {
        return this.zzx;
    }

    /* renamed from: K0 */
    public final boolean m35987K0() {
        return (this.zzd & 8192) != 0;
    }

    /* renamed from: K1 */
    public final /* synthetic */ void m35988K1(String str) {
        str.getClass();
        this.zzb |= 2048;
        this.zzr = str;
    }

    /* renamed from: L */
    public final String m35989L() {
        return this.zzy;
    }

    /* renamed from: L0 */
    public final String m35990L0() {
        return this.zzab;
    }

    /* renamed from: L1 */
    public final /* synthetic */ void m35991L1(String str) {
        str.getClass();
        this.zzb |= 4096;
        this.zzs = str;
    }

    /* renamed from: M */
    public final boolean m35992M() {
        return (this.zzb & 524288) != 0;
    }

    /* renamed from: M0 */
    public final boolean m35993M0() {
        return (this.zzd & 32768) != 0;
    }

    /* renamed from: M1 */
    public final /* synthetic */ void m35994M1(String str) {
        str.getClass();
        this.zzb |= 8192;
        this.zzt = str;
    }

    /* renamed from: N */
    public final long m35995N() {
        return this.zzz;
    }

    /* renamed from: N0 */
    public final long m35996N0() {
        return this.zzae;
    }

    /* renamed from: N1 */
    public final /* synthetic */ void m35997N1(long j11) {
        this.zzb |= 16384;
        this.zzu = j11;
    }

    /* renamed from: O */
    public final boolean m35998O() {
        return (this.zzb & UCCore.VERIFY_POLICY_WITH_MD5) != 0;
    }

    /* renamed from: O0 */
    public final boolean m35999O0() {
        return this.zzaf;
    }

    /* renamed from: O1 */
    public final /* synthetic */ void m36000O1(long j11) {
        this.zzb |= 32768;
        this.zzv = 130000L;
    }

    /* renamed from: P */
    public final int m36001P() {
        return this.zzA;
    }

    /* renamed from: P0 */
    public final boolean m36002P0() {
        return (this.zzd & 131072) != 0;
    }

    /* renamed from: P1 */
    public final /* synthetic */ void m36003P1(String str) {
        str.getClass();
        this.zzb |= 65536;
        this.zzw = str;
    }

    /* renamed from: Q */
    public final String m36004Q() {
        return this.zzB;
    }

    /* renamed from: Q0 */
    public final String m36005Q0() {
        return this.zzag;
    }

    /* renamed from: Q1 */
    public final /* synthetic */ void m36006Q1() {
        this.zzb &= -65537;
        this.zzw = zzat.zzw;
    }

    /* renamed from: R */
    public final String m36007R() {
        return this.zzC;
    }

    /* renamed from: R0 */
    public final boolean m36008R0() {
        return (this.zzd & 262144) != 0;
    }

    /* renamed from: R1 */
    public final /* synthetic */ void m36009R1(boolean z11) {
        this.zzb |= 131072;
        this.zzx = z11;
    }

    /* renamed from: S */
    public final boolean m36010S() {
        return (this.zzb & 8388608) != 0;
    }

    /* renamed from: S0 */
    public final boolean m36011S0() {
        return this.zzah;
    }

    /* renamed from: S1 */
    public final /* synthetic */ void m36012S1() {
        this.zzb &= -131073;
        this.zzx = false;
    }

    /* renamed from: T */
    public final boolean m36013T() {
        return this.zzD;
    }

    /* renamed from: T0 */
    public final boolean m36014T0() {
        return (this.zzd & 524288) != 0;
    }

    /* renamed from: T1 */
    public final /* synthetic */ void m36015T1(String str) {
        str.getClass();
        this.zzb |= 262144;
        this.zzy = str;
    }

    /* renamed from: U */
    public final List m36016U() {
        return this.zzE;
    }

    /* renamed from: U0 */
    public final String m36017U0() {
        return this.zzai;
    }

    /* renamed from: U1 */
    public final /* synthetic */ void m36018U1() {
        this.zzb &= -262145;
        this.zzy = zzat.zzy;
    }

    /* renamed from: V */
    public final String m36019V() {
        return this.zzF;
    }

    /* renamed from: V0 */
    public final int m36020V0() {
        return this.zzaj;
    }

    /* renamed from: V1 */
    public final /* synthetic */ void m36021V1(long j11) {
        this.zzb |= 524288;
        this.zzz = j11;
    }

    /* renamed from: W */
    public final boolean m36022W() {
        return (this.zzb & UCExtension.EXTEND_INPUT_TYPE_IDCARD) != 0;
    }

    /* renamed from: W0 */
    public final boolean m36023W0() {
        return (this.zzd & UCCore.VERIFY_POLICY_WITH_SHA256) != 0;
    }

    /* renamed from: W1 */
    public final /* synthetic */ void m36024W1(int i11) {
        this.zzb |= UCCore.VERIFY_POLICY_WITH_MD5;
        this.zzA = i11;
    }

    /* renamed from: X */
    public final int m36025X() {
        return this.zzG;
    }

    /* renamed from: X0 */
    public final C9587w5 m36026X0() {
        C9587w5 c9587w5 = this.zzal;
        return c9587w5 == null ? C9587w5.m35933K() : c9587w5;
    }

    /* renamed from: X1 */
    public final /* synthetic */ void m36027X1(String str) {
        this.zzb |= UCCore.VERIFY_POLICY_WITH_SHA1;
        this.zzB = str;
    }

    /* renamed from: Y */
    public final boolean m36028Y() {
        return (this.zzb & UCCore.VERIFY_POLICY_PAK_QUICK) != 0;
    }

    /* renamed from: Y0 */
    public final boolean m36029Y0() {
        return (this.zzd & 8388608) != 0;
    }

    /* renamed from: Z */
    public final long m36030Z() {
        return this.zzK;
    }

    /* renamed from: Z0 */
    public final int m36031Z0() {
        return this.zzam;
    }

    /* renamed from: Z1 */
    public final /* synthetic */ void m36032Z1() {
        this.zzb &= -2097153;
        this.zzB = zzat.zzB;
    }

    /* renamed from: a0 */
    public final boolean m36033a0() {
        return (this.zzb & Integer.MIN_VALUE) != 0;
    }

    /* renamed from: a1 */
    public final boolean m36034a1() {
        return (this.zzd & UCExtension.EXTEND_INPUT_TYPE_DIGIT) != 0;
    }

    /* renamed from: a2 */
    public final /* synthetic */ void m36035a2(String str) {
        str.getClass();
        this.zzb |= UCCore.VERIFY_POLICY_WITH_SHA256;
        this.zzC = str;
    }

    /* renamed from: b0 */
    public final String m36036b0() {
        return this.zzM;
    }

    /* renamed from: b1 */
    public final C9521s5 m36037b1() {
        C9521s5 c9521s5 = this.zzan;
        return c9521s5 == null ? C9521s5.m35548d0() : c9521s5;
    }

    /* renamed from: b2 */
    public final /* synthetic */ void m36038b2(boolean z11) {
        this.zzb |= 8388608;
        this.zzD = z11;
    }

    /* renamed from: c0 */
    public final boolean m36039c0() {
        return (this.zzb & 1) != 0;
    }

    /* renamed from: c1 */
    public final boolean m36040c1() {
        return (this.zzd & 67108864) != 0;
    }

    /* renamed from: c2 */
    public final /* synthetic */ void m36041c2(Iterable iterable) {
        InterfaceC9560ua interfaceC9560ua = this.zzE;
        if (!interfaceC9560ua.zza()) {
            this.zzE = AbstractC9458oa.m35333z(interfaceC9560ua);
        }
        AbstractC9356i9.m35035g(iterable, this.zzE);
    }

    /* renamed from: d0 */
    public final boolean m36042d0() {
        return (this.zzd & 134217728) != 0;
    }

    /* renamed from: d1 */
    public final C9387k7 m36043d1() {
        C9387k7 c9387k7 = this.zzap;
        return c9387k7 == null ? C9387k7.m35106E() : c9387k7;
    }

    /* renamed from: d2 */
    public final /* synthetic */ void m36044d2() {
        this.zzE = AbstractC9458oa.m35332y();
    }

    /* renamed from: e0 */
    public final long m36045e0() {
        return this.zzaq;
    }

    /* renamed from: e1 */
    public final int m36046e1() {
        return this.zze;
    }

    /* renamed from: e2 */
    public final /* synthetic */ void m36047e2(String str) {
        str.getClass();
        this.zzb |= UCExtension.EXTEND_INPUT_TYPE_DIGIT;
        this.zzF = str;
    }

    /* renamed from: f0 */
    public final boolean m36048f0() {
        return (this.zzd & UCCore.VERIFY_POLICY_PAK_QUICK) != 0;
    }

    /* renamed from: f1 */
    public final /* synthetic */ void m36049f1(long j11) {
        this.zzb |= UCCore.VERIFY_POLICY_PAK_QUICK;
        this.zzK = j11;
    }

    /* renamed from: f2 */
    public final /* synthetic */ void m36050f2(int i11) {
        this.zzb |= UCExtension.EXTEND_INPUT_TYPE_IDCARD;
        this.zzG = i11;
    }

    /* renamed from: g0 */
    public final C9319g6 m36051g0() {
        C9319g6 c9319g6 = this.zzas;
        return c9319g6 == null ? C9319g6.m34951E() : c9319g6;
    }

    /* renamed from: g1 */
    public final /* synthetic */ void m36052g1(String str) {
        str.getClass();
        this.zzb |= Integer.MIN_VALUE;
        this.zzM = str;
    }

    /* renamed from: g2 */
    public final /* synthetic */ void m36053g2() {
        this.zzb &= -268435457;
        this.zzJ = zzat.zzJ;
    }

    /* renamed from: h1 */
    public final /* synthetic */ void m36054h1() {
        this.zzb &= Integer.MAX_VALUE;
        this.zzM = zzat.zzM;
    }

    /* renamed from: h2 */
    public final List m36055h2() {
        return this.zzf;
    }

    /* renamed from: i1 */
    public final /* synthetic */ void m36056i1(int i11) {
        this.zzd |= 2;
        this.zzO = i11;
    }

    /* renamed from: j0 */
    public final /* synthetic */ void m36057j0(int i11) {
        this.zzb |= 1;
        this.zze = 1;
    }

    /* renamed from: j1 */
    public final /* synthetic */ void m36058j1(C9636z6 c9636z6) {
        c9636z6.getClass();
        this.zzQ = c9636z6;
        this.zzd |= 8;
    }

    /* renamed from: j2 */
    public final void m36059j2() {
        InterfaceC9560ua interfaceC9560ua = this.zzf;
        if (interfaceC9560ua.zza()) {
            return;
        }
        this.zzf = AbstractC9458oa.m35333z(interfaceC9560ua);
    }

    /* renamed from: k0 */
    public final /* synthetic */ void m36060k0(int i11, C9386k6 c9386k6) {
        c9386k6.getClass();
        m36059j2();
        this.zzf.set(i11, c9386k6);
    }

    /* renamed from: k1 */
    public final /* synthetic */ void m36061k1(Iterable iterable) {
        InterfaceC9526sa interfaceC9526sa = this.zzR;
        if (!interfaceC9526sa.zza()) {
            int size = interfaceC9526sa.size();
            this.zzR = interfaceC9526sa.mo35401F0(size + size);
        }
        AbstractC9356i9.m35035g(iterable, this.zzR);
    }

    /* renamed from: k2 */
    public final void m36062k2() {
        InterfaceC9560ua interfaceC9560ua = this.zzg;
        if (interfaceC9560ua.zza()) {
            return;
        }
        this.zzg = AbstractC9458oa.m35333z(interfaceC9560ua);
    }

    /* renamed from: l0 */
    public final /* synthetic */ void m36063l0(C9386k6 c9386k6) {
        c9386k6.getClass();
        m36059j2();
        this.zzf.add(c9386k6);
    }

    /* renamed from: l1 */
    public final /* synthetic */ void m36064l1(long j11) {
        this.zzd |= 16;
        this.zzS = j11;
    }

    /* renamed from: l2 */
    public final int m36065l2() {
        return this.zzf.size();
    }

    /* renamed from: m0 */
    public final /* synthetic */ void m36066m0(Iterable iterable) {
        m36059j2();
        AbstractC9356i9.m35035g(iterable, this.zzf);
    }

    /* renamed from: m1 */
    public final /* synthetic */ void m36067m1(long j11) {
        this.zzd |= 32;
        this.zzT = j11;
    }

    /* renamed from: m2 */
    public final C9386k6 m36068m2(int i11) {
        return (C9386k6) this.zzf.get(i11);
    }

    /* renamed from: n0 */
    public final /* synthetic */ void m36069n0() {
        this.zzf = AbstractC9458oa.m35332y();
    }

    /* renamed from: n1 */
    public final /* synthetic */ void m36070n1(String str) {
        this.zzd |= 128;
        this.zzV = str;
    }

    /* renamed from: n2 */
    public final List m36071n2() {
        return this.zzg;
    }

    /* renamed from: o0 */
    public final /* synthetic */ void m36072o0(int i11) {
        m36059j2();
        this.zzf.remove(i11);
    }

    /* renamed from: o1 */
    public final /* synthetic */ void m36073o1(String str) {
        str.getClass();
        this.zzd |= 8192;
        this.zzab = str;
    }

    /* renamed from: o2 */
    public final int m36074o2() {
        return this.zzg.size();
    }

    /* renamed from: p0 */
    public final /* synthetic */ void m36075p0(int i11, C9421m7 c9421m7) {
        c9421m7.getClass();
        m36062k2();
        this.zzg.set(i11, c9421m7);
    }

    /* renamed from: p1 */
    public final /* synthetic */ void m36076p1() {
        this.zzd &= -8193;
        this.zzab = zzat.zzab;
    }

    /* renamed from: p2 */
    public final C9421m7 m36077p2(int i11) {
        return (C9421m7) this.zzg.get(i11);
    }

    /* renamed from: q0 */
    public final /* synthetic */ void m36078q0(C9421m7 c9421m7) {
        c9421m7.getClass();
        m36062k2();
        this.zzg.add(c9421m7);
    }

    /* renamed from: q1 */
    public final /* synthetic */ void m36079q1(Iterable iterable) {
        InterfaceC9560ua interfaceC9560ua = this.zzac;
        if (!interfaceC9560ua.zza()) {
            this.zzac = AbstractC9458oa.m35333z(interfaceC9560ua);
        }
        AbstractC9356i9.m35035g(iterable, this.zzac);
    }

    /* renamed from: q2 */
    public final boolean m36080q2() {
        return (this.zzb & 2) != 0;
    }

    /* renamed from: r0 */
    public final /* synthetic */ void m36081r0(Iterable iterable) {
        m36062k2();
        AbstractC9356i9.m35035g(iterable, this.zzg);
    }

    /* renamed from: r1 */
    public final /* synthetic */ void m36082r1(String str) {
        str.getClass();
        this.zzd |= 16384;
        this.zzad = str;
    }

    /* renamed from: r2 */
    public final long m36083r2() {
        return this.zzh;
    }

    /* renamed from: s0 */
    public final /* synthetic */ void m36084s0(int i11) {
        m36062k2();
        this.zzg.remove(i11);
    }

    /* renamed from: s1 */
    public final /* synthetic */ void m36085s1(long j11) {
        this.zzd |= 32768;
        this.zzae = j11;
    }

    /* renamed from: s2 */
    public final boolean m36086s2() {
        return (this.zzb & 4) != 0;
    }

    /* renamed from: t0 */
    public final /* synthetic */ void m36087t0(long j11) {
        this.zzb |= 2;
        this.zzh = j11;
    }

    /* renamed from: t1 */
    public final /* synthetic */ void m36088t1(boolean z11) {
        this.zzd |= 65536;
        this.zzaf = z11;
    }

    /* renamed from: t2 */
    public final long m36089t2() {
        return this.zzi;
    }

    /* renamed from: u0 */
    public final /* synthetic */ void m36090u0() {
        this.zzb &= -3;
        this.zzh = 0L;
    }

    /* renamed from: u1 */
    public final /* synthetic */ void m36091u1(String str) {
        this.zzd |= 131072;
        this.zzag = str;
    }

    /* renamed from: u2 */
    public final boolean m36092u2() {
        return (this.zzb & 8) != 0;
    }

    /* renamed from: v0 */
    public final /* synthetic */ void m36093v0(long j11) {
        this.zzb |= 4;
        this.zzi = j11;
    }

    /* renamed from: v1 */
    public final /* synthetic */ void m36094v1(boolean z11) {
        this.zzd |= 262144;
        this.zzah = z11;
    }

    /* renamed from: v2 */
    public final long m36095v2() {
        return this.zzj;
    }

    /* renamed from: w0 */
    public final /* synthetic */ void m36096w0(long j11) {
        this.zzb |= 8;
        this.zzj = j11;
    }

    /* renamed from: w1 */
    public final /* synthetic */ void m36097w1(String str) {
        str.getClass();
        this.zzd |= 524288;
        this.zzai = str;
    }

    /* renamed from: w2 */
    public final boolean m36098w2() {
        return (this.zzb & 16) != 0;
    }

    /* renamed from: x1 */
    public final /* synthetic */ void m36099x1(int i11) {
        this.zzd |= UCCore.VERIFY_POLICY_WITH_MD5;
        this.zzaj = i11;
    }

    /* renamed from: x2 */
    public final long m36100x2() {
        return this.zzk;
    }

    /* renamed from: y0 */
    public final /* synthetic */ void m36101y0(long j11) {
        this.zzb |= 16;
        this.zzk = j11;
    }

    /* renamed from: y1 */
    public final /* synthetic */ void m36102y1(C9587w5 c9587w5) {
        c9587w5.getClass();
        this.zzal = c9587w5;
        this.zzd |= UCCore.VERIFY_POLICY_WITH_SHA256;
    }

    /* renamed from: y2 */
    public final boolean m36103y2() {
        return (this.zzb & 32) != 0;
    }

    /* renamed from: z0 */
    public final /* synthetic */ void m36104z0() {
        this.zzb &= -17;
        this.zzk = 0L;
    }

    /* renamed from: z1 */
    public final /* synthetic */ void m36105z1(int i11) {
        this.zzd |= 8388608;
        this.zzam = i11;
    }

    /* renamed from: z2 */
    public final long m36106z2() {
        return this.zzl;
    }
}
