package p448o4;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import androidx.work.AbstractC2995m;
import androidx.work.C2922a;
import androidx.work.WorkInfo$State;
import androidx.work.impl.C2949e0;
import androidx.work.impl.C2987v;
import androidx.work.impl.C2988w;
import androidx.work.impl.InterfaceC2948e;
import androidx.work.impl.InterfaceC2975t;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p543r4.C20655e;
import p543r4.InterfaceC20653c;
import p543r4.InterfaceC20654d;
import p615t4.C21752n;
import p667v4.AbstractC22390x;
import p667v4.C22379m;
import p667v4.C22387u;
import p697w4.AbstractC22661o;

/* renamed from: o4.b */
/* loaded from: classes.dex */
public class C19565b implements InterfaceC2975t, InterfaceC20653c, InterfaceC2948e {

    /* renamed from: j */
    public static final String f57472j = AbstractC2995m.m14049i("GreedyScheduler");

    /* renamed from: a */
    public final Context f57473a;

    /* renamed from: b */
    public final C2949e0 f57474b;

    /* renamed from: c */
    public final InterfaceC20654d f57475c;

    /* renamed from: e */
    public C19564a f57477e;

    /* renamed from: f */
    public boolean f57478f;

    /* renamed from: i */
    public Boolean f57481i;

    /* renamed from: d */
    public final Set f57476d = new HashSet();

    /* renamed from: h */
    public final C2988w f57480h = new C2988w();

    /* renamed from: g */
    public final Object f57479g = new Object();

    public C19565b(Context context, C2922a c2922a, C21752n c21752n, C2949e0 c2949e0) {
        this.f57473a = context;
        this.f57474b = c2949e0;
        this.f57475c = new C20655e(c21752n, this);
        this.f57477e = new C19564a(this, c2922a.m13747k());
    }

    @Override // androidx.work.impl.InterfaceC2975t
    /* renamed from: a */
    public void mo13973a(C22387u... c22387uArr) {
        if (this.f57481i == null) {
            m62592g();
        }
        if (!this.f57481i.booleanValue()) {
            AbstractC2995m.m14047e().mo14054f(f57472j, "Ignoring schedule request in a secondary process");
            return;
        }
        m62593h();
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (C22387u c22387u : c22387uArr) {
            if (!this.f57480h.m14015a(AbstractC22390x.m71375a(c22387u))) {
                long jM71341c = c22387u.m71341c();
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (c22387u.f66479b == WorkInfo$State.ENQUEUED) {
                    if (jCurrentTimeMillis < jM71341c) {
                        C19564a c19564a = this.f57477e;
                        if (c19564a != null) {
                            c19564a.m62590a(c22387u);
                        }
                    } else if (c22387u.m71345h()) {
                        int i11 = Build.VERSION.SDK_INT;
                        if (i11 >= 23 && c22387u.f66487j.m13762h()) {
                            AbstractC2995m.m14047e().mo14050a(f57472j, "Ignoring " + c22387u + ". Requires device idle.");
                        } else if (i11 < 24 || !c22387u.f66487j.m13759e()) {
                            hashSet.add(c22387u);
                            hashSet2.add(c22387u.f66478a);
                        } else {
                            AbstractC2995m.m14047e().mo14050a(f57472j, "Ignoring " + c22387u + ". Requires ContentUri triggers.");
                        }
                    } else if (!this.f57480h.m14015a(AbstractC22390x.m71375a(c22387u))) {
                        AbstractC2995m.m14047e().mo14050a(f57472j, "Starting work for " + c22387u.f66478a);
                        this.f57474b.m13894A(this.f57480h.m14019e(c22387u));
                    }
                }
            }
        }
        synchronized (this.f57479g) {
            try {
                if (!hashSet.isEmpty()) {
                    AbstractC2995m.m14047e().mo14050a(f57472j, "Starting tracking for " + TextUtils.join(",", hashSet2));
                    this.f57476d.addAll(hashSet);
                    this.f57475c.mo66095a(this.f57476d);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p543r4.InterfaceC20653c
    /* renamed from: b */
    public void mo13861b(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C22379m c22379mM71375a = AbstractC22390x.m71375a((C22387u) it.next());
            AbstractC2995m.m14047e().mo14050a(f57472j, "Constraints not met: Cancelling work ID " + c22379mM71375a);
            C2987v c2987vM14016b = this.f57480h.m14016b(c22379mM71375a);
            if (c2987vM14016b != null) {
                this.f57474b.m13897D(c2987vM14016b);
            }
        }
    }

    @Override // androidx.work.impl.InterfaceC2948e
    /* renamed from: c */
    public void mo13848c(C22379m c22379m, boolean z11) {
        this.f57480h.m14016b(c22379m);
        m62594i(c22379m);
    }

    @Override // androidx.work.impl.InterfaceC2975t
    /* renamed from: d */
    public void mo13974d(String str) {
        if (this.f57481i == null) {
            m62592g();
        }
        if (!this.f57481i.booleanValue()) {
            AbstractC2995m.m14047e().mo14054f(f57472j, "Ignoring schedule request in non-main process");
            return;
        }
        m62593h();
        AbstractC2995m.m14047e().mo14050a(f57472j, "Cancelling work ID " + str);
        C19564a c19564a = this.f57477e;
        if (c19564a != null) {
            c19564a.m62591b(str);
        }
        Iterator it = this.f57480h.m14017c(str).iterator();
        while (it.hasNext()) {
            this.f57474b.m13897D((C2987v) it.next());
        }
    }

    @Override // androidx.work.impl.InterfaceC2975t
    /* renamed from: e */
    public boolean mo13975e() {
        return false;
    }

    @Override // p543r4.InterfaceC20653c
    /* renamed from: f */
    public void mo13863f(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C22379m c22379mM71375a = AbstractC22390x.m71375a((C22387u) it.next());
            if (!this.f57480h.m14015a(c22379mM71375a)) {
                AbstractC2995m.m14047e().mo14050a(f57472j, "Constraints met: Scheduling work ID " + c22379mM71375a);
                this.f57474b.m13894A(this.f57480h.m14018d(c22379mM71375a));
            }
        }
    }

    /* renamed from: g */
    public final void m62592g() {
        this.f57481i = Boolean.valueOf(AbstractC22661o.m72203b(this.f57473a, this.f57474b.m13902n()));
    }

    /* renamed from: h */
    public final void m62593h() {
        if (this.f57478f) {
            return;
        }
        this.f57474b.m13904r().m13961g(this);
        this.f57478f = true;
    }

    /* renamed from: i */
    public final void m62594i(C22379m c22379m) {
        synchronized (this.f57479g) {
            try {
                Iterator it = this.f57476d.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    C22387u c22387u = (C22387u) it.next();
                    if (AbstractC22390x.m71375a(c22387u).equals(c22379m)) {
                        AbstractC2995m.m14047e().mo14050a(f57472j, "Stopping tracking for " + c22379m);
                        this.f57476d.remove(c22387u);
                        this.f57475c.mo66095a(this.f57476d);
                        break;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
