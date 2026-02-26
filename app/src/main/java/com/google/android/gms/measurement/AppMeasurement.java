package com.google.android.gms.measurement;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresPermission;
import androidx.annotation.Size;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.aliexpress.aer.webview.data.pojo.AerWebViewHeaders;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.internal.measurement.zzdd;
import com.google.android.gms.measurement.internal.AbstractC10530k8;
import com.google.android.gms.measurement.internal.C10433e7;
import com.google.android.gms.measurement.internal.InterfaceC10596oa;
import com.google.firebase.analytics.FirebaseAnalytics;
import d00.AbstractC13910m;
import d10.AbstractC13946c;
import d10.C13944a;
import d10.C13945b;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

@ShowFirstParty
@KeepForSdk
@Deprecated
/* loaded from: classes5.dex */
public class AppMeasurement {

    /* renamed from: b */
    public static volatile AppMeasurement f31386b;

    /* renamed from: a */
    public final AbstractC13946c f31387a;

    @ShowFirstParty
    @KeepForSdk
    public static class ConditionalUserProperty {

        @ShowFirstParty
        @Keep
        @KeepForSdk
        public boolean mActive;

        @NonNull
        @Keep
        @ShowFirstParty
        @KeepForSdk
        public String mAppId;

        @ShowFirstParty
        @Keep
        @KeepForSdk
        public long mCreationTimestamp;

        @NonNull
        @Keep
        public String mExpiredEventName;

        @NonNull
        @Keep
        public Bundle mExpiredEventParams;

        @NonNull
        @Keep
        @ShowFirstParty
        @KeepForSdk
        public String mName;

        @NonNull
        @Keep
        @ShowFirstParty
        @KeepForSdk
        public String mOrigin;

        @ShowFirstParty
        @Keep
        @KeepForSdk
        public long mTimeToLive;

        @NonNull
        @Keep
        public String mTimedOutEventName;

        @NonNull
        @Keep
        public Bundle mTimedOutEventParams;

        @NonNull
        @Keep
        @ShowFirstParty
        @KeepForSdk
        public String mTriggerEventName;

        @ShowFirstParty
        @Keep
        @KeepForSdk
        public long mTriggerTimeout;

        @NonNull
        @Keep
        public String mTriggeredEventName;

        @NonNull
        @Keep
        public Bundle mTriggeredEventParams;

        @ShowFirstParty
        @Keep
        @KeepForSdk
        public long mTriggeredTimestamp;

        @NonNull
        @Keep
        @ShowFirstParty
        @KeepForSdk
        public Object mValue;

        public ConditionalUserProperty(Bundle bundle) {
            AbstractC13910m.m49335l(bundle);
            this.mAppId = (String) AbstractC10530k8.m37168b(bundle, CommonUrlParts.APP_ID, String.class, null);
            this.mOrigin = (String) AbstractC10530k8.m37168b(bundle, AerWebViewHeaders.HEADER_KEY_ORIGIN, String.class, null);
            this.mName = (String) AbstractC10530k8.m37168b(bundle, "name", String.class, null);
            this.mValue = AbstractC10530k8.m37168b(bundle, "value", Object.class, null);
            this.mTriggerEventName = (String) AbstractC10530k8.m37168b(bundle, "trigger_event_name", String.class, null);
            this.mTriggerTimeout = ((Long) AbstractC10530k8.m37168b(bundle, "trigger_timeout", Long.class, 0L)).longValue();
            this.mTimedOutEventName = (String) AbstractC10530k8.m37168b(bundle, "timed_out_event_name", String.class, null);
            this.mTimedOutEventParams = (Bundle) AbstractC10530k8.m37168b(bundle, "timed_out_event_params", Bundle.class, null);
            this.mTriggeredEventName = (String) AbstractC10530k8.m37168b(bundle, "triggered_event_name", String.class, null);
            this.mTriggeredEventParams = (Bundle) AbstractC10530k8.m37168b(bundle, "triggered_event_params", Bundle.class, null);
            this.mTimeToLive = ((Long) AbstractC10530k8.m37168b(bundle, "time_to_live", Long.class, 0L)).longValue();
            this.mExpiredEventName = (String) AbstractC10530k8.m37168b(bundle, "expired_event_name", String.class, null);
            this.mExpiredEventParams = (Bundle) AbstractC10530k8.m37168b(bundle, "expired_event_params", Bundle.class, null);
            this.mActive = ((Boolean) AbstractC10530k8.m37168b(bundle, "active", Boolean.class, Boolean.FALSE)).booleanValue();
            this.mCreationTimestamp = ((Long) AbstractC10530k8.m37168b(bundle, "creation_timestamp", Long.class, 0L)).longValue();
            this.mTriggeredTimestamp = ((Long) AbstractC10530k8.m37168b(bundle, "triggered_timestamp", Long.class, 0L)).longValue();
        }
    }

    public AppMeasurement(C10433e7 c10433e7) {
        this.f31387a = new C13944a(c10433e7);
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @NonNull
    @Keep
    @Deprecated
    @RequiresPermission
    @ShowFirstParty
    @KeepForSdk
    public static AppMeasurement getInstance(@NonNull Context context) {
        if (f31386b == null) {
            synchronized (AppMeasurement.class) {
                if (f31386b == null) {
                    InterfaceC10596oa interfaceC10596oa = (InterfaceC10596oa) FirebaseAnalytics.class.getDeclaredMethod("getScionFrontendApiImplementation", Context.class, Bundle.class).invoke(null, context, null);
                    if (interfaceC10596oa != null) {
                        f31386b = new AppMeasurement(interfaceC10596oa);
                    } else {
                        f31386b = new AppMeasurement(C10433e7.m36866O(context, new zzdd(0L, 0L, true, null, null), null));
                    }
                }
            }
        }
        return f31386b;
    }

    @Keep
    public void beginAdUnitExposure(@NonNull @Size String str) {
        this.f31387a.mo37334f(str);
    }

    @ShowFirstParty
    @Keep
    @KeepForSdk
    public void clearConditionalUserProperty(@NonNull @Size String str, @NonNull String str2, @NonNull Bundle bundle) {
        this.f31387a.mo37340l(str, str2, bundle);
    }

    @Keep
    public void endAdUnitExposure(@NonNull @Size String str) {
        this.f31387a.mo37333e(str);
    }

    @Keep
    public long generateEventId() {
        return this.f31387a.mo37336h();
    }

    @NonNull
    @Keep
    public String getAppInstanceId() {
        return this.f31387a.mo37337i();
    }

    @NonNull
    @Keep
    @ShowFirstParty
    @KeepForSdk
    @WorkerThread
    public List<ConditionalUserProperty> getConditionalUserProperties(@NonNull String str, @NonNull @Size String str2) {
        List listMo37341m = this.f31387a.mo37341m(str, str2);
        ArrayList arrayList = new ArrayList(listMo37341m == null ? 0 : listMo37341m.size());
        Iterator it = listMo37341m.iterator();
        while (it.hasNext()) {
            arrayList.add(new ConditionalUserProperty((Bundle) it.next()));
        }
        return arrayList;
    }

    @NonNull
    @Keep
    public String getCurrentScreenClass() {
        return this.f31387a.mo37330b();
    }

    @NonNull
    @Keep
    public String getCurrentScreenName() {
        return this.f31387a.mo37329a();
    }

    @NonNull
    @Keep
    public String getGmpAppId() {
        return this.f31387a.mo37338j();
    }

    @Keep
    @ShowFirstParty
    @KeepForSdk
    @WorkerThread
    public int getMaxUserProperties(@NonNull @Size String str) {
        return this.f31387a.mo37335g(str);
    }

    @NonNull
    @Keep
    @VisibleForTesting
    @WorkerThread
    public Map<String, Object> getUserProperties(@NonNull String str, @NonNull @Size String str2, boolean z11) {
        return this.f31387a.mo37339k(str, str2, z11);
    }

    @ShowFirstParty
    @Keep
    public void logEventInternal(@NonNull String str, @NonNull String str2, @NonNull Bundle bundle) {
        this.f31387a.mo37331c(str, str2, bundle);
    }

    @ShowFirstParty
    @Keep
    @KeepForSdk
    public void setConditionalUserProperty(@NonNull ConditionalUserProperty conditionalUserProperty) {
        AbstractC13910m.m49335l(conditionalUserProperty);
        Bundle bundle = new Bundle();
        String str = conditionalUserProperty.mAppId;
        if (str != null) {
            bundle.putString(CommonUrlParts.APP_ID, str);
        }
        String str2 = conditionalUserProperty.mOrigin;
        if (str2 != null) {
            bundle.putString(AerWebViewHeaders.HEADER_KEY_ORIGIN, str2);
        }
        String str3 = conditionalUserProperty.mName;
        if (str3 != null) {
            bundle.putString("name", str3);
        }
        Object obj = conditionalUserProperty.mValue;
        if (obj != null) {
            AbstractC10530k8.m37167a(bundle, obj);
        }
        String str4 = conditionalUserProperty.mTriggerEventName;
        if (str4 != null) {
            bundle.putString("trigger_event_name", str4);
        }
        bundle.putLong("trigger_timeout", conditionalUserProperty.mTriggerTimeout);
        String str5 = conditionalUserProperty.mTimedOutEventName;
        if (str5 != null) {
            bundle.putString("timed_out_event_name", str5);
        }
        Bundle bundle2 = conditionalUserProperty.mTimedOutEventParams;
        if (bundle2 != null) {
            bundle.putBundle("timed_out_event_params", bundle2);
        }
        String str6 = conditionalUserProperty.mTriggeredEventName;
        if (str6 != null) {
            bundle.putString("triggered_event_name", str6);
        }
        Bundle bundle3 = conditionalUserProperty.mTriggeredEventParams;
        if (bundle3 != null) {
            bundle.putBundle("triggered_event_params", bundle3);
        }
        bundle.putLong("time_to_live", conditionalUserProperty.mTimeToLive);
        String str7 = conditionalUserProperty.mExpiredEventName;
        if (str7 != null) {
            bundle.putString("expired_event_name", str7);
        }
        Bundle bundle4 = conditionalUserProperty.mExpiredEventParams;
        if (bundle4 != null) {
            bundle.putBundle("expired_event_params", bundle4);
        }
        AbstractC13946c abstractC13946c = this.f31387a;
        bundle.putLong("creation_timestamp", conditionalUserProperty.mCreationTimestamp);
        bundle.putBoolean("active", conditionalUserProperty.mActive);
        bundle.putLong("triggered_timestamp", conditionalUserProperty.mTriggeredTimestamp);
        abstractC13946c.mo37332d(bundle);
    }

    public AppMeasurement(InterfaceC10596oa interfaceC10596oa) {
        this.f31387a = new C13945b(interfaceC10596oa);
    }
}
