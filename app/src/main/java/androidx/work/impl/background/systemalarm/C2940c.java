package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.os.PowerManager;
import androidx.work.AbstractC2995m;
import androidx.work.impl.C2987v;
import androidx.work.impl.background.systemalarm.C2941d;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import p484p4.RunnableC20053b;
import p543r4.C20655e;
import p543r4.InterfaceC20653c;
import p615t4.C21752n;
import p667v4.AbstractC22390x;
import p667v4.C22379m;
import p667v4.C22387u;
import p697w4.AbstractC22666t;
import p697w4.C22672z;

/* renamed from: androidx.work.impl.background.systemalarm.c */
/* loaded from: classes3.dex */
public class C2940c implements InterfaceC20653c, C22672z.a {

    /* renamed from: m */
    public static final String f10654m = AbstractC2995m.m14049i("DelayMetCommandHandler");

    /* renamed from: a */
    public final Context f10655a;

    /* renamed from: b */
    public final int f10656b;

    /* renamed from: c */
    public final C22379m f10657c;

    /* renamed from: d */
    public final C2941d f10658d;

    /* renamed from: e */
    public final C20655e f10659e;

    /* renamed from: f */
    public final Object f10660f;

    /* renamed from: g */
    public int f10661g;

    /* renamed from: h */
    public final Executor f10662h;

    /* renamed from: i */
    public final Executor f10663i;

    /* renamed from: j */
    public PowerManager.WakeLock f10664j;

    /* renamed from: k */
    public boolean f10665k;

    /* renamed from: l */
    public final C2987v f10666l;

    public C2940c(Context context, int i11, C2941d c2941d, C2987v c2987v) {
        this.f10655a = context;
        this.f10656b = i11;
        this.f10658d = c2941d;
        this.f10657c = c2987v.m14014a();
        this.f10666l = c2987v;
        C21752n c21752nM13906t = c2941d.m13873g().m13906t();
        this.f10662h = c2941d.m13872f().mo72563b();
        this.f10663i = c2941d.m13872f().mo72562a();
        this.f10659e = new C20655e(c21752nM13906t, this);
        this.f10665k = false;
        this.f10661g = 0;
        this.f10660f = new Object();
    }

    @Override // p697w4.C22672z.a
    /* renamed from: a */
    public void mo13860a(C22379m c22379m) {
        AbstractC2995m.m14047e().mo14050a(f10654m, "Exceeded time limits on execution for " + c22379m);
        this.f10662h.execute(new RunnableC20053b(this));
    }

    @Override // p543r4.InterfaceC20653c
    /* renamed from: b */
    public void mo13861b(List list) {
        this.f10662h.execute(new RunnableC20053b(this));
    }

    /* renamed from: e */
    public final void m13862e() {
        synchronized (this.f10660f) {
            try {
                this.f10659e.reset();
                this.f10658d.m13874h().m72212b(this.f10657c);
                PowerManager.WakeLock wakeLock = this.f10664j;
                if (wakeLock != null && wakeLock.isHeld()) {
                    AbstractC2995m.m14047e().mo14050a(f10654m, "Releasing wakelock " + this.f10664j + "for WorkSpec " + this.f10657c);
                    this.f10664j.release();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p543r4.InterfaceC20653c
    /* renamed from: f */
    public void mo13863f(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (AbstractC22390x.m71375a((C22387u) it.next()).equals(this.f10657c)) {
                this.f10662h.execute(new Runnable() { // from class: p4.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f58807a.m13866i();
                    }
                });
                return;
            }
        }
    }

    /* renamed from: g */
    public void m13864g() {
        String strM71324b = this.f10657c.m71324b();
        this.f10664j = AbstractC22666t.m72207b(this.f10655a, strM71324b + " (" + this.f10656b + ")");
        AbstractC2995m abstractC2995mM14047e = AbstractC2995m.m14047e();
        String str = f10654m;
        abstractC2995mM14047e.mo14050a(str, "Acquiring wakelock " + this.f10664j + "for WorkSpec " + strM71324b);
        this.f10664j.acquire();
        C22387u c22387uMo71357h = this.f10658d.m13873g().m13907u().mo13803k0().mo71357h(strM71324b);
        if (c22387uMo71357h == null) {
            this.f10662h.execute(new RunnableC20053b(this));
            return;
        }
        boolean zM71345h = c22387uMo71357h.m71345h();
        this.f10665k = zM71345h;
        if (zM71345h) {
            this.f10659e.mo66095a(Collections.singletonList(c22387uMo71357h));
            return;
        }
        AbstractC2995m.m14047e().mo14050a(str, "No constraints for " + strM71324b);
        mo13863f(Collections.singletonList(c22387uMo71357h));
    }

    /* renamed from: h */
    public void m13865h(boolean z11) {
        AbstractC2995m.m14047e().mo14050a(f10654m, "onExecuted " + this.f10657c + AVFSCacheConstants.COMMA_SEP + z11);
        m13862e();
        if (z11) {
            this.f10663i.execute(new C2941d.b(this.f10658d, C2938a.m13842f(this.f10655a, this.f10657c), this.f10656b));
        }
        if (this.f10665k) {
            this.f10663i.execute(new C2941d.b(this.f10658d, C2938a.m13838a(this.f10655a), this.f10656b));
        }
    }

    /* renamed from: i */
    public final void m13866i() {
        if (this.f10661g != 0) {
            AbstractC2995m.m14047e().mo14050a(f10654m, "Already started work for " + this.f10657c);
            return;
        }
        this.f10661g = 1;
        AbstractC2995m.m14047e().mo14050a(f10654m, "onAllConstraintsMet for " + this.f10657c);
        if (this.f10658d.m13871e().m13967n(this.f10666l)) {
            this.f10658d.m13874h().m72211a(this.f10657c, 600000L, this);
        } else {
            m13862e();
        }
    }

    /* renamed from: j */
    public final void m13867j() {
        String strM71324b = this.f10657c.m71324b();
        if (this.f10661g >= 2) {
            AbstractC2995m.m14047e().mo14050a(f10654m, "Already stopped work for " + strM71324b);
            return;
        }
        this.f10661g = 2;
        AbstractC2995m abstractC2995mM14047e = AbstractC2995m.m14047e();
        String str = f10654m;
        abstractC2995mM14047e.mo14050a(str, "Stopping work for WorkSpec " + strM71324b);
        this.f10663i.execute(new C2941d.b(this.f10658d, C2938a.m13844h(this.f10655a, this.f10657c), this.f10656b));
        if (!this.f10658d.m13871e().m13964k(this.f10657c.m71324b())) {
            AbstractC2995m.m14047e().mo14050a(str, "Processor does not have WorkSpec " + strM71324b + ". No need to reschedule");
            return;
        }
        AbstractC2995m.m14047e().mo14050a(str, "WorkSpec " + strM71324b + " needs to be rescheduled");
        this.f10663i.execute(new C2941d.b(this.f10658d, C2938a.m13842f(this.f10655a, this.f10657c), this.f10656b));
    }
}
