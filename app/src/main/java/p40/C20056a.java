package p40;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import androidx.core.content.ContextCompat;
import h40.InterfaceC15042c;

/* renamed from: p40.a */
/* loaded from: classes.dex */
public class C20056a {

    /* renamed from: a */
    public final Context f58810a;

    /* renamed from: b */
    public final SharedPreferences f58811b;

    /* renamed from: c */
    public final InterfaceC15042c f58812c;

    /* renamed from: d */
    public boolean f58813d;

    public C20056a(Context context, String str, InterfaceC15042c interfaceC15042c) {
        Context contextM64350a = m64350a(context);
        this.f58810a = contextM64350a;
        this.f58811b = contextM64350a.getSharedPreferences("com.google.firebase.common.prefs:" + str, 0);
        this.f58812c = interfaceC15042c;
        this.f58813d = m64352c();
    }

    /* renamed from: a */
    public static Context m64350a(Context context) {
        return Build.VERSION.SDK_INT < 24 ? context : ContextCompat.m6898b(context);
    }

    /* renamed from: b */
    public synchronized boolean m64351b() {
        return this.f58813d;
    }

    /* renamed from: c */
    public final boolean m64352c() {
        return this.f58811b.contains("firebase_data_collection_default_enabled") ? this.f58811b.getBoolean("firebase_data_collection_default_enabled", true) : m64353d();
    }

    /* renamed from: d */
    public final boolean m64353d() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        try {
            PackageManager packageManager = this.f58810a.getPackageManager();
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(this.f58810a.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_data_collection_default_enabled")) {
                return true;
            }
            return applicationInfo.metaData.getBoolean("firebase_data_collection_default_enabled");
        } catch (PackageManager.NameNotFoundException unused) {
            return true;
        }
    }
}
