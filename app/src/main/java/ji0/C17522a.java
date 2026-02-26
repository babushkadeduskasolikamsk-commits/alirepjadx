package ji0;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import summer.InterfaceC21634i;
import summer.events.C21625a;
import summer.events.C21626b;
import summer.events.InterfaceC21627c;
import summer.events.InterfaceC21629e;

/* renamed from: ji0.a */
/* loaded from: classes6.dex */
public final class C17522a implements InterfaceC21629e {

    /* renamed from: a */
    public List f50639a = new ArrayList();

    /* renamed from: ji0.a$a */
    public interface a extends InterfaceC21627c {

        /* renamed from: ji0.a$a$a, reason: collision with other inner class name */
        public static final class C23762a {
            /* renamed from: a */
            public static Object m57252a(a aVar, C21626b receiver) {
                Intrinsics.checkNotNullParameter(receiver, "$receiver");
                return aVar.mo69294C(receiver, new C17522a());
            }
        }
    }

    @Override // summer.events.InterfaceC21629e
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public void mo57246a(C21625a performance, Void r22, InterfaceC21634i viewStateProvider) {
        Intrinsics.checkNotNullParameter(performance, "performance");
        Intrinsics.checkNotNullParameter(viewStateProvider, "viewStateProvider");
        Object objInvoke = viewStateProvider.mo69293A().invoke();
        if (objInvoke == null || !viewStateProvider.mo69307k()) {
            this.f50639a.add(performance);
        } else {
            performance.m69344a(objInvoke);
        }
    }

    @Override // summer.events.InterfaceC21629e
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public void mo57247b(Void r22, InterfaceC21634i viewStateProvider) {
        Intrinsics.checkNotNullParameter(viewStateProvider, "viewStateProvider");
        Object objInvoke = viewStateProvider.mo69293A().invoke();
        if (objInvoke != null) {
            Iterator it = this.f50639a.iterator();
            while (it.hasNext()) {
                ((C21625a) it.next()).m69344a(objInvoke);
            }
            this.f50639a.clear();
        }
    }

    @Override // summer.events.InterfaceC21629e
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public void mo57248c(Void r12, InterfaceC21634i interfaceC21634i) {
        InterfaceC21629e.a.m69357b(this, r12, interfaceC21634i);
    }
}
