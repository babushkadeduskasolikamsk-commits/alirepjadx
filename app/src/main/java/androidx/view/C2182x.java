package androidx.view;

import androidx.view.Lifecycle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p596s0.C21329a;
import p611t0.C21656a;
import p611t0.C21657b;

/* renamed from: androidx.lifecycle.x */
/* loaded from: classes.dex */
public class C2182x extends Lifecycle {

    /* renamed from: j */
    public static final a f7877j = new a(null);

    /* renamed from: b */
    public final boolean f7878b;

    /* renamed from: c */
    public C21656a f7879c;

    /* renamed from: d */
    public Lifecycle.State f7880d;

    /* renamed from: e */
    public final WeakReference f7881e;

    /* renamed from: f */
    public int f7882f;

    /* renamed from: g */
    public boolean f7883g;

    /* renamed from: h */
    public boolean f7884h;

    /* renamed from: i */
    public ArrayList f7885i;

    /* renamed from: androidx.lifecycle.x$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final Lifecycle.State m10439a(Lifecycle.State state1, Lifecycle.State state) {
            Intrinsics.checkNotNullParameter(state1, "state1");
            return (state == null || state.compareTo(state1) >= 0) ? state1 : state;
        }

        public a() {
        }
    }

    /* renamed from: androidx.lifecycle.x$b */
    public static final class b {

        /* renamed from: a */
        public Lifecycle.State f7886a;

        /* renamed from: b */
        public InterfaceC2172s f7887b;

        public b(InterfaceC2176u interfaceC2176u, Lifecycle.State initialState) {
            Intrinsics.checkNotNullParameter(initialState, "initialState");
            Intrinsics.checkNotNull(interfaceC2176u);
            this.f7887b = C2183y.m10443f(interfaceC2176u);
            this.f7886a = initialState;
        }

        /* renamed from: a */
        public final void m10440a(InterfaceC2178v interfaceC2178v, Lifecycle.Event event) {
            Intrinsics.checkNotNullParameter(event, "event");
            Lifecycle.State targetState = event.getTargetState();
            this.f7886a = C2182x.f7877j.m10439a(this.f7886a, targetState);
            InterfaceC2172s interfaceC2172s = this.f7887b;
            Intrinsics.checkNotNull(interfaceC2178v);
            interfaceC2172s.mo1155g(interfaceC2178v, event);
            this.f7886a = targetState;
        }

        /* renamed from: b */
        public final Lifecycle.State m10441b() {
            return this.f7886a;
        }
    }

    public C2182x(InterfaceC2178v interfaceC2178v, boolean z11) {
        this.f7878b = z11;
        this.f7879c = new C21656a();
        this.f7880d = Lifecycle.State.INITIALIZED;
        this.f7885i = new ArrayList();
        this.f7881e = new WeakReference(interfaceC2178v);
    }

    @Override // androidx.view.Lifecycle
    /* renamed from: a */
    public void mo10257a(InterfaceC2176u observer) {
        InterfaceC2178v interfaceC2178v;
        Intrinsics.checkNotNullParameter(observer, "observer");
        m10429g("addObserver");
        Lifecycle.State state = this.f7880d;
        Lifecycle.State state2 = Lifecycle.State.DESTROYED;
        if (state != state2) {
            state2 = Lifecycle.State.INITIALIZED;
        }
        b bVar = new b(observer, state2);
        if (((b) this.f7879c.mo69400l(observer, bVar)) == null && (interfaceC2178v = (InterfaceC2178v) this.f7881e.get()) != null) {
            boolean z11 = this.f7882f != 0 || this.f7883g;
            Lifecycle.State stateM10428f = m10428f(observer);
            this.f7882f++;
            while (bVar.m10441b().compareTo(stateM10428f) < 0 && this.f7879c.contains(observer)) {
                m10436n(bVar.m10441b());
                Lifecycle.Event eventM10263c = Lifecycle.Event.INSTANCE.m10263c(bVar.m10441b());
                if (eventM10263c == null) {
                    throw new IllegalStateException("no event up from " + bVar.m10441b());
                }
                bVar.m10440a(interfaceC2178v, eventM10263c);
                m10435m();
                stateM10428f = m10428f(observer);
            }
            if (!z11) {
                m10438p();
            }
            this.f7882f--;
        }
    }

    @Override // androidx.view.Lifecycle
    /* renamed from: b */
    public Lifecycle.State mo10258b() {
        return this.f7880d;
    }

    @Override // androidx.view.Lifecycle
    /* renamed from: d */
    public void mo10260d(InterfaceC2176u observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        m10429g("removeObserver");
        this.f7879c.mo69401o(observer);
    }

    /* renamed from: e */
    public final void m10427e(InterfaceC2178v interfaceC2178v) {
        Iterator itDescendingIterator = this.f7879c.descendingIterator();
        Intrinsics.checkNotNullExpressionValue(itDescendingIterator, "observerMap.descendingIterator()");
        while (itDescendingIterator.hasNext() && !this.f7884h) {
            Map.Entry entry = (Map.Entry) itDescendingIterator.next();
            Intrinsics.checkNotNullExpressionValue(entry, "next()");
            InterfaceC2176u interfaceC2176u = (InterfaceC2176u) entry.getKey();
            b bVar = (b) entry.getValue();
            while (bVar.m10441b().compareTo(this.f7880d) > 0 && !this.f7884h && this.f7879c.contains(interfaceC2176u)) {
                Lifecycle.Event eventM10261a = Lifecycle.Event.INSTANCE.m10261a(bVar.m10441b());
                if (eventM10261a == null) {
                    throw new IllegalStateException("no event down from " + bVar.m10441b());
                }
                m10436n(eventM10261a.getTargetState());
                bVar.m10440a(interfaceC2178v, eventM10261a);
                m10435m();
            }
        }
    }

    /* renamed from: f */
    public final Lifecycle.State m10428f(InterfaceC2176u interfaceC2176u) {
        b bVar;
        Map.Entry entryM69402p = this.f7879c.m69402p(interfaceC2176u);
        Lifecycle.State state = null;
        Lifecycle.State stateM10441b = (entryM69402p == null || (bVar = (b) entryM69402p.getValue()) == null) ? null : bVar.m10441b();
        if (!this.f7885i.isEmpty()) {
            state = (Lifecycle.State) this.f7885i.get(r0.size() - 1);
        }
        a aVar = f7877j;
        return aVar.m10439a(aVar.m10439a(this.f7880d, stateM10441b), state);
    }

    /* renamed from: g */
    public final void m10429g(String str) {
        if (!this.f7878b || C21329a.m68549e().mo68551b()) {
            return;
        }
        throw new IllegalStateException(("Method " + str + " must be called on the main thread").toString());
    }

    /* renamed from: h */
    public final void m10430h(InterfaceC2178v interfaceC2178v) {
        C21657b.d dVarM69404f = this.f7879c.m69404f();
        Intrinsics.checkNotNullExpressionValue(dVarM69404f, "observerMap.iteratorWithAdditions()");
        while (dVarM69404f.hasNext() && !this.f7884h) {
            Map.Entry entry = (Map.Entry) dVarM69404f.next();
            InterfaceC2176u interfaceC2176u = (InterfaceC2176u) entry.getKey();
            b bVar = (b) entry.getValue();
            while (bVar.m10441b().compareTo(this.f7880d) < 0 && !this.f7884h && this.f7879c.contains(interfaceC2176u)) {
                m10436n(bVar.m10441b());
                Lifecycle.Event eventM10263c = Lifecycle.Event.INSTANCE.m10263c(bVar.m10441b());
                if (eventM10263c == null) {
                    throw new IllegalStateException("no event up from " + bVar.m10441b());
                }
                bVar.m10440a(interfaceC2178v, eventM10263c);
                m10435m();
            }
        }
    }

    /* renamed from: i */
    public void m10431i(Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        m10429g("handleLifecycleEvent");
        m10434l(event.getTargetState());
    }

    /* renamed from: j */
    public final boolean m10432j() {
        if (this.f7879c.size() == 0) {
            return true;
        }
        Map.Entry entryM69403b = this.f7879c.m69403b();
        Intrinsics.checkNotNull(entryM69403b);
        Lifecycle.State stateM10441b = ((b) entryM69403b.getValue()).m10441b();
        Map.Entry entryM69405i = this.f7879c.m69405i();
        Intrinsics.checkNotNull(entryM69405i);
        Lifecycle.State stateM10441b2 = ((b) entryM69405i.getValue()).m10441b();
        return stateM10441b == stateM10441b2 && this.f7880d == stateM10441b2;
    }

    /* renamed from: k */
    public void m10433k(Lifecycle.State state) {
        Intrinsics.checkNotNullParameter(state, "state");
        m10429g("markState");
        m10437o(state);
    }

    /* renamed from: l */
    public final void m10434l(Lifecycle.State state) {
        Lifecycle.State state2 = this.f7880d;
        if (state2 == state) {
            return;
        }
        if (state2 == Lifecycle.State.INITIALIZED && state == Lifecycle.State.DESTROYED) {
            throw new IllegalStateException(("no event down from " + this.f7880d + " in component " + this.f7881e.get()).toString());
        }
        this.f7880d = state;
        if (this.f7883g || this.f7882f != 0) {
            this.f7884h = true;
            return;
        }
        this.f7883g = true;
        m10438p();
        this.f7883g = false;
        if (this.f7880d == Lifecycle.State.DESTROYED) {
            this.f7879c = new C21656a();
        }
    }

    /* renamed from: m */
    public final void m10435m() {
        this.f7885i.remove(r0.size() - 1);
    }

    /* renamed from: n */
    public final void m10436n(Lifecycle.State state) {
        this.f7885i.add(state);
    }

    /* renamed from: o */
    public void m10437o(Lifecycle.State state) {
        Intrinsics.checkNotNullParameter(state, "state");
        m10429g("setCurrentState");
        m10434l(state);
    }

    /* renamed from: p */
    public final void m10438p() {
        InterfaceC2178v interfaceC2178v = (InterfaceC2178v) this.f7881e.get();
        if (interfaceC2178v == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
        }
        while (!m10432j()) {
            this.f7884h = false;
            Lifecycle.State state = this.f7880d;
            Map.Entry entryM69403b = this.f7879c.m69403b();
            Intrinsics.checkNotNull(entryM69403b);
            if (state.compareTo(((b) entryM69403b.getValue()).m10441b()) < 0) {
                m10427e(interfaceC2178v);
            }
            Map.Entry entryM69405i = this.f7879c.m69405i();
            if (!this.f7884h && entryM69405i != null && this.f7880d.compareTo(((b) entryM69405i.getValue()).m10441b()) > 0) {
                m10430h(interfaceC2178v);
            }
        }
        this.f7884h = false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2182x(InterfaceC2178v provider) {
        this(provider, true);
        Intrinsics.checkNotNullParameter(provider, "provider");
    }
}
