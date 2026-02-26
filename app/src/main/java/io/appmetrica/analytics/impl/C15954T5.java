package io.appmetrica.analytics.impl;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import io.appmetrica.analytics.billinginterface.internal.Period;
import io.appmetrica.analytics.billinginterface.internal.ProductInfo;
import io.appmetrica.analytics.billinginterface.internal.ProductType;
import io.appmetrica.analytics.coreapi.internal.event.CounterReportApi;
import io.appmetrica.analytics.coreapi.internal.permission.PermissionState;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import java.util.Collection;
import java.util.Currency;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: io.appmetrica.analytics.impl.T5 */
/* loaded from: classes6.dex */
public class C15954T5 implements CounterReportApi, Parcelable {
    public static final Parcelable.Creator<C15954T5> CREATOR = new C15930S5();

    /* renamed from: a */
    @Nullable
    protected String f46867a;

    /* renamed from: b */
    @Nullable
    protected String f46868b;

    /* renamed from: c */
    public String f46869c;

    /* renamed from: d */
    public int f46870d;

    /* renamed from: e */
    public int f46871e;

    /* renamed from: f */
    public Pair f46872f;

    /* renamed from: g */
    public int f46873g;

    /* renamed from: h */
    public String f46874h;

    /* renamed from: i */
    public long f46875i;

    /* renamed from: j */
    public long f46876j;

    /* renamed from: k */
    public EnumC16030W9 f46877k;

    /* renamed from: l */
    public EnumC16377k9 f46878l;

    /* renamed from: m */
    public Bundle f46879m;

    /* renamed from: n */
    public Boolean f46880n;

    /* renamed from: o */
    public Integer f46881o;

    /* renamed from: p */
    public Map f46882p;

    public C15954T5() {
        this("", 0);
    }

    /* renamed from: a */
    public final void m54265a(String str, String str2) {
        if (this.f46872f == null) {
            this.f46872f = new Pair(str, str2);
        }
    }

    @Nullable
    /* renamed from: b */
    public final Pair<String, String> m54266b() {
        return this.f46872f;
    }

    /* renamed from: c */
    public final void m54270c(@Nullable Bundle bundle) {
        this.f46879m = bundle;
    }

    /* renamed from: d */
    public final long m54272d() {
        return this.f46875i;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* renamed from: e */
    public final long m54274e() {
        return this.f46876j;
    }

    @Nullable
    /* renamed from: f */
    public final String m54275f() {
        return this.f46869c;
    }

    @NonNull
    /* renamed from: g */
    public final EnumC16030W9 m54276g() {
        return this.f46877k;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.event.CounterReportApi
    public final int getBytesTruncated() {
        return this.f46873g;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.event.CounterReportApi
    public final int getCustomType() {
        return this.f46871e;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.event.CounterReportApi
    @NonNull
    public final Map<String, byte[]> getExtras() {
        return this.f46882p;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.event.CounterReportApi
    @Nullable
    public final String getName() {
        return this.f46867a;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.event.CounterReportApi
    public final int getType() {
        return this.f46870d;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.event.CounterReportApi
    @Nullable
    public final String getValue() {
        return this.f46868b;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.event.CounterReportApi
    @Nullable
    public final byte[] getValueBytes() {
        String str = this.f46868b;
        if (str == null) {
            return null;
        }
        return Base64.decode(str, 0);
    }

    @Nullable
    /* renamed from: h */
    public final Integer m54277h() {
        return this.f46881o;
    }

    @Nullable
    /* renamed from: i */
    public final Bundle m54278i() {
        return this.f46879m;
    }

    @Nullable
    /* renamed from: j */
    public final String m54279j() {
        return this.f46874h;
    }

    @Nullable
    /* renamed from: k */
    public final EnumC16377k9 m54280k() {
        return this.f46878l;
    }

    /* renamed from: l */
    public final boolean m54281l() {
        return this.f46867a == null;
    }

    /* renamed from: m */
    public final boolean m54282m() {
        EnumC15935Sa enumC15935Sa = EnumC15935Sa.EVENT_TYPE_UNDEFINED;
        return -1 == this.f46870d;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.event.CounterReportApi
    public final void setBytesTruncated(int i11) {
        this.f46873g = i11;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.event.CounterReportApi
    public final void setCustomType(int i11) {
        this.f46871e = i11;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.event.CounterReportApi
    public final void setExtras(@NonNull Map<String, byte[]> map) {
        this.f46882p = map;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.event.CounterReportApi
    public void setName(@Nullable String str) {
        this.f46867a = str;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.event.CounterReportApi
    public final void setType(int i11) {
        this.f46870d = i11;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.event.CounterReportApi
    public void setValue(@Nullable String str) {
        this.f46868b = str;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.event.CounterReportApi
    public void setValueBytes(@Nullable byte[] bArr) {
        this.f46868b = bArr == null ? null : new String(Base64.encode(bArr, 0));
    }

    @NonNull
    public final String toString() {
        Locale locale = Locale.US;
        String str = this.f46867a;
        String str2 = EnumC15935Sa.m54226a(this.f46870d).f46849b;
        String strSubstring = this.f46868b;
        if (strSubstring == null) {
            strSubstring = null;
        } else if (strSubstring.length() > 500) {
            strSubstring = strSubstring.substring(0, 500);
        }
        return String.format(locale, "[event: %s, type: %s, value: %s]", str, str2, strSubstring);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        Bundle bundle = new Bundle();
        bundle.putString("CounterReport.Event", this.f46867a);
        bundle.putString("CounterReport.Value", this.f46868b);
        bundle.putInt("CounterReport.Type", this.f46870d);
        bundle.putInt("CounterReport.CustomType", this.f46871e);
        bundle.putInt("CounterReport.TRUNCATED", this.f46873g);
        bundle.putString("CounterReport.ProfileID", this.f46874h);
        bundle.putInt("CounterReport.UniquenessStatus", this.f46877k.f47019a);
        Bundle bundle2 = this.f46879m;
        if (bundle2 != null) {
            bundle.putParcelable("CounterReport.Payload", bundle2);
        }
        String str = this.f46869c;
        if (str != null) {
            bundle.putString("CounterReport.Environment", str);
        }
        Pair pair = this.f46872f;
        if (pair != null) {
            bundle.putString("CounterReport.AppEnvironmentDiffKey", (String) pair.first);
            bundle.putString("CounterReport.AppEnvironmentDiffValue", (String) pair.second);
        }
        bundle.putLong("CounterReport.CreationElapsedRealtime", this.f46875i);
        bundle.putLong("CounterReport.CreationTimestamp", this.f46876j);
        EnumC16377k9 enumC16377k9 = this.f46878l;
        if (enumC16377k9 != null) {
            bundle.putInt("CounterReport.Source", enumC16377k9.f48045a);
        }
        Boolean bool = this.f46880n;
        if (bool != null) {
            bundle.putBoolean("CounterReport.AttributionIdChanged", bool.booleanValue());
        }
        Integer num = this.f46881o;
        if (num != null) {
            bundle.putInt("CounterReport.OpenId", num.intValue());
        }
        bundle.putBundle("CounterReport.Extras", CollectionUtils.mapToBundle(this.f46882p));
        parcel.writeBundle(bundle);
    }

    public C15954T5(@Nullable String str, int i11) {
        this("", str, i11);
    }

    @NonNull
    /* renamed from: e */
    public static C15954T5 m54259e(@NonNull C15954T5 c15954t5) {
        return m54250a(c15954t5, EnumC15935Sa.EVENT_TYPE_APP_UPDATE);
    }

    /* renamed from: b */
    public final void m54268b(@Nullable String str) {
        this.f46869c = str;
    }

    /* renamed from: c */
    public void mo54271c(@Nullable String str) {
        this.f46874h = str;
    }

    @NonNull
    /* renamed from: d */
    public final Bundle m54273d(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putParcelable("CounterReport.Object", this);
        return bundle;
    }

    public C15954T5(@Nullable String str, @Nullable String str2, int i11) {
        this(str, str2, i11, new SystemTimeProvider());
    }

    /* renamed from: a */
    public final void m54260a(long j11) {
        this.f46875i = j11;
    }

    /* renamed from: b */
    public final void m54267b(long j11) {
        this.f46876j = j11;
    }

    @Nullable
    /* renamed from: c */
    public final Boolean m54269c() {
        return this.f46880n;
    }

    @VisibleForTesting
    public C15954T5(@Nullable String str, @Nullable String str2, int i11, @NonNull SystemTimeProvider systemTimeProvider) {
        this.f46877k = EnumC16030W9.UNKNOWN;
        this.f46882p = new HashMap();
        this.f46867a = str2;
        this.f46870d = i11;
        this.f46868b = str;
        this.f46875i = systemTimeProvider.elapsedRealtime();
        this.f46876j = systemTimeProvider.currentTimeMillis();
    }

    @NonNull
    /* renamed from: b */
    public static C15954T5 m54255b(@Nullable Bundle bundle) {
        if (bundle != null) {
            try {
                C15954T5 c15954t5 = (C15954T5) bundle.getParcelable("CounterReport.Object");
                if (c15954t5 != null) {
                    return c15954t5;
                }
            } catch (Throwable unused) {
                return new C15954T5("", 0);
            }
        }
        return new C15954T5("", 0);
    }

    @NonNull
    /* renamed from: c */
    public static C15954T5 m54257c(@NonNull C15954T5 c15954t5) {
        return m54250a(c15954t5, EnumC15935Sa.EVENT_TYPE_INIT);
    }

    @NonNull
    /* renamed from: d */
    public static C15954T5 m54258d(@NonNull C15954T5 c15954t5) {
        C15954T5 c15954t52 = new C15954T5("", 0);
        c15954t52.f46876j = c15954t5.f46876j;
        c15954t52.f46875i = c15954t5.f46875i;
        c15954t52.f46872f = c15954t5.f46872f;
        c15954t52.f46869c = c15954t5.f46869c;
        c15954t52.f46879m = c15954t5.f46879m;
        c15954t52.f46882p = c15954t5.f46882p;
        c15954t52.f46874h = c15954t5.f46874h;
        return c15954t52;
    }

    /* renamed from: a */
    public final void m54261a(@NonNull EnumC16030W9 enumC16030W9) {
        this.f46877k = enumC16030W9;
    }

    /* renamed from: a */
    public final void m54262a(@Nullable EnumC16377k9 enumC16377k9) {
        this.f46878l = enumC16377k9;
    }

    /* renamed from: a */
    public final void m54263a(@Nullable Boolean bool) {
        this.f46880n = bool;
    }

    /* renamed from: a */
    public final void m54264a(@Nullable Integer num) {
        this.f46881o = num;
    }

    /* renamed from: a */
    public static Pair m54246a(Bundle bundle) {
        if (bundle.containsKey("CounterReport.AppEnvironmentDiffKey") && bundle.containsKey("CounterReport.AppEnvironmentDiffValue")) {
            return new Pair(bundle.getString("CounterReport.AppEnvironmentDiffKey"), bundle.getString("CounterReport.AppEnvironmentDiffValue"));
        }
        return null;
    }

    @NonNull
    /* renamed from: b */
    public static C15954T5 m54256b(@NonNull C15954T5 c15954t5) {
        return m54250a(c15954t5, EnumC15935Sa.EVENT_TYPE_FIRST_ACTIVATION);
    }

    /* renamed from: a */
    public static C15954T5 m54250a(C15954T5 c15954t5, EnumC15935Sa enumC15935Sa) {
        C15954T5 c15954t5M54258d = m54258d(c15954t5);
        c15954t5M54258d.f46870d = enumC15935Sa.f46848a;
        return c15954t5M54258d;
    }

    @NonNull
    /* renamed from: a */
    public static C15954T5 m54248a(@NonNull C15954T5 c15954t5) {
        return m54250a(c15954t5, EnumC15935Sa.EVENT_TYPE_ALIVE);
    }

    @NonNull
    /* renamed from: a */
    public static C15954T5 m54249a(@NonNull C15954T5 c15954t5, @NonNull C15644G9 c15644g9) {
        C15954T5 c15954t5M54250a = m54250a(c15954t5, EnumC15935Sa.EVENT_TYPE_START);
        c15954t5M54250a.setValueBytes(MessageNano.toByteArray(new C16452n9().fromModel(new C16427m9((String) c15644g9.f46148a.m54540a()))));
        c15954t5M54250a.f46876j = c15954t5.f46876j;
        c15954t5M54250a.f46875i = c15954t5.f46875i;
        return c15954t5M54250a;
    }

    @NonNull
    /* renamed from: a */
    public static C15954T5 m54252a(@NonNull C15954T5 c15954t5, @NonNull Collection<PermissionState> collection, @Nullable C15808N2 c15808n2, @NonNull C16320i2 c16320i2, @NonNull List<String> list) {
        String string;
        String str;
        C15954T5 c15954t5M54258d = m54258d(c15954t5);
        try {
            JSONArray jSONArray = new JSONArray();
            for (PermissionState permissionState : collection) {
                jSONArray.put(new JSONObject().put("name", permissionState.name).put("granted", permissionState.granted));
            }
            JSONObject jSONObject = new JSONObject();
            if (c15808n2 != null) {
                jSONObject.put("background_restricted", c15808n2.f46573b);
                EnumC15784M2 enumC15784M2 = c15808n2.f46572a;
                c16320i2.getClass();
                if (enumC15784M2 != null) {
                    int iOrdinal = enumC15784M2.ordinal();
                    if (iOrdinal == 0) {
                        str = "ACTIVE";
                    } else if (iOrdinal == 1) {
                        str = "WORKING_SET";
                    } else if (iOrdinal == 2) {
                        str = "FREQUENT";
                    } else if (iOrdinal == 3) {
                        str = "RARE";
                    } else if (iOrdinal == 4) {
                        str = "RESTRICTED";
                    }
                    jSONObject.put("app_standby_bucket", str);
                }
                str = null;
                jSONObject.put("app_standby_bucket", str);
            }
            string = new JSONObject().put("permissions", jSONArray).put("background_restrictions", jSONObject).put("available_providers", new JSONArray((Collection) list)).toString();
        } catch (Throwable unused) {
            string = "";
        }
        EnumC15935Sa enumC15935Sa = EnumC15935Sa.EVENT_TYPE_UNDEFINED;
        c15954t5M54258d.f46870d = 12288;
        c15954t5M54258d.setValue(string);
        return c15954t5M54258d;
    }

    @NonNull
    /* renamed from: a */
    public static C15954T5 m54251a(@NonNull C15954T5 c15954t5, @Nullable String str) {
        C15954T5 c15954t5M54258d = m54258d(c15954t5);
        EnumC15935Sa enumC15935Sa = EnumC15935Sa.EVENT_TYPE_UNDEFINED;
        c15954t5M54258d.f46870d = 12289;
        c15954t5M54258d.setValue(str);
        return c15954t5M54258d;
    }

    @NonNull
    /* renamed from: a */
    public static C15954T5 m54247a() {
        C15954T5 c15954t5 = new C15954T5("", 0);
        EnumC15935Sa enumC15935Sa = EnumC15935Sa.EVENT_TYPE_UNDEFINED;
        c15954t5.f46870d = 16384;
        return c15954t5;
    }

    @NonNull
    /* renamed from: a */
    public static C15954T5 m54253a(@NonNull C16158bf c16158bf) {
        String currencyCode = "";
        int i11 = 0;
        C15954T5 c15954t5 = new C15954T5("", "", 0);
        EnumC15935Sa enumC15935Sa = EnumC15935Sa.EVENT_TYPE_UNDEFINED;
        c15954t5.f46870d = 40976;
        ProductInfo productInfo = c16158bf.f47393a;
        C16361ji c16361ji = new C16361ji();
        c16361ji.f48005a = productInfo.quantity;
        c16361ji.f48010f = productInfo.priceMicros;
        try {
            currencyCode = Currency.getInstance(productInfo.priceCurrency).getCurrencyCode();
        } catch (Throwable unused) {
        }
        c16361ji.f48006b = currencyCode.getBytes();
        c16361ji.f48007c = productInfo.sku.getBytes();
        C16236ei c16236ei = new C16236ei();
        c16236ei.f47615a = productInfo.purchaseOriginalJson.getBytes();
        c16236ei.f47616b = productInfo.signature.getBytes();
        c16361ji.f48009e = c16236ei;
        c16361ji.f48011g = true;
        c16361ji.f48012h = 1;
        c16361ji.f48013i = AbstractC16132af.f47320a[productInfo.type.ordinal()] != 2 ? 1 : 2;
        C16336ii c16336ii = new C16336ii();
        c16336ii.f47922a = productInfo.purchaseToken.getBytes();
        c16336ii.f47923b = TimeUnit.MILLISECONDS.toSeconds(productInfo.purchaseTime);
        c16361ji.f48014j = c16336ii;
        if (productInfo.type == ProductType.SUBS) {
            C16311hi c16311hi = new C16311hi();
            c16311hi.f47839a = productInfo.autoRenewing;
            Period period = productInfo.subscriptionPeriod;
            if (period != null) {
                C16286gi c16286gi = new C16286gi();
                c16286gi.f47773a = period.number;
                int i12 = AbstractC16132af.f47321b[period.timeUnit.ordinal()];
                c16286gi.f47774b = i12 != 1 ? i12 != 2 ? i12 != 3 ? i12 != 4 ? 0 : 4 : 3 : 2 : 1;
                c16311hi.f47840b = c16286gi;
            }
            C16261fi c16261fi = new C16261fi();
            c16261fi.f47677a = productInfo.introductoryPriceMicros;
            Period period2 = productInfo.introductoryPricePeriod;
            if (period2 != null) {
                C16286gi c16286gi2 = new C16286gi();
                c16286gi2.f47773a = period2.number;
                int i13 = AbstractC16132af.f47321b[period2.timeUnit.ordinal()];
                if (i13 == 1) {
                    i11 = 1;
                } else if (i13 == 2) {
                    i11 = 2;
                } else if (i13 == 3) {
                    i11 = 3;
                } else if (i13 == 4) {
                    i11 = 4;
                }
                c16286gi2.f47774b = i11;
                c16261fi.f47678b = c16286gi2;
            }
            c16261fi.f47679c = productInfo.introductoryPriceCycles;
            c16311hi.f47841c = c16261fi;
            c16361ji.f48015k = c16311hi;
        }
        c15954t5.setValueBytes(MessageNano.toByteArray(c16361ji));
        return c15954t5;
    }

    @NonNull
    /* renamed from: a */
    public static C15954T5 m54254a(@NonNull String str) {
        C15954T5 c15954t5 = new C15954T5("", 0);
        EnumC15935Sa enumC15935Sa = EnumC15935Sa.EVENT_TYPE_UNDEFINED;
        c15954t5.f46870d = 12320;
        c15954t5.f46868b = str;
        c15954t5.f46878l = EnumC16377k9.JS;
        return c15954t5;
    }
}
