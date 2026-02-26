package androidx.work.impl.background.systemalarm;

import android.content.Intent;
import androidx.annotation.RestrictTo;
import androidx.view.LifecycleService;
import androidx.work.AbstractC2995m;
import androidx.work.impl.background.systemalarm.C2941d;
import p697w4.AbstractC22666t;

@RestrictTo
/* loaded from: classes3.dex */
public class SystemAlarmService extends LifecycleService implements C2941d.c {

    /* renamed from: d */
    public static final String f10641d = AbstractC2995m.m14049i("SystemAlarmService");

    /* renamed from: b */
    public C2941d f10642b;

    /* renamed from: c */
    public boolean f10643c;

    @Override // androidx.work.impl.background.systemalarm.C2941d.c
    /* renamed from: b */
    public void mo13836b() {
        this.f10643c = true;
        AbstractC2995m.m14047e().mo14050a(f10641d, "All commands completed in dispatcher");
        AbstractC22666t.m72206a();
        stopSelf();
    }

    /* renamed from: e */
    public final void m13837e() {
        C2941d c2941d = new C2941d(this);
        this.f10642b = c2941d;
        c2941d.m13878l(this);
    }

    @Override // androidx.view.LifecycleService, android.app.Service
    public void onCreate() {
        super.onCreate();
        m13837e();
        this.f10643c = false;
    }

    @Override // androidx.view.LifecycleService, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.f10643c = true;
        this.f10642b.m13876j();
    }

    @Override // androidx.view.LifecycleService, android.app.Service
    public int onStartCommand(Intent intent, int i11, int i12) {
        super.onStartCommand(intent, i11, i12);
        if (this.f10643c) {
            AbstractC2995m.m14047e().mo14054f(f10641d, "Re-initializing SystemAlarmDispatcher after a request to shut-down.");
            this.f10642b.m13876j();
            m13837e();
            this.f10643c = false;
        }
        if (intent == null) {
            return 3;
        }
        this.f10642b.m13868a(intent, i12);
        return 3;
    }
}
