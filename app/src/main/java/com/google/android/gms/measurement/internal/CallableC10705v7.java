package com.google.android.gms.measurement.internal;

import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.internal.measurement.C9369j6;
import com.google.android.gms.internal.measurement.C9386k6;
import com.google.android.gms.internal.measurement.C9403l6;
import com.google.android.gms.internal.measurement.C9404l7;
import com.google.android.gms.internal.measurement.C9420m6;
import com.google.android.gms.internal.measurement.C9421m7;
import com.google.android.gms.internal.measurement.C9437n6;
import com.google.android.gms.internal.measurement.C9454o6;
import com.google.android.gms.internal.measurement.C9505r6;
import com.google.android.gms.internal.measurement.C9530se;
import com.google.android.gms.internal.measurement.C9556u6;
import com.google.android.gms.internal.measurement.C9572v6;
import com.google.android.gms.internal.measurement.C9588w6;
import com.google.android.gms.internal.measurement.C9604x6;
import com.google.android.gms.internal.measurement.C9636z6;
import d00.AbstractC13910m;
import io.appmetrica.analytics.coreutils.internal.system.ConstantDeviceInfo;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.v7 */
/* loaded from: classes5.dex */
public final class CallableC10705v7 implements Callable {

    /* renamed from: a */
    public final /* synthetic */ zzbg f32246a;

    /* renamed from: b */
    public final /* synthetic */ String f32247b;

    /* renamed from: c */
    public final /* synthetic */ BinderC10466g8 f32248c;

    public CallableC10705v7(BinderC10466g8 binderC10466g8, zzbg zzbgVar, String str) {
        this.f32246a = zzbgVar;
        this.f32247b = str;
        Objects.requireNonNull(binderC10466g8);
        this.f32248c = binderC10466g8;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() throws Throwable {
        C10676ta c10676ta;
        byte[] bArr;
        C10472ge c10472ge;
        C10584ne c10584ne;
        C10472ge c10472ge2;
        C10384b6 c10384b6;
        C10433e7 c10433e7;
        C9572v6 c9572v6;
        Bundle bundle;
        String str;
        Object obj;
        C9505r6 c9505r6;
        C10362a0 c10362a0M36682a;
        long j11;
        byte[] bArr2;
        BinderC10466g8 binderC10466g8 = this.f32248c;
        binderC10466g8.m36950I2().m36980D();
        C10676ta c10676taM36991J0 = binderC10466g8.m36950I2().m36991J0();
        c10676taM36991J0.mo36698h();
        C10433e7 c10433e72 = c10676taM36991J0.f31753a;
        C10433e7.m36867q();
        zzbg zzbgVar = this.f32246a;
        AbstractC13910m.m49335l(zzbgVar);
        String str2 = this.f32247b;
        AbstractC13910m.m49329f(str2);
        String str3 = zzbgVar.f32552a;
        if (!"_iap".equals(str3) && !"_iapx".equals(str3)) {
            c10676taM36991J0.f31753a.mo36887a().m37587v().m37558c("Generating a payload for this event is not available. package_name, event_name", str2, str3);
            return null;
        }
        C10472ge c10472ge3 = c10676taM36991J0.f31991b;
        C9505r6 c9505r6M35620J = C9556u6.m35620J();
        c10472ge3.m36984F0().m37543t0();
        try {
            C10384b6 c10384b6M37508L0 = c10472ge3.m36984F0().m37508L0(str2);
            if (c10384b6M37508L0 == null) {
                c10676taM36991J0.f31753a.mo36887a().m37587v().m37557b("Log and bundle not available. package_name", str2);
                bArr2 = new byte[0];
            } else {
                if (c10384b6M37508L0.m36788d()) {
                    C9572v6 c9572v6M35949h0 = C9588w6.m35949h0();
                    c9572v6M35949h0.m35785V(1);
                    c9572v6M35949h0.m35834x(ConstantDeviceInfo.APP_PLATFORM);
                    if (!TextUtils.isEmpty(c10384b6M37508L0.m36811o0())) {
                        c9572v6M35949h0.m35756G(c10384b6M37508L0.m36811o0());
                    }
                    if (!TextUtils.isEmpty(c10384b6M37508L0.m36759H0())) {
                        c9572v6M35949h0.m35752E((String) AbstractC13910m.m49335l(c10384b6M37508L0.m36759H0()));
                    }
                    if (!TextUtils.isEmpty(c10384b6M37508L0.m36751D0())) {
                        c9572v6M35949h0.m35758H((String) AbstractC13910m.m49335l(c10384b6M37508L0.m36751D0()));
                    }
                    if (c10384b6M37508L0.m36755F0() != -2147483648L) {
                        c9572v6M35949h0.m35836y0((int) c10384b6M37508L0.m36755F0());
                    }
                    c9572v6M35949h0.m35760I(c10384b6M37508L0.m36763J0());
                    c9572v6M35949h0.m35757G0(c10384b6M37508L0.m36784b());
                    String strM36817r0 = c10384b6M37508L0.m36817r0();
                    if (!TextUtils.isEmpty(strM36817r0)) {
                        c9572v6M35949h0.m35826r0(strM36817r0);
                    }
                    c9572v6M35949h0.m35771N0(c10384b6M37508L0.m36779X());
                    C10546l8 c10546l8M37019g = c10676taM36991J0.f31991b.m37019g(str2);
                    c9572v6M35949h0.m35781T(c10384b6M37508L0.m36767L0());
                    if (c10433e72.m36893g() && c10676taM36991J0.f31753a.m36904w().m37155k(c9572v6M35949h0.m35754F()) && c10546l8M37019g.m37203o(zzjj.AD_STORAGE) && !TextUtils.isEmpty(null)) {
                        c9572v6M35949h0.m35747B0(null);
                    }
                    c9572v6M35949h0.m35761I0(c10546l8M37019g.m37200k());
                    if (c10546l8M37019g.m37203o(zzjj.AD_STORAGE) && c10384b6M37508L0.m36771P()) {
                        Pair pairM37465m = c10472ge3.m36995L0().m37465m(c10384b6M37508L0.m36811o0(), c10546l8M37019g);
                        if (c10384b6M37508L0.m36771P() && !TextUtils.isEmpty((CharSequence) pairM37465m.first)) {
                            try {
                                c9572v6M35949h0.m35766L(C10676ta.m37567m((String) pairM37465m.first, Long.toString(zzbgVar.f32555d)));
                                Object obj2 = pairM37465m.second;
                                if (obj2 != null) {
                                    c9572v6M35949h0.m35772O(((Boolean) obj2).booleanValue());
                                }
                            } catch (SecurityException e11) {
                                c10676taM36991J0.f31753a.mo36887a().m37587v().m37557b("Resettable device id encryption failed", e11.getMessage());
                                bArr = new byte[0];
                                c10472ge = c10676taM36991J0.f31991b;
                                c10472ge.m36984F0().m37547v0();
                                return bArr;
                            }
                        }
                    }
                    C10433e7 c10433e73 = c10676taM36991J0.f31753a;
                    c10433e73.m36882K().m37092l();
                    c9572v6M35949h0.m35744A(Build.MODEL);
                    c10433e73.m36882K().m37092l();
                    c9572v6M35949h0.m35837z(Build.VERSION.RELEASE);
                    c9572v6M35949h0.m35750D((int) c10433e73.m36882K().m37692o());
                    c9572v6M35949h0.m35748C(c10433e73.m36882K().m37693p());
                    try {
                        if (c10546l8M37019g.m37203o(zzjj.ANALYTICS_STORAGE) && c10384b6M37508L0.m36813p0() != null) {
                            c9572v6M35949h0.m35777R(C10676ta.m37567m((String) AbstractC13910m.m49335l(c10384b6M37508L0.m36813p0()), Long.toString(zzbgVar.f32555d)));
                        }
                        if (!TextUtils.isEmpty(c10384b6M37508L0.m36829x0())) {
                            c9572v6M35949h0.m35831v0((String) AbstractC13910m.m49335l(c10384b6M37508L0.m36829x0()));
                        }
                        String strM36811o0 = c10384b6M37508L0.m36811o0();
                        C10472ge c10472ge4 = c10676taM36991J0.f31991b;
                        List listM37494E0 = c10472ge4.m36984F0().m37494E0(strM36811o0);
                        Iterator it = listM37494E0.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                c10584ne = null;
                                break;
                            }
                            c10584ne = (C10584ne) it.next();
                            if ("_lte".equals(c10584ne.f31994c)) {
                                break;
                            }
                        }
                        if (c10584ne == null || c10584ne.f31996e == null) {
                            C10584ne c10584ne2 = new C10584ne(strM36811o0, "auto", "_lte", c10676taM36991J0.f31753a.mo36891e().currentTimeMillis(), 0L);
                            listM37494E0.add(c10584ne2);
                            c10472ge4.m36984F0().m37490C0(c10584ne2);
                        }
                        C9421m7[] c9421m7Arr = new C9421m7[listM37494E0.size()];
                        for (int i11 = 0; i11 < listM37494E0.size(); i11++) {
                            C9404l7 c9404l7M35166N = C9421m7.m35166N();
                            c9404l7M35166N.m35141w(((C10584ne) listM37494E0.get(i11)).f31994c);
                            c9404l7M35166N.m35140v(((C10584ne) listM37494E0.get(i11)).f31995d);
                            c10472ge4.m36993K0().m37232G(c9404l7M35166N, ((C10584ne) listM37494E0.get(i11)).f31996e);
                            c9421m7Arr[i11] = (C9421m7) c9404l7M35166N.m35209r();
                        }
                        c9572v6M35949h0.m35806g1(Arrays.asList(c9421m7Arr));
                        C10472ge c10472ge5 = c10676taM36991J0.f31991b;
                        c10472ge5.m37033n(c10384b6M37508L0, c9572v6M35949h0);
                        c10472ge5.m37035o(c10384b6M37508L0, c9572v6M35949h0);
                        C10703v5 c10703v5M37599a = C10703v5.m37599a(zzbgVar);
                        C10433e7 c10433e74 = c10676taM36991J0.f31753a;
                        C10616pe c10616peM36874C = c10433e74.m36874C();
                        Bundle bundle2 = c10703v5M37599a.f32234d;
                        c10616peM36874C.m37452w(bundle2, c10472ge4.m36984F0().m37501I(str2));
                        c10433e74.m36874C().m37448u(c10703v5M37599a, c10433e74.m36904w().m37162w(str2));
                        bundle2.putLong("_c", 1L);
                        c10433e74.mo36887a().m37587v().m37556a("Marking in-app purchase as real-time");
                        bundle2.putLong("_r", 1L);
                        String str4 = zzbgVar.f32554c;
                        bundle2.putString("_o", str4);
                        if (c10433e74.m36874C().m37417P(c9572v6M35949h0.m35754F(), c10384b6M37508L0.m36805l0())) {
                            c10433e74.m36874C().m37404A(bundle2, "_dbg", 1L);
                            c10433e74.m36874C().m37404A(bundle2, "_r", 1L);
                        }
                        C10649s c10649sM36984F0 = c10472ge4.m36984F0();
                        String str5 = zzbgVar.f32552a;
                        C10362a0 c10362a0M37551x0 = c10649sM36984F0.m37551x0(str2, str5);
                        if (c10362a0M37551x0 == null) {
                            c10384b6 = c10384b6M37508L0;
                            c10433e7 = c10433e74;
                            c9572v6 = c9572v6M35949h0;
                            c10472ge2 = c10472ge5;
                            obj = null;
                            str = str4;
                            bundle = bundle2;
                            c10362a0M36682a = new C10362a0(str2, str5, 0L, 0L, 0L, zzbgVar.f32555d, 0L, null, null, null, null);
                            j11 = 0;
                            c9505r6 = c9505r6M35620J;
                        } else {
                            c10472ge2 = c10472ge5;
                            c10384b6 = c10384b6M37508L0;
                            c10433e7 = c10433e74;
                            c9572v6 = c9572v6M35949h0;
                            bundle = bundle2;
                            str = str4;
                            obj = null;
                            c9505r6 = c9505r6M35620J;
                            long j12 = c10362a0M37551x0.f31401f;
                            c10362a0M36682a = c10362a0M37551x0.m36682a(zzbgVar.f32555d);
                            j11 = j12;
                        }
                        C10362a0 c10362a0 = c10362a0M36682a;
                        c10472ge4.m36984F0().m37553y0(c10362a0);
                        C10433e7 c10433e75 = c10676taM36991J0.f31753a;
                        long j13 = zzbgVar.f32555d;
                        C10384b6 c10384b62 = c10384b6;
                        C9572v6 c9572v62 = c9572v6;
                        C10472ge c10472ge6 = c10472ge2;
                        try {
                            C10760z c10760z = new C10760z(c10433e75, str, str2, str5, j13, j11, bundle);
                            C9369j6 c9369j6M35084M = C9386k6.m35084M();
                            c9369j6M35084M.m35049J(c10760z.f32508d);
                            c9369j6M35084M.m35046G(c10760z.f32506b);
                            c9369j6M35084M.m35051L(c10760z.f32509e);
                            zzbe zzbeVar = c10760z.f32510f;
                            C10378b0 c10378b0 = new C10378b0(zzbeVar);
                            while (c10378b0.hasNext()) {
                                String next = c10378b0.next();
                                C9437n6 c9437n6M35295O = C9454o6.m35295O();
                                c9437n6M35295O.m35224w(next);
                                Object objM37707i = zzbeVar.m37707i(next);
                                if (objM37707i != null) {
                                    c10472ge4.m36993K0().m37233H(c9437n6M35295O, objM37707i);
                                    c9369j6M35084M.m35041B(c9437n6M35295O);
                                }
                            }
                            c9572v62.m35786V0(c9369j6M35084M);
                            C9604x6 c9604x6M36240C = C9636z6.m36240C();
                            C9403l6 c9403l6M35162C = C9420m6.m35162C();
                            c9403l6M35162C.m35136w(c10362a0.f31398c);
                            c9403l6M35162C.m35135v(str5);
                            c9604x6M36240C.m36149v(c9403l6M35162C);
                            c9572v62.m35753E0(c9604x6M36240C);
                            c9572v62.m35828t0(c10472ge4.m36989I0().m36861m(c10384b62.m36811o0(), Collections.EMPTY_LIST, c9572v62.m35795a1(), Long.valueOf(c9369j6M35084M.m35048I()), Long.valueOf(c9369j6M35084M.m35048I()), false));
                            if (c9369j6M35084M.m35047H()) {
                                c9572v62.m35816l1(c9369j6M35084M.m35048I());
                                c9572v62.m35820n1(c9369j6M35084M.m35048I());
                            }
                            long jM36747B0 = c10384b62.m36747B0();
                            if (jM36747B0 != 0) {
                                c9572v62.m35830v(jM36747B0);
                            }
                            long jM36833z0 = c10384b62.m36833z0();
                            if (jM36833z0 != 0) {
                                c9572v62.m35822o1(jM36833z0);
                            } else if (jM36747B0 != 0) {
                                c9572v62.m35822o1(jM36747B0);
                            }
                            String strM36821t0 = c10384b62.m36821t0();
                            C9530se.m35584a();
                            if (c10433e7.m36904w().m37142H(str2, AbstractC10734x4.f32347N0) && strM36821t0 != null) {
                                c9572v62.m35763J0(strM36821t0);
                            }
                            c10384b62.m36804l();
                            c9572v62.m35783U((int) c10384b62.m36794g());
                            c10433e7.m36904w().m37135A();
                            c9572v62.m35762J(130000L);
                            c9572v62.m35810i1(c10433e7.mo36891e().currentTimeMillis());
                            c9572v62.m35827s0(true);
                            c10472ge6.m37052x(c9572v62.m35754F(), c9572v62);
                            c9505r6.m35532z(c9572v62);
                            c10384b62.m36745A0(c9572v62.m35814k1());
                            c10384b62.m36749C0(c9572v62.m35818m1());
                            c10472ge4.m36984F0().m37510M0(c10384b62, false, false);
                            c10472ge4.m36984F0().m37545u0();
                            c10472ge4.m36984F0().m37547v0();
                            try {
                                return c10472ge4.m36993K0().m37244V(((C9556u6) c9505r6.m35209r()).m35036b());
                            } catch (IOException e12) {
                                c10676taM36991J0.f31753a.mo36887a().m37580o().m37558c("Data loss. Failed to bundle and serialize. appId", C10687u5.m37575x(str2), e12);
                                return obj;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            c10676ta = c10676taM36991J0;
                            c10676ta.f31991b.m36984F0().m37547v0();
                            throw th;
                        }
                    } catch (SecurityException e13) {
                        c10676ta = c10676taM36991J0;
                        try {
                            c10676ta.f31753a.mo36887a().m37587v().m37557b("app instance id encryption failed", e13.getMessage());
                            bArr = new byte[0];
                            c10472ge = c10676ta.f31991b;
                            c10472ge.m36984F0().m37547v0();
                            return bArr;
                        } catch (Throwable th3) {
                            th = th3;
                            c10676ta.f31991b.m36984F0().m37547v0();
                            throw th;
                        }
                    }
                }
                c10676taM36991J0.f31753a.mo36887a().m37587v().m37557b("Log and bundle disabled. package_name", str2);
                bArr2 = new byte[0];
            }
            c10472ge3.m36984F0().m37547v0();
            return bArr2;
        } catch (Throwable th4) {
            th = th4;
            c10676ta = c10676taM36991J0;
            c10676ta.f31991b.m36984F0().m37547v0();
            throw th;
        }
    }
}
