package ru.mail.libverify.utils;

import ah0.AbstractC0236b;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.PowerManager;
import android.text.TextUtils;
import eh0.C14256c;
import hh0.AbstractC15131a;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes6.dex */
public class ScreenStateReceiver extends BroadcastReceiver {

    /* renamed from: a */
    public static final AtomicReference f63097a = new AtomicReference();

    /* renamed from: b */
    public static volatile PowerManager f63098b;

    /* renamed from: ru.mail.libverify.utils.ScreenStateReceiver$a */
    public static final class C21269a {

        /* renamed from: a */
        public final boolean f63099a;

        /* renamed from: b */
        public final long f63100b;

        public final String toString() {
            return "ScreenStateInfo{isActive=" + this.f63099a + ", timestamp=" + this.f63100b + '}';
        }

        public C21269a(boolean z11, long j11) {
            this.f63099a = z11;
            this.f63100b = j11;
        }
    }

    /* renamed from: a */
    public static C14256c m68348a(Context context) {
        C14256c c14256c;
        if (f63098b == null) {
            synchronized (ScreenStateReceiver.class) {
                try {
                    if (f63098b == null) {
                        f63098b = (PowerManager) context.getSystemService("power");
                    }
                } finally {
                }
            }
        }
        PowerManager powerManager = f63098b;
        if (powerManager == null ? true : powerManager.isInteractive()) {
            c14256c = new C14256c(true, null);
        } else {
            C21269a c21269a = (C21269a) f63097a.get();
            if (c21269a == null || c21269a.f63099a) {
                c14256c = new C14256c(false, null);
            } else {
                long jCurrentTimeMillis = System.currentTimeMillis() - c21269a.f63100b;
                if (jCurrentTimeMillis < 0) {
                    jCurrentTimeMillis = 0;
                }
                c14256c = new C14256c(false, Long.valueOf(jCurrentTimeMillis));
            }
        }
        AbstractC15131a.m52855d("ScreenStateReceiver", "current state %s", c14256c);
        return c14256c;
    }

    /* renamed from: b */
    public static void m68349b(Context context) {
        IntentFilter intentFilter = new IntentFilter("android.intent.action.SCREEN_ON");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        ScreenStateReceiver screenStateReceiver = new ScreenStateReceiver();
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                context.registerReceiver(screenStateReceiver, intentFilter, 4);
            } else {
                context.registerReceiver(screenStateReceiver, intentFilter);
            }
        } catch (Throwable th2) {
            AbstractC15131a.m52858g("ScreenStateReceiver", "failed to register receiver", th2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [ru.mail.libverify.utils.ScreenStateReceiver$a] */
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        AbstractC0236b c21269a = null;
        if (intent != null && !TextUtils.isEmpty(intent.getAction())) {
            c21269a = new C21269a(intent.getAction().equals("android.intent.action.SCREEN_ON"), System.currentTimeMillis());
        }
        f63097a.set(c21269a);
        AbstractC15131a.m52855d("ScreenStateReceiver", "received state %s", c21269a);
    }
}
