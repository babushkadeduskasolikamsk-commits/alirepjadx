package androidx.work.impl.foreground;

import android.app.ForegroundServiceStartNotAllowedException;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.RestrictTo;
import androidx.view.LifecycleService;
import androidx.work.AbstractC2995m;
import androidx.work.impl.foreground.C2957a;

@RestrictTo
/* loaded from: classes3.dex */
public class SystemForegroundService extends LifecycleService implements C2957a.b {

    /* renamed from: f */
    public static final String f10709f = AbstractC2995m.m14049i("SystemFgService");

    /* renamed from: g */
    public static SystemForegroundService f10710g = null;

    /* renamed from: b */
    public Handler f10711b;

    /* renamed from: c */
    public boolean f10712c;

    /* renamed from: d */
    public C2957a f10713d;

    /* renamed from: e */
    public NotificationManager f10714e;

    /* renamed from: androidx.work.impl.foreground.SystemForegroundService$a */
    public class RunnableC2952a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ int f10715a;

        /* renamed from: b */
        public final /* synthetic */ Notification f10716b;

        /* renamed from: c */
        public final /* synthetic */ int f10717c;

        public RunnableC2952a(int i11, Notification notification, int i12) {
            this.f10715a = i11;
            this.f10716b = notification;
            this.f10717c = i12;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i11 = Build.VERSION.SDK_INT;
            if (i11 >= 31) {
                C2956e.m13920a(SystemForegroundService.this, this.f10715a, this.f10716b, this.f10717c);
            } else if (i11 >= 29) {
                C2955d.m13919a(SystemForegroundService.this, this.f10715a, this.f10716b, this.f10717c);
            } else {
                SystemForegroundService.this.startForeground(this.f10715a, this.f10716b);
            }
        }
    }

    /* renamed from: androidx.work.impl.foreground.SystemForegroundService$b */
    public class RunnableC2953b implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ int f10719a;

        /* renamed from: b */
        public final /* synthetic */ Notification f10720b;

        public RunnableC2953b(int i11, Notification notification) {
            this.f10719a = i11;
            this.f10720b = notification;
        }

        @Override // java.lang.Runnable
        public void run() {
            SystemForegroundService.this.f10714e.notify(this.f10719a, this.f10720b);
        }
    }

    /* renamed from: androidx.work.impl.foreground.SystemForegroundService$c */
    public class RunnableC2954c implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ int f10722a;

        public RunnableC2954c(int i11) {
            this.f10722a = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            SystemForegroundService.this.f10714e.cancel(this.f10722a);
        }
    }

    /* renamed from: androidx.work.impl.foreground.SystemForegroundService$d */
    public static class C2955d {
        /* renamed from: a */
        public static void m13919a(Service service, int i11, Notification notification, int i12) {
            service.startForeground(i11, notification, i12);
        }
    }

    /* renamed from: androidx.work.impl.foreground.SystemForegroundService$e */
    public static class C2956e {
        /* renamed from: a */
        public static void m13920a(Service service, int i11, Notification notification, int i12) {
            try {
                service.startForeground(i11, notification, i12);
            } catch (ForegroundServiceStartNotAllowedException e11) {
                AbstractC2995m.m14047e().mo14058l(SystemForegroundService.f10709f, "Unable to start foreground service", e11);
            }
        }
    }

    /* renamed from: f */
    private void m13915f() {
        this.f10711b = new Handler(Looper.getMainLooper());
        this.f10714e = (NotificationManager) getApplicationContext().getSystemService("notification");
        C2957a c2957a = new C2957a(getApplicationContext());
        this.f10713d = c2957a;
        c2957a.m13931n(this);
    }

    @Override // androidx.work.impl.foreground.C2957a.b
    /* renamed from: a */
    public void mo13916a(int i11, Notification notification) {
        this.f10711b.post(new RunnableC2953b(i11, notification));
    }

    @Override // androidx.work.impl.foreground.C2957a.b
    /* renamed from: c */
    public void mo13917c(int i11, int i12, Notification notification) {
        this.f10711b.post(new RunnableC2952a(i11, notification, i12));
    }

    @Override // androidx.work.impl.foreground.C2957a.b
    /* renamed from: d */
    public void mo13918d(int i11) {
        this.f10711b.post(new RunnableC2954c(i11));
    }

    @Override // androidx.view.LifecycleService, android.app.Service
    public void onCreate() {
        super.onCreate();
        f10710g = this;
        m13915f();
    }

    @Override // androidx.view.LifecycleService, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.f10713d.m13929l();
    }

    @Override // androidx.view.LifecycleService, android.app.Service
    public int onStartCommand(Intent intent, int i11, int i12) {
        super.onStartCommand(intent, i11, i12);
        if (this.f10712c) {
            AbstractC2995m.m14047e().mo14054f(f10709f, "Re-initializing SystemForegroundService after a request to shut-down.");
            this.f10713d.m13929l();
            m13915f();
            this.f10712c = false;
        }
        if (intent == null) {
            return 3;
        }
        this.f10713d.m13930m(intent);
        return 3;
    }

    @Override // androidx.work.impl.foreground.C2957a.b
    public void stop() {
        this.f10712c = true;
        AbstractC2995m.m14047e().mo14050a(f10709f, "All commands completed.");
        if (Build.VERSION.SDK_INT >= 26) {
            stopForeground(true);
        }
        f10710g = null;
        stopSelf();
    }
}
