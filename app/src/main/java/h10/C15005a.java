package h10;

import a10.AbstractC0064h;
import a10.C0058b;
import android.content.Context;
import android.os.PowerManager;
import android.os.WorkSource;
import android.support.v4.media.AbstractC0272a;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.internal.stats.zzi;
import d00.AbstractC13910m;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.LongCompanionObject;
import n00.AbstractC19283q;
import n00.AbstractC19285s;
import n00.C19275i;
import n00.InterfaceC19272f;

/* renamed from: h10.a */
/* loaded from: classes.dex */
public class C15005a {

    /* renamed from: r */
    public static final long f44340r = TimeUnit.DAYS.toMillis(366);

    /* renamed from: s */
    public static volatile ScheduledExecutorService f44341s = null;

    /* renamed from: t */
    public static final Object f44342t = new Object();

    /* renamed from: u */
    public static volatile InterfaceC15009e f44343u = new C15007c();

    /* renamed from: a */
    public final Object f44344a;

    /* renamed from: b */
    public final PowerManager.WakeLock f44345b;

    /* renamed from: c */
    public int f44346c;

    /* renamed from: d */
    public Future f44347d;

    /* renamed from: e */
    public long f44348e;

    /* renamed from: f */
    public final Set f44349f;

    /* renamed from: g */
    public boolean f44350g;

    /* renamed from: h */
    public int f44351h;

    /* renamed from: i */
    public C0058b f44352i;

    /* renamed from: j */
    public InterfaceC19272f f44353j;

    /* renamed from: k */
    public WorkSource f44354k;

    /* renamed from: l */
    public final String f44355l;

    /* renamed from: m */
    public final String f44356m;

    /* renamed from: n */
    public final Context f44357n;

    /* renamed from: o */
    public final Map f44358o;

    /* renamed from: p */
    public AtomicInteger f44359p;

    /* renamed from: q */
    public final ScheduledExecutorService f44360q;

    public C15005a(Context context, int i11, String str) {
        String packageName = context.getPackageName();
        this.f44344a = new Object();
        this.f44346c = 0;
        this.f44349f = new HashSet();
        this.f44350g = true;
        this.f44353j = C19275i.m61918b();
        this.f44358o = new HashMap();
        this.f44359p = new AtomicInteger(0);
        AbstractC13910m.m49336m(context, "WakeLock: context must not be null");
        AbstractC13910m.m49330g(str, "WakeLock: wakeLockName must not be empty");
        this.f44357n = context.getApplicationContext();
        this.f44356m = str;
        this.f44352i = null;
        if ("com.google.android.gms".equals(context.getPackageName())) {
            this.f44355l = str;
        } else {
            String strValueOf = String.valueOf(str);
            this.f44355l = strValueOf.length() != 0 ? "*gcore*:".concat(strValueOf) : new String("*gcore*:");
        }
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        if (powerManager == null) {
            StringBuilder sb2 = new StringBuilder(29);
            sb2.append((CharSequence) "expected a non-null reference", 0, 29);
            throw new zzi(sb2.toString());
        }
        PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(i11, str);
        this.f44345b = wakeLockNewWakeLock;
        if (AbstractC19285s.m61949c(context)) {
            WorkSource workSourceM61948b = AbstractC19285s.m61948b(context, AbstractC19283q.m61944a(packageName) ? context.getPackageName() : packageName);
            this.f44354k = workSourceM61948b;
            if (workSourceM61948b != null) {
                m52439i(wakeLockNewWakeLock, workSourceM61948b);
            }
        }
        ScheduledExecutorService scheduledExecutorServiceUnconfigurableScheduledExecutorService = f44341s;
        if (scheduledExecutorServiceUnconfigurableScheduledExecutorService == null) {
            synchronized (f44342t) {
                try {
                    scheduledExecutorServiceUnconfigurableScheduledExecutorService = f44341s;
                    if (scheduledExecutorServiceUnconfigurableScheduledExecutorService == null) {
                        AbstractC0064h.m136a();
                        scheduledExecutorServiceUnconfigurableScheduledExecutorService = Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1));
                        f44341s = scheduledExecutorServiceUnconfigurableScheduledExecutorService;
                    }
                } finally {
                }
            }
        }
        this.f44360q = scheduledExecutorServiceUnconfigurableScheduledExecutorService;
    }

    /* renamed from: e */
    public static /* synthetic */ void m52438e(C15005a c15005a) {
        synchronized (c15005a.f44344a) {
            try {
                if (c15005a.m52441b()) {
                    Log.e("WakeLock", String.valueOf(c15005a.f44355l).concat(" ** IS FORCE-RELEASED ON TIMEOUT **"));
                    c15005a.m52445g();
                    if (c15005a.m52441b()) {
                        c15005a.f44346c = 1;
                        c15005a.m52446h(0);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: i */
    public static void m52439i(PowerManager.WakeLock wakeLock, WorkSource workSource) {
        try {
            wakeLock.setWorkSource(workSource);
        } catch (ArrayIndexOutOfBoundsException | IllegalArgumentException e11) {
            Log.wtf("WakeLock", e11.toString());
        }
    }

    /* renamed from: a */
    public void m52440a(long j11) {
        this.f44359p.incrementAndGet();
        long j12 = f44340r;
        long j13 = LongCompanionObject.MAX_VALUE;
        long jMax = Math.max(Math.min(LongCompanionObject.MAX_VALUE, j12), 1L);
        if (j11 > 0) {
            jMax = Math.min(j11, jMax);
        }
        synchronized (this.f44344a) {
            try {
                if (!m52441b()) {
                    this.f44352i = C0058b.m135a(false, null);
                    this.f44345b.acquire();
                    this.f44353j.elapsedRealtime();
                }
                this.f44346c++;
                this.f44351h++;
                m52444f(null);
                C15008d c15008d = (C15008d) this.f44358o.get(null);
                if (c15008d == null) {
                    c15008d = new C15008d(null);
                    this.f44358o.put(null, c15008d);
                }
                c15008d.f44362a++;
                long jElapsedRealtime = this.f44353j.elapsedRealtime();
                if (LongCompanionObject.MAX_VALUE - jElapsedRealtime > jMax) {
                    j13 = jElapsedRealtime + jMax;
                }
                if (j13 > this.f44348e) {
                    this.f44348e = j13;
                    Future future = this.f44347d;
                    if (future != null) {
                        future.cancel(false);
                    }
                    this.f44347d = this.f44360q.schedule(new Runnable() { // from class: h10.b
                        @Override // java.lang.Runnable
                        public final void run() {
                            C15005a.m52438e(this.f44361a);
                        }
                    }, jMax, TimeUnit.MILLISECONDS);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: b */
    public boolean m52441b() {
        boolean z11;
        synchronized (this.f44344a) {
            z11 = this.f44346c > 0;
        }
        return z11;
    }

    /* renamed from: c */
    public void m52442c() {
        if (this.f44359p.decrementAndGet() < 0) {
            Log.e("WakeLock", String.valueOf(this.f44355l).concat(" release without a matched acquire!"));
        }
        synchronized (this.f44344a) {
            try {
                m52444f(null);
                if (this.f44358o.containsKey(null)) {
                    C15008d c15008d = (C15008d) this.f44358o.get(null);
                    if (c15008d != null) {
                        int i11 = c15008d.f44362a - 1;
                        c15008d.f44362a = i11;
                        if (i11 == 0) {
                            this.f44358o.remove(null);
                        }
                    }
                } else {
                    String.valueOf(this.f44355l).concat(" counter does not exist");
                }
                m52446h(0);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: d */
    public void m52443d(boolean z11) {
        synchronized (this.f44344a) {
            this.f44350g = z11;
        }
    }

    /* renamed from: f */
    public final String m52444f(String str) {
        if (this.f44350g) {
            TextUtils.isEmpty(null);
        }
        return null;
    }

    /* renamed from: g */
    public final void m52445g() {
        if (this.f44349f.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(this.f44349f);
        this.f44349f.clear();
        if (arrayList.size() <= 0) {
            return;
        }
        AbstractC0272a.m854a(arrayList.get(0));
        throw null;
    }

    /* renamed from: h */
    public final void m52446h(int i11) {
        synchronized (this.f44344a) {
            try {
                if (m52441b()) {
                    if (this.f44350g) {
                        int i12 = this.f44346c - 1;
                        this.f44346c = i12;
                        if (i12 > 0) {
                            return;
                        }
                    } else {
                        this.f44346c = 0;
                    }
                    m52445g();
                    Iterator it = this.f44358o.values().iterator();
                    while (it.hasNext()) {
                        ((C15008d) it.next()).f44362a = 0;
                    }
                    this.f44358o.clear();
                    Future future = this.f44347d;
                    if (future != null) {
                        future.cancel(false);
                        this.f44347d = null;
                        this.f44348e = 0L;
                    }
                    this.f44351h = 0;
                    if (this.f44345b.isHeld()) {
                        try {
                            try {
                                this.f44345b.release();
                                if (this.f44352i != null) {
                                    this.f44352i = null;
                                }
                            } catch (RuntimeException e11) {
                                if (!e11.getClass().equals(RuntimeException.class)) {
                                    throw e11;
                                }
                                Log.e("WakeLock", String.valueOf(this.f44355l).concat(" failed to release!"), e11);
                                if (this.f44352i != null) {
                                    this.f44352i = null;
                                }
                            }
                        } catch (Throwable th2) {
                            if (this.f44352i != null) {
                                this.f44352i = null;
                            }
                            throw th2;
                        }
                    } else {
                        Log.e("WakeLock", String.valueOf(this.f44355l).concat(" should be held!"));
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }
}
