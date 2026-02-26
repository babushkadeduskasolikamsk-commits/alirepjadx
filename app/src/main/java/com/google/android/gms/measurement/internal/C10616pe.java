package com.google.android.gms.measurement.internal;

import a00.C0015e;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.content.pm.Signature;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.os.ext.SdkExtensions;
import android.text.TextUtils;
import androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures;
import com.aliexpress.aer.webview.data.pojo.AerWebViewHeaders;
import com.google.android.gms.internal.measurement.InterfaceC9599x1;
import com.google.firebase.messaging.Constants;
import d00.AbstractC13910m;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.io.ByteArrayInputStream;
import java.math.BigInteger;
import java.net.MalformedURLException;
import java.net.URL;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.TreeSet;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import javax.security.auth.x500.X500Principal;
import kotlin.time.DurationKt;
import n00.AbstractC19273g;
import p00.C20001d;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.pe */
/* loaded from: classes5.dex */
public final class C10616pe extends AbstractC10498i8 {

    /* renamed from: i */
    public static final String[] f32048i = {"firebase_", "google_", "ga_"};

    /* renamed from: j */
    public static final String[] f32049j = {"_err"};

    /* renamed from: c */
    public SecureRandom f32050c;

    /* renamed from: d */
    public final AtomicLong f32051d;

    /* renamed from: e */
    public int f32052e;

    /* renamed from: f */
    public MeasurementManagerFutures f32053f;

    /* renamed from: g */
    public Boolean f32054g;

    /* renamed from: h */
    public Integer f32055h;

    public C10616pe(C10433e7 c10433e7) {
        super(c10433e7);
        this.f32055h = null;
        this.f32051d = new AtomicLong(0L);
    }

    /* renamed from: C */
    public static MessageDigest m37392C() throws NoSuchAlgorithmException {
        MessageDigest messageDigest;
        for (int i11 = 0; i11 < 2; i11++) {
            try {
                messageDigest = MessageDigest.getInstance("MD5");
            } catch (NoSuchAlgorithmException unused) {
            }
            if (messageDigest != null) {
                return messageDigest;
            }
        }
        return null;
    }

    /* renamed from: D */
    public static long m37393D(byte[] bArr) {
        AbstractC13910m.m49335l(bArr);
        int length = bArr.length;
        int i11 = 0;
        AbstractC13910m.m49339p(length > 0);
        long j11 = 0;
        for (int i12 = length - 1; i12 >= 0 && i12 >= bArr.length - 8; i12--) {
            j11 += (bArr[i12] & 255) << i11;
            i11 += 8;
        }
        return j11;
    }

    /* renamed from: E */
    public static boolean m37394E(Context context, boolean z11) {
        AbstractC13910m.m49335l(context);
        return Build.VERSION.SDK_INT >= 24 ? m37395F(context, "com.google.android.gms.measurement.AppMeasurementJobService") : m37395F(context, "com.google.android.gms.measurement.AppMeasurementService");
    }

    /* renamed from: F */
    public static boolean m37395F(Context context, String str) {
        ServiceInfo serviceInfo;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null && (serviceInfo = packageManager.getServiceInfo(new ComponentName(context, str), 0)) != null) {
                if (serviceInfo.enabled) {
                    return true;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return false;
    }

    /* renamed from: N */
    public static boolean m37396N(String str) {
        return !TextUtils.isEmpty(str) && str.startsWith("_");
    }

    /* renamed from: O */
    public static boolean m37397O(String str, String[] strArr) {
        AbstractC13910m.m49335l(strArr);
        for (String str2 : strArr) {
            if (Objects.equals(str, str2)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: U */
    public static boolean m37398U(String str) {
        return !f32049j[0].equals(str);
    }

    /* renamed from: h0 */
    public static ArrayList m37399h0(List list) {
        if (list == null) {
            return new ArrayList(0);
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzah zzahVar = (zzah) it.next();
            Bundle bundle = new Bundle();
            bundle.putString(CommonUrlParts.APP_ID, zzahVar.f32539a);
            bundle.putString(AerWebViewHeaders.HEADER_KEY_ORIGIN, zzahVar.f32540b);
            bundle.putLong("creation_timestamp", zzahVar.f32542d);
            bundle.putString("name", zzahVar.f32541c.f32569b);
            AbstractC10530k8.m37167a(bundle, AbstractC13910m.m49335l(zzahVar.f32541c.m37712i()));
            bundle.putBoolean("active", zzahVar.f32543e);
            String str = zzahVar.f32544f;
            if (str != null) {
                bundle.putString("trigger_event_name", str);
            }
            zzbg zzbgVar = zzahVar.f32545g;
            if (zzbgVar != null) {
                bundle.putString("timed_out_event_name", zzbgVar.f32552a);
                zzbe zzbeVar = zzbgVar.f32553b;
                if (zzbeVar != null) {
                    bundle.putBundle("timed_out_event_params", zzbeVar.m37704Q0());
                }
            }
            bundle.putLong("trigger_timeout", zzahVar.f32546h);
            zzbg zzbgVar2 = zzahVar.f32547i;
            if (zzbgVar2 != null) {
                bundle.putString("triggered_event_name", zzbgVar2.f32552a);
                zzbe zzbeVar2 = zzbgVar2.f32553b;
                if (zzbeVar2 != null) {
                    bundle.putBundle("triggered_event_params", zzbeVar2.m37704Q0());
                }
            }
            bundle.putLong("triggered_timestamp", zzahVar.f32541c.f32570c);
            bundle.putLong("time_to_live", zzahVar.f32548j);
            zzbg zzbgVar3 = zzahVar.f32549k;
            if (zzbgVar3 != null) {
                bundle.putString("expired_event_name", zzbgVar3.f32552a);
                zzbe zzbeVar3 = zzbgVar3.f32553b;
                if (zzbeVar3 != null) {
                    bundle.putBundle("expired_event_params", zzbeVar3.m37704Q0());
                }
            }
            arrayList.add(bundle);
        }
        return arrayList;
    }

    /* renamed from: j0 */
    public static boolean m37400j0(Context context) {
        ActivityInfo receiverInfo;
        AbstractC13910m.m49335l(context);
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null && (receiverInfo = packageManager.getReceiverInfo(new ComponentName(context, "com.google.android.gms.measurement.AppMeasurementReceiver"), 0)) != null) {
                if (receiverInfo.enabled) {
                    return true;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return false;
    }

    /* renamed from: k0 */
    public static void m37401k0(C10724wa c10724wa, Bundle bundle, boolean z11) {
        if (bundle != null && c10724wa != null) {
            if (!bundle.containsKey("_sc") || z11) {
                String str = c10724wa.f32289a;
                if (str != null) {
                    bundle.putString("_sn", str);
                } else {
                    bundle.remove("_sn");
                }
                String str2 = c10724wa.f32290b;
                if (str2 != null) {
                    bundle.putString("_sc", str2);
                } else {
                    bundle.remove("_sc");
                }
                bundle.putLong("_si", c10724wa.f32291c);
                return;
            }
            z11 = false;
        }
        if (bundle != null && c10724wa == null && z11) {
            bundle.remove("_sn");
            bundle.remove("_sc");
            bundle.remove("_si");
        }
    }

    /* renamed from: m0 */
    public static final boolean m37402m0(Bundle bundle, int i11) {
        if (bundle == null || bundle.getLong("_err") != 0) {
            return false;
        }
        bundle.putLong("_err", i11);
        return true;
    }

    /* renamed from: r0 */
    public static boolean m37403r0(String str) {
        AbstractC13910m.m49329f(str);
        return str.charAt(0) != '_' || str.equals("_ep");
    }

    /* renamed from: A */
    public final void m37404A(Bundle bundle, String str, Object obj) {
        if (bundle == null) {
            return;
        }
        if (obj instanceof Long) {
            bundle.putLong(str, ((Long) obj).longValue());
            return;
        }
        if (obj instanceof String) {
            bundle.putString(str, String.valueOf(obj));
            return;
        }
        if (obj instanceof Double) {
            bundle.putDouble(str, ((Double) obj).doubleValue());
            return;
        }
        if (obj instanceof Bundle[]) {
            bundle.putParcelableArray(str, (Bundle[]) obj);
        } else if (str != null) {
            String simpleName = obj != null ? obj.getClass().getSimpleName() : null;
            C10433e7 c10433e7 = this.f31753a;
            c10433e7.mo36887a().m37585t().m37558c("Not putting event parameter. Invalid value type. name, type", c10433e7.m36875D().m37262b(str), simpleName);
        }
    }

    /* renamed from: A0 */
    public final int m37405A0(String str) {
        if (!m37449u0("event param", str)) {
            return 3;
        }
        if (!m37451v0("event param", null, null, str)) {
            return 14;
        }
        this.f31753a.m36904w();
        return !m37453w0("event param", 40, str) ? 3 : 0;
    }

    /* renamed from: B */
    public final void m37406B(InterfaceC10600oe interfaceC10600oe, String str, int i11, String str2, String str3, int i12) {
        Bundle bundle = new Bundle();
        m37402m0(bundle, i11);
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            bundle.putString(str2, str3);
        }
        if (i11 == 6 || i11 == 7 || i11 == 2) {
            bundle.putLong("_el", i12);
        }
        interfaceC10600oe.mo36836c(str, "_err", bundle);
    }

    /* renamed from: B0 */
    public final boolean m37407B0(Object obj) {
        return (obj instanceof Parcelable[]) || (obj instanceof ArrayList) || (obj instanceof Bundle);
    }

    /* renamed from: C0 */
    public final boolean m37408C0(String str, String str2, int i11, Object obj) {
        if (obj != null && !(obj instanceof Long) && !(obj instanceof Float) && !(obj instanceof Integer) && !(obj instanceof Byte) && !(obj instanceof Short) && !(obj instanceof Boolean) && !(obj instanceof Double)) {
            if (!(obj instanceof String) && !(obj instanceof Character) && !(obj instanceof CharSequence)) {
                return false;
            }
            String string = obj.toString();
            if (string.codePointCount(0, string.length()) > i11) {
                this.f31753a.mo36887a().m37585t().m37559d("Value is too long; discarded. Value kind, name, value length", str, str2, Integer.valueOf(string.length()));
                return false;
            }
        }
        return true;
    }

    /* renamed from: D0 */
    public final void m37409D0(String str, String str2, String str3, Bundle bundle, List list, boolean z11) {
        int iM37459z0;
        String str4;
        int iM37443r;
        List list2 = list;
        if (bundle == null) {
            return;
        }
        C10433e7 c10433e7 = this.f31753a;
        int i11 = true != c10433e7.m36904w().f31753a.m36874C().m37422V(231100000, true) ? 0 : 35;
        int i12 = 0;
        boolean z12 = false;
        for (String str5 : new TreeSet(bundle.keySet())) {
            if (list2 == null || !list2.contains(str5)) {
                iM37459z0 = !z11 ? m37459z0(str5) : 0;
                if (iM37459z0 == 0) {
                    iM37459z0 = m37405A0(str5);
                }
            } else {
                iM37459z0 = 0;
            }
            if (iM37459z0 != 0) {
                m37454x(bundle, iM37459z0, str5, iM37459z0 == 3 ? str5 : null);
                bundle.remove(str5);
            } else {
                if (m37407B0(bundle.get(str5))) {
                    c10433e7.mo36887a().m37585t().m37559d("Nested Bundle parameters are not allowed; discarded. event name, param name, child param name", str2, str3, str5);
                    iM37443r = 22;
                    str4 = null;
                } else {
                    str4 = null;
                    iM37443r = m37443r(str, str2, str5, bundle.get(str5), bundle, list2, z11, false);
                }
                if (iM37443r != 0 && !"_ev".equals(str5)) {
                    m37454x(bundle, iM37443r, str5, bundle.get(str5));
                    bundle.remove(str5);
                } else if (m37403r0(str5) && !m37397O(str5, AbstractC10578n8.f31965d)) {
                    i12++;
                    if (!m37422V(231100000, true)) {
                        c10433e7.mo36887a().m37582q().m37558c("Item array not supported on client's version of Google Play Services (Android Only)", c10433e7.m36875D().m37261a(str2), c10433e7.m36875D().m37265e(bundle));
                        m37402m0(bundle, 23);
                        bundle.remove(str5);
                    } else if (i12 > i11) {
                        if (!c10433e7.m36904w().m37142H(str4, AbstractC10734x4.f32392g1) || !z12) {
                            C10655s5 c10655s5M37582q = c10433e7.mo36887a().m37582q();
                            StringBuilder sb2 = new StringBuilder(String.valueOf(i11).length() + 55);
                            sb2.append("Item can't contain more than ");
                            sb2.append(i11);
                            sb2.append(" item-scoped custom params");
                            c10655s5M37582q.m37558c(sb2.toString(), c10433e7.m36875D().m37261a(str2), c10433e7.m36875D().m37265e(bundle));
                        }
                        m37402m0(bundle, 28);
                        bundle.remove(str5);
                        list2 = list;
                        z12 = true;
                    }
                }
            }
            list2 = list;
        }
    }

    /* renamed from: G */
    public final boolean m37410G() {
        mo36698h();
        return m37413J() == 1;
    }

    /* renamed from: H */
    public final MeasurementManagerFutures m37411H() {
        if (this.f32053f == null) {
            this.f32053f = MeasurementManagerFutures.m11522a(this.f31753a.mo36890d());
        }
        return this.f32053f;
    }

    /* renamed from: I */
    public final int m37412I() {
        if (Build.VERSION.SDK_INT < 30 || SdkExtensions.getExtensionVersion(30) <= 3) {
            return 0;
        }
        return SdkExtensions.getExtensionVersion(DurationKt.NANOS_IN_MILLIS);
    }

    /* renamed from: J */
    public final long m37413J() {
        long j11;
        mo36698h();
        if (!m37415L(this.f31753a.m36883L().m37069q())) {
            return 0L;
        }
        if (Build.VERSION.SDK_INT < 30) {
            j11 = 4;
        } else if (SdkExtensions.getExtensionVersion(30) < 4) {
            j11 = 8;
        } else {
            C10433e7 c10433e7 = this.f31753a;
            int iM37412I = m37412I();
            c10433e7.m36904w();
            j11 = iM37412I < ((Integer) AbstractC10734x4.f32408m0.m37656b(null)).intValue() ? 16L : 0L;
        }
        if (!m37416M("android.permission.ACCESS_ADSERVICES_ATTRIBUTION")) {
            j11 |= 2;
        }
        if (j11 == 0 && !m37414K()) {
            j11 = 64;
        }
        if (j11 == 0) {
            return 1L;
        }
        return j11;
    }

    /* renamed from: K */
    public final boolean m37414K() {
        Object e11;
        Integer num;
        if (this.f32054g == null) {
            MeasurementManagerFutures measurementManagerFuturesM37411H = m37411H();
            boolean z11 = false;
            if (measurementManagerFuturesM37411H == null) {
                return false;
            }
            try {
                num = (Integer) measurementManagerFuturesM37411H.mo11523b().get(10000L, TimeUnit.MILLISECONDS);
                if (num != null) {
                    try {
                        if (num.intValue() == 1) {
                            z11 = true;
                        }
                    } catch (InterruptedException e12) {
                        e11 = e12;
                        this.f31753a.mo36887a().m37583r().m37557b("Measurement manager api exception", e11);
                        this.f32054g = Boolean.FALSE;
                        this.f31753a.mo36887a().m37588w().m37557b("Measurement manager api status result", num);
                        return this.f32054g.booleanValue();
                    } catch (CancellationException e13) {
                        e11 = e13;
                        this.f31753a.mo36887a().m37583r().m37557b("Measurement manager api exception", e11);
                        this.f32054g = Boolean.FALSE;
                        this.f31753a.mo36887a().m37588w().m37557b("Measurement manager api status result", num);
                        return this.f32054g.booleanValue();
                    } catch (ExecutionException e14) {
                        e11 = e14;
                        this.f31753a.mo36887a().m37583r().m37557b("Measurement manager api exception", e11);
                        this.f32054g = Boolean.FALSE;
                        this.f31753a.mo36887a().m37588w().m37557b("Measurement manager api status result", num);
                        return this.f32054g.booleanValue();
                    } catch (TimeoutException e15) {
                        e11 = e15;
                        this.f31753a.mo36887a().m37583r().m37557b("Measurement manager api exception", e11);
                        this.f32054g = Boolean.FALSE;
                        this.f31753a.mo36887a().m37588w().m37557b("Measurement manager api status result", num);
                        return this.f32054g.booleanValue();
                    }
                }
                this.f32054g = Boolean.valueOf(z11);
            } catch (InterruptedException | CancellationException | ExecutionException | TimeoutException e16) {
                e11 = e16;
                num = null;
            }
            this.f31753a.mo36887a().m37588w().m37557b("Measurement manager api status result", num);
        }
        return this.f32054g.booleanValue();
    }

    /* renamed from: L */
    public final boolean m37415L(String str) {
        String str2 = (String) AbstractC10734x4.f32420s0.m37656b(null);
        return str2.equals("*") || Arrays.asList(str2.split(",")).contains(str);
    }

    /* renamed from: M */
    public final boolean m37416M(String str) {
        mo36698h();
        C10433e7 c10433e7 = this.f31753a;
        if (C20001d.m64268a(c10433e7.mo36890d()).m64261a(str) == 0) {
            return true;
        }
        c10433e7.mo36887a().m37587v().m37557b("Permission not granted", str);
        return false;
    }

    /* renamed from: P */
    public final boolean m37417P(String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            return true;
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        C10433e7 c10433e7 = this.f31753a;
        String strM37153i = c10433e7.m36904w().m37153i();
        c10433e7.mo36889c();
        return strM37153i.equals(str);
    }

    /* renamed from: Q */
    public final Bundle m37418Q(Bundle bundle, String str) {
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            for (String str2 : bundle.keySet()) {
                Object objM37444s = m37444s(str2, bundle.get(str2));
                if (objM37444s == null) {
                    C10433e7 c10433e7 = this.f31753a;
                    c10433e7.mo36887a().m37585t().m37557b("Param value can't be null", c10433e7.m36875D().m37262b(str2));
                } else {
                    m37404A(bundle2, str2, objM37444s);
                }
            }
        }
        return bundle2;
    }

    /* renamed from: R */
    public final zzbg m37419R(String str, String str2, Bundle bundle, String str3, long j11, boolean z11, boolean z12) {
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        if (m37455x0(str2) != 0) {
            C10433e7 c10433e7 = this.f31753a;
            c10433e7.mo36887a().m37580o().m37557b("Invalid conditional property event name", c10433e7.m36875D().m37263c(str2));
            throw new IllegalArgumentException();
        }
        Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
        bundle2.putString("_o", str3);
        Bundle bundleM37446t = m37446t(str, str2, bundle2, AbstractC19273g.m61915a("_o"), true);
        if (z11) {
            bundleM37446t = m37418Q(bundleM37446t, str);
        }
        AbstractC13910m.m49335l(bundleM37446t);
        return new zzbg(str2, new zzbe(bundleM37446t), str3, j11);
    }

    /* renamed from: S */
    public final boolean m37420S(Context context, String str) {
        Signature[] signatureArr;
        X500Principal x500Principal = new X500Principal("CN=Android Debug,O=Android,C=US");
        try {
            PackageInfo packageInfoM64265e = C20001d.m64268a(context).m64265e(str, 64);
            if (packageInfoM64265e == null || (signatureArr = packageInfoM64265e.signatures) == null || signatureArr.length <= 0) {
                return true;
            }
            return ((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(signatureArr[0].toByteArray()))).getSubjectX500Principal().equals(x500Principal);
        } catch (PackageManager.NameNotFoundException e11) {
            this.f31753a.mo36887a().m37580o().m37557b("Package name not found", e11);
            return true;
        } catch (CertificateException e12) {
            this.f31753a.mo36887a().m37580o().m37557b("Error obtaining certificate", e12);
            return true;
        }
    }

    /* renamed from: T */
    public final byte[] m37421T(Parcelable parcelable) {
        if (parcelable == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelable.writeToParcel(parcelObtain, 0);
            return parcelObtain.marshall();
        } finally {
            parcelObtain.recycle();
        }
    }

    /* renamed from: V */
    public final boolean m37422V(int i11, boolean z11) {
        Boolean boolM37389x = this.f31753a.m36881J().m37389x();
        if (m37423W() < i11 / 1000) {
            return (boolM37389x == null || boolM37389x.booleanValue()) ? false : true;
        }
        return true;
    }

    /* renamed from: W */
    public final int m37423W() {
        if (this.f32055h == null) {
            this.f32055h = Integer.valueOf(C0015e.m31h().m33b(this.f31753a.mo36890d()) / 1000);
        }
        return this.f32055h.intValue();
    }

    /* renamed from: X */
    public final int m37424X(int i11) {
        return C0015e.m31h().mo13j(this.f31753a.mo36890d(), 12451000);
    }

    /* renamed from: Y */
    public final long m37425Y(long j11, long j12) {
        return (j11 + (j12 * 60000)) / 86400000;
    }

    /* renamed from: Z */
    public final void m37426Z(Bundle bundle, long j11) {
        long j12 = bundle.getLong("_et");
        if (j12 != 0) {
            this.f31753a.mo36887a().m37583r().m37557b("Params already contained engagement", Long.valueOf(j12));
        } else {
            j12 = 0;
        }
        bundle.putLong("_et", j11 + j12);
    }

    /* renamed from: a0 */
    public final void m37427a0(InterfaceC9599x1 interfaceC9599x1, String str) {
        Bundle bundle = new Bundle();
        bundle.putString("r", str);
        try {
            interfaceC9599x1.mo35477a(bundle);
        } catch (RemoteException e11) {
            this.f31753a.mo36887a().m37583r().m37557b("Error returning string value to wrapper", e11);
        }
    }

    /* renamed from: b0 */
    public final void m37428b0(InterfaceC9599x1 interfaceC9599x1, long j11) {
        Bundle bundle = new Bundle();
        bundle.putLong("r", j11);
        try {
            interfaceC9599x1.mo35477a(bundle);
        } catch (RemoteException e11) {
            this.f31753a.mo36887a().m37583r().m37557b("Error returning long value to wrapper", e11);
        }
    }

    /* renamed from: c0 */
    public final void m37429c0(InterfaceC9599x1 interfaceC9599x1, int i11) {
        Bundle bundle = new Bundle();
        bundle.putInt("r", i11);
        try {
            interfaceC9599x1.mo35477a(bundle);
        } catch (RemoteException e11) {
            this.f31753a.mo36887a().m37583r().m37557b("Error returning int value to wrapper", e11);
        }
    }

    /* renamed from: d0 */
    public final void m37430d0(InterfaceC9599x1 interfaceC9599x1, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("r", bArr);
        try {
            interfaceC9599x1.mo35477a(bundle);
        } catch (RemoteException e11) {
            this.f31753a.mo36887a().m37583r().m37557b("Error returning byte array to wrapper", e11);
        }
    }

    /* renamed from: e0 */
    public final void m37431e0(InterfaceC9599x1 interfaceC9599x1, boolean z11) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("r", z11);
        try {
            interfaceC9599x1.mo35477a(bundle);
        } catch (RemoteException e11) {
            this.f31753a.mo36887a().m37583r().m37557b("Error returning boolean value to wrapper", e11);
        }
    }

    /* renamed from: f0 */
    public final void m37432f0(InterfaceC9599x1 interfaceC9599x1, Bundle bundle) {
        try {
            interfaceC9599x1.mo35477a(bundle);
        } catch (RemoteException e11) {
            this.f31753a.mo36887a().m37583r().m37557b("Error returning bundle value to wrapper", e11);
        }
    }

    /* renamed from: g0 */
    public final void m37433g0(InterfaceC9599x1 interfaceC9599x1, ArrayList arrayList) {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("r", arrayList);
        try {
            interfaceC9599x1.mo35477a(bundle);
        } catch (RemoteException e11) {
            this.f31753a.mo36887a().m37583r().m37557b("Error returning bundle list to wrapper", e11);
        }
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC10498i8
    /* renamed from: i */
    public final boolean mo36699i() {
        return true;
    }

    /* renamed from: i0 */
    public final URL m37434i0(long j11, String str, String str2, long j12, String str3) {
        try {
            AbstractC13910m.m49329f(str2);
            AbstractC13910m.m49329f(str);
            String strConcat = String.format("https://www.googleadservices.com/pagead/conversion/app/deeplink?id_type=adid&sdk_version=%s&rdid=%s&bundleid=%s&retry=%s", String.format("v%s.%s", 130000L, Integer.valueOf(m37423W())), str2, str, Long.valueOf(j12));
            if (str.equals(this.f31753a.m36904w().m37154j())) {
                strConcat = strConcat.concat("&ddl_test=1");
            }
            if (!str3.isEmpty()) {
                if (str3.charAt(0) != '&') {
                    strConcat = strConcat.concat("&");
                }
                strConcat = strConcat.concat(str3);
            }
            return new URL(strConcat);
        } catch (IllegalArgumentException e11) {
            e = e11;
            this.f31753a.mo36887a().m37580o().m37557b("Failed to create BOW URL for Deferred Deep Link. exception", e.getMessage());
            return null;
        } catch (MalformedURLException e12) {
            e = e12;
            this.f31753a.mo36887a().m37580o().m37557b("Failed to create BOW URL for Deferred Deep Link. exception", e.getMessage());
            return null;
        }
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC10498i8
    /* renamed from: j */
    public final void mo37078j() {
        mo36698h();
        SecureRandom secureRandom = new SecureRandom();
        long jNextLong = secureRandom.nextLong();
        if (jNextLong == 0) {
            jNextLong = secureRandom.nextLong();
            if (jNextLong == 0) {
                this.f31753a.mo36887a().m37583r().m37556a("Utils falling back to Random for random id");
            }
        }
        this.f32051d.set(jNextLong);
    }

    /* renamed from: l0 */
    public final String m37435l0() {
        byte[] bArr = new byte[16];
        m37442q0().nextBytes(bArr);
        return String.format(Locale.US, "%032x", new BigInteger(1, bArr));
    }

    /* renamed from: n0 */
    public final Object m37436n0(int i11, Object obj, boolean z11, boolean z12, String str) {
        if (obj == null) {
            return null;
        }
        if ((obj instanceof Long) || (obj instanceof Double)) {
            return obj;
        }
        if (obj instanceof Integer) {
            return Long.valueOf(((Integer) obj).intValue());
        }
        if (obj instanceof Byte) {
            return Long.valueOf(((Byte) obj).byteValue());
        }
        if (obj instanceof Short) {
            return Long.valueOf(((Short) obj).shortValue());
        }
        if (obj instanceof Boolean) {
            return Long.valueOf(true != ((Boolean) obj).booleanValue() ? 0L : 1L);
        }
        if (obj instanceof Float) {
            return Double.valueOf(((Float) obj).doubleValue());
        }
        if ((obj instanceof String) || (obj instanceof Character) || (obj instanceof CharSequence)) {
            return m37441q(obj.toString(), i11, z11);
        }
        if (!z12 || (!(obj instanceof Bundle[]) && !(obj instanceof Parcelable[]))) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Parcelable parcelable : (Parcelable[]) obj) {
            if (parcelable instanceof Bundle) {
                Bundle bundleM37418Q = m37418Q((Bundle) parcelable, null);
                if (!bundleM37418Q.isEmpty()) {
                    arrayList.add(bundleM37418Q);
                }
            }
        }
        return arrayList.toArray(new Bundle[arrayList.size()]);
    }

    /* renamed from: o */
    public final boolean m37437o(String str) {
        if (TextUtils.isEmpty(str)) {
            this.f31753a.mo36887a().m37582q().m37556a("Missing google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI");
            return false;
        }
        AbstractC13910m.m49335l(str);
        if (str.matches("^1:\\d+:android:[a-f0-9]+$")) {
            return true;
        }
        this.f31753a.mo36887a().m37582q().m37557b("Invalid google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI. provided id", C10687u5.m37575x(str));
        return false;
    }

    /* renamed from: o0 */
    public final int m37438o0(String str) {
        if ("_ldl".equals(str)) {
            this.f31753a.m36904w();
            return 2048;
        }
        if ("_id".equals(str)) {
            this.f31753a.m36904w();
            return 256;
        }
        if ("_lgclid".equals(str)) {
            this.f31753a.m36904w();
            return 100;
        }
        this.f31753a.m36904w();
        return 36;
    }

    /* renamed from: p */
    public final boolean m37439p(String str, String str2) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        boolean zIsEmpty2 = TextUtils.isEmpty(str2);
        if (!zIsEmpty && !zIsEmpty2) {
            AbstractC13910m.m49335l(str);
            if (!str.equals(str2)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: p0 */
    public final long m37440p0() {
        long andIncrement;
        long j11;
        AtomicLong atomicLong = this.f32051d;
        if (atomicLong.get() != 0) {
            AtomicLong atomicLong2 = this.f32051d;
            synchronized (atomicLong2) {
                atomicLong2.compareAndSet(-1L, 1L);
                andIncrement = atomicLong2.getAndIncrement();
            }
            return andIncrement;
        }
        synchronized (atomicLong) {
            long jNextLong = new Random(System.nanoTime() ^ this.f31753a.mo36891e().currentTimeMillis()).nextLong();
            int i11 = this.f32052e + 1;
            this.f32052e = i11;
            j11 = jNextLong + i11;
        }
        return j11;
    }

    /* renamed from: q */
    public final String m37441q(String str, int i11, boolean z11) {
        if (str == null) {
            return null;
        }
        if (str.codePointCount(0, str.length()) <= i11) {
            return str;
        }
        if (z11) {
            return String.valueOf(str.substring(0, str.offsetByCodePoints(0, i11))).concat("...");
        }
        return null;
    }

    /* renamed from: q0 */
    public final SecureRandom m37442q0() {
        mo36698h();
        if (this.f32050c == null) {
            this.f32050c = new SecureRandom();
        }
        return this.f32050c;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00a3  */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int m37443r(java.lang.String r13, java.lang.String r14, java.lang.String r15, java.lang.Object r16, android.os.Bundle r17, java.util.List r18, boolean r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 353
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C10616pe.m37443r(java.lang.String, java.lang.String, java.lang.String, java.lang.Object, android.os.Bundle, java.util.List, boolean, boolean):int");
    }

    /* renamed from: s */
    public final Object m37444s(String str, Object obj) {
        if ("_ev".equals(str)) {
            return m37436n0(this.f31753a.m36904w().m37164y(null, false), obj, true, true, null);
        }
        return m37436n0(m37396N(str) ? this.f31753a.m36904w().m37164y(null, false) : this.f31753a.m36904w().m37163x(null, false), obj, false, true, null);
    }

    /* renamed from: s0 */
    public final Bundle m37445s0(Uri uri) {
        String queryParameter;
        String queryParameter2;
        String queryParameter3;
        String queryParameter4;
        String queryParameter5;
        String queryParameter6;
        String queryParameter7;
        String queryParameter8;
        String queryParameter9;
        String str;
        if (uri == null) {
            return null;
        }
        try {
            if (uri.isHierarchical()) {
                queryParameter = uri.getQueryParameter("utm_campaign");
                queryParameter2 = uri.getQueryParameter("utm_source");
                queryParameter3 = uri.getQueryParameter("utm_medium");
                queryParameter4 = uri.getQueryParameter("gclid");
                queryParameter5 = uri.getQueryParameter("gbraid");
                queryParameter6 = uri.getQueryParameter("utm_id");
                queryParameter7 = uri.getQueryParameter("dclid");
                queryParameter8 = uri.getQueryParameter("srsltid");
                queryParameter9 = uri.getQueryParameter("sfmc_id");
            } else {
                queryParameter = null;
                queryParameter2 = null;
                queryParameter3 = null;
                queryParameter4 = null;
                queryParameter5 = null;
                queryParameter6 = null;
                queryParameter7 = null;
                queryParameter8 = null;
                queryParameter9 = null;
            }
            if (TextUtils.isEmpty(queryParameter) && TextUtils.isEmpty(queryParameter2) && TextUtils.isEmpty(queryParameter3) && TextUtils.isEmpty(queryParameter4) && TextUtils.isEmpty(queryParameter5) && TextUtils.isEmpty(queryParameter6) && TextUtils.isEmpty(queryParameter7) && TextUtils.isEmpty(queryParameter8) && TextUtils.isEmpty(queryParameter9)) {
                return null;
            }
            Bundle bundle = new Bundle();
            if (TextUtils.isEmpty(queryParameter)) {
                str = "sfmc_id";
            } else {
                str = "sfmc_id";
                bundle.putString(Constants.ScionAnalytics.PARAM_CAMPAIGN, queryParameter);
            }
            if (!TextUtils.isEmpty(queryParameter2)) {
                bundle.putString("source", queryParameter2);
            }
            if (!TextUtils.isEmpty(queryParameter3)) {
                bundle.putString("medium", queryParameter3);
            }
            if (!TextUtils.isEmpty(queryParameter4)) {
                bundle.putString("gclid", queryParameter4);
            }
            if (!TextUtils.isEmpty(queryParameter5)) {
                bundle.putString("gbraid", queryParameter5);
            }
            String queryParameter10 = uri.getQueryParameter("gad_source");
            if (!TextUtils.isEmpty(queryParameter10)) {
                bundle.putString("gad_source", queryParameter10);
            }
            String queryParameter11 = uri.getQueryParameter("utm_term");
            if (!TextUtils.isEmpty(queryParameter11)) {
                bundle.putString("term", queryParameter11);
            }
            String queryParameter12 = uri.getQueryParameter("utm_content");
            if (!TextUtils.isEmpty(queryParameter12)) {
                bundle.putString("content", queryParameter12);
            }
            String queryParameter13 = uri.getQueryParameter("aclid");
            if (!TextUtils.isEmpty(queryParameter13)) {
                bundle.putString("aclid", queryParameter13);
            }
            String queryParameter14 = uri.getQueryParameter("cp1");
            if (!TextUtils.isEmpty(queryParameter14)) {
                bundle.putString("cp1", queryParameter14);
            }
            String queryParameter15 = uri.getQueryParameter("anid");
            if (!TextUtils.isEmpty(queryParameter15)) {
                bundle.putString("anid", queryParameter15);
            }
            if (!TextUtils.isEmpty(queryParameter6)) {
                bundle.putString("campaign_id", queryParameter6);
            }
            if (!TextUtils.isEmpty(queryParameter7)) {
                bundle.putString("dclid", queryParameter7);
            }
            String queryParameter16 = uri.getQueryParameter("utm_source_platform");
            if (!TextUtils.isEmpty(queryParameter16)) {
                bundle.putString("source_platform", queryParameter16);
            }
            String queryParameter17 = uri.getQueryParameter("utm_creative_format");
            if (!TextUtils.isEmpty(queryParameter17)) {
                bundle.putString("creative_format", queryParameter17);
            }
            String queryParameter18 = uri.getQueryParameter("utm_marketing_tactic");
            if (!TextUtils.isEmpty(queryParameter18)) {
                bundle.putString("marketing_tactic", queryParameter18);
            }
            if (!TextUtils.isEmpty(queryParameter8)) {
                bundle.putString("srsltid", queryParameter8);
            }
            if (!TextUtils.isEmpty(queryParameter9)) {
                bundle.putString(str, queryParameter9);
            }
            for (String str2 : uri.getQueryParameterNames()) {
                if (str2.startsWith("gad_")) {
                    String queryParameter19 = uri.getQueryParameter(str2);
                    if (!TextUtils.isEmpty(queryParameter19)) {
                        bundle.putString(str2, queryParameter19);
                    }
                }
            }
            return bundle;
        } catch (UnsupportedOperationException e11) {
            this.f31753a.mo36887a().m37583r().m37557b("Install referrer url isn't a hierarchical URI", e11);
            return null;
        }
    }

    /* renamed from: t */
    public final Bundle m37446t(String str, String str2, Bundle bundle, List list, boolean z11) {
        int iM37459z0;
        List list2 = list;
        boolean zM37397O = m37397O(str2, AbstractC10562m8.f31934d);
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = new Bundle(bundle);
        C10433e7 c10433e7 = this.f31753a;
        int iM37161v = c10433e7.m36904w().m37161v();
        int i11 = 0;
        boolean z12 = false;
        for (String str3 : new TreeSet(bundle.keySet())) {
            if (list2 == null || !list2.contains(str3)) {
                iM37459z0 = !z11 ? m37459z0(str3) : 0;
                if (iM37459z0 == 0) {
                    iM37459z0 = m37405A0(str3);
                }
            } else {
                iM37459z0 = 0;
            }
            if (iM37459z0 != 0) {
                m37454x(bundle2, iM37459z0, str3, iM37459z0 == 3 ? str3 : null);
                bundle2.remove(str3);
            } else {
                int iM37443r = m37443r(str, str2, str3, bundle.get(str3), bundle2, list2, z11, zM37397O);
                if (iM37443r == 17) {
                    m37454x(bundle2, 17, str3, Boolean.FALSE);
                } else if (iM37443r != 0 && !"_ev".equals(str3)) {
                    m37454x(bundle2, iM37443r, iM37443r == 21 ? str2 : str3, bundle.get(str3));
                    bundle2.remove(str3);
                }
                if (m37403r0(str3) && (i11 = i11 + 1) > iM37161v) {
                    if (!c10433e7.m36904w().m37142H(null, AbstractC10734x4.f32392g1) || !z12) {
                        StringBuilder sb2 = new StringBuilder(String.valueOf(iM37161v).length() + 37);
                        sb2.append("Event can't contain more than ");
                        sb2.append(iM37161v);
                        sb2.append(" params");
                        c10433e7.mo36887a().m37582q().m37558c(sb2.toString(), c10433e7.m36875D().m37261a(str2), c10433e7.m36875D().m37265e(bundle));
                    }
                    m37402m0(bundle2, 5);
                    bundle2.remove(str3);
                    z12 = true;
                }
            }
            list2 = list;
        }
        return bundle2;
    }

    /* renamed from: t0 */
    public final boolean m37447t0(String str, String str2) {
        if (str2 == null) {
            this.f31753a.mo36887a().m37582q().m37557b("Name is required and can't be null. Type", str);
            return false;
        }
        if (str2.length() == 0) {
            this.f31753a.mo36887a().m37582q().m37557b("Name is required and can't be empty. Type", str);
            return false;
        }
        int iCodePointAt = str2.codePointAt(0);
        if (!Character.isLetter(iCodePointAt)) {
            this.f31753a.mo36887a().m37582q().m37558c("Name must start with a letter. Type, name", str, str2);
            return false;
        }
        int length = str2.length();
        int iCharCount = Character.charCount(iCodePointAt);
        while (iCharCount < length) {
            int iCodePointAt2 = str2.codePointAt(iCharCount);
            if (iCodePointAt2 != 95 && !Character.isLetterOrDigit(iCodePointAt2)) {
                this.f31753a.mo36887a().m37582q().m37558c("Name must consist of letters, digits or _ (underscores). Type, name", str, str2);
                return false;
            }
            iCharCount += Character.charCount(iCodePointAt2);
        }
        return true;
    }

    /* renamed from: u */
    public final void m37448u(C10703v5 c10703v5, int i11) {
        Bundle bundle = c10703v5.f32234d;
        int i12 = 0;
        boolean z11 = false;
        for (String str : new TreeSet(bundle.keySet())) {
            if (m37403r0(str) && (i12 = i12 + 1) > i11) {
                C10433e7 c10433e7 = this.f31753a;
                if (!c10433e7.m36904w().m37142H(null, AbstractC10734x4.f32392g1) || !z11) {
                    StringBuilder sb2 = new StringBuilder(String.valueOf(i11).length() + 37);
                    sb2.append("Event can't contain more than ");
                    sb2.append(i11);
                    sb2.append(" params");
                    c10433e7.mo36887a().m37582q().m37558c(sb2.toString(), c10433e7.m36875D().m37261a(c10703v5.f32231a), c10433e7.m36875D().m37265e(bundle));
                    m37402m0(bundle, 5);
                }
                bundle.remove(str);
                z11 = true;
            }
        }
    }

    /* renamed from: u0 */
    public final boolean m37449u0(String str, String str2) {
        if (str2 == null) {
            this.f31753a.mo36887a().m37582q().m37557b("Name is required and can't be null. Type", str);
            return false;
        }
        if (str2.length() == 0) {
            this.f31753a.mo36887a().m37582q().m37557b("Name is required and can't be empty. Type", str);
            return false;
        }
        int iCodePointAt = str2.codePointAt(0);
        if (!Character.isLetter(iCodePointAt)) {
            if (iCodePointAt != 95) {
                this.f31753a.mo36887a().m37582q().m37558c("Name must start with a letter or _ (underscore). Type, name", str, str2);
                return false;
            }
            iCodePointAt = 95;
        }
        int length = str2.length();
        int iCharCount = Character.charCount(iCodePointAt);
        while (iCharCount < length) {
            int iCodePointAt2 = str2.codePointAt(iCharCount);
            if (iCodePointAt2 != 95 && !Character.isLetterOrDigit(iCodePointAt2)) {
                this.f31753a.mo36887a().m37582q().m37558c("Name must consist of letters, digits or _ (underscores). Type, name", str, str2);
                return false;
            }
            iCharCount += Character.charCount(iCodePointAt2);
        }
        return true;
    }

    /* renamed from: v */
    public final void m37450v(Parcelable[] parcelableArr, int i11) {
        AbstractC13910m.m49335l(parcelableArr);
        for (Parcelable parcelable : parcelableArr) {
            Bundle bundle = (Bundle) parcelable;
            int i12 = 0;
            boolean z11 = false;
            for (String str : new TreeSet(bundle.keySet())) {
                if (m37403r0(str) && !m37397O(str, AbstractC10578n8.f31965d) && (i12 = i12 + 1) > i11) {
                    C10433e7 c10433e7 = this.f31753a;
                    if (!c10433e7.m36904w().m37142H(null, AbstractC10734x4.f32392g1) || !z11) {
                        C10655s5 c10655s5M37582q = c10433e7.mo36887a().m37582q();
                        StringBuilder sb2 = new StringBuilder(String.valueOf(i11).length() + 60);
                        sb2.append("Param can't contain more than ");
                        sb2.append(i11);
                        sb2.append(" item-scoped custom parameters");
                        c10655s5M37582q.m37558c(sb2.toString(), c10433e7.m36875D().m37262b(str), c10433e7.m36875D().m37265e(bundle));
                    }
                    m37402m0(bundle, 28);
                    bundle.remove(str);
                    z11 = true;
                }
            }
        }
    }

    /* renamed from: v0 */
    public final boolean m37451v0(String str, String[] strArr, String[] strArr2, String str2) {
        if (str2 == null) {
            this.f31753a.mo36887a().m37582q().m37557b("Name is required and can't be null. Type", str);
            return false;
        }
        AbstractC13910m.m49335l(str2);
        String[] strArr3 = f32048i;
        for (int i11 = 0; i11 < 3; i11++) {
            if (str2.startsWith(strArr3[i11])) {
                this.f31753a.mo36887a().m37582q().m37558c("Name starts with reserved prefix. Type, name", str, str2);
                return false;
            }
        }
        if (strArr == null || !m37397O(str2, strArr)) {
            return true;
        }
        if (strArr2 != null && m37397O(str2, strArr2)) {
            return true;
        }
        this.f31753a.mo36887a().m37582q().m37558c("Name is reserved. Type, name", str, str2);
        return false;
    }

    /* renamed from: w */
    public final void m37452w(Bundle bundle, Bundle bundle2) {
        if (bundle2 == null) {
            return;
        }
        for (String str : bundle2.keySet()) {
            if (!bundle.containsKey(str)) {
                this.f31753a.m36874C().m37404A(bundle, str, bundle2.get(str));
            }
        }
    }

    /* renamed from: w0 */
    public final boolean m37453w0(String str, int i11, String str2) {
        if (str2 == null) {
            this.f31753a.mo36887a().m37582q().m37557b("Name is required and can't be null. Type", str);
            return false;
        }
        if (str2.codePointCount(0, str2.length()) <= i11) {
            return true;
        }
        this.f31753a.mo36887a().m37582q().m37559d("Name is too long. Type, maximum supported length, name", str, Integer.valueOf(i11), str2);
        return false;
    }

    /* renamed from: x */
    public final void m37454x(Bundle bundle, int i11, String str, Object obj) {
        if (m37402m0(bundle, i11)) {
            this.f31753a.m36904w();
            bundle.putString("_ev", m37441q(str, 40, true));
            if (obj != null) {
                AbstractC13910m.m49335l(bundle);
                if ((obj instanceof String) || (obj instanceof CharSequence)) {
                    bundle.putLong("_el", obj.toString().length());
                }
            }
        }
    }

    /* renamed from: x0 */
    public final int m37455x0(String str) {
        if (!m37449u0("event", str)) {
            return 2;
        }
        if (!m37451v0("event", AbstractC10562m8.f31931a, AbstractC10562m8.f31932b, str)) {
            return 13;
        }
        this.f31753a.m36904w();
        return !m37453w0("event", 40, str) ? 2 : 0;
    }

    /* renamed from: y */
    public final int m37456y(String str, Object obj) {
        return "_ldl".equals(str) ? m37408C0("user property referrer", str, m37438o0(str), obj) : m37408C0("user property", str, m37438o0(str), obj) ? 0 : 7;
    }

    /* renamed from: y0 */
    public final int m37457y0(String str) {
        if (!m37449u0("user property", str)) {
            return 6;
        }
        if (!m37451v0("user property", AbstractC10594o8.f32014a, null, str)) {
            return 15;
        }
        this.f31753a.m36904w();
        return !m37453w0("user property", 24, str) ? 6 : 0;
    }

    /* renamed from: z */
    public final Object m37458z(String str, Object obj) {
        return "_ldl".equals(str) ? m37436n0(m37438o0(str), obj, true, false, null) : m37436n0(m37438o0(str), obj, false, false, null);
    }

    /* renamed from: z0 */
    public final int m37459z0(String str) {
        if (!m37447t0("event param", str)) {
            return 3;
        }
        if (!m37451v0("event param", null, null, str)) {
            return 14;
        }
        this.f31753a.m36904w();
        return !m37453w0("event param", 40, str) ? 3 : 0;
    }
}
