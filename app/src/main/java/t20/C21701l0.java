package t20;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Bundle;
import com.google.android.play.core.splitinstall.internal.C11166a1;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* renamed from: t20.l0 */
/* loaded from: classes5.dex */
public final class C21701l0 {

    /* renamed from: c */
    public static final C11166a1 f64092c = new C11166a1("SplitInstallInfoProvider");

    /* renamed from: a */
    public final Context f64093a;

    /* renamed from: b */
    public final String f64094b;

    public C21701l0(Context context) {
        this.f64093a = context;
        this.f64094b = context.getPackageName();
    }

    /* renamed from: b */
    public static String m69499b(String str) {
        return str.startsWith("config.") ? "" : str.split("\\.config\\.", 2)[0];
    }

    /* renamed from: e */
    public static boolean m69500e(String str) {
        return str.startsWith("config.") || str.contains(".config.");
    }

    /* renamed from: f */
    public static final Set m69501f(PackageInfo packageInfo) {
        HashSet hashSet = new HashSet();
        for (String str : m69502h(packageInfo)) {
            if (!m69500e(str)) {
                hashSet.add(str);
            }
        }
        return hashSet;
    }

    /* renamed from: h */
    public static final Set m69502h(PackageInfo packageInfo) {
        Bundle bundle = packageInfo.applicationInfo.metaData;
        HashSet hashSet = new HashSet();
        if (bundle != null) {
            String string = bundle.getString("com.android.dynamic.apk.fused.modules");
            if (string == null || string.isEmpty()) {
                f64092c.m40445a("App has no fused modules.", new Object[0]);
            } else {
                Collections.addAll(hashSet, string.split(",", -1));
                hashSet.remove("");
                hashSet.remove("base");
            }
        }
        String[] strArr = packageInfo.splitNames;
        if (strArr != null) {
            f64092c.m40445a("Adding splits from package manager: %s", Arrays.toString(strArr));
            Collections.addAll(hashSet, strArr);
        } else {
            f64092c.m40445a("No splits are found or app cannot be found in package manager.", new Object[0]);
        }
        InterfaceC21697j0 interfaceC21697j0M69497a = AbstractC21699k0.m69497a();
        if (interfaceC21697j0M69497a != null) {
            hashSet.addAll(interfaceC21697j0M69497a.zza());
        }
        return hashSet;
    }

    /* renamed from: a */
    public final C21687e0 m69503a(Bundle bundle) throws Resources.NotFoundException {
        if (bundle == null) {
            f64092c.m40448d("No metadata found in Context.", new Object[0]);
            return null;
        }
        int i11 = bundle.getInt("com.android.vending.splits");
        if (i11 == 0) {
            f64092c.m40448d("No metadata found in AndroidManifest.", new Object[0]);
            return null;
        }
        try {
            C21687e0 c21687e0M69517a = AbstractC21717v.m69517a(this.f64093a.getResources().getXml(i11), new C21683c0());
            if (c21687e0M69517a == null) {
                f64092c.m40448d("Can't parse languages metadata.", new Object[0]);
            }
            return c21687e0M69517a;
        } catch (Resources.NotFoundException unused) {
            f64092c.m40448d("Resource with languages metadata doesn't exist.", new Object[0]);
            return null;
        }
    }

    /* renamed from: c */
    public final Set m69504c() {
        PackageInfo packageInfoM69506g = m69506g();
        return (packageInfoM69506g == null || packageInfoM69506g.applicationInfo == null) ? new HashSet() : m69501f(packageInfoM69506g);
    }

    /* renamed from: d */
    public final Set m69505d() throws Resources.NotFoundException {
        ApplicationInfo applicationInfo;
        PackageInfo packageInfoM69506g = m69506g();
        HashSet hashSet = null;
        if (packageInfoM69506g != null && (applicationInfo = packageInfoM69506g.applicationInfo) != null) {
            C21687e0 c21687e0M69503a = m69503a(applicationInfo.metaData);
            if (c21687e0M69503a == null) {
                return null;
            }
            hashSet = new HashSet();
            Set setM69502h = m69502h(packageInfoM69506g);
            setM69502h.add("");
            Set setM69501f = m69501f(packageInfoM69506g);
            setM69501f.add("");
            for (Map.Entry entry : c21687e0M69503a.m69491a(setM69501f).entrySet()) {
                if (setM69502h.containsAll((Collection) entry.getValue())) {
                    hashSet.add((String) entry.getKey());
                }
            }
        }
        return hashSet;
    }

    /* renamed from: g */
    public final PackageInfo m69506g() {
        try {
            return this.f64093a.getPackageManager().getPackageInfo(this.f64094b, 128);
        } catch (PackageManager.NameNotFoundException unused) {
            f64092c.m40446b("App is not found in PackageManager", new Object[0]);
            return null;
        }
    }
}
