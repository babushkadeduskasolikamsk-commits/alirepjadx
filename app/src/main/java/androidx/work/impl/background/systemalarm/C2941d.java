package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.PowerManager;
import android.text.TextUtils;
import androidx.work.AbstractC2995m;
import androidx.work.impl.C2949e0;
import androidx.work.impl.C2973r;
import androidx.work.impl.C2988w;
import androidx.work.impl.InterfaceC2948e;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import p667v4.C22379m;
import p697w4.AbstractC22666t;
import p697w4.C22672z;
import p732x4.InterfaceC22905c;
import p732x4.InterfaceExecutorC22903a;

/* renamed from: androidx.work.impl.background.systemalarm.d */
/* loaded from: classes3.dex */
public class C2941d implements InterfaceC2948e {

    /* renamed from: k */
    public static final String f10667k = AbstractC2995m.m14049i("SystemAlarmDispatcher");

    /* renamed from: a */
    public final Context f10668a;

    /* renamed from: b */
    public final InterfaceC22905c f10669b;

    /* renamed from: c */
    public final C22672z f10670c;

    /* renamed from: d */
    public final C2973r f10671d;

    /* renamed from: e */
    public final C2949e0 f10672e;

    /* renamed from: f */
    public final C2938a f10673f;

    /* renamed from: g */
    public final List f10674g;

    /* renamed from: h */
    public Intent f10675h;

    /* renamed from: i */
    public c f10676i;

    /* renamed from: j */
    public C2988w f10677j;

    /* renamed from: androidx.work.impl.background.systemalarm.d$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Executor executorMo72562a;
            d dVar;
            synchronized (C2941d.this.f10674g) {
                C2941d c2941d = C2941d.this;
                c2941d.f10675h = (Intent) c2941d.f10674g.get(0);
            }
            Intent intent = C2941d.this.f10675h;
            if (intent != null) {
                String action = intent.getAction();
                int intExtra = C2941d.this.f10675h.getIntExtra("KEY_START_ID", 0);
                AbstractC2995m abstractC2995mM14047e = AbstractC2995m.m14047e();
                String str = C2941d.f10667k;
                abstractC2995mM14047e.mo14050a(str, "Processing command " + C2941d.this.f10675h + AVFSCacheConstants.COMMA_SEP + intExtra);
                PowerManager.WakeLock wakeLockM72207b = AbstractC22666t.m72207b(C2941d.this.f10668a, action + " (" + intExtra + ")");
                try {
                    AbstractC2995m.m14047e().mo14050a(str, "Acquiring operation wake lock (" + action + ") " + wakeLockM72207b);
                    wakeLockM72207b.acquire();
                    C2941d c2941d2 = C2941d.this;
                    c2941d2.f10673f.m13856q(c2941d2.f10675h, intExtra, c2941d2);
                    AbstractC2995m.m14047e().mo14050a(str, "Releasing operation wake lock (" + action + ") " + wakeLockM72207b);
                    wakeLockM72207b.release();
                    executorMo72562a = C2941d.this.f10669b.mo72562a();
                    dVar = new d(C2941d.this);
                } catch (Throwable th2) {
                    try {
                        AbstractC2995m abstractC2995mM14047e2 = AbstractC2995m.m14047e();
                        String str2 = C2941d.f10667k;
                        abstractC2995mM14047e2.mo14053d(str2, "Unexpected error in onHandleIntent", th2);
                        AbstractC2995m.m14047e().mo14050a(str2, "Releasing operation wake lock (" + action + ") " + wakeLockM72207b);
                        wakeLockM72207b.release();
                        executorMo72562a = C2941d.this.f10669b.mo72562a();
                        dVar = new d(C2941d.this);
                    } catch (Throwable th3) {
                        AbstractC2995m.m14047e().mo14050a(C2941d.f10667k, "Releasing operation wake lock (" + action + ") " + wakeLockM72207b);
                        wakeLockM72207b.release();
                        C2941d.this.f10669b.mo72562a().execute(new d(C2941d.this));
                        throw th3;
                    }
                }
                executorMo72562a.execute(dVar);
            }
        }
    }

    /* renamed from: androidx.work.impl.background.systemalarm.d$b */
    public static class b implements Runnable {

        /* renamed from: a */
        public final C2941d f10679a;

        /* renamed from: b */
        public final Intent f10680b;

        /* renamed from: c */
        public final int f10681c;

        public b(C2941d c2941d, Intent intent, int i11) {
            this.f10679a = c2941d;
            this.f10680b = intent;
            this.f10681c = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f10679a.m13868a(this.f10680b, this.f10681c);
        }
    }

    /* renamed from: androidx.work.impl.background.systemalarm.d$c */
    public interface c {
        /* renamed from: b */
        void mo13836b();
    }

    /* renamed from: androidx.work.impl.background.systemalarm.d$d */
    public static class d implements Runnable {

        /* renamed from: a */
        public final C2941d f10682a;

        public d(C2941d c2941d) {
            this.f10682a = c2941d;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f10682a.m13870d();
        }
    }

    public C2941d(Context context) {
        this(context, null, null);
    }

    /* renamed from: a */
    public boolean m13868a(Intent intent, int i11) {
        AbstractC2995m abstractC2995mM14047e = AbstractC2995m.m14047e();
        String str = f10667k;
        abstractC2995mM14047e.mo14050a(str, "Adding command " + intent + " (" + i11 + ")");
        m13869b();
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            AbstractC2995m.m14047e().mo14057k(str, "Unknown command. Ignoring");
            return false;
        }
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action) && m13875i("ACTION_CONSTRAINTS_CHANGED")) {
            return false;
        }
        intent.putExtra("KEY_START_ID", i11);
        synchronized (this.f10674g) {
            try {
                boolean zIsEmpty = this.f10674g.isEmpty();
                this.f10674g.add(intent);
                if (zIsEmpty) {
                    m13877k();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return true;
    }

    /* renamed from: b */
    public final void m13869b() {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException("Needs to be invoked on the main thread.");
        }
    }

    @Override // androidx.work.impl.InterfaceC2948e
    /* renamed from: c */
    public void mo13848c(C22379m c22379m, boolean z11) {
        this.f10669b.mo72562a().execute(new b(this, C2938a.m13840d(this.f10668a, c22379m, z11), 0));
    }

    /* renamed from: d */
    public void m13870d() {
        AbstractC2995m abstractC2995mM14047e = AbstractC2995m.m14047e();
        String str = f10667k;
        abstractC2995mM14047e.mo14050a(str, "Checking if commands are complete.");
        m13869b();
        synchronized (this.f10674g) {
            try {
                if (this.f10675h != null) {
                    AbstractC2995m.m14047e().mo14050a(str, "Removing command " + this.f10675h);
                    if (!((Intent) this.f10674g.remove(0)).equals(this.f10675h)) {
                        throw new IllegalStateException("Dequeue-d command is not the first.");
                    }
                    this.f10675h = null;
                }
                InterfaceExecutorC22903a interfaceExecutorC22903aMo72563b = this.f10669b.mo72563b();
                if (!this.f10673f.m13855p() && this.f10674g.isEmpty() && !interfaceExecutorC22903aMo72563b.mo72204U()) {
                    AbstractC2995m.m14047e().mo14050a(str, "No more commands & intents.");
                    c cVar = this.f10676i;
                    if (cVar != null) {
                        cVar.mo13836b();
                    }
                } else if (!this.f10674g.isEmpty()) {
                    m13877k();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: e */
    public C2973r m13871e() {
        return this.f10671d;
    }

    /* renamed from: f */
    public InterfaceC22905c m13872f() {
        return this.f10669b;
    }

    /* renamed from: g */
    public C2949e0 m13873g() {
        return this.f10672e;
    }

    /* renamed from: h */
    public C22672z m13874h() {
        return this.f10670c;
    }

    /* renamed from: i */
    public final boolean m13875i(String str) {
        m13869b();
        synchronized (this.f10674g) {
            try {
                Iterator it = this.f10674g.iterator();
                while (it.hasNext()) {
                    if (str.equals(((Intent) it.next()).getAction())) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: j */
    public void m13876j() {
        AbstractC2995m.m14047e().mo14050a(f10667k, "Destroying SystemAlarmDispatcher");
        this.f10671d.m13965l(this);
        this.f10676i = null;
    }

    /* renamed from: k */
    public final void m13877k() {
        m13869b();
        PowerManager.WakeLock wakeLockM72207b = AbstractC22666t.m72207b(this.f10668a, "ProcessCommand");
        try {
            wakeLockM72207b.acquire();
            this.f10672e.m13908v().mo72564c(new a());
        } finally {
            wakeLockM72207b.release();
        }
    }

    /* renamed from: l */
    public void m13878l(c cVar) {
        if (this.f10676i != null) {
            AbstractC2995m.m14047e().mo14052c(f10667k, "A completion listener for SystemAlarmDispatcher already exists.");
        } else {
            this.f10676i = cVar;
        }
    }

    public C2941d(Context context, C2973r c2973r, C2949e0 c2949e0) {
        Context applicationContext = context.getApplicationContext();
        this.f10668a = applicationContext;
        this.f10677j = new C2988w();
        this.f10673f = new C2938a(applicationContext, this.f10677j);
        c2949e0 = c2949e0 == null ? C2949e0.m13893p(context) : c2949e0;
        this.f10672e = c2949e0;
        this.f10670c = new C22672z(c2949e0.m13902n().m13747k());
        c2973r = c2973r == null ? c2949e0.m13904r() : c2973r;
        this.f10671d = c2973r;
        this.f10669b = c2949e0.m13908v();
        c2973r.m13961g(this);
        this.f10674g = new ArrayList();
        this.f10675h = null;
    }
}
