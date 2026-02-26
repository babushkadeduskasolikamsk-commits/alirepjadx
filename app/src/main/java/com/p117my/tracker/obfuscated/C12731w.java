package com.p117my.tracker.obfuscated;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.text.TextUtils;
import com.p117my.tracker.obfuscated.C12684k0;

/* renamed from: com.my.tracker.obfuscated.w */
/* loaded from: classes.dex */
public final class C12731w {
    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m46446a(Context context, C12732w0 c12732w0, C12691m c12691m, C12716s0 c12716s0) {
        String str;
        String str2;
        C12732w0 c12732w02;
        char c11;
        String str3;
        PackageInfo packageInfoM46051a = AbstractC12670h.m46051a(context);
        if (packageInfoM46051a != null) {
            String string = Build.VERSION.SDK_INT >= 28 ? Long.toString(packageInfoM46051a.getLongVersionCode()) : Integer.toString(packageInfoM46051a.versionCode);
            str = packageInfoM46051a.versionName;
            str2 = string;
        } else {
            str = "";
            str2 = str;
        }
        C12688l0 c12688l0M46097a = C12688l0.m46097a(context);
        String strM46098a = c12688l0M46097a.m46098a();
        String strM46476g = c12732w0.m46476g();
        if (strM46476g.equals(c12688l0M46097a.m46106b())) {
            c12732w02 = c12732w0;
            if (str2.equals(strM46098a)) {
                c11 = 0;
            } else {
                if (strM46098a.isEmpty()) {
                    str3 = "InstallHandler: tracking update";
                } else {
                    str3 = "InstallHandler: tracking update from" + strM46098a + " to " + str2;
                }
                C12728v0.m46439a(str3);
                c12691m.m46212a(c12688l0M46097a.m46111d(), strM46098a, str, str2, AbstractC12670h.m46052b(context));
                c11 = 2;
            }
        } else {
            C12728v0.m46439a("InstallHandler: tracking install");
            long jM46433b = packageInfoM46051a != null ? C12724u0.m46433b(packageInfoM46051a.firstInstallTime) : 0L;
            c12732w02 = c12732w0;
            C12684k0 c12684k0M46072a = C12684k0.m46072a(c12691m, c12732w02, context);
            C12684k0.a aVarM46074a = c12684k0M46072a.m46074a();
            c12691m.m46205a(jM46433b, AbstractC12670h.m46052b(context), aVarM46074a);
            if (aVarM46074a == null) {
                c12684k0M46072a.m46078c();
            }
            c12688l0M46097a.m46114e(strM46476g);
            c11 = 1;
        }
        long jM46119h = c12688l0M46097a.m46119h();
        long jM46431a = C12724u0.m46431a();
        String strM46460b = c12732w02.m46460b();
        if (!TextUtils.isEmpty(strM46460b)) {
            if (jM46431a - jM46119h < 604800 || jM46119h == 0) {
                C12728v0.m46439a("InstallHandler: tracking apkPreinstallParams");
                c12691m.m46220b(strM46460b);
            } else {
                C12728v0.m46439a("InstallHandler: can't track apkPreinstallParams, tracking period has ended");
            }
        }
        if (c11 == 0) {
            C12728v0.m46439a("InstallHandler: no install/update");
            c12716s0.m46414a(jM46119h);
            return;
        }
        if (c11 == 1) {
            c12688l0M46097a.m46100a(jM46431a);
            c12716s0.m46414a(jM46431a);
        } else if (c11 == 2) {
            c12716s0.m46414a(jM46119h);
        }
        c12688l0M46097a.m46112d(str2);
        c12688l0M46097a.m46118g(str);
        c12688l0M46097a.m46107b(jM46431a);
    }

    /* renamed from: a */
    public static void m46447a(final C12732w0 c12732w0, final C12691m c12691m, final C12716s0 c12716s0, final Context context) {
        C12650d.m45994a(new Runnable() { // from class: com.my.tracker.obfuscated.g3
            @Override // java.lang.Runnable
            public final void run() {
                C12731w.m46446a(context, c12732w0, c12691m, c12716s0);
            }
        });
    }
}
