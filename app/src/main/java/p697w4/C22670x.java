package p697w4;

import android.content.Context;
import androidx.work.AbstractC2995m;
import androidx.work.C2927f;
import androidx.work.InterfaceC2928g;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.foreground.C2957a;
import androidx.work.impl.utils.futures.C2986a;
import com.google.common.util.concurrent.InterfaceFutureC11769o;
import java.util.UUID;
import p636u4.InterfaceC21994a;
import p667v4.AbstractC22390x;
import p667v4.C22387u;
import p667v4.InterfaceC22388v;
import p732x4.InterfaceC22905c;

/* renamed from: w4.x */
/* loaded from: classes.dex */
public class C22670x implements InterfaceC2928g {

    /* renamed from: d */
    public static final String f67383d = AbstractC2995m.m14049i("WMFgUpdater");

    /* renamed from: a */
    public final InterfaceC22905c f67384a;

    /* renamed from: b */
    public final InterfaceC21994a f67385b;

    /* renamed from: c */
    public final InterfaceC22388v f67386c;

    /* renamed from: w4.x$a */
    /* loaded from: classes3.dex */
    public class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ C2986a f67387a;

        /* renamed from: b */
        public final /* synthetic */ UUID f67388b;

        /* renamed from: c */
        public final /* synthetic */ C2927f f67389c;

        /* renamed from: d */
        public final /* synthetic */ Context f67390d;

        public a(C2986a c2986a, UUID uuid, C2927f c2927f, Context context) {
            this.f67387a = c2986a;
            this.f67388b = uuid;
            this.f67389c = c2927f;
            this.f67390d = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (!this.f67387a.isCancelled()) {
                    String string = this.f67388b.toString();
                    C22387u c22387uMo71357h = C22670x.this.f67386c.mo71357h(string);
                    if (c22387uMo71357h == null || c22387uMo71357h.f66479b.isFinished()) {
                        throw new IllegalStateException("Calls to setForegroundAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
                    }
                    C22670x.this.f67385b.mo13960d(string, this.f67389c);
                    this.f67390d.startService(C2957a.m13922d(this.f67390d, AbstractC22390x.m71375a(c22387uMo71357h), this.f67389c));
                }
                this.f67387a.mo14003p(null);
            } catch (Throwable th2) {
                this.f67387a.mo14004q(th2);
            }
        }
    }

    public C22670x(WorkDatabase workDatabase, InterfaceC21994a interfaceC21994a, InterfaceC22905c interfaceC22905c) {
        this.f67385b = interfaceC21994a;
        this.f67384a = interfaceC22905c;
        this.f67386c = workDatabase.mo13803k0();
    }

    @Override // androidx.work.InterfaceC2928g
    /* renamed from: a */
    public InterfaceFutureC11769o mo13795a(Context context, UUID uuid, C2927f c2927f) {
        C2986a c2986aM14013t = C2986a.m14013t();
        this.f67384a.mo72564c(new a(c2986aM14013t, uuid, c2927f, context));
        return c2986aM14013t;
    }
}
