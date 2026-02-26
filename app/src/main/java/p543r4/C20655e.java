package p543r4;

import androidx.work.AbstractC2995m;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import p600s4.AbstractC21418c;
import p600s4.C21416a;
import p600s4.C21417b;
import p600s4.C21419d;
import p600s4.C21420e;
import p600s4.C21421f;
import p600s4.C21422g;
import p600s4.C21423h;
import p615t4.C21752n;
import p667v4.C22387u;

/* renamed from: r4.e */
/* loaded from: classes.dex */
public final class C20655e implements InterfaceC20654d, AbstractC21418c.a {

    /* renamed from: a */
    public final InterfaceC20653c f60815a;

    /* renamed from: b */
    public final AbstractC21418c[] f60816b;

    /* renamed from: c */
    public final Object f60817c;

    public C20655e(InterfaceC20653c interfaceC20653c, AbstractC21418c[] constraintControllers) {
        Intrinsics.checkNotNullParameter(constraintControllers, "constraintControllers");
        this.f60815a = interfaceC20653c;
        this.f60816b = constraintControllers;
        this.f60817c = new Object();
    }

    @Override // p543r4.InterfaceC20654d
    /* renamed from: a */
    public void mo66095a(Iterable workSpecs) {
        Intrinsics.checkNotNullParameter(workSpecs, "workSpecs");
        synchronized (this.f60817c) {
            try {
                for (AbstractC21418c abstractC21418c : this.f60816b) {
                    abstractC21418c.m68760g(null);
                }
                for (AbstractC21418c abstractC21418c2 : this.f60816b) {
                    abstractC21418c2.m68758e(workSpecs);
                }
                for (AbstractC21418c abstractC21418c3 : this.f60816b) {
                    abstractC21418c3.m68760g(this);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p600s4.AbstractC21418c.a
    /* renamed from: b */
    public void mo66096b(List workSpecs) {
        Intrinsics.checkNotNullParameter(workSpecs, "workSpecs");
        synchronized (this.f60817c) {
            try {
                ArrayList<C22387u> arrayList = new ArrayList();
                for (Object obj : workSpecs) {
                    if (m66098d(((C22387u) obj).f66478a)) {
                        arrayList.add(obj);
                    }
                }
                for (C22387u c22387u : arrayList) {
                    AbstractC2995m.m14047e().mo14050a(AbstractC20656f.f60818a, "Constraints met for " + c22387u);
                }
                InterfaceC20653c interfaceC20653c = this.f60815a;
                if (interfaceC20653c != null) {
                    interfaceC20653c.mo13863f(arrayList);
                    Unit unit = Unit.INSTANCE;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p600s4.AbstractC21418c.a
    /* renamed from: c */
    public void mo66097c(List workSpecs) {
        Intrinsics.checkNotNullParameter(workSpecs, "workSpecs");
        synchronized (this.f60817c) {
            InterfaceC20653c interfaceC20653c = this.f60815a;
            if (interfaceC20653c != null) {
                interfaceC20653c.mo13861b(workSpecs);
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    /* renamed from: d */
    public final boolean m66098d(String workSpecId) {
        AbstractC21418c abstractC21418c;
        boolean z11;
        Intrinsics.checkNotNullParameter(workSpecId, "workSpecId");
        synchronized (this.f60817c) {
            try {
                AbstractC21418c[] abstractC21418cArr = this.f60816b;
                int length = abstractC21418cArr.length;
                int i11 = 0;
                while (true) {
                    if (i11 >= length) {
                        abstractC21418c = null;
                        break;
                    }
                    abstractC21418c = abstractC21418cArr[i11];
                    if (abstractC21418c.m68757d(workSpecId)) {
                        break;
                    }
                    i11++;
                }
                if (abstractC21418c != null) {
                    AbstractC2995m.m14047e().mo14050a(AbstractC20656f.f60818a, "Work " + workSpecId + " constrained by " + abstractC21418c.getClass().getSimpleName());
                }
                z11 = abstractC21418c == null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z11;
    }

    @Override // p543r4.InterfaceC20654d
    public void reset() {
        synchronized (this.f60817c) {
            try {
                for (AbstractC21418c abstractC21418c : this.f60816b) {
                    abstractC21418c.m68759f();
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C20655e(C21752n trackers, InterfaceC20653c interfaceC20653c) {
        this(interfaceC20653c, new AbstractC21418c[]{new C21416a(trackers.m69588a()), new C21417b(trackers.m69589b()), new C21423h(trackers.m69591d()), new C21419d(trackers.m69590c()), new C21422g(trackers.m69590c()), new C21421f(trackers.m69590c()), new C21420e(trackers.m69590c())});
        Intrinsics.checkNotNullParameter(trackers, "trackers");
    }
}
