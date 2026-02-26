package summer;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import summer.LifecycleViewModel;
import summer.events.C21626b;
import summer.events.C21630f;
import summer.events.EventProxy;
import summer.events.InterfaceC21627c;
import summer.events.InterfaceC21628d;
import summer.events.InterfaceC21629e;
import summer.state.InterfaceC21636a;
import summer.state.InterfaceC21637b;
import summer.state.StateProxy;
import summer.state.StateProxyFactory;

/* loaded from: classes6.dex */
public abstract class RestoreViewModel implements LifecycleViewModel, InterfaceC21627c, StateProxyFactory {

    /* renamed from: b */
    public boolean f63971b;

    /* renamed from: a */
    public Function0 f63970a = new Function0() { // from class: summer.RestoreViewModel$getView$1
        @Override // kotlin.jvm.functions.Function0
        @Nullable
        public final Void invoke() {
            return null;
        }
    };

    /* renamed from: c */
    public final List f63972c = new ArrayList();

    /* renamed from: d */
    public final Set f63973d = new LinkedHashSet();

    @Override // summer.InterfaceC21634i
    /* renamed from: A */
    public Function0 mo69293A() {
        return this.f63970a;
    }

    @Override // summer.events.InterfaceC21627c
    /* renamed from: C */
    public Object mo69294C(C21626b c21626b, InterfaceC21629e interfaceC21629e) {
        return InterfaceC21627c.a.m69353g(this, c21626b, interfaceC21629e);
    }

    @Override // summer.state.StateProxyFactory
    /* renamed from: E */
    public StateProxy.C21635a mo69295E(Function1 function1, Object obj, InterfaceC21637b interfaceC21637b, Object obj2, InterfaceC21636a interfaceC21636a) {
        return StateProxyFactory.DefaultImpls.m69366a(this, function1, obj, interfaceC21637b, obj2, interfaceC21636a);
    }

    @Override // summer.InterfaceC21611e
    /* renamed from: G */
    public InterfaceC21634i mo69296G() {
        return this;
    }

    @Override // summer.InterfaceC21631f
    /* renamed from: H */
    public void mo69297H() {
        m69305h(true);
        Iterator it = this.f63972c.iterator();
        while (it.hasNext()) {
            ((EventProxy) it.next()).m69342c();
        }
    }

    /* renamed from: a */
    public C21630f m69298a(Function1 function1) {
        return InterfaceC21627c.a.m69347a(this, function1);
    }

    /* renamed from: b */
    public C21626b m69299b(C21630f c21630f) {
        return InterfaceC21627c.a.m69348b(this, c21630f);
    }

    /* renamed from: c */
    public C21626b m69300c(C21630f c21630f) {
        return InterfaceC21627c.a.m69349c(this, c21630f);
    }

    /* renamed from: d */
    public C21626b m69301d(C21630f c21630f) {
        return InterfaceC21627c.a.m69350d(this, c21630f);
    }

    /* renamed from: e */
    public C21626b m69302e(C21630f c21630f) {
        return InterfaceC21627c.a.m69351e(this, c21630f);
    }

    /* renamed from: f */
    public C21626b m69303f(C21630f c21630f) {
        return InterfaceC21627c.a.m69352f(this, c21630f);
    }

    @Override // summer.InterfaceC21633h
    /* renamed from: g */
    public void mo69304g(Function0 function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.f63970a = function0;
    }

    /* renamed from: h */
    public void m69305h(boolean z11) {
        this.f63971b = z11;
    }

    /* renamed from: i */
    public void m69306i(Function0 function0) {
        LifecycleViewModel.DefaultImpls.m69292a(this, function0);
    }

    @Override // summer.InterfaceC21634i
    /* renamed from: k */
    public boolean mo69307k() {
        return this.f63971b;
    }

    @Override // summer.events.InterfaceC21627c
    /* renamed from: l */
    public void mo69308l(EventProxy proxy) {
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        this.f63972c.add(proxy);
    }

    @Override // summer.events.InterfaceC21627c
    /* renamed from: r */
    public Object mo69309r(C21626b c21626b, InterfaceC21629e interfaceC21629e, Object obj, InterfaceC21628d interfaceC21628d) {
        return InterfaceC21627c.a.m69354h(this, c21626b, interfaceC21629e, obj, interfaceC21628d);
    }

    @Override // summer.state.StateProxyFactory
    /* renamed from: t */
    public void mo69310t(StateProxy proxy) {
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        this.f63973d.add(proxy);
    }

    @Override // summer.InterfaceC21631f
    /* renamed from: v */
    public void mo69311v() {
        m69305h(false);
    }

    @Override // summer.InterfaceC21631f
    /* renamed from: w */
    public void mo19573w() {
        Iterator it = this.f63973d.iterator();
        while (it.hasNext()) {
            ((StateProxy) it.next()).m69364f();
        }
        Iterator it2 = this.f63972c.iterator();
        while (it2.hasNext()) {
            ((EventProxy) it2.next()).m69343d();
        }
    }
}
