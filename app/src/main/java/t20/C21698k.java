package t20;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.google.android.play.core.splitinstall.internal.InterfaceC11201r0;
import java.io.File;

/* renamed from: t20.k */
/* loaded from: classes5.dex */
public final class C21698k implements InterfaceC11201r0 {

    /* renamed from: a */
    public final InterfaceC11201r0 f64089a;

    public C21698k(InterfaceC11201r0 interfaceC11201r0) {
        this.f64089a = interfaceC11201r0;
    }

    @Override // com.google.android.play.core.splitinstall.internal.InterfaceC11201r0, com.google.android.play.core.splitinstall.internal.InterfaceC11193n0
    public final /* bridge */ /* synthetic */ Object zza() {
        String string;
        Context contextM69496a = ((C21694i) this.f64089a).m69496a();
        try {
            Bundle bundle = contextM69496a.getPackageManager().getApplicationInfo(contextM69496a.getPackageName(), 128).metaData;
            if (bundle != null && (string = bundle.getString("local_testing_dir")) != null) {
                return new File(contextM69496a.getExternalFilesDir(null), string);
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return null;
    }
}
