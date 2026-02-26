package androidx.fragment.app;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.view.BackEventCompat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p315j$.util.Objects;
import p353k3.AbstractC17653b;

/* loaded from: classes.dex */
public abstract class SpecialEffectsController {

    /* renamed from: f */
    public static final C2042a f7428f = new C2042a(null);

    /* renamed from: a */
    public final ViewGroup f7429a;

    /* renamed from: b */
    public final List f7430b;

    /* renamed from: c */
    public final List f7431c;

    /* renamed from: d */
    public boolean f7432d;

    /* renamed from: e */
    public boolean f7433e;

    public static class Operation {

        /* renamed from: a */
        public State f7434a;

        /* renamed from: b */
        public LifecycleImpact f7435b;

        /* renamed from: c */
        public final Fragment f7436c;

        /* renamed from: d */
        public final List f7437d;

        /* renamed from: e */
        public boolean f7438e;

        /* renamed from: f */
        public boolean f7439f;

        /* renamed from: g */
        public boolean f7440g;

        /* renamed from: h */
        public boolean f7441h;

        /* renamed from: i */
        public boolean f7442i;

        /* renamed from: j */
        public final List f7443j;

        /* renamed from: k */
        public final List f7444k;

        @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m57991d2 = {"Landroidx/fragment/app/SpecialEffectsController$Operation$LifecycleImpact;", "", "(Ljava/lang/String;I)V", "NONE", "ADDING", "REMOVING", "fragment_release"}, m57992k = 1, m57993mv = {1, 8, 0}, m57995xi = 48)
        public enum LifecycleImpact {
            NONE,
            ADDING,
            REMOVING
        }

        @Metadata(m57990d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b\u0080\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m57991d2 = {"Landroidx/fragment/app/SpecialEffectsController$Operation$State;", "", "<init>", "(Ljava/lang/String;I)V", "Landroid/view/View;", "view", "Landroid/view/ViewGroup;", "container", "", "applyState", "(Landroid/view/View;Landroid/view/ViewGroup;)V", "Companion", "a", "REMOVED", "VISIBLE", "GONE", "INVISIBLE", "fragment_release"}, m57992k = 1, m57993mv = {1, 8, 0}, m57995xi = 48)
        public enum State {
            REMOVED,
            VISIBLE,
            GONE,
            INVISIBLE;


            /* renamed from: Companion, reason: from kotlin metadata */
            @NotNull
            public static final Companion INSTANCE = new Companion(null);

            /* renamed from: androidx.fragment.app.SpecialEffectsController$Operation$State$a, reason: from kotlin metadata */
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                /* renamed from: a */
                public final State m9907a(View view) {
                    Intrinsics.checkNotNullParameter(view, "<this>");
                    return (view.getAlpha() == 0.0f && view.getVisibility() == 0) ? State.INVISIBLE : m9908b(view.getVisibility());
                }

                /* renamed from: b */
                public final State m9908b(int i11) {
                    if (i11 == 0) {
                        return State.VISIBLE;
                    }
                    if (i11 == 4) {
                        return State.INVISIBLE;
                    }
                    if (i11 == 8) {
                        return State.GONE;
                    }
                    throw new IllegalArgumentException("Unknown visibility " + i11);
                }

                public Companion() {
                }
            }

            /* renamed from: androidx.fragment.app.SpecialEffectsController$Operation$State$b */
            public /* synthetic */ class C2040b {

                /* renamed from: a */
                public static final /* synthetic */ int[] f7445a;

                static {
                    int[] iArr = new int[State.values().length];
                    try {
                        iArr[State.REMOVED.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[State.VISIBLE.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[State.GONE.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[State.INVISIBLE.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    f7445a = iArr;
                }
            }

            @JvmStatic
            @NotNull
            public static final State from(int i11) {
                return INSTANCE.m9908b(i11);
            }

            public final void applyState(@NotNull View view, @NotNull ViewGroup container) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(container, "container");
                int i11 = C2040b.f7445a[ordinal()];
                if (i11 == 1) {
                    ViewParent parent = view.getParent();
                    ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                    if (viewGroup != null) {
                        if (FragmentManager.m9674T0(2)) {
                            view.toString();
                            viewGroup.toString();
                        }
                        viewGroup.removeView(view);
                        return;
                    }
                    return;
                }
                if (i11 == 2) {
                    if (FragmentManager.m9674T0(2)) {
                        Objects.toString(view);
                    }
                    ViewParent parent2 = view.getParent();
                    if ((parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null) == null) {
                        if (FragmentManager.m9674T0(2)) {
                            view.toString();
                            Objects.toString(container);
                        }
                        container.addView(view);
                    }
                    view.setVisibility(0);
                    return;
                }
                if (i11 == 3) {
                    if (FragmentManager.m9674T0(2)) {
                        Objects.toString(view);
                    }
                    view.setVisibility(8);
                } else {
                    if (i11 != 4) {
                        return;
                    }
                    if (FragmentManager.m9674T0(2)) {
                        Objects.toString(view);
                    }
                    view.setVisibility(4);
                }
            }
        }

        /* renamed from: androidx.fragment.app.SpecialEffectsController$Operation$a */
        public /* synthetic */ class C2041a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f7446a;

            static {
                int[] iArr = new int[LifecycleImpact.values().length];
                try {
                    iArr[LifecycleImpact.ADDING.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[LifecycleImpact.REMOVING.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[LifecycleImpact.NONE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f7446a = iArr;
            }
        }

        public Operation(State finalState, LifecycleImpact lifecycleImpact, Fragment fragment) {
            Intrinsics.checkNotNullParameter(finalState, "finalState");
            Intrinsics.checkNotNullParameter(lifecycleImpact, "lifecycleImpact");
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            this.f7434a = finalState;
            this.f7435b = lifecycleImpact;
            this.f7436c = fragment;
            this.f7437d = new ArrayList();
            this.f7442i = true;
            ArrayList arrayList = new ArrayList();
            this.f7443j = arrayList;
            this.f7444k = arrayList;
        }

        /* renamed from: a */
        public final void m9889a(Runnable listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.f7437d.add(listener);
        }

        /* renamed from: b */
        public final void m9890b(C2043b effect) {
            Intrinsics.checkNotNullParameter(effect, "effect");
            this.f7443j.add(effect);
        }

        /* renamed from: c */
        public final void m9891c(ViewGroup container) {
            Intrinsics.checkNotNullParameter(container, "container");
            this.f7441h = false;
            if (this.f7438e) {
                return;
            }
            this.f7438e = true;
            if (this.f7443j.isEmpty()) {
                mo9893e();
                return;
            }
            Iterator it = CollectionsKt.toList(this.f7444k).iterator();
            while (it.hasNext()) {
                ((C2043b) it.next()).m9911a(container);
            }
        }

        /* renamed from: d */
        public final void m9892d(ViewGroup container, boolean z11) {
            Intrinsics.checkNotNullParameter(container, "container");
            if (this.f7438e) {
                return;
            }
            if (z11) {
                this.f7440g = true;
            }
            m9891c(container);
        }

        /* renamed from: e */
        public void mo9893e() {
            this.f7441h = false;
            if (this.f7439f) {
                return;
            }
            if (FragmentManager.m9674T0(2)) {
                toString();
            }
            this.f7439f = true;
            Iterator it = this.f7437d.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
        }

        /* renamed from: f */
        public final void m9894f(C2043b effect) {
            Intrinsics.checkNotNullParameter(effect, "effect");
            if (this.f7443j.remove(effect) && this.f7443j.isEmpty()) {
                mo9893e();
            }
        }

        /* renamed from: g */
        public final List m9895g() {
            return this.f7444k;
        }

        /* renamed from: h */
        public final State m9896h() {
            return this.f7434a;
        }

        /* renamed from: i */
        public final Fragment m9897i() {
            return this.f7436c;
        }

        /* renamed from: j */
        public final LifecycleImpact m9898j() {
            return this.f7435b;
        }

        /* renamed from: k */
        public final boolean m9899k() {
            return this.f7442i;
        }

        /* renamed from: l */
        public final boolean m9900l() {
            return this.f7438e;
        }

        /* renamed from: m */
        public final boolean m9901m() {
            return this.f7439f;
        }

        /* renamed from: n */
        public final boolean m9902n() {
            return this.f7440g;
        }

        /* renamed from: o */
        public final boolean m9903o() {
            return this.f7441h;
        }

        /* renamed from: p */
        public final void m9904p(State finalState, LifecycleImpact lifecycleImpact) {
            Intrinsics.checkNotNullParameter(finalState, "finalState");
            Intrinsics.checkNotNullParameter(lifecycleImpact, "lifecycleImpact");
            int i11 = C2041a.f7446a[lifecycleImpact.ordinal()];
            if (i11 == 1) {
                if (this.f7434a == State.REMOVED) {
                    if (FragmentManager.m9674T0(2)) {
                        Objects.toString(this.f7436c);
                        Objects.toString(this.f7435b);
                    }
                    this.f7434a = State.VISIBLE;
                    this.f7435b = LifecycleImpact.ADDING;
                    this.f7442i = true;
                    return;
                }
                return;
            }
            if (i11 == 2) {
                if (FragmentManager.m9674T0(2)) {
                    Objects.toString(this.f7436c);
                    Objects.toString(this.f7434a);
                    Objects.toString(this.f7435b);
                }
                this.f7434a = State.REMOVED;
                this.f7435b = LifecycleImpact.REMOVING;
                this.f7442i = true;
                return;
            }
            if (i11 == 3 && this.f7434a != State.REMOVED) {
                if (FragmentManager.m9674T0(2)) {
                    Objects.toString(this.f7436c);
                    Objects.toString(this.f7434a);
                    Objects.toString(finalState);
                }
                this.f7434a = finalState;
            }
        }

        /* renamed from: q */
        public void mo9905q() {
            this.f7441h = true;
        }

        /* renamed from: r */
        public final void m9906r(boolean z11) {
            this.f7442i = z11;
        }

        public String toString() {
            return "Operation {" + Integer.toHexString(System.identityHashCode(this)) + "} {finalState = " + this.f7434a + " lifecycleImpact = " + this.f7435b + " fragment = " + this.f7436c + '}';
        }
    }

    /* renamed from: androidx.fragment.app.SpecialEffectsController$a */
    public static final class C2042a {
        public /* synthetic */ C2042a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final SpecialEffectsController m9909a(ViewGroup container, FragmentManager fragmentManager) {
            Intrinsics.checkNotNullParameter(container, "container");
            Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
            InterfaceC2093w0 interfaceC2093w0M9723L0 = fragmentManager.m9723L0();
            Intrinsics.checkNotNullExpressionValue(interfaceC2093w0M9723L0, "fragmentManager.specialEffectsControllerFactory");
            return m9910b(container, interfaceC2093w0M9723L0);
        }

        /* renamed from: b */
        public final SpecialEffectsController m9910b(ViewGroup container, InterfaceC2093w0 factory) {
            Intrinsics.checkNotNullParameter(container, "container");
            Intrinsics.checkNotNullParameter(factory, "factory");
            Object tag = container.getTag(AbstractC17653b.f52415b);
            if (tag instanceof SpecialEffectsController) {
                return (SpecialEffectsController) tag;
            }
            SpecialEffectsController specialEffectsControllerMo9823a = factory.mo9823a(container);
            Intrinsics.checkNotNullExpressionValue(specialEffectsControllerMo9823a, "factory.createController(container)");
            container.setTag(AbstractC17653b.f52415b, specialEffectsControllerMo9823a);
            return specialEffectsControllerMo9823a;
        }

        public C2042a() {
        }
    }

    /* renamed from: androidx.fragment.app.SpecialEffectsController$b */
    /* loaded from: classes3.dex */
    public static class C2043b {

        /* renamed from: a */
        public final boolean f7447a;

        /* renamed from: b */
        public boolean f7448b;

        /* renamed from: c */
        public boolean f7449c;

        /* renamed from: a */
        public final void m9911a(ViewGroup container) {
            Intrinsics.checkNotNullParameter(container, "container");
            if (!this.f7449c) {
                mo9471c(container);
            }
            this.f7449c = true;
        }

        /* renamed from: b */
        public boolean mo9470b() {
            return this.f7447a;
        }

        /* renamed from: c */
        public abstract void mo9471c(ViewGroup viewGroup);

        /* renamed from: d */
        public abstract void mo9472d(ViewGroup viewGroup);

        /* renamed from: e */
        public void mo9473e(BackEventCompat backEvent, ViewGroup container) {
            Intrinsics.checkNotNullParameter(backEvent, "backEvent");
            Intrinsics.checkNotNullParameter(container, "container");
        }

        /* renamed from: f */
        public void mo9474f(ViewGroup container) {
            Intrinsics.checkNotNullParameter(container, "container");
        }

        /* renamed from: g */
        public final void m9912g(ViewGroup container) {
            Intrinsics.checkNotNullParameter(container, "container");
            if (!this.f7448b) {
                mo9474f(container);
            }
            this.f7448b = true;
        }
    }

    /* renamed from: androidx.fragment.app.SpecialEffectsController$c */
    public static final class C2044c extends Operation {

        /* renamed from: l */
        public final C2071m0 f7450l;

        /* JADX WARN: Illegal instructions before constructor call */
        public C2044c(Operation.State finalState, Operation.LifecycleImpact lifecycleImpact, C2071m0 fragmentStateManager) {
            Intrinsics.checkNotNullParameter(finalState, "finalState");
            Intrinsics.checkNotNullParameter(lifecycleImpact, "lifecycleImpact");
            Intrinsics.checkNotNullParameter(fragmentStateManager, "fragmentStateManager");
            Fragment fragmentM9978k = fragmentStateManager.m9978k();
            Intrinsics.checkNotNullExpressionValue(fragmentM9978k, "fragmentStateManager.fragment");
            super(finalState, lifecycleImpact, fragmentM9978k);
            this.f7450l = fragmentStateManager;
        }

        @Override // androidx.fragment.app.SpecialEffectsController.Operation
        /* renamed from: e */
        public void mo9893e() {
            super.mo9893e();
            m9897i().f7265n = false;
            this.f7450l.m9980m();
        }

        @Override // androidx.fragment.app.SpecialEffectsController.Operation
        /* renamed from: q */
        public void mo9905q() {
            if (m9903o()) {
                return;
            }
            super.mo9905q();
            if (m9898j() != Operation.LifecycleImpact.ADDING) {
                if (m9898j() == Operation.LifecycleImpact.REMOVING) {
                    Fragment fragmentM9978k = this.f7450l.m9978k();
                    Intrinsics.checkNotNullExpressionValue(fragmentM9978k, "fragmentStateManager.fragment");
                    View viewM9628u4 = fragmentM9978k.m9628u4();
                    Intrinsics.checkNotNullExpressionValue(viewM9628u4, "fragment.requireView()");
                    if (FragmentManager.m9674T0(2)) {
                        Objects.toString(viewM9628u4.findFocus());
                        viewM9628u4.toString();
                        fragmentM9978k.toString();
                    }
                    viewM9628u4.clearFocus();
                    return;
                }
                return;
            }
            Fragment fragmentM9978k2 = this.f7450l.m9978k();
            Intrinsics.checkNotNullExpressionValue(fragmentM9978k2, "fragmentStateManager.fragment");
            View viewFindFocus = fragmentM9978k2.f7235J.findFocus();
            if (viewFindFocus != null) {
                fragmentM9978k2.m9504A4(viewFindFocus);
                if (FragmentManager.m9674T0(2)) {
                    viewFindFocus.toString();
                    fragmentM9978k2.toString();
                }
            }
            View viewM9628u42 = m9897i().m9628u4();
            Intrinsics.checkNotNullExpressionValue(viewM9628u42, "this.fragment.requireView()");
            if (viewM9628u42.getParent() == null) {
                this.f7450l.m9969b();
                viewM9628u42.setAlpha(0.0f);
            }
            if (viewM9628u42.getAlpha() == 0.0f && viewM9628u42.getVisibility() == 0) {
                viewM9628u42.setVisibility(4);
            }
            viewM9628u42.setAlpha(fragmentM9978k2.m9514E2());
        }
    }

    /* renamed from: androidx.fragment.app.SpecialEffectsController$d */
    public /* synthetic */ class C2045d {

        /* renamed from: a */
        public static final /* synthetic */ int[] f7451a;

        static {
            int[] iArr = new int[Operation.LifecycleImpact.values().length];
            try {
                iArr[Operation.LifecycleImpact.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f7451a = iArr;
        }
    }

    public SpecialEffectsController(ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
        this.f7429a = container;
        this.f7430b = new ArrayList();
        this.f7431c = new ArrayList();
    }

    /* renamed from: h */
    public static final void m9864h(SpecialEffectsController this$0, C2044c operation) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(operation, "$operation");
        if (this$0.f7430b.contains(operation)) {
            Operation.State stateM9896h = operation.m9896h();
            View view = operation.m9897i().f7235J;
            Intrinsics.checkNotNullExpressionValue(view, "operation.fragment.mView");
            stateM9896h.applyState(view, this$0.f7429a);
        }
    }

    /* renamed from: i */
    public static final void m9865i(SpecialEffectsController this$0, C2044c operation) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(operation, "$operation");
        this$0.f7430b.remove(operation);
        this$0.f7431c.remove(operation);
    }

    /* renamed from: u */
    public static final SpecialEffectsController m9866u(ViewGroup viewGroup, FragmentManager fragmentManager) {
        return f7428f.m9909a(viewGroup, fragmentManager);
    }

    /* renamed from: v */
    public static final SpecialEffectsController m9867v(ViewGroup viewGroup, InterfaceC2093w0 interfaceC2093w0) {
        return f7428f.m9910b(viewGroup, interfaceC2093w0);
    }

    /* renamed from: A */
    public final void m9868A() {
        for (Operation operation : this.f7430b) {
            if (operation.m9898j() == Operation.LifecycleImpact.ADDING) {
                View viewM9628u4 = operation.m9897i().m9628u4();
                Intrinsics.checkNotNullExpressionValue(viewM9628u4, "fragment.requireView()");
                operation.m9904p(Operation.State.INSTANCE.m9908b(viewM9628u4.getVisibility()), Operation.LifecycleImpact.NONE);
            }
        }
    }

    /* renamed from: B */
    public final void m9869B(boolean z11) {
        this.f7432d = z11;
    }

    /* renamed from: c */
    public final void m9870c(Operation operation) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        if (operation.m9899k()) {
            Operation.State stateM9896h = operation.m9896h();
            View viewM9628u4 = operation.m9897i().m9628u4();
            Intrinsics.checkNotNullExpressionValue(viewM9628u4, "operation.fragment.requireView()");
            stateM9896h.applyState(viewM9628u4, this.f7429a);
            operation.m9906r(false);
        }
    }

    /* renamed from: d */
    public abstract void mo9455d(List list, boolean z11);

    /* renamed from: e */
    public void m9871e(List operations) {
        Intrinsics.checkNotNullParameter(operations, "operations");
        ArrayList arrayList = new ArrayList();
        Iterator it = operations.iterator();
        while (it.hasNext()) {
            CollectionsKt.addAll(arrayList, ((Operation) it.next()).m9895g());
        }
        List list = CollectionsKt.toList(CollectionsKt.toSet(arrayList));
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            ((C2043b) list.get(i11)).mo9472d(this.f7429a);
        }
        int size2 = operations.size();
        for (int i12 = 0; i12 < size2; i12++) {
            m9870c((Operation) operations.get(i12));
        }
        List list2 = CollectionsKt.toList(operations);
        int size3 = list2.size();
        for (int i13 = 0; i13 < size3; i13++) {
            Operation operation = (Operation) list2.get(i13);
            if (operation.m9895g().isEmpty()) {
                operation.mo9893e();
            }
        }
    }

    /* renamed from: f */
    public final void m9872f() {
        FragmentManager.m9674T0(3);
        m9888z(this.f7431c);
        m9871e(this.f7431c);
    }

    /* renamed from: g */
    public final void m9873g(Operation.State state, Operation.LifecycleImpact lifecycleImpact, C2071m0 c2071m0) {
        synchronized (this.f7430b) {
            try {
                Fragment fragmentM9978k = c2071m0.m9978k();
                Intrinsics.checkNotNullExpressionValue(fragmentM9978k, "fragmentStateManager.fragment");
                Operation operationM9879o = m9879o(fragmentM9978k);
                if (operationM9879o == null) {
                    if (c2071m0.m9978k().f7265n) {
                        Fragment fragmentM9978k2 = c2071m0.m9978k();
                        Intrinsics.checkNotNullExpressionValue(fragmentM9978k2, "fragmentStateManager.fragment");
                        operationM9879o = m9880p(fragmentM9978k2);
                    } else {
                        operationM9879o = null;
                    }
                }
                if (operationM9879o != null) {
                    operationM9879o.m9904p(state, lifecycleImpact);
                    return;
                }
                final C2044c c2044c = new C2044c(state, lifecycleImpact, c2071m0);
                this.f7430b.add(c2044c);
                c2044c.m9889a(new Runnable() { // from class: androidx.fragment.app.u0
                    @Override // java.lang.Runnable
                    public final void run() {
                        SpecialEffectsController.m9864h(this.f7604a, c2044c);
                    }
                });
                c2044c.m9889a(new Runnable() { // from class: androidx.fragment.app.v0
                    @Override // java.lang.Runnable
                    public final void run() {
                        SpecialEffectsController.m9865i(this.f7611a, c2044c);
                    }
                });
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: j */
    public final void m9874j(Operation.State finalState, C2071m0 fragmentStateManager) {
        Intrinsics.checkNotNullParameter(finalState, "finalState");
        Intrinsics.checkNotNullParameter(fragmentStateManager, "fragmentStateManager");
        if (FragmentManager.m9674T0(2)) {
            Objects.toString(fragmentStateManager.m9978k());
        }
        m9873g(finalState, Operation.LifecycleImpact.ADDING, fragmentStateManager);
    }

    /* renamed from: k */
    public final void m9875k(C2071m0 fragmentStateManager) {
        Intrinsics.checkNotNullParameter(fragmentStateManager, "fragmentStateManager");
        if (FragmentManager.m9674T0(2)) {
            Objects.toString(fragmentStateManager.m9978k());
        }
        m9873g(Operation.State.GONE, Operation.LifecycleImpact.NONE, fragmentStateManager);
    }

    /* renamed from: l */
    public final void m9876l(C2071m0 fragmentStateManager) {
        Intrinsics.checkNotNullParameter(fragmentStateManager, "fragmentStateManager");
        if (FragmentManager.m9674T0(2)) {
            Objects.toString(fragmentStateManager.m9978k());
        }
        m9873g(Operation.State.REMOVED, Operation.LifecycleImpact.REMOVING, fragmentStateManager);
    }

    /* renamed from: m */
    public final void m9877m(C2071m0 fragmentStateManager) {
        Intrinsics.checkNotNullParameter(fragmentStateManager, "fragmentStateManager");
        if (FragmentManager.m9674T0(2)) {
            Objects.toString(fragmentStateManager.m9978k());
        }
        m9873g(Operation.State.VISIBLE, Operation.LifecycleImpact.NONE, fragmentStateManager);
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x014f  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m9878n() {
        /*
            Method dump skipped, instructions count: 382
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.SpecialEffectsController.m9878n():void");
    }

    /* renamed from: o */
    public final Operation m9879o(Fragment fragment) {
        Object next;
        Iterator it = this.f7430b.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Operation operation = (Operation) next;
            if (Intrinsics.areEqual(operation.m9897i(), fragment) && !operation.m9900l()) {
                break;
            }
        }
        return (Operation) next;
    }

    /* renamed from: p */
    public final Operation m9880p(Fragment fragment) {
        Object next;
        Iterator it = this.f7431c.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Operation operation = (Operation) next;
            if (Intrinsics.areEqual(operation.m9897i(), fragment) && !operation.m9900l()) {
                break;
            }
        }
        return (Operation) next;
    }

    /* renamed from: q */
    public final void m9881q() {
        FragmentManager.m9674T0(2);
        boolean zIsAttachedToWindow = this.f7429a.isAttachedToWindow();
        synchronized (this.f7430b) {
            try {
                m9868A();
                m9888z(this.f7430b);
                for (Operation operation : CollectionsKt.toMutableList((Collection) this.f7431c)) {
                    if (FragmentManager.m9674T0(2)) {
                        if (!zIsAttachedToWindow) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("Container ");
                            sb2.append(this.f7429a);
                            sb2.append(" is not attached to window. ");
                        }
                        Objects.toString(operation);
                    }
                    operation.m9891c(this.f7429a);
                }
                for (Operation operation2 : CollectionsKt.toMutableList((Collection) this.f7430b)) {
                    if (FragmentManager.m9674T0(2)) {
                        if (!zIsAttachedToWindow) {
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append("Container ");
                            sb3.append(this.f7429a);
                            sb3.append(" is not attached to window. ");
                        }
                        Objects.toString(operation2);
                    }
                    operation2.m9891c(this.f7429a);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: r */
    public final void m9882r() {
        if (this.f7433e) {
            FragmentManager.m9674T0(2);
            this.f7433e = false;
            m9878n();
        }
    }

    /* renamed from: s */
    public final Operation.LifecycleImpact m9883s(C2071m0 fragmentStateManager) {
        Intrinsics.checkNotNullParameter(fragmentStateManager, "fragmentStateManager");
        Fragment fragmentM9978k = fragmentStateManager.m9978k();
        Intrinsics.checkNotNullExpressionValue(fragmentM9978k, "fragmentStateManager.fragment");
        Operation operationM9879o = m9879o(fragmentM9978k);
        Operation.LifecycleImpact lifecycleImpactM9898j = operationM9879o != null ? operationM9879o.m9898j() : null;
        Operation operationM9880p = m9880p(fragmentM9978k);
        Operation.LifecycleImpact lifecycleImpactM9898j2 = operationM9880p != null ? operationM9880p.m9898j() : null;
        int i11 = lifecycleImpactM9898j == null ? -1 : C2045d.f7451a[lifecycleImpactM9898j.ordinal()];
        return (i11 == -1 || i11 == 1) ? lifecycleImpactM9898j2 : lifecycleImpactM9898j;
    }

    /* renamed from: t */
    public final ViewGroup m9884t() {
        return this.f7429a;
    }

    /* renamed from: w */
    public final boolean m9885w() {
        return !this.f7430b.isEmpty();
    }

    /* renamed from: x */
    public final void m9886x() {
        Object objPrevious;
        synchronized (this.f7430b) {
            try {
                m9868A();
                List list = this.f7430b;
                ListIterator listIterator = list.listIterator(list.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        objPrevious = null;
                        break;
                    }
                    objPrevious = listIterator.previous();
                    Operation operation = (Operation) objPrevious;
                    Operation.State.Companion companion = Operation.State.INSTANCE;
                    View view = operation.m9897i().f7235J;
                    Intrinsics.checkNotNullExpressionValue(view, "operation.fragment.mView");
                    Operation.State stateM9907a = companion.m9907a(view);
                    Operation.State stateM9896h = operation.m9896h();
                    Operation.State state = Operation.State.VISIBLE;
                    if (stateM9896h == state && stateM9907a != state) {
                        break;
                    }
                }
                Operation operation2 = (Operation) objPrevious;
                Fragment fragmentM9897i = operation2 != null ? operation2.m9897i() : null;
                this.f7433e = fragmentM9897i != null ? fragmentM9897i.m9577d3() : false;
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: y */
    public final void m9887y(BackEventCompat backEvent) {
        Intrinsics.checkNotNullParameter(backEvent, "backEvent");
        if (FragmentManager.m9674T0(2)) {
            backEvent.m1120a();
        }
        List list = this.f7431c;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            CollectionsKt.addAll(arrayList, ((Operation) it.next()).m9895g());
        }
        List list2 = CollectionsKt.toList(CollectionsKt.toSet(arrayList));
        int size = list2.size();
        for (int i11 = 0; i11 < size; i11++) {
            ((C2043b) list2.get(i11)).mo9473e(backEvent, this.f7429a);
        }
    }

    /* renamed from: z */
    public final void m9888z(List list) {
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            ((Operation) list.get(i11)).mo9905q();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            CollectionsKt.addAll(arrayList, ((Operation) it.next()).m9895g());
        }
        List list2 = CollectionsKt.toList(CollectionsKt.toSet(arrayList));
        int size2 = list2.size();
        for (int i12 = 0; i12 < size2; i12++) {
            ((C2043b) list2.get(i12)).m9912g(this.f7429a);
        }
    }
}
