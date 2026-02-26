package com.google.android.play.core.appupdate;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.google.android.gms.tasks.Task;
import com.google.android.play.core.install.InstallException;
import i10.AbstractC15274l;
import i10.C15270j;
import io.appmetrica.analytics.plugins.PluginErrorDetails;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import n20.AbstractC19344b0;
import n20.AbstractC19345c;
import n20.AbstractC19356n;
import n20.C19342a0;
import n20.C19358p;

/* renamed from: com.google.android.play.core.appupdate.t */
/* loaded from: classes5.dex */
public final class C11145t {

    /* renamed from: e */
    public static final C19358p f34809e = new C19358p("AppUpdateService");

    /* renamed from: f */
    public static final Intent f34810f = new Intent("com.google.android.play.core.install.BIND_UPDATE_SERVICE").setPackage("com.android.vending");

    /* renamed from: a */
    public C19342a0 f34811a;

    /* renamed from: b */
    public final String f34812b;

    /* renamed from: c */
    public final Context f34813c;

    /* renamed from: d */
    public final C11147v f34814d;

    public C11145t(Context context, C11147v c11147v) {
        this.f34812b = context.getPackageName();
        this.f34813c = context;
        this.f34814d = c11147v;
        if (AbstractC19345c.m62085a(context)) {
            this.f34811a = new C19342a0(AbstractC19344b0.m62084a(context), f34809e, "AppUpdateService", f34810f, C11141p.f34800a, null);
        }
    }

    /* renamed from: b */
    public static /* bridge */ /* synthetic */ Bundle m40410b(C11145t c11145t, String str) {
        Integer numValueOf;
        Bundle bundle = new Bundle();
        bundle.putAll(m40414g());
        bundle.putString("package.name", str);
        try {
            numValueOf = Integer.valueOf(c11145t.f34813c.getPackageManager().getPackageInfo(c11145t.f34813c.getPackageName(), 0).versionCode);
        } catch (PackageManager.NameNotFoundException unused) {
            f34809e.m62096a("The current version of the app could not be retrieved", new Object[0]);
            numValueOf = null;
        }
        if (numValueOf != null) {
            bundle.putInt("app.version.code", numValueOf.intValue());
        }
        return bundle;
    }

    /* renamed from: d */
    public static /* bridge */ /* synthetic */ C11124a m40411d(C11145t c11145t, Bundle bundle, String str) {
        int i11 = bundle.getInt("version.code", -1);
        int i12 = bundle.getInt("update.availability");
        int i13 = bundle.getInt("install.status", 0);
        Integer numValueOf = bundle.getInt("client.version.staleness", -1) == -1 ? null : Integer.valueOf(bundle.getInt("client.version.staleness"));
        int i14 = bundle.getInt("in.app.update.priority", 0);
        long j11 = bundle.getLong("bytes.downloaded");
        long j12 = bundle.getLong("total.bytes.to.download");
        long j13 = bundle.getLong("additional.size.required");
        long jM40419a = c11145t.f34814d.m40419a();
        PendingIntent pendingIntent = (PendingIntent) bundle.getParcelable("blocking.intent");
        PendingIntent pendingIntent2 = (PendingIntent) bundle.getParcelable("nonblocking.intent");
        PendingIntent pendingIntent3 = (PendingIntent) bundle.getParcelable("blocking.destructive.intent");
        PendingIntent pendingIntent4 = (PendingIntent) bundle.getParcelable("nonblocking.destructive.intent");
        HashMap map = new HashMap();
        map.put("blocking.destructive.intent", m40416i(bundle.getIntegerArrayList("update.precondition.failures:blocking.destructive.intent")));
        map.put("nonblocking.destructive.intent", m40416i(bundle.getIntegerArrayList("update.precondition.failures:nonblocking.destructive.intent")));
        map.put("blocking.intent", m40416i(bundle.getIntegerArrayList("update.precondition.failures:blocking.intent")));
        map.put("nonblocking.intent", m40416i(bundle.getIntegerArrayList("update.precondition.failures:nonblocking.intent")));
        return C11124a.m40384d(str, i11, i12, i13, numValueOf, i14, j11, j12, j13, jM40419a, pendingIntent, pendingIntent2, pendingIntent3, pendingIntent4, map);
    }

    /* renamed from: g */
    public static Bundle m40414g() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = new Bundle();
        Map mapM62094a = AbstractC19356n.m62094a("app_update");
        bundle2.putInt("playcore_version_code", ((Integer) mapM62094a.get("java")).intValue());
        if (mapM62094a.containsKey("native")) {
            bundle2.putInt("playcore_native_version", ((Integer) mapM62094a.get("native")).intValue());
        }
        if (mapM62094a.containsKey(PluginErrorDetails.Platform.UNITY)) {
            bundle2.putInt("playcore_unity_version", ((Integer) mapM62094a.get(PluginErrorDetails.Platform.UNITY)).intValue());
        }
        bundle.putAll(bundle2);
        bundle.putInt("playcore.version.code", 11004);
        return bundle;
    }

    /* renamed from: h */
    public static Task m40415h() {
        f34809e.m62096a("onError(%d)", -9);
        return AbstractC15274l.m53185d(new InstallException(-9));
    }

    /* renamed from: i */
    public static HashSet m40416i(ArrayList arrayList) {
        HashSet hashSet = new HashSet();
        if (arrayList != null) {
            hashSet.addAll(arrayList);
        }
        return hashSet;
    }

    /* renamed from: c */
    public final Task m40417c(String str) {
        if (this.f34811a == null) {
            return m40415h();
        }
        f34809e.m62098c("requestUpdateInfo(%s)", str);
        C15270j c15270j = new C15270j();
        this.f34811a.m62078s(new C11142q(this, c15270j, str, c15270j), c15270j);
        return c15270j.m53167a();
    }
}
