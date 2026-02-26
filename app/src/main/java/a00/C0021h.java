package a00;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import android.os.RemoteException;
import android.os.StrictMode;
import android.util.Log;
import com.google.android.gms.dynamite.DynamiteModule;
import d00.AbstractC13910m;

/* renamed from: a00.h */
/* loaded from: classes.dex */
public class C0021h {

    /* renamed from: c */
    public static C0021h f37c;

    /* renamed from: a */
    public final Context f38a;

    /* renamed from: b */
    public volatile String f39b;

    public C0021h(Context context) {
        this.f38a = context.getApplicationContext();
    }

    /* renamed from: a */
    public static C0021h m66a(Context context) {
        AbstractC13910m.m49335l(context);
        synchronized (C0021h.class) {
            try {
                if (f37c == null) {
                    AbstractC0040z.m82a(context);
                    f37c = new C0021h(context);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f37c;
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x00c3, code lost:
    
        r5 = r9;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean m67d(android.content.pm.PackageInfo r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 231
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: a00.C0021h.m67d(android.content.pm.PackageInfo, boolean):boolean");
    }

    /* renamed from: f */
    public static AbstractBinderC0035u m68f(PackageInfo packageInfo, AbstractBinderC0035u... abstractBinderC0035uArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr == null || signatureArr.length != 1) {
            return null;
        }
        BinderC0036v binderC0036v = new BinderC0036v(packageInfo.signatures[0].toByteArray());
        for (int i11 = 0; i11 < abstractBinderC0035uArr.length; i11++) {
            if (abstractBinderC0035uArr[i11].equals(binderC0036v)) {
                return abstractBinderC0035uArr[i11];
            }
        }
        return null;
    }

    /* renamed from: b */
    public boolean m69b(PackageInfo packageInfo) {
        if (packageInfo == null) {
            return false;
        }
        if (m67d(packageInfo, false)) {
            return true;
        }
        return m67d(packageInfo, true) && AbstractC0019g.m52g(this.f38a);
    }

    /* renamed from: c */
    public boolean m70c(int i11) throws PackageManager.NameNotFoundException {
        C0020g0 c0020g0M61c;
        int length;
        String[] packagesForUid = this.f38a.getPackageManager().getPackagesForUid(i11);
        if (packagesForUid != null && (length = packagesForUid.length) != 0) {
            c0020g0M61c = null;
            int i12 = 0;
            while (true) {
                if (i12 >= length) {
                    AbstractC13910m.m49335l(c0020g0M61c);
                    break;
                }
                c0020g0M61c = m71e(packagesForUid[i12], false, false);
                if (c0020g0M61c.f33a) {
                    break;
                }
                i12++;
            }
        } else {
            c0020g0M61c = C0020g0.m61c("no pkgs");
        }
        c0020g0M61c.m65e();
        return c0020g0M61c.f33a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v4, types: [android.os.StrictMode$ThreadPolicy] */
    /* JADX WARN: Type inference failed for: r8v6, types: [int] */
    /* renamed from: e */
    public final C0020g0 m71e(String str, boolean z11, boolean z12) throws PackageManager.NameNotFoundException {
        C0020g0 c0020g0M61c;
        ApplicationInfo applicationInfo;
        if (str == null) {
            return C0020g0.m61c("null pkg");
        }
        if (str.equals(this.f39b)) {
            return C0020g0.m60b();
        }
        AbstractBinderC0038x abstractBinderC0038x = AbstractC0040z.f56a;
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            try {
                AbstractC0040z.m83b();
            } catch (RemoteException | DynamiteModule.LoadingException e11) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e11);
            }
            if (AbstractC0040z.f62g.mo49356g()) {
                C0014d0 c0014d0 = new C0014d0(null);
                c0014d0.m27a(str);
                c0014d0.m28b(AbstractC0019g.m52g(this.f38a));
                c0014d0.m29c(true);
                c0020g0M61c = AbstractC0040z.m84c(c0014d0.m30d());
            } else {
                threadPolicyAllowThreadDiskReads = Build.VERSION.SDK_INT;
                try {
                    PackageInfo packageInfo = this.f38a.getPackageManager().getPackageInfo(str, threadPolicyAllowThreadDiskReads >= 28 ? 134217792 : 64);
                    boolean zM52g = AbstractC0019g.m52g(this.f38a);
                    if (packageInfo == null) {
                        c0020g0M61c = C0020g0.m61c("null pkg");
                    } else {
                        Signature[] signatureArr = packageInfo.signatures;
                        if (signatureArr == null || signatureArr.length != 1) {
                            c0020g0M61c = C0020g0.m61c("single cert required");
                        } else {
                            BinderC0036v binderC0036v = new BinderC0036v(packageInfo.signatures[0].toByteArray());
                            String str2 = packageInfo.packageName;
                            C0020g0 c0020g0M85d = AbstractC0040z.m85d(str2, binderC0036v, zM52g, false);
                            c0020g0M61c = (!c0020g0M85d.f33a || (applicationInfo = packageInfo.applicationInfo) == null || (applicationInfo.flags & 2) == 0 || !AbstractC0040z.m85d(str2, binderC0036v, false, true).f33a) ? c0020g0M85d : C0020g0.m61c("debuggable release cert app rejected");
                        }
                    }
                } catch (PackageManager.NameNotFoundException e12) {
                    return C0020g0.m62d("no pkg ".concat(str), e12);
                }
            }
            if (c0020g0M61c.f33a) {
                this.f39b = str;
            }
            return c0020g0M61c;
        } finally {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
        }
    }
}
