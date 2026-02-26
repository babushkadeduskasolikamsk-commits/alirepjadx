package p503q0;

import android.content.Context;
import android.content.res.Configuration;
import p378l0.AbstractC18816b;

/* renamed from: q0.a */
/* loaded from: classes3.dex */
public class C20331a {

    /* renamed from: a */
    public Context f59824a;

    public C20331a(Context context) {
        this.f59824a = context;
    }

    /* renamed from: b */
    public static C20331a m65028b(Context context) {
        return new C20331a(context);
    }

    /* renamed from: a */
    public boolean m65029a() {
        return this.f59824a.getApplicationInfo().targetSdkVersion < 14;
    }

    /* renamed from: c */
    public int m65030c() {
        return this.f59824a.getResources().getDisplayMetrics().widthPixels / 2;
    }

    /* renamed from: d */
    public int m65031d() {
        Configuration configuration = this.f59824a.getResources().getConfiguration();
        int i11 = configuration.screenWidthDp;
        int i12 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i11 > 600) {
            return 5;
        }
        if (i11 > 960 && i12 > 720) {
            return 5;
        }
        if (i11 > 720 && i12 > 960) {
            return 5;
        }
        if (i11 >= 500) {
            return 4;
        }
        if (i11 > 640 && i12 > 480) {
            return 4;
        }
        if (i11 <= 480 || i12 <= 640) {
            return i11 >= 360 ? 3 : 2;
        }
        return 4;
    }

    /* renamed from: e */
    public boolean m65032e() {
        return this.f59824a.getResources().getBoolean(AbstractC18816b.f54486a);
    }

    /* renamed from: f */
    public boolean m65033f() {
        return true;
    }
}
