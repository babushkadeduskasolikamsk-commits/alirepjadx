package io.appmetrica.analytics.impl;

import android.content.Context;
import java.util.HashSet;
import java.util.Iterator;

/* renamed from: io.appmetrica.analytics.impl.Kf */
/* loaded from: classes6.dex */
public final class C15749Kf {

    /* renamed from: a */
    public final HashSet f46397a = new HashSet();

    /* renamed from: b */
    public C15797Mf f46398b;

    /* renamed from: c */
    public boolean f46399c;

    /* renamed from: d */
    public final C16691wn f46400d;

    /* renamed from: e */
    public final Context f46401e;

    public C15749Kf(Context context, C16691wn c16691wn) {
        this.f46401e = context;
        this.f46400d = c16691wn;
        this.f46398b = c16691wn.m55555b();
        this.f46399c = c16691wn.m55557c();
    }

    /* renamed from: a */
    public final void m53948a() {
        if (this.f46399c) {
            return;
        }
        Context context = this.f46401e;
        InterfaceC15670Ha interfaceC15670HaM54320a = C15988Uf.m54320a(context, C16278ga.f47728C.f47734d.m53641a());
        InterfaceC15916Rf interfaceC15916Rf = (InterfaceC15916Rf) new C15525Bf(this, new C15988Uf(interfaceC15670HaM54320a), new C16578sa(context), new C16012Vf(context)).f45927f.getValue();
        try {
            interfaceC15670HaM54320a.mo53850a(interfaceC15916Rf);
        } catch (Throwable th2) {
            interfaceC15916Rf.mo54196a(th2);
        }
    }

    /* renamed from: a */
    public final synchronized void m53950a(C15845Of c15845Of) {
        this.f46397a.add(c15845Of);
        if (this.f46399c) {
            c15845Of.m54126a(this.f46398b);
        }
    }

    /* renamed from: a */
    public final synchronized void m53949a(C15797Mf c15797Mf) {
        Iterator it = this.f46397a.iterator();
        while (it.hasNext()) {
            ((C15845Of) it.next()).m54126a(c15797Mf);
        }
    }
}
