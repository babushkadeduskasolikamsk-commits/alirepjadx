package bz;

import android.content.Context;
import bz.AbstractC3478i;
import java.util.Collections;
import java.util.Set;
import p282hz.InterfaceC15227e;
import p313iz.C16899o;
import p313iz.C16903s;
import p402lz.InterfaceC19001a;
import p797yy.C23271c;
import p797yy.InterfaceC23277i;
import p797yy.InterfaceC23278j;

/* renamed from: bz.u */
/* loaded from: classes.dex */
public class C3490u implements InterfaceC3489t {

    /* renamed from: e */
    public static volatile AbstractC3491v f12152e;

    /* renamed from: a */
    public final InterfaceC19001a f12153a;

    /* renamed from: b */
    public final InterfaceC19001a f12154b;

    /* renamed from: c */
    public final InterfaceC15227e f12155c;

    /* renamed from: d */
    public final C16899o f12156d;

    public C3490u(InterfaceC19001a interfaceC19001a, InterfaceC19001a interfaceC19001a2, InterfaceC15227e interfaceC15227e, C16899o c16899o, C16903s c16903s) {
        this.f12153a = interfaceC19001a;
        this.f12154b = interfaceC19001a2;
        this.f12155c = interfaceC15227e;
        this.f12156d = c16899o;
        c16903s.m55914c();
    }

    /* renamed from: c */
    public static C3490u m15450c() {
        AbstractC3491v abstractC3491v = f12152e;
        if (abstractC3491v != null) {
            return abstractC3491v.mo15417b();
        }
        throw new IllegalStateException("Not initialized!");
    }

    /* renamed from: d */
    public static Set m15451d(InterfaceC3475f interfaceC3475f) {
        return interfaceC3475f instanceof InterfaceC3476g ? Collections.unmodifiableSet(((InterfaceC3476g) interfaceC3475f).mo15419a()) : Collections.singleton(C23271c.m73650b("proto"));
    }

    /* renamed from: f */
    public static void m15452f(Context context) {
        if (f12152e == null) {
            synchronized (C3490u.class) {
                try {
                    if (f12152e == null) {
                        f12152e = AbstractC3474e.m15413a().mo15414a(context).build();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // bz.InterfaceC3489t
    /* renamed from: a */
    public void mo15449a(AbstractC3484o abstractC3484o, InterfaceC23278j interfaceC23278j) {
        this.f12155c.mo53078a(abstractC3484o.mo15398f().m15442f(abstractC3484o.mo15396c().mo73647d()), m15453b(abstractC3484o), interfaceC23278j);
    }

    /* renamed from: b */
    public final AbstractC3478i m15453b(AbstractC3484o abstractC3484o) {
        AbstractC3478i.a aVarMo15386g = AbstractC3478i.m15422a().mo15388i(this.f12153a.mo60954a()).mo15394o(this.f12154b.mo60954a()).mo15393n(abstractC3484o.mo15399g()).mo15387h(new C3477h(abstractC3484o.mo15395b(), abstractC3484o.m15439d())).mo15386g(abstractC3484o.mo15396c().mo73644a());
        if (abstractC3484o.mo15396c().mo73648e() != null && abstractC3484o.mo15396c().mo73648e().mo73649a() != null) {
            aVarMo15386g.mo15391l(abstractC3484o.mo15396c().mo73648e().mo73649a());
        }
        abstractC3484o.mo15396c().mo73645b();
        return aVarMo15386g.mo15383d();
    }

    /* renamed from: e */
    public C16899o m15454e() {
        return this.f12156d;
    }

    /* renamed from: g */
    public InterfaceC23277i m15455g(InterfaceC3475f interfaceC3475f) {
        return new C3486q(m15451d(interfaceC3475f), AbstractC3485p.m15440a().mo15410b(interfaceC3475f.getName()).mo15411c(interfaceC3475f.getExtras()).mo15409a(), this);
    }
}
