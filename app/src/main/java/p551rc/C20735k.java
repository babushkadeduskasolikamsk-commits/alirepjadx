package p551rc;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.p129ut.device.UTDevice;
import mc.C19089b;

/* renamed from: rc.k */
/* loaded from: classes4.dex */
public final class C20735k {

    /* renamed from: c */
    public static C20735k f61310c;

    /* renamed from: a */
    public final String f61311a;

    /* renamed from: b */
    public final Integer f61312b;

    public C20735k() throws PackageManager.NameNotFoundException {
        String str;
        Integer numValueOf = null;
        try {
            PackageInfo packageInfo = C19089b.m61191i().m61193b().getPackageManager().getPackageInfo(C19089b.m61191i().m61193b().getPackageName(), 0);
            str = packageInfo.versionName;
            try {
                numValueOf = Integer.valueOf(packageInfo.versionCode);
            } catch (PackageManager.NameNotFoundException unused) {
                AbstractC20728d.m66355m("SystemInformation", "System information constructed with a context that apparently doesn't exist.");
                this.f61311a = str;
                this.f61312b = numValueOf;
            }
        } catch (PackageManager.NameNotFoundException unused2) {
            str = null;
        }
        this.f61311a = str;
        this.f61312b = numValueOf;
    }

    /* renamed from: c */
    public static C20735k m66399c() {
        if (f61310c == null) {
            synchronized (C20735k.class) {
                try {
                    if (f61310c == null) {
                        f61310c = new C20735k();
                    }
                } finally {
                }
            }
        }
        return f61310c;
    }

    /* renamed from: a */
    public String m66400a() {
        return this.f61311a;
    }

    /* renamed from: b */
    public String m66401b() {
        return AbstractC20738n.m66412a();
    }

    /* renamed from: d */
    public String m66402d() {
        return UTDevice.getUtdid(C19089b.m61191i().m61193b());
    }
}
