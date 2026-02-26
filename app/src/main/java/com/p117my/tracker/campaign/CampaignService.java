package com.p117my.tracker.campaign;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.text.TextUtils;
import com.adjust.sdk.Constants;
import com.p117my.tracker.obfuscated.C12650d;
import com.p117my.tracker.obfuscated.C12707q;
import com.p117my.tracker.obfuscated.C12728v0;

/* loaded from: classes5.dex */
public final class CampaignService extends Service {
    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        C12728v0.m46439a("CampaignService: onCreate");
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        C12728v0.m46439a("CampaignService: onDestroy");
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i11, int i12) {
        final Runnable runnable = new Runnable() { // from class: x50.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f67857a.stopSelf();
            }
        };
        if (intent != null) {
            final String stringExtra = intent.getStringExtra(Constants.REFERRER);
            if (!TextUtils.isEmpty(stringExtra)) {
                C12650d.m45994a(new Runnable() { // from class: x50.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f67858a.m45893a(stringExtra, runnable);
                    }
                });
                return super.onStartCommand(null, i11, i12);
            }
        }
        C12650d.m45994a(runnable);
        return 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m45893a(String str, Runnable runnable) {
        C12707q.m46372a(str, this, runnable);
    }
}
