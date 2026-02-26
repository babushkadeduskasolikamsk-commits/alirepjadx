package hg0;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.util.HashMap;
import org.android.agoo.common.Config;

/* renamed from: hg0.a */
/* loaded from: classes6.dex */
public final class C15122a implements InterfaceC15123b {

    /* renamed from: a */
    public final Context f44768a;

    public C15122a(Context context) {
        this.f44768a = context.getApplicationContext();
    }

    @Override // hg0.InterfaceC15123b
    /* renamed from: a */
    public final void mo52849a(HashMap map) throws PackageManager.NameNotFoundException {
        try {
            PackageInfo packageInfo = this.f44768a.getPackageManager().getPackageInfo(this.f44768a.getPackageName(), 0);
            map.put(CommonUrlParts.APP_ID, this.f44768a.getPackageName());
            map.put("app_build", Integer.valueOf(packageInfo.versionCode));
            map.put(Config.PROPERTY_APP_VERSION, packageInfo.versionName);
        } catch (PackageManager.NameNotFoundException e11) {
            throw new IllegalStateException(e11);
        }
    }
}
