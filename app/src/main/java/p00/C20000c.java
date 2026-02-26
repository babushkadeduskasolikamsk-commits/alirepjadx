package p00;

import android.app.AppOpsManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Binder;
import android.os.Process;
import n00.AbstractC19281o;

/* renamed from: p00.c */
/* loaded from: classes.dex */
public class C20000c {

    /* renamed from: a */
    public final Context f58720a;

    public C20000c(Context context) {
        this.f58720a = context;
    }

    /* renamed from: a */
    public int m64261a(String str) {
        return this.f58720a.checkCallingOrSelfPermission(str);
    }

    /* renamed from: b */
    public int m64262b(String str, String str2) {
        return this.f58720a.getPackageManager().checkPermission(str, str2);
    }

    /* renamed from: c */
    public ApplicationInfo m64263c(String str, int i11) {
        return this.f58720a.getPackageManager().getApplicationInfo(str, i11);
    }

    /* renamed from: d */
    public CharSequence m64264d(String str) {
        Context context = this.f58720a;
        return context.getPackageManager().getApplicationLabel(context.getPackageManager().getApplicationInfo(str, 0));
    }

    /* renamed from: e */
    public PackageInfo m64265e(String str, int i11) {
        return this.f58720a.getPackageManager().getPackageInfo(str, i11);
    }

    /* renamed from: f */
    public boolean m64266f() {
        if (Binder.getCallingUid() == Process.myUid()) {
            return AbstractC19999b.m64260a(this.f58720a);
        }
        if (!AbstractC19281o.m61936e()) {
            return false;
        }
        Context context = this.f58720a;
        String nameForUid = context.getPackageManager().getNameForUid(Binder.getCallingUid());
        if (nameForUid != null) {
            return context.getPackageManager().isInstantApp(nameForUid);
        }
        return false;
    }

    /* renamed from: g */
    public final boolean m64267g(int i11, String str) {
        try {
            AppOpsManager appOpsManager = (AppOpsManager) this.f58720a.getSystemService("appops");
            if (appOpsManager == null) {
                throw new NullPointerException("context.getSystemService(Context.APP_OPS_SERVICE) is null");
            }
            appOpsManager.checkPackage(i11, str);
            return true;
        } catch (SecurityException unused) {
            return false;
        }
    }
}
