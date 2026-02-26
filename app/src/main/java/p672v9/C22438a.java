package p672v9;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import java.lang.ref.WeakReference;
import java.util.List;
import na.C19412b;

/* renamed from: v9.a */
/* loaded from: classes.dex */
public class C22438a {

    /* renamed from: e */
    public static C22438a f66673e = new C22438a();

    /* renamed from: c */
    public WeakReference f66676c;

    /* renamed from: a */
    public boolean f66674a = false;

    /* renamed from: b */
    public boolean f66675b = false;

    /* renamed from: d */
    public String f66677d = "";

    /* renamed from: h */
    public static C22438a m71626h() {
        return f66673e;
    }

    /* renamed from: f */
    public Activity m71627f() {
        WeakReference weakReference = this.f66676c;
        if (weakReference != null) {
            return (Activity) weakReference.get();
        }
        return null;
    }

    /* renamed from: g */
    public Fragment m71628g() {
        List<Fragment> listM9705F0;
        WeakReference weakReference = this.f66676c;
        if (weakReference == null) {
            return null;
        }
        Activity activity = (Activity) weakReference.get();
        if (!(activity instanceof AppCompatActivity) || (listM9705F0 = ((AppCompatActivity) activity).m9661l1().m9705F0()) == null || listM9705F0.isEmpty()) {
            return null;
        }
        for (Fragment fragment : listM9705F0) {
            if (fragment != null && fragment.m9586g3()) {
                return fragment;
            }
        }
        return null;
    }

    /* renamed from: i */
    public final void m71629i(Context context) throws PackageManager.NameNotFoundException {
        if (this.f66674a) {
            m71631k(context);
        }
    }

    /* renamed from: j */
    public void m71630j(Application application) {
        if (this.f66675b) {
            return;
        }
        m71632l(application);
        this.f66675b = true;
    }

    /* renamed from: k */
    public final void m71631k(Context context) throws PackageManager.NameNotFoundException {
        PackageInfo packageInfo;
        ResolveInfo resolveInfo;
        if (context == null) {
            return;
        }
        SystemClock.currentThreadTimeMillis();
        try {
            packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException unused) {
            packageInfo = null;
        }
        if (packageInfo == null) {
            return;
        }
        Intent intent = new Intent("android.intent.action.MAIN", (Uri) null);
        intent.addCategory("android.intent.category.LAUNCHER");
        intent.setPackage(packageInfo.packageName);
        List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 0);
        if (listQueryIntentActivities.size() > 0 && (resolveInfo = listQueryIntentActivities.get(0)) != null) {
            this.f66677d = resolveInfo.activityInfo.name;
        }
        SystemClock.currentThreadTimeMillis();
    }

    /* renamed from: l */
    public final void m71632l(Application application) {
        if (application == null) {
            return;
        }
        application.registerActivityLifecycleCallbacks(new a());
    }

    /* renamed from: m */
    public final void m71633m(Activity activity) {
        this.f66676c = new WeakReference(activity);
    }

    /* renamed from: n */
    public final void m71634n(Application application) {
        if (application == null || !this.f66674a) {
            return;
        }
        C19412b.m62215r(application).m62224w(300).m62223v(-65536).m62226y(11.0f).m62227z();
    }

    /* renamed from: v9.a$a */
    public class a implements Application.ActivityLifecycleCallbacks {
        public a() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) throws PackageManager.NameNotFoundException {
            if (C22438a.this.m71627f() == null && C22438a.this.f66674a) {
                C22438a.this.m71634n(activity.getApplication());
                C22438a.this.m71629i(activity);
            }
            if (activity != C22438a.this.m71627f()) {
                C22438a.this.m71633m(activity);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            if (C22438a.this.f66674a && activity != null && C22438a.this.f66677d.equals(activity.getClass().getName())) {
                C19412b.m62215r(activity.getApplication()).m62216A();
            }
            if (activity == C22438a.this.m71627f()) {
                C22438a.this.m71633m(null);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            if (activity != C22438a.this.m71627f()) {
                C22438a.this.m71633m(activity);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }
    }
}
