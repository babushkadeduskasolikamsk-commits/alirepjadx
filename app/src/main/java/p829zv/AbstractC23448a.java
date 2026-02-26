package p829zv;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import p198ew.AbstractC14305a;
import p198ew.AbstractC14308d;

/* renamed from: zv.a */
/* loaded from: classes4.dex */
public abstract class AbstractC23448a implements InterfaceC23449b {

    /* renamed from: a */
    public Context f69872a;

    public AbstractC23448a(Context context) {
        this.f69872a = context;
    }

    @Override // p829zv.InterfaceC23449b
    /* renamed from: a */
    public String mo74196a() {
        return "openauthorize.AwemeAuthorizedActivity";
    }

    @Override // p829zv.InterfaceC23449b
    /* renamed from: b */
    public boolean mo74197b() {
        return m74200g() && m74202i() && AbstractC14308d.m50462c(this.f69872a, getPackageName(), mo15354f());
    }

    @Override // p829zv.InterfaceC23449b
    /* renamed from: c */
    public boolean mo74198c() {
        return m74200g() && m74203j(getPackageName(), mo74196a(), 2);
    }

    /* renamed from: d */
    public abstract int mo15353d();

    /* renamed from: e */
    public int m74199e(String str, String str2) throws PackageManager.NameNotFoundException {
        Bundle bundle;
        if (this.f69872a == null || TextUtils.isEmpty(str) || !AbstractC14305a.m50453b(this.f69872a, getPackageName())) {
            return -1;
        }
        try {
            ActivityInfo activityInfo = this.f69872a.getPackageManager().getActivityInfo(new ComponentName(str, AbstractC14305a.m50452a(str, str2)), 128);
            if (activityInfo != null && (bundle = activityInfo.metaData) != null) {
                return bundle.getInt("BD_PLATFORM_SDK_VERSION", -1);
            }
        } catch (PackageManager.NameNotFoundException e11) {
            e11.printStackTrace();
        }
        return -1;
    }

    /* renamed from: f */
    public abstract String mo15354f();

    /* renamed from: g */
    public boolean m74200g() {
        return AbstractC14305a.m50453b(this.f69872a, getPackageName());
    }

    /* renamed from: h */
    public final boolean m74201h(String str, String str2, int i11) {
        if (this.f69872a == null || TextUtils.isEmpty(str) || !m74200g()) {
            return false;
        }
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(str, AbstractC14305a.m50452a(str, str2)));
        ActivityInfo activityInfoResolveActivityInfo = intent.resolveActivityInfo(this.f69872a.getPackageManager(), 65536);
        return activityInfoResolveActivityInfo != null && activityInfoResolveActivityInfo.exported && m74199e(str, str2) >= i11;
    }

    /* renamed from: i */
    public final boolean m74202i() {
        return m74201h(getPackageName(), mo74196a(), mo15353d());
    }

    /* renamed from: j */
    public final boolean m74203j(String str, String str2, int i11) {
        return m74201h(str, str2, i11);
    }
}
