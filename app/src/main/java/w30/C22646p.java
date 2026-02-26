package w30;

import com.google.firebase.crashlytics.internal.common.CommonUtils;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorkers;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;
import p030b2.AbstractC3269r;
import t30.C21734g;
import w30.C22646p;
import y30.C23132g;

/* renamed from: w30.p */
/* loaded from: classes.dex */
public class C22646p {

    /* renamed from: a */
    public final C22637g f67327a;

    /* renamed from: b */
    public final CrashlyticsWorkers f67328b;

    /* renamed from: c */
    public String f67329c;

    /* renamed from: d */
    public final a f67330d = new a(false);

    /* renamed from: e */
    public final a f67331e = new a(true);

    /* renamed from: f */
    public final C22641k f67332f = new C22641k(128);

    /* renamed from: g */
    public final AtomicMarkableReference f67333g = new AtomicMarkableReference(null, false);

    /* renamed from: w30.p$a */
    public class a {

        /* renamed from: a */
        public final AtomicMarkableReference f67334a;

        /* renamed from: b */
        public final AtomicReference f67335b = new AtomicReference(null);

        /* renamed from: c */
        public final boolean f67336c;

        public a(boolean z11) {
            this.f67336c = z11;
            this.f67334a = new AtomicMarkableReference(new C22635e(64, z11 ? 8192 : 1024), false);
        }

        /* renamed from: a */
        public static /* synthetic */ void m72157a(a aVar) {
            aVar.f67335b.set(null);
            aVar.m72160d();
        }

        /* renamed from: b */
        public Map m72158b() {
            return ((C22635e) this.f67334a.getReference()).m72071a();
        }

        /* renamed from: c */
        public final void m72159c() {
            Runnable runnable = new Runnable() { // from class: w30.o
                @Override // java.lang.Runnable
                public final void run() {
                    C22646p.a.m72157a(this.f67326a);
                }
            };
            if (AbstractC3269r.m14909a(this.f67335b, null, runnable)) {
                C22646p.this.f67328b.f36367b.m43395e(runnable);
            }
        }

        /* renamed from: d */
        public final void m72160d() {
            Map mapM72071a;
            synchronized (this) {
                try {
                    if (this.f67334a.isMarked()) {
                        mapM72071a = ((C22635e) this.f67334a.getReference()).m72071a();
                        AtomicMarkableReference atomicMarkableReference = this.f67334a;
                        atomicMarkableReference.set((C22635e) atomicMarkableReference.getReference(), false);
                    } else {
                        mapM72071a = null;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (mapM72071a != null) {
                C22646p.this.f67327a.m72099r(C22646p.this.f67329c, mapM72071a, this.f67336c);
            }
        }

        /* renamed from: e */
        public boolean m72161e(String str, String str2) {
            synchronized (this) {
                try {
                    if (!((C22635e) this.f67334a.getReference()).m72073d(str, str2)) {
                        return false;
                    }
                    AtomicMarkableReference atomicMarkableReference = this.f67334a;
                    atomicMarkableReference.set((C22635e) atomicMarkableReference.getReference(), true);
                    m72159c();
                    return true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public C22646p(String str, C23132g c23132g, CrashlyticsWorkers crashlyticsWorkers) {
        this.f67329c = str;
        this.f67327a = new C22637g(c23132g);
        this.f67328b = crashlyticsWorkers;
    }

    /* renamed from: c */
    public static /* synthetic */ void m72141c(C22646p c22646p, String str, Map map, List list) {
        if (c22646p.m72150j() != null) {
            c22646p.f67327a.m72101t(str, c22646p.m72150j());
        }
        if (!map.isEmpty()) {
            c22646p.f67327a.m72098q(str, map);
        }
        if (list.isEmpty()) {
            return;
        }
        c22646p.f67327a.m72100s(str, list);
    }

    /* renamed from: k */
    public static C22646p m72145k(String str, C23132g c23132g, CrashlyticsWorkers crashlyticsWorkers) {
        C22637g c22637g = new C22637g(c23132g);
        C22646p c22646p = new C22646p(str, c23132g, crashlyticsWorkers);
        ((C22635e) c22646p.f67330d.f67334a.getReference()).m72074e(c22637g.m72095i(str, false));
        ((C22635e) c22646p.f67331e.f67334a.getReference()).m72074e(c22637g.m72095i(str, true));
        c22646p.f67333g.set(c22637g.m72097k(str), false);
        c22646p.f67332f.m72138c(c22637g.m72096j(str));
        return c22646p;
    }

    /* renamed from: l */
    public static String m72146l(String str, C23132g c23132g) {
        return new C22637g(c23132g).m72097k(str);
    }

    /* renamed from: g */
    public Map m72147g(Map map) {
        if (map.isEmpty()) {
            return this.f67330d.m72158b();
        }
        HashMap map2 = new HashMap(this.f67330d.m72158b());
        int i11 = 0;
        for (Map.Entry entry : map.entrySet()) {
            String strM72070c = C22635e.m72070c((String) entry.getKey(), 1024);
            if (map2.size() < 64 || map2.containsKey(strM72070c)) {
                map2.put(strM72070c, C22635e.m72070c((String) entry.getValue(), 1024));
            } else {
                i11++;
            }
        }
        if (i11 > 0) {
            C21734g.m69545f().m69555k("Ignored " + i11 + " keys when adding event specific keys. Maximum allowable: 1024");
        }
        return Collections.unmodifiableMap(map2);
    }

    /* renamed from: h */
    public Map m72148h() {
        return this.f67331e.m72158b();
    }

    /* renamed from: i */
    public List m72149i() {
        return this.f67332f.m72136a();
    }

    /* renamed from: j */
    public String m72150j() {
        return (String) this.f67333g.getReference();
    }

    /* renamed from: m */
    public final void m72151m() {
        boolean z11;
        String strM72150j;
        synchronized (this.f67333g) {
            try {
                z11 = false;
                if (this.f67333g.isMarked()) {
                    strM72150j = m72150j();
                    this.f67333g.set(strM72150j, false);
                    z11 = true;
                } else {
                    strM72150j = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z11) {
            this.f67327a.m72101t(this.f67329c, strM72150j);
        }
    }

    /* renamed from: n */
    public boolean m72152n(String str, String str2) {
        return this.f67330d.m72161e(str, str2);
    }

    /* renamed from: o */
    public boolean m72153o(String str, String str2) {
        return this.f67331e.m72161e(str, str2);
    }

    /* renamed from: p */
    public void m72154p(final String str) {
        synchronized (this.f67329c) {
            this.f67329c = str;
            final Map mapM72158b = this.f67330d.m72158b();
            final List listM72137b = this.f67332f.m72137b();
            this.f67328b.f36367b.m43395e(new Runnable() { // from class: w30.l
                @Override // java.lang.Runnable
                public final void run() {
                    C22646p.m72141c(this.f67319a, str, mapM72158b, listM72137b);
                }
            });
        }
    }

    /* renamed from: q */
    public void m72155q(String str) {
        String strM72070c = C22635e.m72070c(str, 1024);
        synchronized (this.f67333g) {
            try {
                if (CommonUtils.m43141z(strM72070c, (String) this.f67333g.getReference())) {
                    return;
                }
                this.f67333g.set(strM72070c, true);
                this.f67328b.f36367b.m43395e(new Runnable() { // from class: w30.n
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f67325a.m72151m();
                    }
                });
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: r */
    public boolean m72156r(List list) {
        synchronized (this.f67332f) {
            try {
                if (!this.f67332f.m72138c(list)) {
                    return false;
                }
                final List listM72137b = this.f67332f.m72137b();
                this.f67328b.f36367b.m43395e(new Runnable() { // from class: w30.m
                    @Override // java.lang.Runnable
                    public final void run() {
                        C22646p c22646p = this.f67323a;
                        c22646p.f67327a.m72100s(c22646p.f67329c, listM72137b);
                    }
                });
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
