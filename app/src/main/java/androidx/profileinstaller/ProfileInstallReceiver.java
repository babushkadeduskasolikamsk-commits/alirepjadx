package androidx.profileinstaller;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import androidx.privacysandbox.ads.adservices.adid.ExecutorC2452e;
import androidx.profileinstaller.ProfileInstaller;
import java.io.IOException;

/* loaded from: classes.dex */
public class ProfileInstallReceiver extends BroadcastReceiver {

    /* renamed from: androidx.profileinstaller.ProfileInstallReceiver$a */
    public class C2524a implements ProfileInstaller.InterfaceC2527c {
        public C2524a() {
        }

        @Override // androidx.profileinstaller.ProfileInstaller.InterfaceC2527c
        /* renamed from: a */
        public void mo11561a(int i11, Object obj) {
            ProfileInstaller.f8959b.mo11561a(i11, obj);
            ProfileInstallReceiver.this.setResultCode(i11);
        }

        @Override // androidx.profileinstaller.ProfileInstaller.InterfaceC2527c
        /* renamed from: b */
        public void mo11562b(int i11, Object obj) {
            ProfileInstaller.f8959b.mo11562b(i11, obj);
        }
    }

    /* renamed from: a */
    public static void m11560a(ProfileInstaller.InterfaceC2527c interfaceC2527c) {
        if (Build.VERSION.SDK_INT < 24) {
            interfaceC2527c.mo11561a(13, null);
        } else {
            Process.sendSignal(Process.myPid(), 10);
            interfaceC2527c.mo11561a(12, null);
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) throws PackageManager.NameNotFoundException, IOException {
        Bundle extras;
        if (intent == null) {
            return;
        }
        String action = intent.getAction();
        if ("androidx.profileinstaller.action.INSTALL_PROFILE".equals(action)) {
            ProfileInstaller.m11572j(context, new ExecutorC2452e(), new C2524a(), true);
            return;
        }
        if ("androidx.profileinstaller.action.SKIP_FILE".equals(action)) {
            Bundle extras2 = intent.getExtras();
            if (extras2 != null) {
                String string = extras2.getString("EXTRA_SKIP_FILE_OPERATION");
                if ("WRITE_SKIP_FILE".equals(string)) {
                    ProfileInstaller.m11573k(context, new ExecutorC2452e(), new C2524a());
                    return;
                } else {
                    if ("DELETE_SKIP_FILE".equals(string)) {
                        ProfileInstaller.m11565c(context, new ExecutorC2452e(), new C2524a());
                        return;
                    }
                    return;
                }
            }
            return;
        }
        if ("androidx.profileinstaller.action.SAVE_PROFILE".equals(action)) {
            m11560a(new C2524a());
            return;
        }
        if (!"androidx.profileinstaller.action.BENCHMARK_OPERATION".equals(action) || (extras = intent.getExtras()) == null) {
            return;
        }
        String string2 = extras.getString("EXTRA_BENCHMARK_OPERATION");
        C2524a c2524a = new C2524a();
        if ("DROP_SHADER_CACHE".equals(string2)) {
            AbstractC2533a.m11591b(context, c2524a);
        } else {
            c2524a.mo11561a(16, null);
        }
    }
}
