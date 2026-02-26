package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashSet;
import java.util.Iterator;

/* renamed from: io.appmetrica.analytics.impl.Pf */
/* loaded from: classes6.dex */
public final class C15869Pf implements InterfaceC15725Jf {

    /* renamed from: a */
    public final HashSet f46664a;

    /* renamed from: b */
    public boolean f46665b;

    /* renamed from: c */
    public C15797Mf f46666c;

    public C15869Pf() {
        this(C16278ga.m54855h().m54873r());
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15725Jf
    /* renamed from: a */
    public final synchronized void mo53931a(@Nullable C15797Mf c15797Mf) {
        try {
            this.f46666c = c15797Mf;
            this.f46665b = true;
            Iterator it = this.f46664a.iterator();
            while (it.hasNext()) {
                ((InterfaceC15550Cf) it.next()).mo53712a(this.f46666c);
            }
            this.f46664a.clear();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public C15869Pf(C15749Kf c15749Kf) {
        this.f46664a = new HashSet();
        c15749Kf.m53950a(new C15655Gk(this));
        c15749Kf.m53948a();
    }

    /* renamed from: a */
    public final synchronized void m54138a(@NonNull InterfaceC15550Cf interfaceC15550Cf) {
        this.f46664a.add(interfaceC15550Cf);
        if (this.f46665b) {
            interfaceC15550Cf.mo53712a(this.f46666c);
            this.f46664a.remove(interfaceC15550Cf);
        }
    }
}
