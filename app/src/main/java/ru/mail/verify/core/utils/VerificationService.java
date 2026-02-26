package ru.mail.verify.core.utils;

import android.app.IntentService;
import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import hh0.AbstractC15131a;
import java.util.Iterator;
import java.util.Map;
import p315j$.util.concurrent.ConcurrentHashMap;
import p764y.C23082f;

/* loaded from: classes6.dex */
public class VerificationService extends IntentService {

    /* renamed from: b */
    public static final ConcurrentHashMap f63131b = new ConcurrentHashMap();

    /* renamed from: c */
    public static volatile long f63132c = 0;

    /* renamed from: d */
    public static PowerManager.WakeLock f63133d;

    /* renamed from: a */
    public final long f63134a;

    public VerificationService() {
        super("VerificationService");
        setIntentRedelivery(true);
        this.f63134a = System.nanoTime();
    }

    /* renamed from: a */
    public static synchronized void m68377a() {
        try {
            PowerManager.WakeLock wakeLock = f63133d;
            if (wakeLock != null && wakeLock.isHeld()) {
                long jNanoTime = (System.nanoTime() - f63132c) / 1000000;
                if (jNanoTime < 0 || jNanoTime > 60000) {
                    m68381e();
                }
            }
        } finally {
        }
    }

    /* renamed from: b */
    public static void m68378b(Context context, Object obj, boolean z11) {
        PowerManager.WakeLock wakeLock;
        if (f63131b.putIfAbsent(obj, Boolean.valueOf(z11)) == null) {
            AbstractC15131a.m52861j("VerificationService", "acquire " + obj);
            if (z11) {
                synchronized (VerificationService.class) {
                    try {
                        wakeLock = f63133d;
                    } finally {
                    }
                    if (wakeLock == null || !wakeLock.isHeld()) {
                        PowerManager powerManager = (PowerManager) context.getSystemService("power");
                        if (powerManager != null) {
                            PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, "ru.mail.verify.core.utils:VerificationService");
                            f63133d = wakeLockNewWakeLock;
                            wakeLockNewWakeLock.acquire(60000L);
                            f63133d.setReferenceCounted(false);
                            f63132c = System.nanoTime();
                            AbstractC15131a.m52855d("VerificationService", "wake lock acquired (timestamp: %d)", Long.valueOf(f63132c));
                        }
                    } else {
                        AbstractC15131a.m52853b("VerificationService", "wake lock has been already acquired");
                    }
                }
            }
            try {
                context.startService(new Intent(context, (Class<?>) VerificationService.class));
            } catch (Throwable th2) {
                AbstractC15131a.m52858g("VerificationService", "failed to start verification service", th2);
            }
        }
    }

    /* renamed from: c */
    public static void m68379c(Object obj) {
        ConcurrentHashMap concurrentHashMap = f63131b;
        Boolean bool = (Boolean) concurrentHashMap.remove(obj);
        if (bool != null) {
            AbstractC15131a.m52863l("VerificationService", "release owner: %s with wakeLock: %s", obj, bool);
            if (bool.booleanValue()) {
                Iterator it = concurrentHashMap.entrySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        AbstractC15131a.m52853b("VerificationService", "no more wakelock owners detected");
                        m68381e();
                        break;
                    } else {
                        Map.Entry entry = (Map.Entry) it.next();
                        if (entry.getValue() != null && ((Boolean) entry.getValue()).booleanValue()) {
                            break;
                        }
                    }
                }
            }
            ConcurrentHashMap concurrentHashMap2 = f63131b;
            if (concurrentHashMap2.size() == 0) {
                synchronized (concurrentHashMap2) {
                    concurrentHashMap2.notify();
                }
            }
        }
    }

    /* renamed from: d */
    public static void m68380d() {
        ConcurrentHashMap concurrentHashMap = f63131b;
        AbstractC15131a.m52863l("VerificationService", "releaseAll count: %d", Integer.valueOf(concurrentHashMap.size()));
        concurrentHashMap.clear();
        m68381e();
        synchronized (concurrentHashMap) {
            concurrentHashMap.notify();
        }
    }

    /* renamed from: e */
    public static synchronized void m68381e() {
        try {
            PowerManager.WakeLock wakeLock = f63133d;
            if (wakeLock != null) {
                if (wakeLock.isHeld()) {
                    f63133d.release();
                    f63133d.release();
                }
                AbstractC15131a.m52855d("VerificationService", "wake lock released (held for time: %d)", Long.valueOf((System.nanoTime() - f63132c) / 1000000));
                f63133d = null;
                f63132c = 0L;
            }
        } finally {
        }
    }

    @Override // android.app.IntentService, android.app.Service
    public final void onDestroy() {
        ConcurrentHashMap concurrentHashMap = f63131b;
        AbstractC15131a.m52863l("VerificationService", "service destroyed with count: %d", Integer.valueOf(concurrentHashMap.size()));
        concurrentHashMap.clear();
        m68381e();
        super.onDestroy();
    }

    @Override // android.app.IntentService
    public final void onHandleIntent(Intent intent) {
        ConcurrentHashMap concurrentHashMap;
        long jNanoTime;
        AbstractC15131a.m52863l("VerificationService", "onHandleIntent before loop with count: %d", Integer.valueOf(f63131b.size()));
        while (true) {
            concurrentHashMap = f63131b;
            if (concurrentHashMap.size() <= 0) {
                return;
            }
            AbstractC15131a.m52863l("VerificationService", "onHandleIntent loop with count: %d", Integer.valueOf(concurrentHashMap.size()));
            try {
                synchronized (concurrentHashMap) {
                    concurrentHashMap.wait(30000L);
                }
                jNanoTime = (System.nanoTime() - this.f63134a) / 1000000;
                if (jNanoTime < 0 || jNanoTime > C23082f.UPDATE_MAX_AGE) {
                    break;
                }
                m68377a();
                AbstractC15131a.m52863l("VerificationService", "onHandleIntent loop end, uptime: %d", Long.valueOf(jNanoTime));
            } catch (InterruptedException e11) {
                AbstractC15131a.m52858g("VerificationService", "onHandleIntent wait failed", e11);
                f63131b.clear();
                m68381e();
                return;
            }
        }
        AbstractC15131a.m52863l("VerificationService", "onHandleIntent wait for keep alive operation expired, uptime: %d", Long.valueOf(jNanoTime));
        concurrentHashMap.clear();
        m68381e();
    }

    @Override // android.app.IntentService, android.app.Service
    public final int onStartCommand(Intent intent, int i11, int i12) {
        int size = f63131b.size();
        if (size > 0) {
            AbstractC15131a.m52863l("VerificationService", "onStartCommand started with count: %d", Integer.valueOf(size));
            return super.onStartCommand(intent, i11, i12);
        }
        stopSelf();
        return 2;
    }
}
