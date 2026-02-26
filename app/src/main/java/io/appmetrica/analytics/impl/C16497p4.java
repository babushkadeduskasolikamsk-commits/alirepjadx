package io.appmetrica.analytics.impl;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus;
import io.appmetrica.analytics.internal.IdentifiersResult;

/* renamed from: io.appmetrica.analytics.impl.p4 */
/* loaded from: classes6.dex */
public final class C16497p4 {

    /* renamed from: a */
    public final IdentifiersResult f48321a;

    /* renamed from: b */
    public final IdentifiersResult f48322b;

    /* renamed from: c */
    public final IdentifiersResult f48323c;

    /* renamed from: d */
    public final IdentifiersResult f48324d;

    /* renamed from: e */
    public final IdentifiersResult f48325e;

    /* renamed from: f */
    public final IdentifiersResult f48326f;

    /* renamed from: g */
    public final IdentifiersResult f48327g;

    /* renamed from: h */
    public final IdentifiersResult f48328h;

    /* renamed from: i */
    public final IdentifiersResult f48329i;

    /* renamed from: j */
    public final IdentifiersResult f48330j;

    /* renamed from: k */
    public final IdentifiersResult f48331k;

    /* renamed from: l */
    public final long f48332l;

    /* renamed from: m */
    public final long f48333m;

    /* renamed from: n */
    public final C15863P9 f48334n;

    public C16497p4(IdentifiersResult identifiersResult, IdentifiersResult identifiersResult2, IdentifiersResult identifiersResult3, IdentifiersResult identifiersResult4, IdentifiersResult identifiersResult5, IdentifiersResult identifiersResult6, IdentifiersResult identifiersResult7, IdentifiersResult identifiersResult8, IdentifiersResult identifiersResult9, IdentifiersResult identifiersResult10, IdentifiersResult identifiersResult11, long j11, long j12, C15863P9 c15863p9) {
        this.f48321a = identifiersResult;
        this.f48322b = identifiersResult2;
        this.f48323c = identifiersResult3;
        this.f48324d = identifiersResult4;
        this.f48325e = identifiersResult5;
        this.f48326f = identifiersResult6;
        this.f48327g = identifiersResult7;
        this.f48328h = identifiersResult8;
        this.f48329i = identifiersResult9;
        this.f48330j = identifiersResult10;
        this.f48331k = identifiersResult11;
        this.f48332l = j11;
        this.f48333m = j12;
        this.f48334n = c15863p9;
    }

    /* renamed from: a */
    public static IdentifiersResult m55217a(Bundle bundle, String str) {
        Parcelable parcelable;
        Bundle bundle2 = bundle.getBundle(str);
        ClassLoader classLoader = IdentifiersResult.class.getClassLoader();
        if (bundle2 == null) {
            parcelable = null;
        } else {
            bundle2.setClassLoader(classLoader);
            parcelable = bundle2.getParcelable("value");
        }
        IdentifiersResult identifiersResult = (IdentifiersResult) parcelable;
        return identifiersResult == null ? new IdentifiersResult(null, IdentifierStatus.UNKNOWN, "bundle serialization error") : identifiersResult;
    }

    /* renamed from: b */
    public final void m55219b(Bundle bundle) {
        IdentifiersResult identifiersResult = this.f48321a;
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable("value", identifiersResult);
        bundle.putBundle("Uuid", bundle2);
        IdentifiersResult identifiersResult2 = this.f48322b;
        Bundle bundle3 = new Bundle();
        bundle3.putParcelable("value", identifiersResult2);
        bundle.putBundle("DeviceId", bundle3);
        IdentifiersResult identifiersResult3 = this.f48323c;
        Bundle bundle4 = new Bundle();
        bundle4.putParcelable("value", identifiersResult3);
        bundle.putBundle("DeviceIdHash", bundle4);
        IdentifiersResult identifiersResult4 = this.f48324d;
        Bundle bundle5 = new Bundle();
        bundle5.putParcelable("value", identifiersResult4);
        bundle.putBundle("AdUrlReport", bundle5);
        IdentifiersResult identifiersResult5 = this.f48325e;
        Bundle bundle6 = new Bundle();
        bundle6.putParcelable("value", identifiersResult5);
        bundle.putBundle("AdUrlGet", bundle6);
        IdentifiersResult identifiersResult6 = this.f48326f;
        Bundle bundle7 = new Bundle();
        bundle7.putParcelable("value", identifiersResult6);
        bundle.putBundle("Clids", bundle7);
        IdentifiersResult identifiersResult7 = this.f48327g;
        Bundle bundle8 = new Bundle();
        bundle8.putParcelable("value", identifiersResult7);
        bundle.putBundle("RequestClids", bundle8);
        IdentifiersResult identifiersResult8 = this.f48328h;
        Bundle bundle9 = new Bundle();
        bundle9.putParcelable("value", identifiersResult8);
        bundle.putBundle("GAID", bundle9);
        IdentifiersResult identifiersResult9 = this.f48329i;
        Bundle bundle10 = new Bundle();
        bundle10.putParcelable("value", identifiersResult9);
        bundle.putBundle("HOAID", bundle10);
        IdentifiersResult identifiersResult10 = this.f48330j;
        Bundle bundle11 = new Bundle();
        bundle11.putParcelable("value", identifiersResult10);
        bundle.putBundle("YANDEX_ADV_ID", bundle11);
        IdentifiersResult identifiersResult11 = this.f48331k;
        Bundle bundle12 = new Bundle();
        bundle12.putParcelable("value", identifiersResult11);
        bundle.putBundle("CUSTOM_SDK_HOSTS", bundle12);
        bundle.putLong("ServerTimeOffset", this.f48332l);
        bundle.putLong("NextStartupTime", this.f48333m);
        C15863P9 c15863p9 = this.f48334n;
        Bundle bundle13 = new Bundle();
        bundle13.putParcelable("value", c15863p9);
        bundle.putBundle("features", bundle13);
    }

    public final String toString() {
        return "ClientIdentifiersHolder{mUuidData=" + this.f48321a + ", mDeviceIdData=" + this.f48322b + ", mDeviceIdHashData=" + this.f48323c + ", mReportAdUrlData=" + this.f48324d + ", mGetAdUrlData=" + this.f48325e + ", mResponseClidsData=" + this.f48326f + ", mClientClidsForRequestData=" + this.f48327g + ", mGaidData=" + this.f48328h + ", mHoaidData=" + this.f48329i + ", yandexAdvIdData=" + this.f48330j + ", customSdkHostsData=" + this.f48331k + ", customSdkHosts=" + this.f48331k + ", mServerTimeOffset=" + this.f48332l + ", nextStartupTime=" + this.f48333m + ", features=" + this.f48334n + '}';
    }

    /* renamed from: a */
    public static C15863P9 m55215a(Bundle bundle) {
        Parcelable parcelable;
        Bundle bundle2 = bundle.getBundle("features");
        ClassLoader classLoader = C15863P9.class.getClassLoader();
        if (bundle2 == null) {
            parcelable = null;
        } else {
            bundle2.setClassLoader(classLoader);
            parcelable = bundle2.getParcelable("value");
        }
        C15863P9 c15863p9 = (C15863P9) parcelable;
        return c15863p9 == null ? new C15863P9(null, IdentifierStatus.UNKNOWN, "bundle serialization error") : c15863p9;
    }

    /* renamed from: a */
    public static IdentifiersResult m55218a(String str) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        return new IdentifiersResult(str, zIsEmpty ? IdentifierStatus.UNKNOWN : IdentifierStatus.OK, zIsEmpty ? "no identifier in startup state" : null);
    }

    /* renamed from: a */
    public static C15863P9 m55216a(Boolean bool) {
        boolean z11 = bool != null;
        return new C15863P9(bool, z11 ? IdentifierStatus.OK : IdentifierStatus.UNKNOWN, z11 ? null : "no identifier in startup state");
    }
}
