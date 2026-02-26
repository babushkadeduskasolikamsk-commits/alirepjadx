package fh0;

import android.content.Context;
import android.os.Build;
import android.telephony.TelephonyManager;
import androidx.core.content.ContextCompat;
import hh0.AbstractC15131a;
import kotlin.text.StringsKt;
import ru.mail.libverify.p582o0.AbstractC21229m;

/* renamed from: fh0.b */
/* loaded from: classes6.dex */
public final class C14499b extends AbstractC14498a {

    /* renamed from: g */
    public final TelephonyManager f42863g;

    /* renamed from: h */
    public final Context f42864h;

    public C14499b(int i11, int i12, String str, int i13, TelephonyManager telephonyManager, Context context) {
        super(i11, i12, str, i13, telephonyManager, context);
        this.f42863g = telephonyManager;
        this.f42864h = context;
    }

    @Override // fh0.AbstractC14498a
    /* renamed from: b */
    public final String mo51019b(String str) {
        try {
            if (Build.VERSION.SDK_INT < 29) {
                return this.f42863g.getSimSerialNumber();
            }
            String simOperator = this.f42863g.getSimOperator();
            int iM51020c = m51020c();
            if (!StringsKt.isBlank(str) && !StringsKt.isBlank(simOperator)) {
                return AbstractC21229m.m68292v(str + simOperator + iM51020c);
            }
            return "";
        } catch (Exception e11) {
            AbstractC15131a.m52858g("NotReflectionTelephonyManager", "get fist sim card unqiue number exception: ", e11);
            return "";
        }
    }

    @Override // fh0.AbstractC14498a
    /* renamed from: d */
    public final String mo51021d() {
        return this.f42863g.getNetworkCountryIso();
    }

    @Override // fh0.AbstractC14498a
    /* renamed from: e */
    public final String mo51022e() {
        return this.f42863g.getNetworkOperator();
    }

    @Override // fh0.AbstractC14498a
    /* renamed from: f */
    public final String mo51023f() {
        return this.f42863g.getNetworkOperatorName();
    }

    @Override // fh0.AbstractC14498a
    /* renamed from: g */
    public final int mo51024g() {
        return this.f42863g.getSimState();
    }

    @Override // fh0.AbstractC14498a
    /* renamed from: i */
    public final String mo51026i() {
        return this.f42863g.getSimCountryIso();
    }

    @Override // fh0.AbstractC14498a
    /* renamed from: j */
    public final String mo51027j() {
        try {
            return Build.VERSION.SDK_INT < 29 ? this.f42863g.getDeviceId() : "";
        } catch (SecurityException e11) {
            AbstractC15131a.m52858g("NotReflectionTelephonyManager", "getSimImei exception: ", e11);
            return "";
        }
    }

    @Override // fh0.AbstractC14498a
    /* renamed from: k */
    public final String mo51028k() {
        return this.f42863g.getSimOperator();
    }

    @Override // fh0.AbstractC14498a
    /* renamed from: l */
    public final String mo51029l() {
        return this.f42863g.getSimOperatorName();
    }

    @Override // fh0.AbstractC14498a
    /* renamed from: n */
    public final String mo51031n() {
        if (Build.VERSION.SDK_INT < 29) {
            return this.f42863g.getSubscriberId();
        }
        return null;
    }

    @Override // fh0.AbstractC14498a
    /* renamed from: p */
    public final boolean mo51033p() {
        return this.f42863g.isNetworkRoaming();
    }

    @Override // fh0.AbstractC14498a
    /* renamed from: q */
    public final boolean mo51034q() {
        if (ContextCompat.m6897a(this.f42864h, "android.permission.READ_PHONE_STATE") == 0 && Build.VERSION.SDK_INT >= 29) {
            return this.f42863g.isDataRoamingEnabled();
        }
        return false;
    }
}
