package summer.arch;

import androidx.view.AbstractC2165o0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import summer.InterfaceC21604a;
import summer.InterfaceC21632g;
import summer.InterfaceC21634i;
import summer.events.C21626b;
import summer.events.C21630f;
import summer.events.EventProxy;
import summer.events.InterfaceC21628d;
import summer.events.InterfaceC21629e;
import summer.state.InterfaceC21636a;
import summer.state.InterfaceC21637b;
import summer.state.StateProxy;

/* renamed from: summer.arch.a */
/* loaded from: classes6.dex */
public abstract class AbstractC21607a extends AbstractC2165o0 implements InterfaceC21604a, InterfaceC21632g {

    /* renamed from: d */
    public final /* synthetic */ BindViewModelImpl f63981d;

    /* renamed from: e */
    public final /* synthetic */ BindViewModelImpl f63982e;

    public AbstractC21607a(BindViewModelImpl bindViewModelImpl) {
        this.f63981d = bindViewModelImpl;
        this.f63982e = bindViewModelImpl;
    }

    @Override // summer.InterfaceC21634i
    /* renamed from: A */
    public Function0 mo69293A() {
        return this.f63982e.mo69293A();
    }

    @Override // summer.events.InterfaceC21627c
    /* renamed from: C */
    public Object mo69294C(C21626b c21626b, InterfaceC21629e strategy) {
        Intrinsics.checkNotNullParameter(c21626b, "<this>");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        return this.f63982e.mo69294C(c21626b, strategy);
    }

    @Override // summer.state.StateProxyFactory
    /* renamed from: E */
    public StateProxy.C21635a mo69295E(Function1 function1, Object obj, InterfaceC21637b strategy, Object obj2, InterfaceC21636a interfaceC21636a) {
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        return this.f63982e.mo69295E(function1, obj, strategy, obj2, interfaceC21636a);
    }

    @Override // summer.InterfaceC21611e
    /* renamed from: G */
    public InterfaceC21634i mo69296G() {
        return this.f63982e.mo69296G();
    }

    @Override // summer.InterfaceC21631f
    /* renamed from: H */
    public void mo69297H() {
        this.f63982e.mo69297H();
    }

    /* renamed from: R */
    public C21630f m69320R(Function1 getViewEvent) {
        Intrinsics.checkNotNullParameter(getViewEvent, "getViewEvent");
        return this.f63982e.m69298a(getViewEvent);
    }

    /* renamed from: S */
    public Object m69321S(C21626b c21626b) {
        Intrinsics.checkNotNullParameter(c21626b, "<this>");
        return this.f63982e.m69330j(c21626b);
    }

    /* renamed from: T */
    public Object m69322T(C21626b c21626b) {
        Intrinsics.checkNotNullParameter(c21626b, "<this>");
        return this.f63982e.m69331m(c21626b);
    }

    /* renamed from: U */
    public C21626b m69323U(C21630f c21630f) {
        Intrinsics.checkNotNullParameter(c21630f, "<this>");
        return this.f63982e.m69299b(c21630f);
    }

    /* renamed from: V */
    public C21626b m69324V(C21630f c21630f) {
        Intrinsics.checkNotNullParameter(c21630f, "<this>");
        return this.f63982e.m69300c(c21630f);
    }

    /* renamed from: W */
    public C21626b m69325W(C21630f c21630f) {
        Intrinsics.checkNotNullParameter(c21630f, "<this>");
        return this.f63982e.m69301d(c21630f);
    }

    /* renamed from: X */
    public C21626b m69326X(C21630f c21630f) {
        Intrinsics.checkNotNullParameter(c21630f, "<this>");
        return this.f63982e.m69302e(c21630f);
    }

    /* renamed from: Y */
    public C21626b m69327Y(C21630f c21630f) {
        Intrinsics.checkNotNullParameter(c21630f, "<this>");
        return this.f63982e.m69303f(c21630f);
    }

    /* renamed from: Z */
    public void m69328Z(Function0 unsafeGetView) {
        Intrinsics.checkNotNullParameter(unsafeGetView, "unsafeGetView");
        this.f63982e.m69306i(unsafeGetView);
    }

    /* renamed from: a0 */
    public StateProxy.C21635a m69329a0(Function1 function1, Object obj) {
        return this.f63982e.m69332n(function1, obj);
    }

    @Override // summer.InterfaceC21633h
    /* renamed from: g */
    public void mo69304g(Function0 function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.f63982e.mo69304g(function0);
    }

    @Override // summer.InterfaceC21634i
    /* renamed from: k */
    public boolean mo69307k() {
        return this.f63982e.mo69307k();
    }

    @Override // summer.events.InterfaceC21627c
    /* renamed from: l */
    public void mo69308l(EventProxy proxy) {
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        this.f63982e.mo69308l(proxy);
    }

    @Override // summer.events.InterfaceC21627c
    /* renamed from: r */
    public Object mo69309r(C21626b c21626b, InterfaceC21629e strategy, Object obj, InterfaceC21628d interfaceC21628d) {
        Intrinsics.checkNotNullParameter(c21626b, "<this>");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        return this.f63982e.mo69309r(c21626b, strategy, obj, interfaceC21628d);
    }

    @Override // summer.state.StateProxyFactory
    /* renamed from: t */
    public void mo69310t(StateProxy proxy) {
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        this.f63982e.mo69310t(proxy);
    }

    @Override // summer.InterfaceC21631f
    /* renamed from: v */
    public void mo69311v() {
        this.f63982e.mo69311v();
    }

    /* renamed from: w */
    public void mo19573w() {
        this.f63982e.mo19573w();
    }

    public AbstractC21607a() {
        this(new BindViewModelImpl());
    }
}
