package p697w4;

import androidx.work.InterfaceC2997o;
import androidx.work.WorkInfo$State;
import androidx.work.impl.AbstractC2976u;
import androidx.work.impl.C2949e0;
import androidx.work.impl.C2970o;
import androidx.work.impl.InterfaceC2975t;
import androidx.work.impl.WorkDatabase;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.UUID;
import p667v4.InterfaceC22367b;
import p667v4.InterfaceC22388v;

/* renamed from: w4.b */
/* loaded from: classes.dex */
public abstract class AbstractRunnableC22648b implements Runnable {

    /* renamed from: a */
    public final C2970o f67339a = new C2970o();

    /* renamed from: w4.b$a */
    /* loaded from: classes3.dex */
    public class a extends AbstractRunnableC22648b {

        /* renamed from: b */
        public final /* synthetic */ C2949e0 f67340b;

        /* renamed from: c */
        public final /* synthetic */ UUID f67341c;

        public a(C2949e0 c2949e0, UUID uuid) {
            this.f67340b = c2949e0;
            this.f67341c = uuid;
        }

        @Override // p697w4.AbstractRunnableC22648b
        /* renamed from: g */
        public void mo72169g() {
            WorkDatabase workDatabaseM13907u = this.f67340b.m13907u();
            workDatabaseM13907u.m12638l();
            try {
                m72165a(this.f67340b, this.f67341c.toString());
                workDatabaseM13907u.m12633c0();
                workDatabaseM13907u.m12645u();
                m72168f(this.f67340b);
            } catch (Throwable th2) {
                workDatabaseM13907u.m12645u();
                throw th2;
            }
        }
    }

    /* renamed from: w4.b$b */
    public class b extends AbstractRunnableC22648b {

        /* renamed from: b */
        public final /* synthetic */ C2949e0 f67342b;

        /* renamed from: c */
        public final /* synthetic */ String f67343c;

        /* renamed from: d */
        public final /* synthetic */ boolean f67344d;

        public b(C2949e0 c2949e0, String str, boolean z11) {
            this.f67342b = c2949e0;
            this.f67343c = str;
            this.f67344d = z11;
        }

        @Override // p697w4.AbstractRunnableC22648b
        /* renamed from: g */
        public void mo72169g() {
            WorkDatabase workDatabaseM13907u = this.f67342b.m13907u();
            workDatabaseM13907u.m12638l();
            try {
                Iterator it = workDatabaseM13907u.mo13803k0().mo71355f(this.f67343c).iterator();
                while (it.hasNext()) {
                    m72165a(this.f67342b, (String) it.next());
                }
                workDatabaseM13907u.m12633c0();
                workDatabaseM13907u.m12645u();
                if (this.f67344d) {
                    m72168f(this.f67342b);
                }
            } catch (Throwable th2) {
                workDatabaseM13907u.m12645u();
                throw th2;
            }
        }
    }

    /* renamed from: b */
    public static AbstractRunnableC22648b m72163b(UUID uuid, C2949e0 c2949e0) {
        return new a(c2949e0, uuid);
    }

    /* renamed from: c */
    public static AbstractRunnableC22648b m72164c(String str, C2949e0 c2949e0, boolean z11) {
        return new b(c2949e0, str, z11);
    }

    /* renamed from: a */
    public void m72165a(C2949e0 c2949e0, String str) {
        m72167e(c2949e0.m13907u(), str);
        c2949e0.m13904r().m13969p(str);
        Iterator it = c2949e0.m13905s().iterator();
        while (it.hasNext()) {
            ((InterfaceC2975t) it.next()).mo13974d(str);
        }
    }

    /* renamed from: d */
    public InterfaceC2997o m72166d() {
        return this.f67339a;
    }

    /* renamed from: e */
    public final void m72167e(WorkDatabase workDatabase, String str) {
        InterfaceC22388v interfaceC22388vMo13803k0 = workDatabase.mo13803k0();
        InterfaceC22367b interfaceC22367bMo13798f0 = workDatabase.mo13798f0();
        LinkedList linkedList = new LinkedList();
        linkedList.add(str);
        while (!linkedList.isEmpty()) {
            String str2 = (String) linkedList.remove();
            WorkInfo$State workInfo$StateMo71356g = interfaceC22388vMo13803k0.mo71356g(str2);
            if (workInfo$StateMo71356g != WorkInfo$State.SUCCEEDED && workInfo$StateMo71356g != WorkInfo$State.FAILED) {
                interfaceC22388vMo13803k0.mo71366q(WorkInfo$State.CANCELLED, str2);
            }
            linkedList.addAll(interfaceC22367bMo13798f0.mo71287a(str2));
        }
    }

    /* renamed from: f */
    public void m72168f(C2949e0 c2949e0) {
        AbstractC2976u.m13977b(c2949e0.m13902n(), c2949e0.m13907u(), c2949e0.m13905s());
    }

    /* renamed from: g */
    public abstract void mo72169g();

    @Override // java.lang.Runnable
    public void run() {
        try {
            mo72169g();
            this.f67339a.m13954a(InterfaceC2997o.f10881a);
        } catch (Throwable th2) {
            this.f67339a.m13954a(new InterfaceC2997o.b.a(th2));
        }
    }
}
