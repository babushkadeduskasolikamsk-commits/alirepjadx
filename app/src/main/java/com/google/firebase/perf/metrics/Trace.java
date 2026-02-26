package com.google.firebase.perf.metrics;

import a50.InterfaceC0118a;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import c50.C3613k;
import com.google.firebase.perf.config.C12159a;
import com.google.firebase.perf.session.PerfSession;
import com.google.firebase.perf.session.SessionManager;
import com.google.firebase.perf.session.gauges.GaugeManager;
import com.google.firebase.perf.util.C12198a;
import com.google.firebase.perf.util.Timer;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import p315j$.util.concurrent.ConcurrentHashMap;
import s40.AbstractC21425b;
import s40.C21424a;
import w40.C22673a;
import x40.C22914h;
import y40.AbstractC23141e;

/* loaded from: classes.dex */
public class Trace extends AbstractC21425b implements Parcelable, InterfaceC0118a {

    /* renamed from: a */
    public final WeakReference f36678a;

    /* renamed from: b */
    public final Trace f36679b;

    /* renamed from: c */
    public final GaugeManager f36680c;

    /* renamed from: d */
    public final String f36681d;

    /* renamed from: e */
    public final Map f36682e;

    /* renamed from: f */
    public final Map f36683f;

    /* renamed from: g */
    public final List f36684g;

    /* renamed from: h */
    public final List f36685h;

    /* renamed from: i */
    public final C3613k f36686i;

    /* renamed from: j */
    public final C12198a f36687j;

    /* renamed from: k */
    public Timer f36688k;

    /* renamed from: l */
    public Timer f36689l;

    /* renamed from: m */
    public static final C22673a f36675m = C22673a.m72213e();

    /* renamed from: n */
    public static final Map f36676n = new ConcurrentHashMap();

    @Keep
    public static final Parcelable.Creator<Trace> CREATOR = new C12188a();

    /* renamed from: o */
    public static final Parcelable.Creator f36677o = new C12189b();

    /* renamed from: com.google.firebase.perf.metrics.Trace$a */
    public class C12188a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Trace createFromParcel(Parcel parcel) {
            return new Trace(parcel, false, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Trace[] newArray(int i11) {
            return new Trace[i11];
        }
    }

    /* renamed from: com.google.firebase.perf.metrics.Trace$b */
    public class C12189b implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Trace createFromParcel(Parcel parcel) {
            return new Trace(parcel, true, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Trace[] newArray(int i11) {
            return new Trace[i11];
        }
    }

    public /* synthetic */ Trace(Parcel parcel, boolean z11, C12188a c12188a) {
        this(parcel, z11);
    }

    /* renamed from: c */
    public static Trace m43812c(String str) {
        return new Trace(str);
    }

    @Override // a50.InterfaceC0118a
    /* renamed from: a */
    public void mo394a(PerfSession perfSession) {
        if (perfSession == null) {
            f36675m.m72222j("Unable to add new SessionId to the Trace. Continuing without it.");
        } else {
            if (!m43819i() || m43821k()) {
                return;
            }
            this.f36684g.add(perfSession);
        }
    }

    /* renamed from: b */
    public final void m43813b(String str, String str2) {
        if (m43821k()) {
            throw new IllegalArgumentException(String.format(Locale.ENGLISH, "Trace '%s' has been stopped", this.f36681d));
        }
        if (!this.f36683f.containsKey(str) && this.f36683f.size() >= 5) {
            throw new IllegalArgumentException(String.format(Locale.ENGLISH, "Exceeds max limit of number of attributes - %d", 5));
        }
        AbstractC23141e.m73292d(str, str2);
    }

    /* renamed from: d */
    public Map m43814d() {
        return this.f36682e;
    }

    @Override // android.os.Parcelable
    @Keep
    public int describeContents() {
        return 0;
    }

    /* renamed from: e */
    public Timer m43815e() {
        return this.f36689l;
    }

    /* renamed from: f */
    public List m43816f() {
        List listUnmodifiableList;
        synchronized (this.f36684g) {
            try {
                ArrayList arrayList = new ArrayList();
                for (PerfSession perfSession : this.f36684g) {
                    if (perfSession != null) {
                        arrayList.add(perfSession);
                    }
                }
                listUnmodifiableList = Collections.unmodifiableList(arrayList);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return listUnmodifiableList;
    }

    public void finalize() throws Throwable {
        try {
            if (m43820j()) {
                f36675m.m72223k("Trace '%s' is started but not stopped when it is destructed!", this.f36681d);
                incrementTsnsCount(1);
            }
        } finally {
            super.finalize();
        }
    }

    /* renamed from: g */
    public Timer m43817g() {
        return this.f36688k;
    }

    @Nullable
    @Keep
    public String getAttribute(@NonNull String str) {
        return (String) this.f36683f.get(str);
    }

    @NonNull
    @Keep
    public Map<String, String> getAttributes() {
        return new HashMap(this.f36683f);
    }

    @Keep
    public long getLongMetric(@NonNull String str) {
        Counter counter = str != null ? (Counter) this.f36682e.get(str.trim()) : null;
        if (counter == null) {
            return 0L;
        }
        return counter.m43807a();
    }

    public String getName() {
        return this.f36681d;
    }

    /* renamed from: h */
    public List m43818h() {
        return this.f36685h;
    }

    /* renamed from: i */
    public boolean m43819i() {
        return this.f36688k != null;
    }

    @Keep
    public void incrementMetric(@NonNull String str, long j11) {
        String strM73293e = AbstractC23141e.m73293e(str);
        if (strM73293e != null) {
            f36675m.m72217d("Cannot increment metric '%s'. Metric name is invalid.(%s)", str, strM73293e);
            return;
        }
        if (!m43819i()) {
            f36675m.m72223k("Cannot increment metric '%s' for trace '%s' because it's not started", str, this.f36681d);
        } else {
            if (m43821k()) {
                f36675m.m72223k("Cannot increment metric '%s' for trace '%s' because it's been stopped", str, this.f36681d);
                return;
            }
            Counter counterM43822l = m43822l(str.trim());
            counterM43822l.m43808b(j11);
            f36675m.m72215b("Incrementing metric '%s' to %d on trace '%s'", str, Long.valueOf(counterM43822l.m43807a()), this.f36681d);
        }
    }

    /* renamed from: j */
    public boolean m43820j() {
        return m43819i() && !m43821k();
    }

    /* renamed from: k */
    public boolean m43821k() {
        return this.f36689l != null;
    }

    /* renamed from: l */
    public final Counter m43822l(String str) {
        Counter counter = (Counter) this.f36682e.get(str);
        if (counter != null) {
            return counter;
        }
        Counter counter2 = new Counter(str);
        this.f36682e.put(str, counter2);
        return counter2;
    }

    /* renamed from: m */
    public final void m43823m(Timer timer) {
        if (this.f36685h.isEmpty()) {
            return;
        }
        Trace trace = (Trace) this.f36685h.get(this.f36685h.size() - 1);
        if (trace.f36689l == null) {
            trace.f36689l = timer;
        }
    }

    @Keep
    public void putAttribute(@NonNull String str, @NonNull String str2) {
        boolean z11 = false;
        try {
            str = str.trim();
            str2 = str2.trim();
            m43813b(str, str2);
            f36675m.m72215b("Setting attribute '%s' to '%s' on trace '%s'", str, str2, this.f36681d);
            z11 = true;
        } catch (Exception e11) {
            f36675m.m72217d("Can not set attribute '%s' with value '%s' (%s)", str, str2, e11.getMessage());
        }
        if (z11) {
            this.f36683f.put(str, str2);
        }
    }

    @Keep
    public void putMetric(@NonNull String str, long j11) {
        String strM73293e = AbstractC23141e.m73293e(str);
        if (strM73293e != null) {
            f36675m.m72217d("Cannot set value for metric '%s'. Metric name is invalid.(%s)", str, strM73293e);
            return;
        }
        if (!m43819i()) {
            f36675m.m72223k("Cannot set value for metric '%s' for trace '%s' because it's not started", str, this.f36681d);
        } else if (m43821k()) {
            f36675m.m72223k("Cannot set value for metric '%s' for trace '%s' because it's been stopped", str, this.f36681d);
        } else {
            m43822l(str.trim()).m43809c(j11);
            f36675m.m72215b("Setting metric '%s' to '%s' on trace '%s'", str, Long.valueOf(j11), this.f36681d);
        }
    }

    @Keep
    public void removeAttribute(@NonNull String str) {
        if (m43821k()) {
            f36675m.m72216c("Can't remove a attribute from a Trace that's stopped.");
        } else {
            this.f36683f.remove(str);
        }
    }

    @Keep
    public void start() {
        if (!C12159a.m43689g().m43700K()) {
            f36675m.m72214a("Trace feature is disabled.");
            return;
        }
        String strM73294f = AbstractC23141e.m73294f(this.f36681d);
        if (strM73294f != null) {
            f36675m.m72217d("Cannot start trace '%s'. Trace name is invalid.(%s)", this.f36681d, strM73294f);
            return;
        }
        if (this.f36688k != null) {
            f36675m.m72217d("Trace '%s' has already started, should not start again!", this.f36681d);
            return;
        }
        this.f36688k = this.f36687j.m43867a();
        registerForAppState();
        PerfSession perfSession = SessionManager.getInstance().perfSession();
        SessionManager.getInstance().registerForSessionUpdates(this.f36678a);
        mo394a(perfSession);
        if (perfSession.m43845e()) {
            this.f36680c.collectGaugeMetricOnce(perfSession.m43844d());
        }
    }

    @Keep
    public void stop() {
        if (!m43819i()) {
            f36675m.m72217d("Trace '%s' has not been started so unable to stop!", this.f36681d);
            return;
        }
        if (m43821k()) {
            f36675m.m72217d("Trace '%s' has already stopped, should not stop again!", this.f36681d);
            return;
        }
        SessionManager.getInstance().unregisterForSessionUpdates(this.f36678a);
        unregisterForAppState();
        Timer timerM43867a = this.f36687j.m43867a();
        this.f36689l = timerM43867a;
        if (this.f36679b == null) {
            m43823m(timerM43867a);
            if (this.f36681d.isEmpty()) {
                f36675m.m72216c("Trace name is empty, no log is sent to server");
                return;
            }
            this.f36686i.m15744x(new C22914h(this).m72591a(), getAppState());
            if (SessionManager.getInstance().perfSession().m43845e()) {
                this.f36680c.collectGaugeMetricOnce(SessionManager.getInstance().perfSession().m43844d());
            }
        }
    }

    @Override // android.os.Parcelable
    @Keep
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        parcel.writeParcelable(this.f36679b, 0);
        parcel.writeString(this.f36681d);
        parcel.writeList(this.f36685h);
        parcel.writeMap(this.f36682e);
        parcel.writeParcelable(this.f36688k, 0);
        parcel.writeParcelable(this.f36689l, 0);
        synchronized (this.f36684g) {
            parcel.writeList(this.f36684g);
        }
    }

    public Trace(String str) {
        this(str, C3613k.m15724k(), new C12198a(), C21424a.m68767b(), GaugeManager.getInstance());
    }

    public Trace(String str, C3613k c3613k, C12198a c12198a, C21424a c21424a) {
        this(str, c3613k, c12198a, c21424a, GaugeManager.getInstance());
    }

    public Trace(String str, C3613k c3613k, C12198a c12198a, C21424a c21424a, GaugeManager gaugeManager) {
        super(c21424a);
        this.f36678a = new WeakReference(this);
        this.f36679b = null;
        this.f36681d = str.trim();
        this.f36685h = new ArrayList();
        this.f36682e = new ConcurrentHashMap();
        this.f36683f = new ConcurrentHashMap();
        this.f36687j = c12198a;
        this.f36686i = c3613k;
        this.f36684g = Collections.synchronizedList(new ArrayList());
        this.f36680c = gaugeManager;
    }

    public Trace(Parcel parcel, boolean z11) {
        super(z11 ? null : C21424a.m68767b());
        this.f36678a = new WeakReference(this);
        this.f36679b = (Trace) parcel.readParcelable(Trace.class.getClassLoader());
        this.f36681d = parcel.readString();
        ArrayList arrayList = new ArrayList();
        this.f36685h = arrayList;
        parcel.readList(arrayList, Trace.class.getClassLoader());
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.f36682e = concurrentHashMap;
        this.f36683f = new ConcurrentHashMap();
        parcel.readMap(concurrentHashMap, Counter.class.getClassLoader());
        this.f36688k = (Timer) parcel.readParcelable(Timer.class.getClassLoader());
        this.f36689l = (Timer) parcel.readParcelable(Timer.class.getClassLoader());
        List listSynchronizedList = Collections.synchronizedList(new ArrayList());
        this.f36684g = listSynchronizedList;
        parcel.readList(listSynchronizedList, PerfSession.class.getClassLoader());
        if (z11) {
            this.f36686i = null;
            this.f36687j = null;
            this.f36680c = null;
        } else {
            this.f36686i = C3613k.m15724k();
            this.f36687j = new C12198a();
            this.f36680c = GaugeManager.getInstance();
        }
    }
}
