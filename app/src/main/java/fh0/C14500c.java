package fh0;

import android.content.Context;
import android.telephony.SubscriptionInfo;
import android.telephony.TelephonyManager;
import hh0.AbstractC15131a;
import java.lang.reflect.Method;
import java.util.Arrays;
import kotlin.text.StringsKt;

/* renamed from: fh0.c */
/* loaded from: classes6.dex */
public final class C14500c extends AbstractC14498a {

    /* renamed from: g */
    public final TelephonyManager f42865g;

    /* renamed from: h */
    public final SubscriptionInfo f42866h;

    public C14500c(Context context, int i11, int i12, String str, int i13, TelephonyManager telephonyManager, SubscriptionInfo subscriptionInfo) {
        super(i11, i12, str, i13, telephonyManager, context);
        this.f42865g = telephonyManager;
        this.f42866h = subscriptionInfo;
    }

    /* renamed from: r */
    public static String m51036r(TelephonyManager telephonyManager, String str, int i11) {
        try {
            Object objInvoke = telephonyManager.getClass().getMethod(str, Integer.TYPE).invoke(telephonyManager, Integer.valueOf(i11));
            if (objInvoke != null) {
                return objInvoke.toString();
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    /* renamed from: s */
    public static Method m51037s(Class cls, String str, Class... clsArr) {
        try {
            return cls.getMethod(str, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    @Override // fh0.AbstractC14498a
    /* renamed from: b */
    public final String mo51019b(String str) {
        try {
            String strM51036r = m51036r(this.f42865g, "getSimSerialNumber", m51020c());
            return strM51036r == null ? "" : strM51036r;
        } catch (Exception e11) {
            AbstractC15131a.m52858g("ReflectionTelephonyManager", "get fist sim card unqiue number exception: ", e11);
            return "";
        }
    }

    @Override // fh0.AbstractC14498a
    /* renamed from: d */
    public final String mo51021d() {
        try {
            Class<?> cls = this.f42865g.getClass();
            Class cls2 = Integer.TYPE;
            Method methodM51037s = m51037s(cls, "getNetworkCountryIsoForSubscription", cls2);
            if (methodM51037s == null) {
                methodM51037s = m51037s(cls, "getNetworkCountryIso", cls2);
            }
            return (String) (methodM51037s != null ? methodM51037s.invoke(this.f42865g, Integer.valueOf(this.f42866h.getSubscriptionId())) : null);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // fh0.AbstractC14498a
    /* renamed from: e */
    public final String mo51022e() {
        try {
            Class<?> cls = this.f42865g.getClass();
            Class cls2 = Integer.TYPE;
            Method methodM51037s = m51037s(cls, "getNetworkOperatorForSubscription", cls2);
            if (methodM51037s == null) {
                methodM51037s = m51037s(cls, "getNetworkOperator", cls2);
            }
            return (String) (methodM51037s != null ? methodM51037s.invoke(this.f42865g, Integer.valueOf(this.f42866h.getSubscriptionId())) : null);
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    @Override // fh0.AbstractC14498a
    /* renamed from: f */
    public final String mo51023f() {
        try {
            return (String) this.f42865g.getClass().getMethod("getNetworkOperatorName", Integer.TYPE).invoke(this.f42865g, Integer.valueOf(this.f42866h.getSubscriptionId()));
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // fh0.AbstractC14498a
    /* renamed from: g */
    public final int mo51024g() {
        try {
            String strM51036r = m51036r(this.f42865g, "getSimState", m51020c());
            if (strM51036r != null) {
                return Integer.parseInt(strM51036r);
            }
            return 0;
        } catch (Throwable unused) {
            return 0;
        }
    }

    @Override // fh0.AbstractC14498a
    /* renamed from: i */
    public final String mo51026i() {
        return this.f42866h.getCountryIso();
    }

    @Override // fh0.AbstractC14498a
    /* renamed from: j */
    public final String mo51027j() {
        try {
            String strM51036r = m51036r(this.f42865g, "getDeviceId", m51020c());
            return strM51036r == null ? "" : strM51036r;
        } catch (Exception e11) {
            AbstractC15131a.m52858g("ReflectionTelephonyManager", "getImsi exception: ", e11);
            return "";
        }
    }

    @Override // fh0.AbstractC14498a
    /* renamed from: k */
    public final String mo51028k() {
        return this.f42866h.getMcc() + StringsKt.padStart(String.valueOf(this.f42866h.getMnc()), 2, '0');
    }

    @Override // fh0.AbstractC14498a
    /* renamed from: l */
    public final String mo51029l() {
        String string;
        CharSequence carrierName = this.f42866h.getCarrierName();
        return (carrierName == null || (string = carrierName.toString()) == null) ? this.f42865g.getSimOperatorName() : string;
    }

    @Override // fh0.AbstractC14498a
    /* renamed from: n */
    public final String mo51031n() {
        return m51036r(this.f42865g, "getSubscriberId", m51020c());
    }

    @Override // fh0.AbstractC14498a
    /* renamed from: p */
    public final boolean mo51033p() {
        try {
            Boolean bool = (Boolean) this.f42865g.getClass().getMethod("isNetworkRoaming", Integer.TYPE).invoke(this.f42865g, Integer.valueOf(this.f42866h.getSubscriptionId()));
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // fh0.AbstractC14498a
    /* renamed from: q */
    public final boolean mo51034q() {
        return false;
    }
}
