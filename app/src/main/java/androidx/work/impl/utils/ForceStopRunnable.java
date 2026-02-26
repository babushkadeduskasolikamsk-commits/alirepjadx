package androidx.work.impl.utils;

import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.ApplicationExitInfo;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteAccessPermException;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteConstraintException;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteDiskIOException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteTableLockedException;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.RestrictTo;
import androidx.core.util.InterfaceC1607b;
import androidx.work.AbstractC2995m;
import androidx.work.C2922a;
import androidx.work.WorkInfo$State;
import androidx.work.impl.AbstractC2976u;
import androidx.work.impl.C2934a0;
import androidx.work.impl.C2949e0;
import androidx.work.impl.WorkDatabase;
import com.p125uc.webview.export.extension.UCCore;
import java.util.List;
import java.util.concurrent.TimeUnit;
import p507q4.C20363d;
import p667v4.C22387u;
import p667v4.InterfaceC22384r;
import p667v4.InterfaceC22388v;
import p697w4.AbstractC22661o;
import p697w4.C22651e;
import p697w4.C22660n;

/* loaded from: classes.dex */
public class ForceStopRunnable implements Runnable {

    /* renamed from: e */
    public static final String f10818e = AbstractC2995m.m14049i("ForceStopRunnable");

    /* renamed from: f */
    public static final long f10819f = TimeUnit.DAYS.toMillis(3650);

    /* renamed from: a */
    public final Context f10820a;

    /* renamed from: b */
    public final C2949e0 f10821b;

    /* renamed from: c */
    public final C22660n f10822c;

    /* renamed from: d */
    public int f10823d = 0;

    @RestrictTo
    public static class BroadcastReceiver extends android.content.BroadcastReceiver {

        /* renamed from: a */
        public static final String f10824a = AbstractC2995m.m14049i("ForceStopRunnable$Rcvr");

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null || !"ACTION_FORCE_STOP_RESCHEDULE".equals(intent.getAction())) {
                return;
            }
            AbstractC2995m.m14047e().mo14056j(f10824a, "Rescheduling alarm that keeps track of force-stops.");
            ForceStopRunnable.m13981g(context);
        }
    }

    public ForceStopRunnable(Context context, C2949e0 c2949e0) {
        this.f10820a = context.getApplicationContext();
        this.f10821b = c2949e0;
        this.f10822c = c2949e0.m13903q();
    }

    /* renamed from: c */
    public static Intent m13979c(Context context) {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context, (Class<?>) BroadcastReceiver.class));
        intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
        return intent;
    }

    /* renamed from: d */
    public static PendingIntent m13980d(Context context, int i11) {
        return PendingIntent.getBroadcast(context, -1, m13979c(context), i11);
    }

    /* renamed from: g */
    public static void m13981g(Context context) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent pendingIntentM13980d = m13980d(context, Build.VERSION.SDK_INT >= 31 ? 167772160 : 134217728);
        long jCurrentTimeMillis = System.currentTimeMillis() + f10819f;
        if (alarmManager != null) {
            alarmManager.setExact(0, jCurrentTimeMillis, pendingIntentM13980d);
        }
    }

    /* renamed from: a */
    public boolean m13982a() {
        boolean zM65186i = Build.VERSION.SDK_INT >= 23 ? C20363d.m65186i(this.f10820a, this.f10821b) : false;
        WorkDatabase workDatabaseM13907u = this.f10821b.m13907u();
        InterfaceC22388v interfaceC22388vMo13803k0 = workDatabaseM13907u.mo13803k0();
        InterfaceC22384r interfaceC22384rMo13802j0 = workDatabaseM13907u.mo13802j0();
        workDatabaseM13907u.m12638l();
        try {
            List<C22387u> listMo71368s = interfaceC22388vMo13803k0.mo71368s();
            boolean z11 = (listMo71368s == null || listMo71368s.isEmpty()) ? false : true;
            if (z11) {
                for (C22387u c22387u : listMo71368s) {
                    interfaceC22388vMo13803k0.mo71366q(WorkInfo$State.ENQUEUED, c22387u.f66478a);
                    interfaceC22388vMo13803k0.mo71363n(c22387u.f66478a, -1L);
                }
            }
            interfaceC22384rMo13802j0.mo71334b();
            workDatabaseM13907u.m12633c0();
            workDatabaseM13907u.m12645u();
            return z11 || zM65186i;
        } catch (Throwable th2) {
            workDatabaseM13907u.m12645u();
            throw th2;
        }
    }

    /* renamed from: b */
    public void m13983b() {
        boolean zM13982a = m13982a();
        if (m13986h()) {
            AbstractC2995m.m14047e().mo14050a(f10818e, "Rescheduling Workers.");
            this.f10821b.m13911y();
            this.f10821b.m13903q().m72201e(false);
        } else if (m13984e()) {
            AbstractC2995m.m14047e().mo14050a(f10818e, "Application was force-stopped, rescheduling.");
            this.f10821b.m13911y();
            this.f10822c.m72200d(System.currentTimeMillis());
        } else if (zM13982a) {
            AbstractC2995m.m14047e().mo14050a(f10818e, "Found unfinished work, scheduling it.");
            AbstractC2976u.m13977b(this.f10821b.m13902n(), this.f10821b.m13907u(), this.f10821b.m13905s());
        }
    }

    /* renamed from: e */
    public boolean m13984e() {
        try {
            int i11 = Build.VERSION.SDK_INT;
            PendingIntent pendingIntentM13980d = m13980d(this.f10820a, i11 >= 31 ? 570425344 : UCCore.VERIFY_POLICY_PAK_QUICK);
            if (i11 >= 30) {
                if (pendingIntentM13980d != null) {
                    pendingIntentM13980d.cancel();
                }
                List<ApplicationExitInfo> historicalProcessExitReasons = ((ActivityManager) this.f10820a.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
                if (historicalProcessExitReasons != null && !historicalProcessExitReasons.isEmpty()) {
                    long jM72198a = this.f10822c.m72198a();
                    for (int i12 = 0; i12 < historicalProcessExitReasons.size(); i12++) {
                        ApplicationExitInfo applicationExitInfoM72179a = C22651e.m72179a(historicalProcessExitReasons.get(i12));
                        if (applicationExitInfoM72179a.getReason() == 10 && applicationExitInfoM72179a.getTimestamp() >= jM72198a) {
                            return true;
                        }
                    }
                }
            } else if (pendingIntentM13980d == null) {
                m13981g(this.f10820a);
                return true;
            }
            return false;
        } catch (IllegalArgumentException e11) {
            e = e11;
            AbstractC2995m.m14047e().mo14058l(f10818e, "Ignoring exception", e);
            return true;
        } catch (SecurityException e12) {
            e = e12;
            AbstractC2995m.m14047e().mo14058l(f10818e, "Ignoring exception", e);
            return true;
        }
    }

    /* renamed from: f */
    public boolean m13985f() {
        C2922a c2922aM13902n = this.f10821b.m13902n();
        if (TextUtils.isEmpty(c2922aM13902n.m13739c())) {
            AbstractC2995m.m14047e().mo14050a(f10818e, "The default process name was not specified.");
            return true;
        }
        boolean zM72203b = AbstractC22661o.m72203b(this.f10820a, c2922aM13902n);
        AbstractC2995m.m14047e().mo14050a(f10818e, "Is default app process = " + zM72203b);
        return zM72203b;
    }

    /* renamed from: h */
    public boolean m13986h() {
        return this.f10821b.m13903q().m72199b();
    }

    /* renamed from: i */
    public void m13987i(long j11) throws InterruptedException {
        try {
            Thread.sleep(j11);
        } catch (InterruptedException unused) {
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        int i11;
        try {
            if (m13985f()) {
                while (true) {
                    try {
                        C2934a0.m13827d(this.f10820a);
                        AbstractC2995m.m14047e().mo14050a(f10818e, "Performing cleanup operations.");
                        try {
                            m13983b();
                            break;
                        } catch (SQLiteAccessPermException | SQLiteCantOpenDatabaseException | SQLiteConstraintException | SQLiteDatabaseCorruptException | SQLiteDatabaseLockedException | SQLiteDiskIOException | SQLiteTableLockedException e11) {
                            i11 = this.f10823d + 1;
                            this.f10823d = i11;
                            if (i11 >= 3) {
                                AbstractC2995m abstractC2995mM14047e = AbstractC2995m.m14047e();
                                String str = f10818e;
                                abstractC2995mM14047e.mo14053d(str, "The file system on the device is in a bad state. WorkManager cannot access the app's internal data store.", e11);
                                IllegalStateException illegalStateException = new IllegalStateException("The file system on the device is in a bad state. WorkManager cannot access the app's internal data store.", e11);
                                InterfaceC1607b interfaceC1607bM13741e = this.f10821b.m13902n().m13741e();
                                if (interfaceC1607bM13741e == null) {
                                    throw illegalStateException;
                                }
                                AbstractC2995m.m14047e().mo14051b(str, "Routing exception to the specified exception handler", illegalStateException);
                                interfaceC1607bM13741e.accept(illegalStateException);
                            } else {
                                AbstractC2995m.m14047e().mo14051b(f10818e, "Retrying after " + (i11 * 300), e11);
                                m13987i(((long) this.f10823d) * 300);
                            }
                        }
                        AbstractC2995m.m14047e().mo14051b(f10818e, "Retrying after " + (i11 * 300), e11);
                        m13987i(((long) this.f10823d) * 300);
                    } catch (SQLiteException e12) {
                        AbstractC2995m.m14047e().mo14052c(f10818e, "Unexpected SQLite exception during migrations");
                        IllegalStateException illegalStateException2 = new IllegalStateException("Unexpected SQLite exception during migrations", e12);
                        InterfaceC1607b interfaceC1607bM13741e2 = this.f10821b.m13902n().m13741e();
                        if (interfaceC1607bM13741e2 == null) {
                            throw illegalStateException2;
                        }
                        interfaceC1607bM13741e2.accept(illegalStateException2);
                    }
                }
            }
        } finally {
            this.f10821b.m13910x();
        }
    }
}
