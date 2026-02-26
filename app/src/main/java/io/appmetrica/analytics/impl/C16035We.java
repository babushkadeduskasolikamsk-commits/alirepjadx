package io.appmetrica.analytics.impl;

import android.content.ContentValues;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import android.os.ResultReceiver;
import android.text.TextUtils;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import io.appmetrica.analytics.AppMetrica;
import io.appmetrica.analytics.AppMetricaConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* renamed from: io.appmetrica.analytics.impl.We */
/* loaded from: classes6.dex */
public final class C16035We implements Parcelable {

    /* renamed from: a */
    public final ContentValues f47023a;

    /* renamed from: b */
    public final ResultReceiver f47024b;

    /* renamed from: c */
    public static final String f47022c = UUID.randomUUID().toString();
    public static final Parcelable.Creator<C16035We> CREATOR = new C16011Ve();

    public C16035We(Context context, ResultReceiver resultReceiver) {
        ContentValues contentValues = new ContentValues();
        this.f47023a = contentValues;
        contentValues.put("PROCESS_CFG_PROCESS_ID", Integer.valueOf(Process.myPid()));
        contentValues.put("PROCESS_CFG_PROCESS_SESSION_ID", f47022c);
        contentValues.put("PROCESS_CFG_SDK_API_LEVEL", Integer.valueOf(AppMetrica.getLibraryApiLevel()));
        contentValues.put("PROCESS_CFG_PACKAGE_NAME", context.getPackageName());
        this.f47024b = resultReceiver;
    }

    /* renamed from: a */
    public final void m54386a(AppMetricaConfig appMetricaConfig) {
        Object obj = appMetricaConfig.additionalConfig.get("YMM_clids");
        Map map = obj instanceof Map ? (Map) obj : null;
        if (map != null) {
            HashMap mapM54163b = AbstractC15899Ql.m54163b(map);
            synchronized (this) {
                this.f47023a.put("PROCESS_CFG_CLIDS", AbstractC16055Xa.m54437b(mapM54163b));
            }
        }
    }

    /* renamed from: b */
    public final void m54388b(AppMetricaConfig appMetricaConfig) {
        List<String> list = appMetricaConfig.customHosts;
        if (list != null) {
            synchronized (this) {
                this.f47023a.put("PROCESS_CFG_CUSTOM_HOSTS", AbstractC16055Xa.m54436b(list));
            }
        }
    }

    /* renamed from: c */
    public final void m54390c(AppMetricaConfig appMetricaConfig) {
        String str = (String) appMetricaConfig.additionalConfig.get("YMM_distributionReferrer");
        if (str != null) {
            synchronized (this) {
                this.f47023a.put("PROCESS_CFG_DISTRIBUTION_REFERRER", str);
            }
            m54397j();
        }
    }

    /* renamed from: d */
    public final String m54391d() {
        return this.f47023a.getAsString("PROCESS_CFG_DISTRIBUTION_REFERRER");
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* renamed from: e */
    public final String m54392e() {
        return this.f47023a.getAsString("PROCESS_CFG_INSTALL_REFERRER_SOURCE");
    }

    /* renamed from: f */
    public final String m54393f() {
        return this.f47023a.getAsString("PROCESS_CFG_PACKAGE_NAME");
    }

    /* renamed from: g */
    public final Integer m54394g() {
        return this.f47023a.getAsInteger("PROCESS_CFG_PROCESS_ID");
    }

    /* renamed from: h */
    public final String m54395h() {
        return this.f47023a.getAsString("PROCESS_CFG_PROCESS_SESSION_ID");
    }

    /* renamed from: i */
    public final boolean m54396i() {
        return this.f47023a.containsKey("PROCESS_CFG_CUSTOM_HOSTS");
    }

    /* renamed from: j */
    public final synchronized void m54397j() {
        this.f47023a.put("PROCESS_CFG_INSTALL_REFERRER_SOURCE", MtopJSBridge.MtopJSParam.API);
    }

    public final String toString() {
        return "ProcessConfiguration{mParamsMapping=" + this.f47023a + ", mDataResultReceiver=" + this.f47024b + '}';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("CFG_KEY_PROCESS_ENVIRONMENT", this.f47023a);
        bundle.putParcelable("CFG_KEY_PROCESS_ENVIRONMENT_RECEIVER", this.f47024b);
        parcel.writeBundle(bundle);
    }

    /* renamed from: a */
    public final HashMap m54385a() {
        return AbstractC16055Xa.m54439c(this.f47023a.getAsString("PROCESS_CFG_CLIDS"));
    }

    /* renamed from: b */
    public final ArrayList m54387b() {
        String asString = this.f47023a.getAsString("PROCESS_CFG_CUSTOM_HOSTS");
        if (TextUtils.isEmpty(asString)) {
            return null;
        }
        return AbstractC16055Xa.m54438b(asString);
    }

    /* renamed from: c */
    public final ResultReceiver m54389c() {
        return this.f47024b;
    }

    public C16035We(C16035We c16035We) {
        synchronized (c16035We) {
            this.f47023a = new ContentValues(c16035We.f47023a);
            this.f47024b = c16035We.f47024b;
        }
    }

    public C16035We(ContentValues contentValues, ResultReceiver resultReceiver) {
        this.f47023a = contentValues == null ? new ContentValues() : contentValues;
        this.f47024b = resultReceiver;
    }
}
