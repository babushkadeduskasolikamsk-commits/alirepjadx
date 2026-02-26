package p313iz;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import bz.AbstractC3478i;
import bz.AbstractC3485p;
import bz.C3477h;
import com.google.android.datatransport.runtime.backends.BackendResponse;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped;
import com.google.android.datatransport.runtime.synchronization.SynchronizationException;
import cz.AbstractC13859e;
import cz.InterfaceC13858d;
import cz.InterfaceC13865k;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Executor;
import kz.InterfaceC18813a;
import p201ez.C14314a;
import p233fz.AbstractC14656a;
import p315j$.util.Objects;
import p348jz.AbstractC17588k;
import p348jz.InterfaceC17572c;
import p348jz.InterfaceC17574d;
import p402lz.InterfaceC19001a;
import p797yy.C23271c;

/* renamed from: iz.o */
/* loaded from: classes.dex */
public class C16899o {

    /* renamed from: a */
    public final Context f49355a;

    /* renamed from: b */
    public final InterfaceC13858d f49356b;

    /* renamed from: c */
    public final InterfaceC17574d f49357c;

    /* renamed from: d */
    public final InterfaceC16905u f49358d;

    /* renamed from: e */
    public final Executor f49359e;

    /* renamed from: f */
    public final InterfaceC18813a f49360f;

    /* renamed from: g */
    public final InterfaceC19001a f49361g;

    /* renamed from: h */
    public final InterfaceC19001a f49362h;

    /* renamed from: i */
    public final InterfaceC17572c f49363i;

    public C16899o(Context context, InterfaceC13858d interfaceC13858d, InterfaceC17574d interfaceC17574d, InterfaceC16905u interfaceC16905u, Executor executor, InterfaceC18813a interfaceC18813a, InterfaceC19001a interfaceC19001a, InterfaceC19001a interfaceC19001a2, InterfaceC17572c interfaceC17572c) {
        this.f49355a = context;
        this.f49356b = interfaceC13858d;
        this.f49357c = interfaceC17574d;
        this.f49358d = interfaceC16905u;
        this.f49359e = executor;
        this.f49360f = interfaceC18813a;
        this.f49361g = interfaceC19001a;
        this.f49362h = interfaceC19001a2;
        this.f49363i = interfaceC17572c;
    }

    /* renamed from: b */
    public static /* synthetic */ Object m55897b(C16899o c16899o, Iterable iterable, AbstractC3485p abstractC3485p, long j11) {
        c16899o.f49357c.mo57379G0(iterable);
        c16899o.f49357c.mo57384w1(abstractC3485p, c16899o.f49361g.mo60954a() + j11);
        return null;
    }

    /* renamed from: c */
    public static /* synthetic */ Object m55898c(C16899o c16899o) {
        c16899o.f49363i.mo57375a();
        return null;
    }

    /* renamed from: e */
    public static /* synthetic */ Object m55900e(C16899o c16899o, Iterable iterable) {
        c16899o.f49357c.mo57383w(iterable);
        return null;
    }

    /* renamed from: f */
    public static /* synthetic */ Object m55901f(C16899o c16899o, AbstractC3485p abstractC3485p, int i11) {
        c16899o.f49358d.mo55893b(abstractC3485p, i11 + 1);
        return null;
    }

    /* renamed from: g */
    public static /* synthetic */ Object m55902g(C16899o c16899o, AbstractC3485p abstractC3485p, long j11) {
        c16899o.f49357c.mo57384w1(abstractC3485p, c16899o.f49361g.mo60954a() + j11);
        return null;
    }

    /* renamed from: h */
    public static /* synthetic */ Object m55903h(C16899o c16899o, Map map) {
        c16899o.getClass();
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            c16899o.f49363i.mo57377e(((Integer) r0.getValue()).intValue(), LogEventDropped.Reason.INVALID_PAYLOD, (String) ((Map.Entry) it.next()).getKey());
        }
        return null;
    }

    /* renamed from: i */
    public static /* synthetic */ void m55904i(final C16899o c16899o, final AbstractC3485p abstractC3485p, final int i11, Runnable runnable) {
        c16899o.getClass();
        try {
            try {
                InterfaceC18813a interfaceC18813a = c16899o.f49360f;
                final InterfaceC17574d interfaceC17574d = c16899o.f49357c;
                Objects.requireNonNull(interfaceC17574d);
                interfaceC18813a.mo57449b(new InterfaceC18813a.a() { // from class: iz.f
                    @Override // kz.InterfaceC18813a.a
                    public final Object execute() {
                        return Integer.valueOf(interfaceC17574d.cleanUp());
                    }
                });
                if (c16899o.m55906k()) {
                    c16899o.m55907l(abstractC3485p, i11);
                } else {
                    c16899o.f49360f.mo57449b(new InterfaceC18813a.a() { // from class: iz.g
                        @Override // kz.InterfaceC18813a.a
                        public final Object execute() {
                            return C16899o.m55901f(this.f49336a, abstractC3485p, i11);
                        }
                    });
                }
                runnable.run();
            } catch (SynchronizationException unused) {
                c16899o.f49358d.mo55893b(abstractC3485p, i11 + 1);
                runnable.run();
            }
        } catch (Throwable th2) {
            runnable.run();
            throw th2;
        }
    }

    /* renamed from: j */
    public AbstractC3478i m55905j(InterfaceC13865k interfaceC13865k) {
        InterfaceC18813a interfaceC18813a = this.f49360f;
        final InterfaceC17572c interfaceC17572c = this.f49363i;
        Objects.requireNonNull(interfaceC17572c);
        return interfaceC13865k.mo49172a(AbstractC3478i.m15422a().mo15388i(this.f49361g.mo60954a()).mo15394o(this.f49362h.mo60954a()).mo15393n("GDT_CLIENT_METRICS").mo15387h(new C3477h(C23271c.m73650b("proto"), ((C14314a) interfaceC18813a.mo57449b(new InterfaceC18813a.a() { // from class: iz.e
            @Override // kz.InterfaceC18813a.a
            public final Object execute() {
                return interfaceC17572c.mo57376c();
            }
        })).m50477f())).mo15383d());
    }

    /* renamed from: k */
    public boolean m55906k() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.f49355a.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    /* renamed from: l */
    public BackendResponse m55907l(final AbstractC3485p abstractC3485p, int i11) {
        BackendResponse backendResponseMo49173b;
        InterfaceC13865k interfaceC13865k = this.f49356b.get(abstractC3485p.mo15406b());
        BackendResponse backendResponseM33594e = BackendResponse.m33594e(0L);
        final long j11 = 0;
        while (((Boolean) this.f49360f.mo57449b(new InterfaceC18813a.a() { // from class: iz.h
            @Override // kz.InterfaceC18813a.a
            public final Object execute() {
                return Boolean.valueOf(this.f49339a.f49357c.mo57381g0(abstractC3485p));
            }
        })).booleanValue()) {
            final Iterable iterable = (Iterable) this.f49360f.mo57449b(new InterfaceC18813a.a() { // from class: iz.i
                @Override // kz.InterfaceC18813a.a
                public final Object execute() {
                    return this.f49341a.f49357c.mo57385z(abstractC3485p);
                }
            });
            if (!iterable.iterator().hasNext()) {
                return backendResponseM33594e;
            }
            if (interfaceC13865k == null) {
                AbstractC14656a.m51651b("Uploader", "Unknown backend for %s, deleting event batch for it...", abstractC3485p);
                backendResponseMo49173b = BackendResponse.m33592a();
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(((AbstractC17588k) it.next()).mo57372b());
                }
                if (abstractC3485p.m15441e()) {
                    arrayList.add(m55905j(interfaceC13865k));
                }
                backendResponseMo49173b = interfaceC13865k.mo49173b(AbstractC13859e.m49159a().mo49153b(arrayList).mo49154c(abstractC3485p.mo15407c()).mo49152a());
            }
            backendResponseM33594e = backendResponseMo49173b;
            if (backendResponseM33594e.mo33597c() == BackendResponse.Status.TRANSIENT_ERROR) {
                final AbstractC3485p abstractC3485p2 = abstractC3485p;
                this.f49360f.mo57449b(new InterfaceC18813a.a() { // from class: iz.j
                    @Override // kz.InterfaceC18813a.a
                    public final Object execute() {
                        return C16899o.m55897b(this.f49343a, iterable, abstractC3485p2, j11);
                    }
                });
                this.f49358d.mo55892a(abstractC3485p2, i11 + 1, true);
                return backendResponseM33594e;
            }
            AbstractC3485p abstractC3485p3 = abstractC3485p;
            this.f49360f.mo57449b(new InterfaceC18813a.a() { // from class: iz.k
                @Override // kz.InterfaceC18813a.a
                public final Object execute() {
                    return C16899o.m55900e(this.f49347a, iterable);
                }
            });
            if (backendResponseM33594e.mo33597c() == BackendResponse.Status.OK) {
                long jMax = Math.max(j11, backendResponseM33594e.mo33596b());
                if (abstractC3485p3.m15441e()) {
                    this.f49360f.mo57449b(new InterfaceC18813a.a() { // from class: iz.l
                        @Override // kz.InterfaceC18813a.a
                        public final Object execute() {
                            return C16899o.m55898c(this.f49349a);
                        }
                    });
                }
                j11 = jMax;
            } else if (backendResponseM33594e.mo33597c() == BackendResponse.Status.INVALID_PAYLOAD) {
                final HashMap map = new HashMap();
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    String strMo15381n = ((AbstractC17588k) it2.next()).mo57372b().mo15381n();
                    if (map.containsKey(strMo15381n)) {
                        map.put(strMo15381n, Integer.valueOf(((Integer) map.get(strMo15381n)).intValue() + 1));
                    } else {
                        map.put(strMo15381n, 1);
                    }
                }
                this.f49360f.mo57449b(new InterfaceC18813a.a() { // from class: iz.m
                    @Override // kz.InterfaceC18813a.a
                    public final Object execute() {
                        return C16899o.m55903h(this.f49350a, map);
                    }
                });
            }
            abstractC3485p = abstractC3485p3;
        }
        final AbstractC3485p abstractC3485p4 = abstractC3485p;
        this.f49360f.mo57449b(new InterfaceC18813a.a() { // from class: iz.n
            @Override // kz.InterfaceC18813a.a
            public final Object execute() {
                return C16899o.m55902g(this.f49352a, abstractC3485p4, j11);
            }
        });
        return backendResponseM33594e;
    }

    /* renamed from: m */
    public void m55908m(final AbstractC3485p abstractC3485p, final int i11, final Runnable runnable) {
        this.f49359e.execute(new Runnable() { // from class: iz.d
            @Override // java.lang.Runnable
            public final void run() {
                C16899o.m55904i(this.f49330a, abstractC3485p, i11, runnable);
            }
        });
    }
}
