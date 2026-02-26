package b00;

import a00.C0013d;
import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.support.v4.media.AbstractC0272a;
import android.util.Log;
import androidx.collection.C1379b;
import b00.C3170k;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.AbstractC8909c;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.AbstractC8917a;
import com.google.android.gms.common.internal.MethodInvocation;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;
import com.google.android.gms.common.internal.TelemetryData;
import com.google.android.gms.tasks.Task;
import d00.AbstractC13886e;
import d00.AbstractC13889f;
import d00.AbstractC13919p;
import d00.C13884d0;
import d00.C13913n;
import d00.InterfaceC13922q;
import i10.C15270j;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import n00.AbstractC19276j;
import p315j$.util.Objects;
import p315j$.util.concurrent.ConcurrentHashMap;
import p764y.C23082f;
import y00.HandlerC23096i;

/* renamed from: b00.f */
/* loaded from: classes.dex */
public class C3150f implements Handler.Callback {

    /* renamed from: s */
    public static C3150f f11409s;

    /* renamed from: c */
    public TelemetryData f11413c;

    /* renamed from: d */
    public InterfaceC13922q f11414d;

    /* renamed from: e */
    public final Context f11415e;

    /* renamed from: f */
    public final C0013d f11416f;

    /* renamed from: g */
    public final C13884d0 f11417g;

    /* renamed from: n */
    public final Handler f11424n;

    /* renamed from: o */
    public volatile boolean f11425o;

    /* renamed from: p */
    public static final Status f11406p = new Status(4, "Sign-out occurred while this API call was in progress.");

    /* renamed from: q */
    public static final Status f11407q = new Status(4, "The user must be signed in to make this API call.");

    /* renamed from: r */
    public static final Object f11408r = new Object();

    /* renamed from: t */
    public static volatile boolean f11410t = false;

    /* renamed from: a */
    public long f11411a = 10000;

    /* renamed from: b */
    public boolean f11412b = false;

    /* renamed from: h */
    public final AtomicInteger f11418h = new AtomicInteger(1);

    /* renamed from: i */
    public final AtomicInteger f11419i = new AtomicInteger(0);

    /* renamed from: j */
    public final Map f11420j = new ConcurrentHashMap(5, 0.75f, 1);

    /* renamed from: k */
    public C3226y f11421k = null;

    /* renamed from: l */
    public final Set f11422l = new C1379b();

    /* renamed from: m */
    public final Set f11423m = new C1379b();

    public C3150f(Context context, Looper looper, C0013d c0013d) {
        this.f11425o = true;
        this.f11415e = context;
        HandlerC23096i handlerC23096i = new HandlerC23096i(looper, this);
        this.f11424n = handlerC23096i;
        this.f11416f = c0013d;
        this.f11417g = new C13884d0(c0013d);
        if (AbstractC19276j.m61919a(context)) {
            this.f11425o = false;
        }
        handlerC23096i.sendMessage(handlerC23096i.obtainMessage(6));
    }

    /* renamed from: a */
    public static void m14672a() {
        synchronized (f11408r) {
            try {
                C3150f c3150f = f11409s;
                if (c3150f != null) {
                    c3150f.f11419i.incrementAndGet();
                    Handler handler = c3150f.f11424n;
                    handler.sendMessageAtFrontOfQueue(handler.obtainMessage(10));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: k */
    public static Status m14673k(C3133b c3133b, ConnectionResult connectionResult) {
        String strM14599b = c3133b.m14599b();
        String strValueOf = String.valueOf(connectionResult);
        StringBuilder sb2 = new StringBuilder(String.valueOf(strM14599b).length() + 63 + strValueOf.length());
        sb2.append("API: ");
        sb2.append(strM14599b);
        sb2.append(" is not available on this device. Connection failed with: ");
        sb2.append(strValueOf);
        return new Status(connectionResult, sb2.toString());
    }

    /* renamed from: n */
    public static C3150f m14674n(Context context) {
        C3150f c3150f;
        synchronized (f11408r) {
            try {
                if (f11409s == null) {
                    f11409s = new C3150f(context.getApplicationContext(), AbstractC13889f.m49276c().getLooper(), C0013d.m8p());
                    if (f11410t) {
                        final Handler handler = f11409s.f11424n;
                        Objects.requireNonNull(handler);
                        AbstractC13886e.m49270r0(new Executor() { // from class: b00.h1
                            @Override // java.util.concurrent.Executor
                            public final /* synthetic */ void execute(Runnable runnable) {
                                handler.post(runnable);
                            }
                        });
                    }
                }
                c3150f = f11409s;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c3150f;
    }

    /* renamed from: A */
    public final void m14675A(ConnectionResult connectionResult, int i11) {
        if (m14702z(connectionResult, i11)) {
            return;
        }
        Handler handler = this.f11424n;
        handler.sendMessage(handler.obtainMessage(5, i11, 0, connectionResult));
    }

    /* renamed from: B */
    public final void m14676B(MethodInvocation methodInvocation, int i11, long j11, int i12) {
        C3192p1 c3192p1 = new C3192p1(methodInvocation, i11, j11, i12);
        Handler handler = this.f11424n;
        handler.sendMessage(handler.obtainMessage(18, c3192p1));
    }

    /* renamed from: E */
    public final /* synthetic */ long m14677E() {
        return this.f11411a;
    }

    /* renamed from: F */
    public final /* synthetic */ void m14678F(boolean z11) {
        this.f11412b = true;
    }

    /* renamed from: H */
    public final /* synthetic */ Context m14679H() {
        return this.f11415e;
    }

    /* renamed from: b */
    public final /* synthetic */ C0013d m14680b() {
        return this.f11416f;
    }

    /* renamed from: c */
    public final /* synthetic */ C13884d0 m14681c() {
        return this.f11417g;
    }

    /* renamed from: d */
    public final /* synthetic */ Map m14682d() {
        return this.f11420j;
    }

    /* renamed from: e */
    public final /* synthetic */ C3226y m14683e() {
        return this.f11421k;
    }

    /* renamed from: f */
    public final /* synthetic */ Set m14684f() {
        return this.f11422l;
    }

    /* renamed from: g */
    public final /* synthetic */ Handler m14685g() {
        return this.f11424n;
    }

    /* renamed from: h */
    public final /* synthetic */ boolean m14686h() {
        return this.f11425o;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i11 = message.what;
        long j11 = C23082f.UPDATE_MAX_AGE;
        C3144d1 c3144d1 = null;
        switch (i11) {
            case 1:
                if (true == ((Boolean) message.obj).booleanValue()) {
                    j11 = 10000;
                }
                this.f11411a = j11;
                Handler handler = this.f11424n;
                handler.removeMessages(12);
                Iterator it = this.f11420j.keySet().iterator();
                while (it.hasNext()) {
                    handler.sendMessageDelayed(handler.obtainMessage(12, (C3133b) it.next()), this.f11411a);
                }
                return true;
            case 2:
                AbstractC0272a.m854a(message.obj);
                throw null;
            case 3:
                for (C3144d1 c3144d12 : this.f11420j.values()) {
                    c3144d12.m14656w();
                    c3144d12.m14623A();
                }
                return true;
            case 4:
            case 8:
            case 13:
                C3200r1 c3200r1 = (C3200r1) message.obj;
                Map map = this.f11420j;
                AbstractC8909c abstractC8909c = c3200r1.f11534c;
                C3144d1 c3144d1M14687i = (C3144d1) map.get(abstractC8909c.mo34040a());
                if (c3144d1M14687i == null) {
                    c3144d1M14687i = m14687i(abstractC8909c);
                }
                if (!c3144d1M14687i.m14624B() || this.f11419i.get() == c3200r1.f11533b) {
                    c3144d1M14687i.m14651r(c3200r1.f11532a);
                } else {
                    c3200r1.f11532a.mo14660a(f11406p);
                    c3144d1M14687i.m14652s();
                }
                return true;
            case 5:
                int i12 = message.arg1;
                ConnectionResult connectionResult = (ConnectionResult) message.obj;
                Iterator it2 = this.f11420j.values().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        C3144d1 c3144d13 = (C3144d1) it2.next();
                        if (c3144d13.m14625C() == i12) {
                            c3144d1 = c3144d13;
                        }
                    }
                }
                if (c3144d1 == null) {
                    StringBuilder sb2 = new StringBuilder(String.valueOf(i12).length() + 65);
                    sb2.append("Could not find API instance ");
                    sb2.append(i12);
                    sb2.append(" while trying to fail enqueued calls.");
                    Log.wtf("GoogleApiManager", sb2.toString(), new Exception());
                } else if (connectionResult.m33986i() == 13) {
                    String strMo11g = this.f11416f.mo11g(connectionResult.m33986i());
                    String strM33987k = connectionResult.m33987k();
                    StringBuilder sb3 = new StringBuilder(String.valueOf(strMo11g).length() + 69 + String.valueOf(strM33987k).length());
                    sb3.append("Error resolution was canceled by the user, original error message: ");
                    sb3.append(strMo11g);
                    sb3.append(": ");
                    sb3.append(strM33987k);
                    c3144d1.m14630H(new Status(17, sb3.toString()));
                } else {
                    c3144d1.m14630H(m14673k(c3144d1.m14634a(), connectionResult));
                }
                return true;
            case 6:
                Context context = this.f11415e;
                if (context.getApplicationContext() instanceof Application) {
                    ComponentCallbacks2C3138c.m14605c((Application) context.getApplicationContext());
                    ComponentCallbacks2C3138c.m14604b().m14606a(new C3227y0(this));
                    if (!ComponentCallbacks2C3138c.m14604b().m14608e(true)) {
                        this.f11411a = C23082f.UPDATE_MAX_AGE;
                    }
                }
                return true;
            case 7:
                m14687i((AbstractC8909c) message.obj);
                return true;
            case 9:
                Map map2 = this.f11420j;
                if (map2.containsKey(message.obj)) {
                    ((C3144d1) map2.get(message.obj)).m14657x();
                }
                return true;
            case 10:
                Set set = this.f11423m;
                Iterator it3 = set.iterator();
                while (it3.hasNext()) {
                    C3144d1 c3144d14 = (C3144d1) this.f11420j.remove((C3133b) it3.next());
                    if (c3144d14 != null) {
                        c3144d14.m14652s();
                    }
                }
                set.clear();
                return true;
            case 11:
                Map map3 = this.f11420j;
                if (map3.containsKey(message.obj)) {
                    ((C3144d1) map3.get(message.obj)).m14658y();
                }
                return true;
            case 12:
                Map map4 = this.f11420j;
                if (map4.containsKey(message.obj)) {
                    ((C3144d1) map4.get(message.obj)).m14659z();
                }
                return true;
            case 14:
                AbstractC0272a.m854a(message.obj);
                throw null;
            case 15:
                C3148e1 c3148e1 = (C3148e1) message.obj;
                Map map5 = this.f11420j;
                if (map5.containsKey(c3148e1.m14666a())) {
                    ((C3144d1) map5.get(c3148e1.m14666a())).m14631I(c3148e1);
                }
                return true;
            case 16:
                C3148e1 c3148e12 = (C3148e1) message.obj;
                Map map6 = this.f11420j;
                if (map6.containsKey(c3148e12.m14666a())) {
                    ((C3144d1) map6.get(c3148e12.m14666a())).m14632J(c3148e12);
                }
                return true;
            case 17:
                m14689l();
                return true;
            case 18:
                C3192p1 c3192p1 = (C3192p1) message.obj;
                long j12 = c3192p1.f11524c;
                if (j12 == 0) {
                    m14690m().mo49354c(new TelemetryData(c3192p1.f11523b, Arrays.asList(c3192p1.f11522a)));
                } else {
                    TelemetryData telemetryData = this.f11413c;
                    if (telemetryData != null) {
                        List listM34112k = telemetryData.m34112k();
                        if (telemetryData.m34111i() != c3192p1.f11523b || (listM34112k != null && listM34112k.size() >= c3192p1.f11525d)) {
                            this.f11424n.removeMessages(17);
                            m14689l();
                        } else {
                            this.f11413c.m34113t(c3192p1.f11522a);
                        }
                    }
                    if (this.f11413c == null) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(c3192p1.f11522a);
                        this.f11413c = new TelemetryData(c3192p1.f11523b, arrayList);
                        Handler handler2 = this.f11424n;
                        handler2.sendMessageDelayed(handler2.obtainMessage(17), j12);
                    }
                }
                return true;
            case 19:
                this.f11412b = false;
                return true;
            default:
                new StringBuilder(String.valueOf(i11).length() + 20);
                return false;
        }
    }

    /* renamed from: i */
    public final C3144d1 m14687i(AbstractC8909c abstractC8909c) {
        Map map = this.f11420j;
        C3133b c3133bMo34040a = abstractC8909c.mo34040a();
        C3144d1 c3144d1 = (C3144d1) map.get(c3133bMo34040a);
        if (c3144d1 == null) {
            c3144d1 = new C3144d1(this, abstractC8909c);
            map.put(c3133bMo34040a, c3144d1);
        }
        if (c3144d1.m14624B()) {
            this.f11423m.add(c3133bMo34040a);
        }
        c3144d1.m14623A();
        return c3144d1;
    }

    /* renamed from: j */
    public final void m14688j(C15270j c15270j, int i11, AbstractC8909c abstractC8909c) {
        C3188o1 c3188o1M14806a;
        if (i11 == 0 || (c3188o1M14806a = C3188o1.m14806a(this, i11, abstractC8909c.mo34040a())) == null) {
            return;
        }
        Task taskM53167a = c15270j.m53167a();
        final Handler handler = this.f11424n;
        Objects.requireNonNull(handler);
        taskM53167a.mo37720d(new Executor() { // from class: b00.i1
            @Override // java.util.concurrent.Executor
            public final /* synthetic */ void execute(Runnable runnable) {
                handler.post(runnable);
            }
        }, c3188o1M14806a);
    }

    /* renamed from: l */
    public final void m14689l() {
        TelemetryData telemetryData = this.f11413c;
        if (telemetryData != null) {
            if (telemetryData.m34111i() > 0 || m14699w()) {
                m14690m().mo49354c(telemetryData);
            }
            this.f11413c = null;
        }
    }

    /* renamed from: m */
    public final InterfaceC13922q m14690m() {
        if (this.f11414d == null) {
            this.f11414d = AbstractC13919p.m49352a(this.f11415e);
        }
        return this.f11414d;
    }

    /* renamed from: o */
    public final int m14691o() {
        return this.f11418h.getAndIncrement();
    }

    /* renamed from: p */
    public final void m14692p(AbstractC8909c abstractC8909c) {
        Handler handler = this.f11424n;
        handler.sendMessage(handler.obtainMessage(7, abstractC8909c));
    }

    /* renamed from: q */
    public final void m14693q(C3226y c3226y) {
        synchronized (f11408r) {
            try {
                if (this.f11421k != c3226y) {
                    this.f11421k = c3226y;
                    this.f11422l.clear();
                }
                this.f11422l.addAll(c3226y.m14887u());
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: r */
    public final void m14694r(C3226y c3226y) {
        synchronized (f11408r) {
            try {
                if (this.f11421k == c3226y) {
                    this.f11421k = null;
                    this.f11422l.clear();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: s */
    public final C3144d1 m14695s(C3133b c3133b) {
        return (C3144d1) this.f11420j.get(c3133b);
    }

    /* renamed from: t */
    public final void m14696t() {
        Handler handler = this.f11424n;
        handler.sendMessage(handler.obtainMessage(3));
    }

    /* renamed from: u */
    public final void m14697u(AbstractC8909c abstractC8909c, int i11, AbstractC8917a abstractC8917a) {
        C3200r1 c3200r1 = new C3200r1(new C3149e2(i11, abstractC8917a), this.f11419i.get(), abstractC8909c);
        Handler handler = this.f11424n;
        handler.sendMessage(handler.obtainMessage(4, c3200r1));
    }

    /* renamed from: v */
    public final void m14698v(AbstractC8909c abstractC8909c, int i11, AbstractC3210u abstractC3210u, C15270j c15270j, InterfaceC3202s interfaceC3202s) {
        m14688j(c15270j, abstractC3210u.m14837e(), abstractC8909c);
        C3200r1 c3200r1 = new C3200r1(new C3157g2(i11, abstractC3210u, c15270j, interfaceC3202s), this.f11419i.get(), abstractC8909c);
        Handler handler = this.f11424n;
        handler.sendMessage(handler.obtainMessage(4, c3200r1));
    }

    /* renamed from: w */
    public final boolean m14699w() {
        if (this.f11412b) {
            return false;
        }
        RootTelemetryConfiguration rootTelemetryConfigurationM49346a = C13913n.m49345b().m49346a();
        if (rootTelemetryConfigurationM49346a != null && !rootTelemetryConfigurationM49346a.m34110t()) {
            return false;
        }
        int iM49268b = this.f11417g.m49268b(this.f11415e, 203400000);
        return iM49268b == -1 || iM49268b == 0;
    }

    /* renamed from: x */
    public final Task m14700x(AbstractC8909c abstractC8909c, AbstractC3182n abstractC3182n, AbstractC3218w abstractC3218w, Runnable runnable) {
        C15270j c15270j = new C15270j();
        m14688j(c15270j, abstractC3182n.m14769f(), abstractC8909c);
        C3200r1 c3200r1 = new C3200r1(new C3153f2(new C3204s1(abstractC3182n, abstractC3218w, runnable), c15270j), this.f11419i.get(), abstractC8909c);
        Handler handler = this.f11424n;
        handler.sendMessage(handler.obtainMessage(8, c3200r1));
        return c15270j.m53167a();
    }

    /* renamed from: y */
    public final Task m14701y(AbstractC8909c abstractC8909c, C3170k.a aVar, int i11) {
        C15270j c15270j = new C15270j();
        m14688j(c15270j, i11, abstractC8909c);
        C3200r1 c3200r1 = new C3200r1(new C3161h2(aVar, c15270j), this.f11419i.get(), abstractC8909c);
        Handler handler = this.f11424n;
        handler.sendMessage(handler.obtainMessage(13, c3200r1));
        return c15270j.m53167a();
    }

    /* renamed from: z */
    public final boolean m14702z(ConnectionResult connectionResult, int i11) {
        return this.f11416f.m22v(this.f11415e, connectionResult, i11);
    }
}
