package androidx.profileinstaller;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p177e4.InterfaceC14142b;

/* loaded from: classes.dex */
public class ProfileInstallerInitializer implements InterfaceC14142b {

    /* renamed from: androidx.profileinstaller.ProfileInstallerInitializer$a */
    public static class C2528a {
        /* renamed from: b */
        public static void m11582b(final Runnable runnable) {
            Choreographer.getInstance().postFrameCallback(new Choreographer.FrameCallback() { // from class: androidx.profileinstaller.j
                @Override // android.view.Choreographer.FrameCallback
                public final void doFrame(long j11) {
                    runnable.run();
                }
            });
        }
    }

    /* renamed from: androidx.profileinstaller.ProfileInstallerInitializer$b */
    public static class C2529b {
        /* renamed from: a */
        public static Handler m11583a(Looper looper) {
            return Handler.createAsync(looper);
        }
    }

    /* renamed from: androidx.profileinstaller.ProfileInstallerInitializer$c */
    public static class C2530c {
    }

    /* renamed from: i */
    public static void m11577i(final Context context) {
        new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new Runnable() { // from class: androidx.profileinstaller.i
            @Override // java.lang.Runnable
            public final void run() throws PackageManager.NameNotFoundException {
                ProfileInstaller.m11570h(context);
            }
        });
    }

    @Override // p177e4.InterfaceC14142b
    /* renamed from: b */
    public List mo9204b() {
        return Collections.EMPTY_LIST;
    }

    @Override // p177e4.InterfaceC14142b
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public C2530c mo9203a(Context context) {
        if (Build.VERSION.SDK_INT < 24) {
            return new C2530c();
        }
        m11579g(context.getApplicationContext());
        return new C2530c();
    }

    /* renamed from: g */
    public void m11579g(final Context context) {
        C2528a.m11582b(new Runnable() { // from class: androidx.profileinstaller.g
            @Override // java.lang.Runnable
            public final void run() {
                this.f8996a.m11580h(context);
            }
        });
    }

    /* renamed from: h */
    public void m11580h(final Context context) {
        (Build.VERSION.SDK_INT >= 28 ? C2529b.m11583a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new Runnable() { // from class: androidx.profileinstaller.h
            @Override // java.lang.Runnable
            public final void run() {
                ProfileInstallerInitializer.m11577i(context);
            }
        }, new Random().nextInt(Math.max(1000, 1)) + 5000);
    }
}
