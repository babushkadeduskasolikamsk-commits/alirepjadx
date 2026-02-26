package p745xh;

import com.google.android.gms.tasks.Task;
import com.google.firebase.remoteconfig.AbstractC12240b;
import com.google.firebase.remoteconfig.C12254k;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigException;
import com.google.firebase.remoteconfig.InterfaceC12241c;
import com.google.firebase.remoteconfig.InterfaceC12242d;
import i10.InterfaceC15260e;
import i10.InterfaceC15264g;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p676vh.C22507h;
import p745xh.AbstractC23001k;

/* renamed from: xh.k */
/* loaded from: classes.dex */
public abstract class AbstractC23001k extends AbstractC22993c {

    /* renamed from: k */
    public static final a f68289k = new a(null);

    /* renamed from: l */
    public static final long f68290l = 43200;

    /* renamed from: h */
    public final AtomicBoolean f68291h = new AtomicBoolean(false);

    /* renamed from: i */
    public InterfaceC12242d f68292i;

    /* renamed from: j */
    public C12254k f68293j;

    /* renamed from: xh.k$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: xh.k$b */
    public static final class b implements InterfaceC12241c {

        /* renamed from: a */
        public final /* synthetic */ C12254k f68294a;

        /* renamed from: b */
        public final /* synthetic */ AbstractC23001k f68295b;

        public b(C12254k c12254k, AbstractC23001k abstractC23001k) {
            this.f68294a = c12254k;
            this.f68295b = abstractC23001k;
        }

        /* renamed from: e */
        public static final Unit m72885e(AbstractC23001k abstractC23001k, AbstractC12240b abstractC12240b, Boolean bool) {
            Set setMo44141b = abstractC12240b.mo44141b();
            Intrinsics.checkNotNullExpressionValue(setMo44141b, "getUpdatedKeys(...)");
            abstractC23001k.m72880O(setMo44141b);
            return Unit.INSTANCE;
        }

        /* renamed from: f */
        public static final void m72886f(Function1 function1, Object obj) {
            function1.invoke(obj);
        }

        @Override // com.google.firebase.remoteconfig.InterfaceC12241c
        /* renamed from: a */
        public void mo44138a(final AbstractC12240b configUpdate) {
            Intrinsics.checkNotNullParameter(configUpdate, "configUpdate");
            Task taskM44285g = this.f68294a.m44285g();
            final AbstractC23001k abstractC23001k = this.f68295b;
            final Function1 function1 = new Function1() { // from class: xh.l
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AbstractC23001k.b.m72885e(abstractC23001k, configUpdate, (Boolean) obj);
                }
            };
            taskM44285g.mo37723g(new InterfaceC15264g() { // from class: xh.m
                @Override // i10.InterfaceC15264g
                public final void onSuccess(Object obj) {
                    AbstractC23001k.b.m72886f(function1, obj);
                }
            });
        }

        @Override // com.google.firebase.remoteconfig.InterfaceC12241c
        /* renamed from: b */
        public void mo44139b(FirebaseRemoteConfigException error) {
            Intrinsics.checkNotNullParameter(error, "error");
        }
    }

    /* renamed from: A */
    public static final Unit m72858A(AbstractC23001k abstractC23001k, C12254k c12254k, Set set, Boolean bool) {
        abstractC23001k.m72879N(c12254k, set);
        return Unit.INSTANCE;
    }

    /* renamed from: B */
    public static final void m72859B(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    /* renamed from: C */
    public static final void m72860C(AbstractC23001k abstractC23001k, C12254k c12254k, Task it) {
        Intrinsics.checkNotNullParameter(it, "it");
        abstractC23001k.m72874E(c12254k, f68290l);
        abstractC23001k.m72873D(c12254k);
    }

    /* renamed from: F */
    public static final Unit m72861F(final C12254k c12254k, final AbstractC23001k abstractC23001k, final Set set, Void r42) {
        Task taskM44285g = c12254k.m44285g();
        final Function1 function1 = new Function1() { // from class: xh.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AbstractC23001k.m72862G(this.f68285a, c12254k, set, (Boolean) obj);
            }
        };
        taskM44285g.mo37723g(new InterfaceC15264g() { // from class: xh.j
            @Override // i10.InterfaceC15264g
            public final void onSuccess(Object obj) {
                AbstractC23001k.m72863H(function1, obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* renamed from: G */
    public static final Unit m72862G(AbstractC23001k abstractC23001k, C12254k c12254k, Set set, Boolean bool) {
        abstractC23001k.m72879N(c12254k, set);
        return Unit.INSTANCE;
    }

    /* renamed from: H */
    public static final void m72863H(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    /* renamed from: I */
    public static final void m72864I(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    /* renamed from: D */
    public final void m72873D(C12254k c12254k) {
        this.f68292i = c12254k.m44286h(new b(c12254k, this));
    }

    /* renamed from: E */
    public final void m72874E(final C12254k c12254k, long j11) {
        final Set setM72876K = m72876K(c12254k);
        Task taskM44288j = c12254k.m44288j(j11);
        final Function1 function1 = new Function1() { // from class: xh.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AbstractC23001k.m72861F(c12254k, this, setM72876K, (Void) obj);
            }
        };
        taskM44288j.mo37723g(new InterfaceC15264g() { // from class: xh.h
            @Override // i10.InterfaceC15264g
            public final void onSuccess(Object obj) {
                AbstractC23001k.m72864I(function1, obj);
            }
        });
    }

    /* renamed from: J */
    public final void m72875J() {
        m72874E(mo72851j(), 0L);
    }

    /* renamed from: K */
    public final Set m72876K(C12254k c12254k) {
        return CollectionsKt.toSet(c12254k.m44290l().keySet());
    }

    /* renamed from: L */
    public final void m72877L() {
        Set setEmptySet;
        C12254k c12254k = this.f68293j;
        if (c12254k == null || (setEmptySet = m72876K(c12254k)) == null) {
            setEmptySet = SetsKt.emptySet();
        }
        m72881P();
        this.f68293j = C12254k.m44281n();
        m72882z(mo72851j(), setEmptySet);
    }

    /* renamed from: M */
    public final boolean m72878M() {
        return this.f68291h.get();
    }

    /* renamed from: N */
    public final void m72879N(C12254k c12254k, Set set) {
        synchronized (c12254k) {
            Set setM72876K = m72876K(c12254k);
            this.f68291h.set(!setM72876K.isEmpty());
            m72848g();
            m71812b(new C22507h(SetsKt.plus(set, (Iterable) setM72876K)));
            Unit unit = Unit.INSTANCE;
        }
    }

    /* renamed from: O */
    public final void m72880O(Set set) {
        synchronized (this) {
            m72849h(set);
            m71812b(new C22507h(set));
            Unit unit = Unit.INSTANCE;
        }
    }

    /* renamed from: P */
    public final void m72881P() {
        InterfaceC12242d interfaceC12242d = this.f68292i;
        if (interfaceC12242d != null) {
            interfaceC12242d.remove();
        }
        this.f68292i = null;
        C12254k c12254k = this.f68293j;
        if (c12254k != null) {
            c12254k.m44296u();
        }
        this.f68293j = null;
    }

    @Override // p745xh.AbstractC22993c
    /* renamed from: j */
    public C12254k mo72851j() {
        C12254k c12254k = this.f68293j;
        if (c12254k != null) {
            return c12254k;
        }
        throw new IllegalStateException("FirebaseConfig not initialized. Call `init` to initialize.");
    }

    /* renamed from: z */
    public final void m72882z(final C12254k c12254k, final Set set) {
        Task taskM44285g = c12254k.m44285g();
        final Function1 function1 = new Function1() { // from class: xh.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AbstractC23001k.m72858A(this.f68275a, c12254k, set, (Boolean) obj);
            }
        };
        taskM44285g.mo37723g(new InterfaceC15264g() { // from class: xh.e
            @Override // i10.InterfaceC15264g
            public final void onSuccess(Object obj) {
                AbstractC23001k.m72859B(function1, obj);
            }
        }).mo37719c(new InterfaceC15260e() { // from class: xh.f
            @Override // i10.InterfaceC15260e
            public final void onComplete(Task task) {
                AbstractC23001k.m72860C(this.f68279a, c12254k, task);
            }
        });
    }
}
