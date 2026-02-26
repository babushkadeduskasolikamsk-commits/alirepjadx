package com.google.android.gms.measurement.internal;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.aliexpress.aer.delivery.address.domain.model.AddressConverterKt;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.internal.measurement.C9227b;
import com.google.android.gms.internal.measurement.C9232b4;
import com.google.android.gms.internal.measurement.C9235b7;
import com.google.android.gms.internal.measurement.C9255ca;
import com.google.android.gms.internal.measurement.C9266d4;
import com.google.android.gms.internal.measurement.C9268d6;
import com.google.android.gms.internal.measurement.C9269d7;
import com.google.android.gms.internal.measurement.C9319g6;
import com.google.android.gms.internal.measurement.C9334h4;
import com.google.android.gms.internal.measurement.C9353i6;
import com.google.android.gms.internal.measurement.C9369j6;
import com.google.android.gms.internal.measurement.C9377je;
import com.google.android.gms.internal.measurement.C9386k6;
import com.google.android.gms.internal.measurement.C9387k7;
import com.google.android.gms.internal.measurement.C9404l7;
import com.google.android.gms.internal.measurement.C9421m7;
import com.google.android.gms.internal.measurement.C9437n6;
import com.google.android.gms.internal.measurement.C9454o6;
import com.google.android.gms.internal.measurement.C9521s5;
import com.google.android.gms.internal.measurement.C9530se;
import com.google.android.gms.internal.measurement.C9556u6;
import com.google.android.gms.internal.measurement.C9569v3;
import com.google.android.gms.internal.measurement.C9572v6;
import com.google.android.gms.internal.measurement.C9587w5;
import com.google.android.gms.internal.measurement.C9588w6;
import com.google.android.gms.internal.measurement.C9601x3;
import com.google.android.gms.internal.measurement.C9619y5;
import com.google.android.gms.internal.measurement.InterfaceC9391kb;
import com.taobao.accs.common.Constants;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import com.taobao.wireless.security.sdk.indiekit.IndieKitDefine;
import d00.AbstractC13910m;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.zip.GZIPOutputStream;
import org.android.agoo.common.Config;

/* renamed from: com.google.android.gms.measurement.internal.le */
/* loaded from: classes5.dex */
public final class C10552le extends AbstractC10647rd {
    public C10552le(C10472ge c10472ge) {
        super(c10472ge);
    }

    /* renamed from: A */
    public static final String m37210A(boolean z11, boolean z12, boolean z13) {
        StringBuilder sb2 = new StringBuilder();
        if (z11) {
            sb2.append("Dynamic ");
        }
        if (z12) {
            sb2.append("Sequence ");
        }
        if (z13) {
            sb2.append("Session-Scoped ");
        }
        return sb2.toString();
    }

    /* renamed from: B */
    public static final Object m37211B(C9454o6 c9454o6) {
        if (c9454o6.m35299E()) {
            return c9454o6.m35300F();
        }
        if (c9454o6.m35301G()) {
            return Long.valueOf(c9454o6.m35302H());
        }
        if (c9454o6.m35305K()) {
            return Double.valueOf(c9454o6.m35306L());
        }
        if (c9454o6.m35308N() > 0) {
            return m37221Y(c9454o6.m35307M());
        }
        return null;
    }

    /* renamed from: C */
    public static final void m37212C(Uri.Builder builder, String[] strArr, Bundle bundle, Set set) {
        for (String str : strArr) {
            String[] strArrSplit = str.split(",");
            String str2 = strArrSplit[0];
            String str3 = strArrSplit[strArrSplit.length - 1];
            String string = bundle.getString(str2);
            if (string != null) {
                m37231z(builder, str3, string, set);
            }
        }
    }

    /* renamed from: D */
    public static final void m37213D(StringBuilder sb2, int i11, String str, C9235b7 c9235b7) {
        if (c9235b7 == null) {
            return;
        }
        m37230y(sb2, 3);
        sb2.append(str);
        sb2.append(" {\n");
        if (c9235b7.m34770F() != 0) {
            m37230y(sb2, 4);
            sb2.append("results: ");
            int i12 = 0;
            for (Long l11 : c9235b7.m34769E()) {
                int i13 = i12 + 1;
                if (i12 != 0) {
                    sb2.append(AVFSCacheConstants.COMMA_SEP);
                }
                sb2.append(l11);
                i12 = i13;
            }
            sb2.append('\n');
        }
        if (c9235b7.m34768D() != 0) {
            m37230y(sb2, 4);
            sb2.append("status: ");
            int i14 = 0;
            for (Long l12 : c9235b7.m34767C()) {
                int i15 = i14 + 1;
                if (i14 != 0) {
                    sb2.append(AVFSCacheConstants.COMMA_SEP);
                }
                sb2.append(l12);
                i14 = i15;
            }
            sb2.append('\n');
        }
        if (c9235b7.m34772H() != 0) {
            m37230y(sb2, 4);
            sb2.append("dynamic_filter_timestamps: {");
            int i16 = 0;
            for (C9353i6 c9353i6 : c9235b7.m34771G()) {
                int i17 = i16 + 1;
                if (i16 != 0) {
                    sb2.append(AVFSCacheConstants.COMMA_SEP);
                }
                sb2.append(c9353i6.m35024C() ? Integer.valueOf(c9353i6.m35025D()) : null);
                sb2.append(StringUtils.PROCESS_POSTFIX_DELIMITER);
                sb2.append(c9353i6.m35026E() ? Long.valueOf(c9353i6.m35027F()) : null);
                i16 = i17;
            }
            sb2.append("}\n");
        }
        if (c9235b7.m34774J() != 0) {
            m37230y(sb2, 4);
            sb2.append("sequence_filter_timestamps: {");
            int i18 = 0;
            for (C9269d7 c9269d7 : c9235b7.m34773I()) {
                int i19 = i18 + 1;
                if (i18 != 0) {
                    sb2.append(AVFSCacheConstants.COMMA_SEP);
                }
                sb2.append(c9269d7.m34862C() ? Integer.valueOf(c9269d7.m34863D()) : null);
                sb2.append(": [");
                Iterator it = c9269d7.m34864E().iterator();
                int i21 = 0;
                while (it.hasNext()) {
                    long jLongValue = ((Long) it.next()).longValue();
                    int i22 = i21 + 1;
                    if (i21 != 0) {
                        sb2.append(AVFSCacheConstants.COMMA_SEP);
                    }
                    sb2.append(jLongValue);
                    i21 = i22;
                }
                sb2.append("]");
                i18 = i19;
            }
            sb2.append("}\n");
        }
        m37230y(sb2, 3);
        sb2.append("}\n");
    }

    /* renamed from: E */
    public static final void m37214E(StringBuilder sb2, int i11, String str, Object obj) {
        if (obj == null) {
            return;
        }
        m37230y(sb2, i11 + 1);
        sb2.append(str);
        sb2.append(": ");
        sb2.append(obj);
        sb2.append('\n');
    }

    /* renamed from: F */
    public static final void m37215F(StringBuilder sb2, int i11, String str, C9232b4 c9232b4) {
        if (c9232b4 == null) {
            return;
        }
        m37230y(sb2, i11);
        sb2.append(str);
        sb2.append(" {\n");
        if (c9232b4.m34745C()) {
            int iM34754N = c9232b4.m34754N();
            m37214E(sb2, i11, "comparison_type", iM34754N != 1 ? iM34754N != 2 ? iM34754N != 3 ? iM34754N != 4 ? "BETWEEN" : "EQUAL" : "GREATER_THAN" : "LESS_THAN" : "UNKNOWN_COMPARISON_TYPE");
        }
        if (c9232b4.m34746D()) {
            m37214E(sb2, i11, "match_as_float", Boolean.valueOf(c9232b4.m34747E()));
        }
        if (c9232b4.m34748F()) {
            m37214E(sb2, i11, "comparison_value", c9232b4.m34749G());
        }
        if (c9232b4.m34750H()) {
            m37214E(sb2, i11, "min_comparison_value", c9232b4.m34751I());
        }
        if (c9232b4.m34752J()) {
            m37214E(sb2, i11, "max_comparison_value", c9232b4.m34753K());
        }
        m37230y(sb2, i11);
        sb2.append("}\n");
    }

    /* renamed from: O */
    public static boolean m37216O(String str) {
        return str != null && str.matches("([+-])?([0-9]+\\.?[0-9]*|[0-9]*\\.?[0-9]+)") && str.length() <= 310;
    }

    /* renamed from: P */
    public static boolean m37217P(List list, int i11) {
        if (i11 < list.size() * 64) {
            return ((1 << (i11 % 64)) & ((Long) list.get(i11 / 64)).longValue()) != 0;
        }
        return false;
    }

    /* renamed from: Q */
    public static List m37218Q(BitSet bitSet) {
        int length = (bitSet.length() + 63) / 64;
        ArrayList arrayList = new ArrayList(length);
        for (int i11 = 0; i11 < length; i11++) {
            long j11 = 0;
            for (int i12 = 0; i12 < 64; i12++) {
                int i13 = (i11 * 64) + i12;
                if (i13 >= bitSet.length()) {
                    break;
                }
                if (bitSet.get(i13)) {
                    j11 |= 1 << i12;
                }
            }
            arrayList.add(Long.valueOf(j11));
        }
        return arrayList;
    }

    /* renamed from: W */
    public static InterfaceC9391kb m37219W(InterfaceC9391kb interfaceC9391kb, byte[] bArr) {
        C9255ca c9255caM34830a = C9255ca.m34830a();
        return c9255caM34830a != null ? interfaceC9391kb.mo34990Y1(bArr, c9255caM34830a) : interfaceC9391kb.mo34993x0(bArr);
    }

    /* renamed from: X */
    public static int m37220X(C9572v6 c9572v6, String str) {
        for (int i11 = 0; i11 < c9572v6.m35797b1(); i11++) {
            if (str.equals(c9572v6.m35799c1(i11).m35170E())) {
                return i11;
            }
        }
        return -1;
    }

    /* renamed from: Y */
    public static Bundle[] m37221Y(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C9454o6 c9454o6 = (C9454o6) it.next();
            if (c9454o6 != null) {
                Bundle bundle = new Bundle();
                for (C9454o6 c9454o62 : c9454o6.m35307M()) {
                    if (c9454o62.m35299E()) {
                        bundle.putString(c9454o62.m35298D(), c9454o62.m35300F());
                    } else if (c9454o62.m35301G()) {
                        bundle.putLong(c9454o62.m35298D(), c9454o62.m35302H());
                    } else if (c9454o62.m35305K()) {
                        bundle.putDouble(c9454o62.m35298D(), c9454o62.m35306L());
                    }
                }
                if (!bundle.isEmpty()) {
                    arrayList.add(bundle);
                }
            }
        }
        return (Bundle[]) arrayList.toArray(new Bundle[arrayList.size()]);
    }

    /* renamed from: o */
    public static final void m37222o(C9369j6 c9369j6, String str, Object obj) {
        List listM35052v = c9369j6.m35052v();
        int i11 = 0;
        while (true) {
            if (i11 >= listM35052v.size()) {
                i11 = -1;
                break;
            } else if (str.equals(((C9454o6) listM35052v.get(i11)).m35298D())) {
                break;
            } else {
                i11++;
            }
        }
        C9437n6 c9437n6M35295O = C9454o6.m35295O();
        c9437n6M35295O.m35224w(str);
        c9437n6M35295O.m35215A(((Long) obj).longValue());
        if (i11 >= 0) {
            c9369j6.m35056z(i11, c9437n6M35295O);
        } else {
            c9369j6.m35041B(c9437n6M35295O);
        }
    }

    /* renamed from: p */
    public static final boolean m37223p(zzbg zzbgVar, zzr zzrVar) {
        AbstractC13910m.m49335l(zzbgVar);
        AbstractC13910m.m49335l(zzrVar);
        return !TextUtils.isEmpty(zzrVar.f32581b);
    }

    /* renamed from: q */
    public static final Bundle m37224q(List list) {
        Bundle bundle = new Bundle();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C9454o6 c9454o6 = (C9454o6) it.next();
            String strM35298D = c9454o6.m35298D();
            if (c9454o6.m35305K()) {
                bundle.putDouble(strM35298D, c9454o6.m35306L());
            } else if (c9454o6.m35303I()) {
                bundle.putFloat(strM35298D, c9454o6.m35304J());
            } else if (c9454o6.m35299E()) {
                bundle.putString(strM35298D, c9454o6.m35300F());
            } else if (c9454o6.m35301G()) {
                bundle.putLong(strM35298D, c9454o6.m35302H());
            }
        }
        return bundle;
    }

    /* renamed from: r */
    public static final C9454o6 m37225r(C9386k6 c9386k6, String str) {
        for (C9454o6 c9454o6 : c9386k6.m35087C()) {
            if (c9454o6.m35298D().equals(str)) {
                return c9454o6;
            }
        }
        return null;
    }

    /* renamed from: s */
    public static final Map m37226s(C9386k6 c9386k6, String... strArr) {
        Object objM37211B;
        HashMap map = new HashMap();
        for (C9454o6 c9454o6 : c9386k6.m35087C()) {
            if (Arrays.asList(strArr).contains(c9454o6.m35298D()) && (objM37211B = m37211B(c9454o6)) != null) {
                map.put(c9454o6.m35298D(), objM37211B);
            }
        }
        return map;
    }

    /* renamed from: t */
    public static final Map m37227t(C9386k6 c9386k6, String str) {
        Object objM37211B;
        HashMap map = new HashMap();
        for (C9454o6 c9454o6 : c9386k6.m35087C()) {
            if (c9454o6.m35298D().startsWith("gad_") && (objM37211B = m37211B(c9454o6)) != null) {
                map.put(c9454o6.m35298D(), objM37211B);
            }
        }
        return map;
    }

    /* renamed from: u */
    public static final Object m37228u(C9386k6 c9386k6, String str) {
        C9454o6 c9454o6M37225r = m37225r(c9386k6, str);
        if (c9454o6M37225r == null) {
            return null;
        }
        return m37211B(c9454o6M37225r);
    }

    /* renamed from: v */
    public static final Object m37229v(C9386k6 c9386k6, String str, Object obj) {
        Object objM37228u = m37228u(c9386k6, str);
        return objM37228u == null ? obj : objM37228u;
    }

    /* renamed from: y */
    public static final void m37230y(StringBuilder sb2, int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            sb2.append("  ");
        }
    }

    /* renamed from: z */
    public static final void m37231z(Uri.Builder builder, String str, String str2, Set set) {
        if (set.contains(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        builder.appendQueryParameter(str, str2);
    }

    /* renamed from: G */
    public final void m37232G(C9404l7 c9404l7, Object obj) {
        AbstractC13910m.m49335l(obj);
        c9404l7.m35143y();
        c9404l7.m35137A();
        c9404l7.m35139C();
        if (obj instanceof String) {
            c9404l7.m35142x((String) obj);
            return;
        }
        if (obj instanceof Long) {
            c9404l7.m35144z(((Long) obj).longValue());
        } else if (obj instanceof Double) {
            c9404l7.m35138B(((Double) obj).doubleValue());
        } else {
            this.f31753a.mo36887a().m37580o().m37557b("Ignoring invalid (type) user attribute value", obj);
        }
    }

    /* renamed from: H */
    public final void m37233H(C9437n6 c9437n6, Object obj) {
        AbstractC13910m.m49335l(obj);
        c9437n6.m35227z();
        c9437n6.m35216B();
        c9437n6.m35218D();
        c9437n6.m35222H();
        if (obj instanceof String) {
            c9437n6.m35226y((String) obj);
            return;
        }
        if (obj instanceof Long) {
            c9437n6.m35215A(((Long) obj).longValue());
            return;
        }
        if (obj instanceof Double) {
            c9437n6.m35217C(((Double) obj).doubleValue());
            return;
        }
        if (!(obj instanceof Bundle[])) {
            this.f31753a.mo36887a().m37580o().m37557b("Ignoring invalid (type) event param value", obj);
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Bundle bundle : (Bundle[]) obj) {
            if (bundle != null) {
                C9437n6 c9437n6M35295O = C9454o6.m35295O();
                for (String str : bundle.keySet()) {
                    C9437n6 c9437n6M35295O2 = C9454o6.m35295O();
                    c9437n6M35295O2.m35224w(str);
                    Object obj2 = bundle.get(str);
                    if (obj2 instanceof Long) {
                        c9437n6M35295O2.m35215A(((Long) obj2).longValue());
                    } else if (obj2 instanceof String) {
                        c9437n6M35295O2.m35226y((String) obj2);
                    } else if (obj2 instanceof Double) {
                        c9437n6M35295O2.m35217C(((Double) obj2).doubleValue());
                    }
                    c9437n6M35295O.m35220F(c9437n6M35295O2);
                }
                if (c9437n6M35295O.m35219E() > 0) {
                    arrayList.add((C9454o6) c9437n6M35295O.m35209r());
                }
            }
        }
        c9437n6.m35221G(arrayList);
    }

    /* renamed from: I */
    public final zzog m37234I(String str, C9572v6 c9572v6, C9369j6 c9369j6, String str2) {
        int iIndexOf;
        C9377je.m35061a();
        C10433e7 c10433e7 = this.f31753a;
        if (!c10433e7.m36904w().m37142H(str, AbstractC10734x4.f32353Q0)) {
            return null;
        }
        long jCurrentTimeMillis = c10433e7.mo36891e().currentTimeMillis();
        Set setM37170a = AbstractC10536ke.m37170a(c10433e7.m36904w().m37137C(str, AbstractC10734x4.f32426v0).split(","));
        C10472ge c10472ge = this.f31991b;
        C10679td c10679tdM36979C0 = c10472ge.m36979C0();
        String strM37632x = c10679tdM36979C0.f31991b.m36981D0().m37632x(str);
        Uri.Builder builder = new Uri.Builder();
        C10433e7 c10433e72 = c10679tdM36979C0.f31753a;
        builder.scheme(c10433e72.m36904w().m37137C(str, AbstractC10734x4.f32412o0));
        if (TextUtils.isEmpty(strM37632x)) {
            builder.authority(c10433e72.m36904w().m37137C(str, AbstractC10734x4.f32414p0));
        } else {
            String strM37137C = c10433e72.m36904w().m37137C(str, AbstractC10734x4.f32414p0);
            StringBuilder sb2 = new StringBuilder(String.valueOf(strM37632x).length() + 1 + String.valueOf(strM37137C).length());
            sb2.append(strM37632x);
            sb2.append(".");
            sb2.append(strM37137C);
            builder.authority(sb2.toString());
        }
        builder.path(c10433e72.m36904w().m37137C(str, AbstractC10734x4.f32416q0));
        m37231z(builder, "gmp_app_id", c9572v6.m35825q0(), setM37170a);
        c10433e7.m36904w().m37135A();
        m37231z(builder, "gmp_version", String.valueOf(130000L), setM37170a);
        String strM35776Q = c9572v6.m35776Q();
        C10521k c10521kM36904w = c10433e7.m36904w();
        C10718w4 c10718w4 = AbstractC10734x4.f32359T0;
        if (c10521kM36904w.m37142H(str, c10718w4) && c10472ge.m36981D0().m37616N(str)) {
            strM35776Q = "";
        }
        m37231z(builder, "app_instance_id", strM35776Q, setM37170a);
        m37231z(builder, "rdid", c9572v6.m35764K(), setM37170a);
        m37231z(builder, "bundle_id", c9572v6.m35754F(), setM37170a);
        String strM35045F = c9369j6.m35045F();
        String strM37250a = AbstractC10562m8.m37250a(strM35045F);
        if (true != TextUtils.isEmpty(strM37250a)) {
            strM35045F = strM37250a;
        }
        m37231z(builder, "app_event_name", strM35045F, setM37170a);
        m37231z(builder, Config.PROPERTY_APP_VERSION, String.valueOf(c9572v6.m35833w0()), setM37170a);
        String strM35835y = c9572v6.m35835y();
        if (c10433e7.m36904w().m37142H(str, c10718w4) && c10472ge.m36981D0().m37613K(str) && !TextUtils.isEmpty(strM35835y) && (iIndexOf = strM35835y.indexOf(".")) != -1) {
            strM35835y = strM35835y.substring(0, iIndexOf);
        }
        m37231z(builder, CommonUrlParts.OS_VERSION, strM35835y, setM37170a);
        m37231z(builder, IndieKitDefine.SG_KEY_INDIE_KIT_TIMESTAMP, String.valueOf(c9369j6.m35048I()), setM37170a);
        if (c9572v6.m35770N()) {
            m37231z(builder, AddressConverterKt.EXTRA_LATITUDE, "1", setM37170a);
        }
        m37231z(builder, "privacy_sandbox_version", String.valueOf(c9572v6.m35798c0()), setM37170a);
        m37231z(builder, "trigger_uri_source", "1", setM37170a);
        m37231z(builder, "trigger_uri_timestamp", String.valueOf(jCurrentTimeMillis), setM37170a);
        m37231z(builder, "request_uuid", str2, setM37170a);
        List<C9454o6> listM35052v = c9369j6.m35052v();
        Bundle bundle = new Bundle();
        for (C9454o6 c9454o6 : listM35052v) {
            String strM35298D = c9454o6.m35298D();
            if (c9454o6.m35305K()) {
                bundle.putString(strM35298D, String.valueOf(c9454o6.m35306L()));
            } else if (c9454o6.m35303I()) {
                bundle.putString(strM35298D, String.valueOf(c9454o6.m35304J()));
            } else if (c9454o6.m35299E()) {
                bundle.putString(strM35298D, c9454o6.m35300F());
            } else if (c9454o6.m35301G()) {
                bundle.putString(strM35298D, String.valueOf(c9454o6.m35302H()));
            }
        }
        m37212C(builder, c10433e7.m36904w().m37137C(str, AbstractC10734x4.f32424u0).split("\\|"), bundle, setM37170a);
        List<C9421m7> listM35795a1 = c9572v6.m35795a1();
        Bundle bundle2 = new Bundle();
        for (C9421m7 c9421m7 : listM35795a1) {
            String strM35170E = c9421m7.m35170E();
            if (c9421m7.m35177L()) {
                bundle2.putString(strM35170E, String.valueOf(c9421m7.m35178M()));
            } else if (c9421m7.m35175J()) {
                bundle2.putString(strM35170E, String.valueOf(c9421m7.m35176K()));
            } else if (c9421m7.m35171F()) {
                bundle2.putString(strM35170E, c9421m7.m35172G());
            } else if (c9421m7.m35173H()) {
                bundle2.putString(strM35170E, String.valueOf(c9421m7.m35174I()));
            }
        }
        m37212C(builder, c10433e7.m36904w().m37137C(str, AbstractC10734x4.f32422t0).split("\\|"), bundle2, setM37170a);
        m37231z(builder, "dma", true != c9572v6.m35791Y() ? "0" : "1", setM37170a);
        if (!c9572v6.m35794a0().isEmpty()) {
            m37231z(builder, "dma_cps", c9572v6.m35794a0(), setM37170a);
        }
        if (c9572v6.m35807h0()) {
            C9521s5 c9521s5M35809i0 = c9572v6.m35809i0();
            if (!c9521s5M35809i0.m35559N().isEmpty()) {
                m37231z(builder, "dl_gclid", c9521s5M35809i0.m35559N(), setM37170a);
            }
            if (!c9521s5M35809i0.m35561P().isEmpty()) {
                m37231z(builder, "dl_gbraid", c9521s5M35809i0.m35561P(), setM37170a);
            }
            if (!c9521s5M35809i0.m35563R().isEmpty()) {
                m37231z(builder, "dl_gs", c9521s5M35809i0.m35563R(), setM37170a);
            }
            if (c9521s5M35809i0.m35565T() > 0) {
                m37231z(builder, "dl_ss_ts", String.valueOf(c9521s5M35809i0.m35565T()), setM37170a);
            }
            if (!c9521s5M35809i0.m35567V().isEmpty()) {
                m37231z(builder, "mr_gclid", c9521s5M35809i0.m35567V(), setM37170a);
            }
            if (!c9521s5M35809i0.m35569X().isEmpty()) {
                m37231z(builder, "mr_gbraid", c9521s5M35809i0.m35569X(), setM37170a);
            }
            if (!c9521s5M35809i0.m35571Z().isEmpty()) {
                m37231z(builder, "mr_gs", c9521s5M35809i0.m35571Z(), setM37170a);
            }
            if (c9521s5M35809i0.m35573b0() > 0) {
                m37231z(builder, "mr_click_ts", String.valueOf(c9521s5M35809i0.m35573b0()), setM37170a);
            }
        }
        return new zzog(builder.build().toString(), jCurrentTimeMillis, 1);
    }

    /* renamed from: J */
    public final C9386k6 m37235J(C10760z c10760z) {
        C9369j6 c9369j6M35084M = C9386k6.m35084M();
        c9369j6M35084M.m35051L(c10760z.f32509e);
        zzbe zzbeVar = c10760z.f32510f;
        C10378b0 c10378b0 = new C10378b0(zzbeVar);
        while (c10378b0.hasNext()) {
            String next = c10378b0.next();
            C9437n6 c9437n6M35295O = C9454o6.m35295O();
            c9437n6M35295O.m35224w(next);
            Object objM37707i = zzbeVar.m37707i(next);
            AbstractC13910m.m49335l(objM37707i);
            m37233H(c9437n6M35295O, objM37707i);
            c9369j6M35084M.m35041B(c9437n6M35295O);
        }
        String str = c10760z.f32507c;
        if (!TextUtils.isEmpty(str) && zzbeVar.m37707i("_o") == null) {
            C9437n6 c9437n6M35295O2 = C9454o6.m35295O();
            c9437n6M35295O2.m35224w("_o");
            c9437n6M35295O2.m35226y(str);
            c9369j6M35084M.m35040A((C9454o6) c9437n6M35295O2.m35209r());
        }
        return (C9386k6) c9369j6M35084M.m35209r();
    }

    /* renamed from: K */
    public final String m37236K(C9556u6 c9556u6) {
        C9587w5 c9587w5M36026X0;
        if (c9556u6 == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("\nbatch {\n");
        if (c9556u6.m35628H()) {
            m37214E(sb2, 0, "upload_subdomain", c9556u6.m35629I());
        }
        if (c9556u6.m35626F()) {
            m37214E(sb2, 0, "sgtm_join_id", c9556u6.m35627G());
        }
        for (C9588w6 c9588w6 : c9556u6.m35623C()) {
            if (c9588w6 != null) {
                m37230y(sb2, 1);
                sb2.append("bundle {\n");
                if (c9588w6.m36039c0()) {
                    m37214E(sb2, 1, CommonUrlParts.PROTOCOL_VERSION, Integer.valueOf(c9588w6.m36046e1()));
                }
                C9530se.m35584a();
                C10433e7 c10433e7 = this.f31753a;
                if (c10433e7.m36904w().m37142H(c9588w6.m35957C(), AbstractC10734x4.f32347N0) && c9588w6.m35987K0()) {
                    m37214E(sb2, 1, "session_stitching_token", c9588w6.m35990L0());
                }
                m37214E(sb2, 1, "platform", c9588w6.m35954A2());
                if (c9588w6.m35965E()) {
                    m37214E(sb2, 1, "gmp_version", Long.valueOf(c9588w6.m35969F()));
                }
                if (c9588w6.m35973G()) {
                    m37214E(sb2, 1, "uploading_gmp_version", Long.valueOf(c9588w6.m35977H()));
                }
                if (c9588w6.m35974G0()) {
                    m37214E(sb2, 1, "dynamite_version", Long.valueOf(c9588w6.m35978H0()));
                }
                if (c9588w6.m36028Y()) {
                    m37214E(sb2, 1, "config_version", Long.valueOf(c9588w6.m36030Z()));
                }
                m37214E(sb2, 1, "gmp_app_id", c9588w6.m36007R());
                m37214E(sb2, 1, CommonUrlParts.APP_ID, c9588w6.m35957C());
                m37214E(sb2, 1, Config.PROPERTY_APP_VERSION, c9588w6.m35961D());
                if (c9588w6.m36022W()) {
                    m37214E(sb2, 1, "app_version_major", Integer.valueOf(c9588w6.m36025X()));
                }
                m37214E(sb2, 1, "firebase_instance_id", c9588w6.m36019V());
                if (c9588w6.m35992M()) {
                    m37214E(sb2, 1, "dev_cert_hash", Long.valueOf(c9588w6.m35995N()));
                }
                m37214E(sb2, 1, "app_store", c9588w6.m35976G2());
                if (c9588w6.m36080q2()) {
                    m37214E(sb2, 1, "upload_timestamp_millis", Long.valueOf(c9588w6.m36083r2()));
                }
                if (c9588w6.m36086s2()) {
                    m37214E(sb2, 1, "start_timestamp_millis", Long.valueOf(c9588w6.m36089t2()));
                }
                if (c9588w6.m36092u2()) {
                    m37214E(sb2, 1, "end_timestamp_millis", Long.valueOf(c9588w6.m36095v2()));
                }
                if (c9588w6.m36098w2()) {
                    m37214E(sb2, 1, "previous_bundle_start_timestamp_millis", Long.valueOf(c9588w6.m36100x2()));
                }
                if (c9588w6.m36103y2()) {
                    m37214E(sb2, 1, "previous_bundle_end_timestamp_millis", Long.valueOf(c9588w6.m36106z2()));
                }
                m37214E(sb2, 1, "app_instance_id", c9588w6.m35989L());
                m37214E(sb2, 1, "resettable_device_id", c9588w6.m35980I());
                m37214E(sb2, 1, "ds_id", c9588w6.m36036b0());
                if (c9588w6.m35983J()) {
                    m37214E(sb2, 1, "limited_ad_tracking", Boolean.valueOf(c9588w6.m35986K()));
                }
                m37214E(sb2, 1, CommonUrlParts.OS_VERSION, c9588w6.m35956B2());
                m37214E(sb2, 1, "device_model", c9588w6.m35960C2());
                m37214E(sb2, 1, "user_default_language", c9588w6.m35964D2());
                if (c9588w6.m35968E2()) {
                    m37214E(sb2, 1, "time_zone_offset_minutes", Integer.valueOf(c9588w6.m35972F2()));
                }
                if (c9588w6.m35998O()) {
                    m37214E(sb2, 1, "bundle_sequential_index", Integer.valueOf(c9588w6.m36001P()));
                }
                if (c9588w6.m36029Y0()) {
                    m37214E(sb2, 1, "delivery_index", Integer.valueOf(c9588w6.m36031Z0()));
                }
                if (c9588w6.m36010S()) {
                    m37214E(sb2, 1, "service_upload", Boolean.valueOf(c9588w6.m36013T()));
                }
                m37214E(sb2, 1, "health_monitor", c9588w6.m36004Q());
                if (c9588w6.m35966E0()) {
                    m37214E(sb2, 1, "retry_counter", Integer.valueOf(c9588w6.m35970F0()));
                }
                if (c9588w6.m35981I0()) {
                    m37214E(sb2, 1, "consent_signals", c9588w6.m35984J0());
                }
                if (c9588w6.m36008R0()) {
                    m37214E(sb2, 1, "is_dma_region", Boolean.valueOf(c9588w6.m36011S0()));
                }
                if (c9588w6.m36014T0()) {
                    m37214E(sb2, 1, "core_platform_services", c9588w6.m36017U0());
                }
                if (c9588w6.m36002P0()) {
                    m37214E(sb2, 1, "consent_diagnostics", c9588w6.m36005Q0());
                }
                if (c9588w6.m35993M0()) {
                    m37214E(sb2, 1, "target_os_version", Long.valueOf(c9588w6.m35996N0()));
                }
                C9377je.m35061a();
                if (c10433e7.m36904w().m37142H(c9588w6.m35957C(), AbstractC10734x4.f32353Q0)) {
                    m37214E(sb2, 1, "ad_services_version", Integer.valueOf(c9588w6.m36020V0()));
                    if (c9588w6.m36023W0() && (c9587w5M36026X0 = c9588w6.m36026X0()) != null) {
                        m37230y(sb2, 2);
                        sb2.append("attribution_eligibility_status {\n");
                        m37214E(sb2, 2, "eligible", Boolean.valueOf(c9587w5M36026X0.m35935C()));
                        m37214E(sb2, 2, "no_access_adservices_attribution_permission", Boolean.valueOf(c9587w5M36026X0.m35936D()));
                        m37214E(sb2, 2, "pre_r", Boolean.valueOf(c9587w5M36026X0.m35937E()));
                        m37214E(sb2, 2, "r_extensions_too_old", Boolean.valueOf(c9587w5M36026X0.m35938F()));
                        m37214E(sb2, 2, "adservices_extension_too_old", Boolean.valueOf(c9587w5M36026X0.m35939G()));
                        m37214E(sb2, 2, "ad_storage_not_allowed", Boolean.valueOf(c9587w5M36026X0.m35940H()));
                        m37214E(sb2, 2, "measurement_manager_disabled", Boolean.valueOf(c9587w5M36026X0.m35941I()));
                        m37230y(sb2, 2);
                        sb2.append("}\n");
                    }
                }
                if (c9588w6.m36034a1()) {
                    C9521s5 c9521s5M36037b1 = c9588w6.m36037b1();
                    m37230y(sb2, 2);
                    sb2.append("ad_campaign_info {\n");
                    if (c9521s5M36037b1.m35558M()) {
                        m37214E(sb2, 2, "deep_link_gclid", c9521s5M36037b1.m35559N());
                    }
                    if (c9521s5M36037b1.m35560O()) {
                        m37214E(sb2, 2, "deep_link_gbraid", c9521s5M36037b1.m35561P());
                    }
                    if (c9521s5M36037b1.m35562Q()) {
                        m37214E(sb2, 2, "deep_link_gad_source", c9521s5M36037b1.m35563R());
                    }
                    if (c9521s5M36037b1.m35564S()) {
                        m37214E(sb2, 2, "deep_link_session_millis", Long.valueOf(c9521s5M36037b1.m35565T()));
                    }
                    if (c9521s5M36037b1.m35566U()) {
                        m37214E(sb2, 2, "market_referrer_gclid", c9521s5M36037b1.m35567V());
                    }
                    if (c9521s5M36037b1.m35568W()) {
                        m37214E(sb2, 2, "market_referrer_gbraid", c9521s5M36037b1.m35569X());
                    }
                    if (c9521s5M36037b1.m35570Y()) {
                        m37214E(sb2, 2, "market_referrer_gad_source", c9521s5M36037b1.m35571Z());
                    }
                    if (c9521s5M36037b1.m35572a0()) {
                        m37214E(sb2, 2, "market_referrer_click_millis", Long.valueOf(c9521s5M36037b1.m35573b0()));
                    }
                    m37230y(sb2, 2);
                    sb2.append("}\n");
                }
                if (c9588w6.m36042d0()) {
                    m37214E(sb2, 1, "batching_timestamp_millis", Long.valueOf(c9588w6.m36045e0()));
                }
                if (c9588w6.m36040c1()) {
                    C9387k7 c9387k7M36043d1 = c9588w6.m36043d1();
                    m37230y(sb2, 2);
                    sb2.append("sgtm_diagnostics {\n");
                    int iM35110H = c9387k7M36043d1.m35110H();
                    m37214E(sb2, 2, "upload_type", iM35110H != 1 ? iM35110H != 2 ? iM35110H != 3 ? iM35110H != 4 ? "SDK_SERVICE_UPLOAD" : "PACKAGE_SERVICE_UPLOAD" : "SDK_CLIENT_UPLOAD" : "GA_UPLOAD" : "UPLOAD_TYPE_UNKNOWN");
                    m37214E(sb2, 2, "client_upload_eligibility", c9387k7M36043d1.m35108C().name());
                    int iM35111I = c9387k7M36043d1.m35111I();
                    m37214E(sb2, 2, "service_upload_eligibility", iM35111I != 1 ? iM35111I != 2 ? iM35111I != 3 ? iM35111I != 4 ? iM35111I != 5 ? "NON_PLAY_MISSING_SGTM_SERVER_URL" : "MISSING_SGTM_PROXY_INFO" : "MISSING_SGTM_SETTINGS" : "NOT_IN_ROLLOUT" : "SERVICE_UPLOAD_ELIGIBLE" : "SERVICE_UPLOAD_ELIGIBILITY_UNKNOWN");
                    m37230y(sb2, 2);
                    sb2.append("}\n");
                }
                if (c9588w6.m36048f0()) {
                    C9319g6 c9319g6M36051g0 = c9588w6.m36051g0();
                    m37230y(sb2, 2);
                    sb2.append("consent_info_extra {\n");
                    for (C9268d6 c9268d6 : c9319g6M36051g0.m34953C()) {
                        m37230y(sb2, 3);
                        sb2.append("limited_data_modes {\n");
                        int iM34856E = c9268d6.m34856E();
                        m37214E(sb2, 3, "type", iM34856E != 1 ? iM34856E != 2 ? iM34856E != 3 ? iM34856E != 4 ? "AD_PERSONALIZATION" : "AD_USER_DATA" : "ANALYTICS_STORAGE" : "AD_STORAGE" : "CONSENT_TYPE_UNSPECIFIED");
                        int iM34857F = c9268d6.m34857F();
                        m37214E(sb2, 3, Constants.KEY_MODE, iM34857F != 1 ? iM34857F != 2 ? "NO_DATA_MODE" : "LIMITED_MODE" : "NOT_LIMITED");
                        m37230y(sb2, 3);
                        sb2.append("}\n");
                    }
                    m37230y(sb2, 2);
                    sb2.append("}\n");
                }
                List<C9421m7> listM36071n2 = c9588w6.m36071n2();
                if (listM36071n2 != null) {
                    for (C9421m7 c9421m7 : listM36071n2) {
                        if (c9421m7 != null) {
                            m37230y(sb2, 2);
                            sb2.append("user_property {\n");
                            m37214E(sb2, 2, "set_timestamp_millis", c9421m7.m35168C() ? Long.valueOf(c9421m7.m35169D()) : null);
                            m37214E(sb2, 2, "name", c10433e7.m36875D().m37263c(c9421m7.m35170E()));
                            m37214E(sb2, 2, "string_value", c9421m7.m35172G());
                            m37214E(sb2, 2, "int_value", c9421m7.m35173H() ? Long.valueOf(c9421m7.m35174I()) : null);
                            m37214E(sb2, 2, "double_value", c9421m7.m35177L() ? Double.valueOf(c9421m7.m35178M()) : null);
                            m37230y(sb2, 2);
                            sb2.append("}\n");
                        }
                    }
                }
                List<C9619y5> listM36016U = c9588w6.m36016U();
                if (listM36016U != null) {
                    for (C9619y5 c9619y5 : listM36016U) {
                        if (c9619y5 != null) {
                            m37230y(sb2, 2);
                            sb2.append("audience_membership {\n");
                            if (c9619y5.m36175C()) {
                                m37214E(sb2, 2, "audience_id", Integer.valueOf(c9619y5.m36176D()));
                            }
                            if (c9619y5.m36180H()) {
                                m37214E(sb2, 2, "new_audience", Boolean.valueOf(c9619y5.m36181I()));
                            }
                            m37213D(sb2, 2, "current_data", c9619y5.m36177E());
                            if (c9619y5.m36178F()) {
                                m37213D(sb2, 2, "previous_data", c9619y5.m36179G());
                            }
                            m37230y(sb2, 2);
                            sb2.append("}\n");
                        }
                    }
                }
                List<C9386k6> listM36055h2 = c9588w6.m36055h2();
                if (listM36055h2 != null) {
                    for (C9386k6 c9386k6 : listM36055h2) {
                        if (c9386k6 != null) {
                            m37230y(sb2, 2);
                            sb2.append("event {\n");
                            m37214E(sb2, 2, "name", c10433e7.m36875D().m37261a(c9386k6.m35090F()));
                            if (c9386k6.m35091G()) {
                                m37214E(sb2, 2, "timestamp_millis", Long.valueOf(c9386k6.m35092H()));
                            }
                            if (c9386k6.m35093I()) {
                                m37214E(sb2, 2, "previous_timestamp_millis", Long.valueOf(c9386k6.m35094J()));
                            }
                            if (c9386k6.m35095K()) {
                                m37214E(sb2, 2, "count", Integer.valueOf(c9386k6.m35096L()));
                            }
                            if (c9386k6.m35088D() != 0) {
                                m37248w(sb2, 2, c9386k6.m35087C());
                            }
                            m37230y(sb2, 2);
                            sb2.append("}\n");
                        }
                    }
                }
                m37230y(sb2, 1);
                sb2.append("}\n");
            }
        }
        sb2.append("} // End-of-batch\n");
        return sb2.toString();
    }

    /* renamed from: L */
    public final String m37237L(C9569v3 c9569v3) {
        if (c9569v3 == null) {
            return "null";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("\nevent_filter {\n");
        if (c9569v3.m35722C()) {
            m37214E(sb2, 0, "filter_id", Integer.valueOf(c9569v3.m35723D()));
        }
        m37214E(sb2, 0, "event_name", this.f31753a.m36875D().m37261a(c9569v3.m35724E()));
        String strM37210A = m37210A(c9569v3.m35730K(), c9569v3.m35731L(), c9569v3.m35733N());
        if (!strM37210A.isEmpty()) {
            m37214E(sb2, 0, "filter_type", strM37210A);
        }
        if (c9569v3.m35728I()) {
            m37215F(sb2, 1, "event_count_filter", c9569v3.m35729J());
        }
        if (c9569v3.m35726G() > 0) {
            sb2.append("  filters {\n");
            Iterator it = c9569v3.m35725F().iterator();
            while (it.hasNext()) {
                m37249x(sb2, 2, (C9601x3) it.next());
            }
        }
        m37230y(sb2, 1);
        sb2.append("}\n}\n");
        return sb2.toString();
    }

    /* renamed from: M */
    public final String m37238M(C9266d4 c9266d4) {
        if (c9266d4 == null) {
            return "null";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("\nproperty_filter {\n");
        if (c9266d4.m34845C()) {
            m37214E(sb2, 0, "filter_id", Integer.valueOf(c9266d4.m34846D()));
        }
        m37214E(sb2, 0, "property_name", this.f31753a.m36875D().m37263c(c9266d4.m34847E()));
        String strM37210A = m37210A(c9266d4.m34849G(), c9266d4.m34850H(), c9266d4.m34852J());
        if (!strM37210A.isEmpty()) {
            m37214E(sb2, 0, "filter_type", strM37210A);
        }
        m37249x(sb2, 1, c9266d4.m34848F());
        sb2.append("}\n");
        return sb2.toString();
    }

    /* renamed from: N */
    public final Parcelable m37239N(byte[] bArr, Parcelable.Creator creator) {
        Parcelable parcelable = null;
        if (bArr == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                parcelObtain.unmarshall(bArr, 0, bArr.length);
                parcelObtain.setDataPosition(0);
                parcelable = (Parcelable) creator.createFromParcel(parcelObtain);
            } catch (SafeParcelReader.ParseException unused) {
                this.f31753a.mo36887a().m37580o().m37556a("Failed to load parcelable from buffer");
            }
            return parcelable;
        } finally {
            parcelObtain.recycle();
        }
    }

    /* renamed from: R */
    public final List m37240R(List list, List list2) {
        int i11;
        ArrayList arrayList = new ArrayList(list);
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            if (num.intValue() < 0) {
                this.f31753a.mo36887a().m37583r().m37557b("Ignoring negative bit index to be cleared", num);
            } else {
                int iIntValue = num.intValue() / 64;
                if (iIntValue >= arrayList.size()) {
                    this.f31753a.mo36887a().m37583r().m37558c("Ignoring bit index greater than bitSet size", num, Integer.valueOf(arrayList.size()));
                } else {
                    arrayList.set(iIntValue, Long.valueOf(((Long) arrayList.get(iIntValue)).longValue() & (~(1 << (num.intValue() % 64)))));
                }
            }
        }
        int size = arrayList.size();
        int size2 = arrayList.size() - 1;
        while (true) {
            int i12 = size2;
            i11 = size;
            size = i12;
            if (size < 0 || ((Long) arrayList.get(size)).longValue() != 0) {
                break;
            }
            size2 = size - 1;
        }
        return arrayList.subList(0, i11);
    }

    /* renamed from: S */
    public final boolean m37241S(long j11, long j12) {
        return j11 == 0 || j12 <= 0 || Math.abs(this.f31753a.mo36891e().currentTimeMillis() - j11) > j12;
    }

    /* renamed from: T */
    public final long m37242T(byte[] bArr) throws NoSuchAlgorithmException {
        AbstractC13910m.m49335l(bArr);
        C10433e7 c10433e7 = this.f31753a;
        c10433e7.m36874C().mo36698h();
        MessageDigest messageDigestM37392C = C10616pe.m37392C();
        if (messageDigestM37392C != null) {
            return C10616pe.m37393D(messageDigestM37392C.digest(bArr));
        }
        c10433e7.mo36887a().m37580o().m37556a("Failed to get MD5");
        return 0L;
    }

    /* renamed from: U */
    public final long m37243U(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        return m37242T(str.getBytes(Charset.forName(com.adjust.sdk.Constants.ENCODING)));
    }

    /* renamed from: V */
    public final byte[] m37244V(byte[] bArr) throws IOException {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
            byteArrayOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e11) {
            this.f31753a.mo36887a().m37580o().m37557b("Failed to gzip content", e11);
            throw e11;
        }
    }

    /* renamed from: Z */
    public final Map m37245Z(Bundle bundle, boolean z11) {
        HashMap map = new HashMap();
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            boolean z12 = obj instanceof Parcelable[];
            if (z12 || (obj instanceof ArrayList) || (obj instanceof Bundle)) {
                if (z11) {
                    ArrayList arrayList = new ArrayList();
                    if (z12) {
                        for (Parcelable parcelable : (Parcelable[]) obj) {
                            if (parcelable instanceof Bundle) {
                                arrayList.add(m37245Z((Bundle) parcelable, false));
                            }
                        }
                    } else if (obj instanceof ArrayList) {
                        ArrayList arrayList2 = (ArrayList) obj;
                        int size = arrayList2.size();
                        for (int i11 = 0; i11 < size; i11++) {
                            Object obj2 = arrayList2.get(i11);
                            if (obj2 instanceof Bundle) {
                                arrayList.add(m37245Z((Bundle) obj2, false));
                            }
                        }
                    } else if (obj instanceof Bundle) {
                        arrayList.add(m37245Z((Bundle) obj, false));
                    }
                    map.put(str, arrayList);
                }
            } else if (obj != null) {
                map.put(str, obj);
            }
        }
        return map;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC10647rd
    /* renamed from: l */
    public final boolean mo36860l() {
        return false;
    }

    /* renamed from: m */
    public final zzbg m37246m(C9227b c9227b) {
        Object obj;
        Bundle bundleM37247n = m37247n(c9227b.m34736f(), true);
        String string = (!bundleM37247n.containsKey("_o") || (obj = bundleM37247n.get("_o")) == null) ? "app" : obj.toString();
        String strM37251b = AbstractC10562m8.m37251b(c9227b.m34732b());
        if (strM37251b == null) {
            strM37251b = c9227b.m34732b();
        }
        return new zzbg(strM37251b, new zzbe(bundleM37247n), string, c9227b.m34731a());
    }

    /* renamed from: n */
    public final Bundle m37247n(Map map, boolean z11) {
        Bundle bundle = new Bundle();
        for (String str : map.keySet()) {
            Object obj = map.get(str);
            if (obj == null) {
                bundle.putString(str, null);
            } else if (obj instanceof Long) {
                bundle.putLong(str, ((Long) obj).longValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Double) obj).doubleValue());
            } else if (!(obj instanceof ArrayList)) {
                bundle.putString(str, obj.toString());
            } else if (z11) {
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                for (int i11 = 0; i11 < size; i11++) {
                    arrayList2.add(m37247n((Map) arrayList.get(i11), false));
                }
                bundle.putParcelableArray(str, (Parcelable[]) arrayList2.toArray(new Parcelable[0]));
            }
        }
        return bundle;
    }

    /* renamed from: w */
    public final void m37248w(StringBuilder sb2, int i11, List list) {
        if (list == null) {
            return;
        }
        int i12 = i11 + 1;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C9454o6 c9454o6 = (C9454o6) it.next();
            if (c9454o6 != null) {
                m37230y(sb2, i12);
                sb2.append("param {\n");
                m37214E(sb2, i12, "name", c9454o6.m35297C() ? this.f31753a.m36875D().m37262b(c9454o6.m35298D()) : null);
                m37214E(sb2, i12, "string_value", c9454o6.m35299E() ? c9454o6.m35300F() : null);
                m37214E(sb2, i12, "int_value", c9454o6.m35301G() ? Long.valueOf(c9454o6.m35302H()) : null);
                m37214E(sb2, i12, "double_value", c9454o6.m35305K() ? Double.valueOf(c9454o6.m35306L()) : null);
                if (c9454o6.m35308N() > 0) {
                    m37248w(sb2, i12, c9454o6.m35307M());
                }
                m37230y(sb2, i12);
                sb2.append("}\n");
            }
        }
    }

    /* renamed from: x */
    public final void m37249x(StringBuilder sb2, int i11, C9601x3 c9601x3) {
        String str;
        if (c9601x3 == null) {
            return;
        }
        m37230y(sb2, i11);
        sb2.append("filter {\n");
        if (c9601x3.m36140G()) {
            m37214E(sb2, i11, "complement", Boolean.valueOf(c9601x3.m36141H()));
        }
        if (c9601x3.m36142I()) {
            m37214E(sb2, i11, "param_name", this.f31753a.m36875D().m37262b(c9601x3.m36143J()));
        }
        if (c9601x3.m36136C()) {
            int i12 = i11 + 1;
            C9334h4 c9334h4M36137D = c9601x3.m36137D();
            if (c9334h4M36137D != null) {
                m37230y(sb2, i12);
                sb2.append("string_filter {\n");
                if (c9334h4M36137D.m34977C()) {
                    switch (c9334h4M36137D.m34984L()) {
                        case 1:
                            str = "UNKNOWN_MATCH_TYPE";
                            break;
                        case 2:
                            str = "REGEXP";
                            break;
                        case 3:
                            str = "BEGINS_WITH";
                            break;
                        case 4:
                            str = "ENDS_WITH";
                            break;
                        case 5:
                            str = "PARTIAL";
                            break;
                        case 6:
                            str = "EXACT";
                            break;
                        default:
                            str = "IN_LIST";
                            break;
                    }
                    m37214E(sb2, i12, "match_type", str);
                }
                if (c9334h4M36137D.m34978D()) {
                    m37214E(sb2, i12, "expression", c9334h4M36137D.m34979E());
                }
                if (c9334h4M36137D.m34980F()) {
                    m37214E(sb2, i12, "case_sensitive", Boolean.valueOf(c9334h4M36137D.m34981G()));
                }
                if (c9334h4M36137D.m34983I() > 0) {
                    m37230y(sb2, i11 + 2);
                    sb2.append("expression_list {\n");
                    for (String str2 : c9334h4M36137D.m34982H()) {
                        m37230y(sb2, i11 + 3);
                        sb2.append(str2);
                        sb2.append("\n");
                    }
                    sb2.append("}\n");
                }
                m37230y(sb2, i12);
                sb2.append("}\n");
            }
        }
        if (c9601x3.m36138E()) {
            m37215F(sb2, i11 + 1, "number_filter", c9601x3.m36139F());
        }
        m37230y(sb2, i11);
        sb2.append("}\n");
    }
}
