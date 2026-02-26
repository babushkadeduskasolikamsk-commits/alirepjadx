package p697w4;

import android.content.Context;
import androidx.work.AbstractC2995m;
import androidx.work.C2926e;
import androidx.work.InterfaceC2999q;
import androidx.work.WorkInfo$State;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.utils.futures.C2986a;
import com.google.common.util.concurrent.InterfaceFutureC11769o;
import java.util.UUID;
import p667v4.C22383q;
import p667v4.C22387u;
import p732x4.InterfaceC22905c;

/* renamed from: w4.y */
/* loaded from: classes.dex */
public class C22671y implements InterfaceC2999q {

    /* renamed from: c */
    public static final String f67392c = AbstractC2995m.m14049i("WorkProgressUpdater");

    /* renamed from: a */
    public final WorkDatabase f67393a;

    /* renamed from: b */
    public final InterfaceC22905c f67394b;

    /* renamed from: w4.y$a */
    /* loaded from: classes3.dex */
    public class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ UUID f67395a;

        /* renamed from: b */
        public final /* synthetic */ C2926e f67396b;

        /* renamed from: c */
        public final /* synthetic */ C2986a f67397c;

        public a(UUID uuid, C2926e c2926e, C2986a c2986a) {
            this.f67395a = uuid;
            this.f67396b = c2926e;
            this.f67397c = c2986a;
        }

        @Override // java.lang.Runnable
        public void run() {
            C22387u c22387uMo71357h;
            String string = this.f67395a.toString();
            AbstractC2995m abstractC2995mM14047e = AbstractC2995m.m14047e();
            String str = C22671y.f67392c;
            abstractC2995mM14047e.mo14050a(str, "Updating progress for " + this.f67395a + " (" + this.f67396b + ")");
            C22671y.this.f67393a.m12638l();
            try {
                c22387uMo71357h = C22671y.this.f67393a.mo13803k0().mo71357h(string);
            } finally {
                try {
                } finally {
                }
            }
            if (c22387uMo71357h == null) {
                throw new IllegalStateException("Calls to setProgressAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
            }
            if (c22387uMo71357h.f66479b == WorkInfo$State.RUNNING) {
                C22671y.this.f67393a.mo13802j0().mo71335c(new C22383q(string, this.f67396b));
            } else {
                AbstractC2995m.m14047e().mo14057k(str, "Ignoring setProgressAsync(...). WorkSpec (" + string + ") is not in a RUNNING state.");
            }
            this.f67397c.mo14003p(null);
            C22671y.this.f67393a.m12633c0();
        }
    }

    public C22671y(WorkDatabase workDatabase, InterfaceC22905c interfaceC22905c) {
        this.f67393a = workDatabase;
        this.f67394b = interfaceC22905c;
    }

    @Override // androidx.work.InterfaceC2999q
    /* renamed from: a */
    public InterfaceFutureC11769o mo14068a(Context context, UUID uuid, C2926e c2926e) {
        C2986a c2986aM14013t = C2986a.m14013t();
        this.f67394b.mo72564c(new a(uuid, c2926e, c2986aM14013t));
        return c2986aM14013t;
    }
}
