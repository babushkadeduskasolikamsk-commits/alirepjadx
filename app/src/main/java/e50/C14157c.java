package e50;

import com.google.firebase.components.C11932c;
import com.google.firebase.components.C11947r;
import com.google.firebase.components.InterfaceC11934e;
import com.google.firebase.components.InterfaceC11937h;
import java.util.Iterator;
import java.util.Set;

/* renamed from: e50.c */
/* loaded from: classes.dex */
public class C14157c implements InterfaceC14163i {

    /* renamed from: a */
    public final String f41848a;

    /* renamed from: b */
    public final C14158d f41849b;

    public C14157c(Set set, C14158d c14158d) {
        this.f41848a = m50090c(set);
        this.f41849b = c14158d;
    }

    /* renamed from: a */
    public static /* synthetic */ InterfaceC14163i m50088a(InterfaceC11934e interfaceC11934e) {
        return new C14157c(interfaceC11934e.mo42964f(AbstractC14160f.class), C14158d.m50091a());
    }

    /* renamed from: b */
    public static C11932c m50089b() {
        return C11932c.m42972e(InterfaceC14163i.class).m42987b(C11947r.m43048o(AbstractC14160f.class)).m42991f(new InterfaceC11937h() { // from class: e50.b
            @Override // com.google.firebase.components.InterfaceC11937h
            /* renamed from: a */
            public final Object mo15696a(InterfaceC11934e interfaceC11934e) {
                return C14157c.m50088a(interfaceC11934e);
            }
        }).m42989d();
    }

    /* renamed from: c */
    public static String m50090c(Set set) {
        StringBuilder sb2 = new StringBuilder();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            AbstractC14160f abstractC14160f = (AbstractC14160f) it.next();
            sb2.append(abstractC14160f.mo50086b());
            sb2.append('/');
            sb2.append(abstractC14160f.mo50087c());
            if (it.hasNext()) {
                sb2.append(' ');
            }
        }
        return sb2.toString();
    }

    @Override // e50.InterfaceC14163i
    public String getUserAgent() {
        if (this.f41849b.m50092b().isEmpty()) {
            return this.f41848a;
        }
        return this.f41848a + ' ' + m50090c(this.f41849b.m50092b());
    }
}
