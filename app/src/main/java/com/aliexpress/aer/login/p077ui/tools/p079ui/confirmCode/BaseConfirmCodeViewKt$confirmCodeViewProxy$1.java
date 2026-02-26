package com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode;

import ck.AbstractC3706a;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.AbstractC6803f0;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.AbstractC6819u;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KMutableProperty0;
import kotlin.reflect.KProperty;
import summer.state.StateProxy;

/* loaded from: classes4.dex */
public final class BaseConfirmCodeViewKt$confirmCodeViewProxy$1 implements InterfaceC6812n {

    /* renamed from: g */
    public static final /* synthetic */ KProperty[] f21597g = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(BaseConfirmCodeViewKt$confirmCodeViewProxy$1.class, "codeInputState", "getCodeInputState()Lcom/aliexpress/aer/login/ui/tools/ui/confirmCode/CodeInputState;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(BaseConfirmCodeViewKt$confirmCodeViewProxy$1.class, "viewConfig", "getViewConfig()Lcom/aliexpress/aer/login/ui/tools/ui/confirmCode/ViewConfig;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(BaseConfirmCodeViewKt$confirmCodeViewProxy$1.class, "requestCodeAgainState", "getRequestCodeAgainState()Lcom/aliexpress/aer/login/ui/tools/ui/confirmCode/TimerState;", 0))};

    /* renamed from: a */
    public final StateProxy f21598a;

    /* renamed from: b */
    public final StateProxy f21599b;

    /* renamed from: c */
    public final StateProxy f21600c;

    /* renamed from: d */
    public final Function1 f21601d;

    /* renamed from: e */
    public final Function0 f21602e;

    /* renamed from: f */
    public final Function0 f21603f;

    public BaseConfirmCodeViewKt$confirmCodeViewProxy$1(AbstractC3706a abstractC3706a) {
        StateProxy.C21635a c21635aM69329a0 = abstractC3706a.m69329a0(new Function1() { // from class: com.aliexpress.aer.login.ui.tools.ui.confirmCode.o
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseConfirmCodeViewKt$confirmCodeViewProxy$1.m26048j((InterfaceC6812n) obj);
            }
        }, AbstractC6819u.a.f21670a);
        KProperty[] kPropertyArr = f21597g;
        this.f21598a = c21635aM69329a0.provideDelegate(this, kPropertyArr[0]);
        this.f21599b = abstractC3706a.m69329a0(new Function1() { // from class: com.aliexpress.aer.login.ui.tools.ui.confirmCode.p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseConfirmCodeViewKt$confirmCodeViewProxy$1.m26052n((InterfaceC6812n) obj);
            }
        }, null).provideDelegate(this, kPropertyArr[1]);
        this.f21600c = abstractC3706a.m69329a0(new Function1() { // from class: com.aliexpress.aer.login.ui.tools.ui.confirmCode.q
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseConfirmCodeViewKt$confirmCodeViewProxy$1.m26050l((InterfaceC6812n) obj);
            }
        }, AbstractC6803f0.a.f21656a).provideDelegate(this, kPropertyArr[2]);
        this.f21601d = (Function1) abstractC3706a.m69321S(abstractC3706a.m69324V(abstractC3706a.m69320R(new Function1() { // from class: com.aliexpress.aer.login.ui.tools.ui.confirmCode.r
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseConfirmCodeViewKt$confirmCodeViewProxy$1.m26049k((InterfaceC6812n) obj);
            }
        })));
        this.f21602e = (Function0) abstractC3706a.m69321S(abstractC3706a.m69323U(abstractC3706a.m69320R(new Function1() { // from class: com.aliexpress.aer.login.ui.tools.ui.confirmCode.s
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseConfirmCodeViewKt$confirmCodeViewProxy$1.m26047i((InterfaceC6812n) obj);
            }
        })));
        this.f21603f = (Function0) abstractC3706a.m69322T(abstractC3706a.m69323U(abstractC3706a.m69320R(new Function1() { // from class: com.aliexpress.aer.login.ui.tools.ui.confirmCode.t
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseConfirmCodeViewKt$confirmCodeViewProxy$1.m26051m((InterfaceC6812n) obj);
            }
        })));
    }

    /* renamed from: i */
    public static final Function0 m26047i(InterfaceC6812n it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.mo26038y();
    }

    /* renamed from: j */
    public static final KMutableProperty0 m26048j(final InterfaceC6812n it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new MutablePropertyReference0Impl(it) { // from class: com.aliexpress.aer.login.ui.tools.ui.confirmCode.BaseConfirmCodeViewKt$confirmCodeViewProxy$1$codeInputState$2$1
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((InterfaceC6812n) this.receiver).mo26036r();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((InterfaceC6812n) this.receiver).mo26037t0((AbstractC6819u) obj);
            }
        };
    }

    /* renamed from: k */
    public static final Function1 m26049k(InterfaceC6812n it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.mo26034b();
    }

    /* renamed from: l */
    public static final KMutableProperty0 m26050l(final InterfaceC6812n it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new MutablePropertyReference0Impl(it) { // from class: com.aliexpress.aer.login.ui.tools.ui.confirmCode.BaseConfirmCodeViewKt$confirmCodeViewProxy$1$requestCodeAgainState$2$1
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((InterfaceC6812n) this.receiver).mo26029E();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((InterfaceC6812n) this.receiver).mo26039y1((AbstractC6803f0) obj);
            }
        };
    }

    /* renamed from: m */
    public static final Function0 m26051m(InterfaceC6812n it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.mo26027D();
    }

    /* renamed from: n */
    public static final KMutableProperty0 m26052n(final InterfaceC6812n it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new MutablePropertyReference0Impl(it) { // from class: com.aliexpress.aer.login.ui.tools.ui.confirmCode.BaseConfirmCodeViewKt$confirmCodeViewProxy$1$viewConfig$2$1
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((InterfaceC6812n) this.receiver).mo26035h0();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((InterfaceC6812n) this.receiver).mo26033S((C6805g0) obj);
            }
        };
    }

    @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.InterfaceC6812n
    /* renamed from: D */
    public Function0 mo26027D() {
        return this.f21603f;
    }

    @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.InterfaceC6812n
    /* renamed from: E */
    public AbstractC6803f0 mo26029E() {
        return (AbstractC6803f0) this.f21600c.getValue(this, f21597g[2]);
    }

    @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.InterfaceC6812n
    /* renamed from: S */
    public void mo26033S(C6805g0 c6805g0) {
        this.f21599b.setValue(this, f21597g[1], c6805g0);
    }

    @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.InterfaceC6812n
    /* renamed from: b */
    public Function1 mo26034b() {
        return this.f21601d;
    }

    @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.InterfaceC6812n
    /* renamed from: h0 */
    public C6805g0 mo26035h0() {
        return (C6805g0) this.f21599b.getValue(this, f21597g[1]);
    }

    @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.InterfaceC6812n
    /* renamed from: r */
    public AbstractC6819u mo26036r() {
        return (AbstractC6819u) this.f21598a.getValue(this, f21597g[0]);
    }

    @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.InterfaceC6812n
    /* renamed from: t0 */
    public void mo26037t0(AbstractC6819u abstractC6819u) {
        Intrinsics.checkNotNullParameter(abstractC6819u, "<set-?>");
        this.f21598a.setValue(this, f21597g[0], abstractC6819u);
    }

    @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.InterfaceC6812n
    /* renamed from: y */
    public Function0 mo26038y() {
        return this.f21602e;
    }

    @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.InterfaceC6812n
    /* renamed from: y1 */
    public void mo26039y1(AbstractC6803f0 abstractC6803f0) {
        Intrinsics.checkNotNullParameter(abstractC6803f0, "<set-?>");
        this.f21600c.setValue(this, f21597g[2], abstractC6803f0);
    }
}
