package com.fusion;

import com.fusion.functions.C8686e;
import com.fusion.functions.InterfaceC8685d;
import com.fusion.nodes.attribute.C8812b;
import com.fusion.nodes.attribute.C8819i;
import com.fusion.nodes.standard.AbstractC8853p;
import com.fusion.parser.atom.standard.ViewNodeFactory;
import ea0.C14208h;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.Delegates;
import kotlin.properties.ObservableProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.AbstractC18452o0;
import kotlinx.coroutines.C18527z0;
import kotlinx.coroutines.InterfaceC18448n0;
import kw.C18794d;
import kw.InterfaceC18791a;
import p200ey.InterfaceC14312a;
import p310iw.InterfaceC16873a;
import p536qy.AbstractC20555a;
import py.C20302a;

/* loaded from: classes.dex */
public final class FusionContext implements InterfaceC8680f, InterfaceC8554b {

    /* renamed from: y */
    public static final /* synthetic */ KProperty[] f26526y = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(FusionContext.class, "isRenderingEnabled", "isRenderingEnabled()Z", 0))};

    /* renamed from: a */
    public final C14208h f26527a;

    /* renamed from: b */
    public final C20302a f26528b;

    /* renamed from: c */
    public Function0 f26529c;

    /* renamed from: d */
    public final /* synthetic */ C8555c f26530d;

    /* renamed from: e */
    public final C18794d f26531e;

    /* renamed from: f */
    public final Map f26532f;

    /* renamed from: g */
    public final Map f26533g;

    /* renamed from: h */
    public boolean f26534h;

    /* renamed from: i */
    public boolean f26535i;

    /* renamed from: j */
    public boolean f26536j;

    /* renamed from: k */
    public boolean f26537k;

    /* renamed from: l */
    public final HashSet f26538l;

    /* renamed from: m */
    public int f26539m;

    /* renamed from: n */
    public int f26540n;

    /* renamed from: o */
    public final InterfaceC8685d f26541o;

    /* renamed from: p */
    public final Map f26542p;

    /* renamed from: q */
    public final Map f26543q;

    /* renamed from: r */
    public final List f26544r;

    /* renamed from: s */
    public final ReadWriteProperty f26545s;

    /* renamed from: t */
    public InterfaceC18448n0 f26546t;

    /* renamed from: u */
    public final InterfaceC18448n0 f26547u;

    /* renamed from: v */
    public final List f26548v;

    /* renamed from: w */
    public final C8799n f26549w;

    /* renamed from: x */
    public final FusionContext$updatePoint$1 f26550x;

    @Metadata(m57990d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m57991d2 = {"<anonymous>", "", "invoke"}, m57992k = 3, m57993mv = {1, 9, 0}, m57995xi = 48)
    /* renamed from: com.fusion.FusionContext$1 */
    /* loaded from: classes4.dex */
    final class C85481 extends Lambda implements Function0<Unit> {
        public static final C85481 INSTANCE = new C85481();

        public C85481() {
            super(0);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }
    }

    @Metadata(m57990d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m57991d2 = {"<anonymous>", "", "invoke"}, m57992k = 3, m57993mv = {1, 9, 0}, m57995xi = 48)
    /* renamed from: com.fusion.FusionContext$2 */
    /* loaded from: classes4.dex */
    final class C85492 extends Lambda implements Function0<Unit> {
        public static final C85492 INSTANCE = new C85492();

        public C85492() {
            super(0);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }
    }

    /* renamed from: com.fusion.FusionContext$a */
    public static final class C8551a implements InterfaceC18791a {

        /* renamed from: a */
        public final /* synthetic */ C8812b f26551a;

        /* renamed from: b */
        public final /* synthetic */ C8799n f26552b;

        public C8551a(C8812b c8812b, C8799n c8799n) {
            this.f26551a = c8812b;
            this.f26552b = c8799n;
        }

        @Override // kw.InterfaceC18791a
        /* renamed from: a */
        public void mo32434a() {
            C8819i c8819iM33158b = this.f26551a.m33158b();
            if (c8819iM33158b == null) {
                return;
            }
            this.f26552b.m33056b(c8819iM33158b);
        }
    }

    /* renamed from: com.fusion.FusionContext$b */
    public static final class C8552b extends ObservableProperty {

        /* renamed from: a */
        public final /* synthetic */ FusionContext f26553a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C8552b(Object obj, FusionContext fusionContext) {
            super(obj);
            this.f26553a = fusionContext;
        }

        @Override // kotlin.properties.ObservableProperty
        public void afterChange(KProperty property, Object obj, Object obj2) {
            InterfaceC18448n0 interfaceC18448n0M59180a;
            Intrinsics.checkNotNullParameter(property, "property");
            boolean zBooleanValue = ((Boolean) obj2).booleanValue();
            if (((Boolean) obj).booleanValue() != zBooleanValue) {
                FusionContext fusionContext = this.f26553a;
                if (zBooleanValue) {
                    interfaceC18448n0M59180a = AbstractC18452o0.m59180a(C18527z0.m59438c());
                } else {
                    InterfaceC18448n0 interfaceC18448n0Mo32417h = fusionContext.mo32417h();
                    if (interfaceC18448n0Mo32417h != null) {
                        AbstractC18452o0.m59183d(interfaceC18448n0Mo32417h, new CancellationException("Rendering has been stopped"));
                    }
                    interfaceC18448n0M59180a = null;
                }
                fusionContext.f26546t = interfaceC18448n0M59180a;
            }
        }
    }

    public FusionContext(C14208h logger, C20302a c20302a, Function0 reRender) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(reRender, "reRender");
        this.f26527a = logger;
        this.f26528b = c20302a;
        this.f26529c = reRender;
        this.f26530d = new C8555c(c20302a != null ? c20302a.m64986b() : null);
        this.f26531e = new C18794d();
        this.f26532f = new LinkedHashMap();
        this.f26533g = new LinkedHashMap();
        this.f26538l = new HashSet();
        this.f26541o = new C8686e();
        this.f26542p = new LinkedHashMap();
        this.f26543q = new LinkedHashMap();
        this.f26544r = new ArrayList();
        Delegates delegates = Delegates.INSTANCE;
        this.f26545s = new C8552b(Boolean.FALSE, this);
        this.f26547u = AbstractC18452o0.m59181b();
        this.f26548v = new ArrayList();
        this.f26549w = new C8799n(this);
        this.f26550x = new FusionContext$updatePoint$1(this);
    }

    /* renamed from: A */
    public final AbstractC20555a m32395A() {
        C20302a c20302a = this.f26528b;
        if (c20302a != null) {
            return c20302a.m64990f();
        }
        return null;
    }

    /* renamed from: B */
    public final boolean m32396B() {
        return AbstractC18452o0.m59187h(mo32424p());
    }

    /* renamed from: C */
    public final boolean m32397C() {
        return ((Boolean) this.f26545s.getValue(this, f26526y[0])).booleanValue();
    }

    /* renamed from: D */
    public final boolean m32398D() {
        return mo32421m().m60476d() && m32397C();
    }

    /* renamed from: E */
    public final void m32399E(int i11, Object key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Map map = this.f26533g;
        Integer numValueOf = Integer.valueOf(i11);
        Object linkedHashSet = map.get(numValueOf);
        if (linkedHashSet == null) {
            linkedHashSet = new LinkedHashSet();
            map.put(numValueOf, linkedHashSet);
        }
        ((Set) linkedHashSet).add(key);
    }

    /* renamed from: F */
    public final void m32400F() {
        if (!AbstractC18452o0.m59187h(mo32424p())) {
            throw new IllegalArgumentException("FusionContext is already destroyed");
        }
        this.f26535i = true;
    }

    /* renamed from: G */
    public final boolean m32401G(int i11, Object key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Set set = (Set) this.f26533g.get(Integer.valueOf(i11));
        return set == null || !set.contains(key);
    }

    /* renamed from: H */
    public final ViewNodeFactory m32402H() {
        if (!AbstractC18452o0.m59187h(mo32424p())) {
            throw new IllegalArgumentException("FusionContext is already destroyed");
        }
        AbstractC20555a abstractC20555aM32395A = m32395A();
        ViewNodeFactory viewNodeFactory = abstractC20555aM32395A instanceof ViewNodeFactory ? (ViewNodeFactory) abstractC20555aM32395A : null;
        if (viewNodeFactory == null) {
            return null;
        }
        if (!this.f26534h) {
            this.f26534h = true;
            C14208h.m50247e(getLogger(), "FusionController(" + hashCode() + ").beforeViewCreate: " + mo32416g() + StringUtils.PROCESS_POSTFIX_DELIMITER + mo32415f(), null, null, 6, null);
            viewNodeFactory.m33468p(this);
            if (this.f26535i) {
                this.f26536j = true;
                return viewNodeFactory;
            }
        } else if (!this.f26536j && this.f26535i) {
            this.f26536j = true;
            viewNodeFactory.m33473w(this);
        }
        return viewNodeFactory;
    }

    /* renamed from: I */
    public final void m32403I() {
        if (m32398D()) {
            if (mo32421m().m60477e()) {
                this.f26540n++;
            } else {
                this.f26539m++;
                this.f26529c.invoke();
            }
        }
    }

    /* renamed from: J */
    public final void m32404J() {
        if (this.f26537k) {
            return;
        }
        AbstractC20555a abstractC20555aM32395A = m32395A();
        ViewNodeFactory viewNodeFactory = abstractC20555aM32395A instanceof ViewNodeFactory ? (ViewNodeFactory) abstractC20555aM32395A : null;
        if (viewNodeFactory == null) {
            return;
        }
        viewNodeFactory.m33474x(this);
        this.f26537k = true;
    }

    /* renamed from: K */
    public final void m32405K(Function0 function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.f26529c = function0;
    }

    /* renamed from: L */
    public final void m32406L(boolean z11) {
        this.f26545s.setValue(this, f26526y[0], Boolean.valueOf(z11));
    }

    /* renamed from: M */
    public final void m32407M(int i11) {
        this.f26539m = i11;
    }

    /* renamed from: N */
    public final void m32408N(Object key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (!AbstractC18452o0.m59187h(mo32424p())) {
            throw new IllegalArgumentException("FusionContext is already destroyed");
        }
        this.f26538l.add(key);
        if (m32397C()) {
            return;
        }
        m32406L(true);
        m32403I();
        AbstractC20555a abstractC20555aM32395A = m32395A();
        ViewNodeFactory viewNodeFactory = abstractC20555aM32395A instanceof ViewNodeFactory ? (ViewNodeFactory) abstractC20555aM32395A : null;
        if (viewNodeFactory != null) {
            viewNodeFactory.m33475y(this);
        }
        Iterator it = this.f26544r.iterator();
        while (it.hasNext()) {
            ((InterfaceC8789k) it.next()).mo33006a();
        }
    }

    /* renamed from: O */
    public final void m32409O(Object key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (AbstractC18452o0.m59187h(mo32424p())) {
            this.f26538l.remove(key);
            if (this.f26538l.isEmpty() && m32397C()) {
                m32406L(false);
                Iterator it = CollectionsKt.reversed(this.f26544r).iterator();
                while (it.hasNext()) {
                    ((InterfaceC8789k) it.next()).mo33007b();
                }
                AbstractC20555a abstractC20555aM32395A = m32395A();
                ViewNodeFactory viewNodeFactory = abstractC20555aM32395A instanceof ViewNodeFactory ? (ViewNodeFactory) abstractC20555aM32395A : null;
                if (viewNodeFactory != null) {
                    viewNodeFactory.m33476z(this);
                }
            }
        }
    }

    @Override // com.fusion.InterfaceC8554b
    /* renamed from: a */
    public void mo32410a() {
        this.f26550x.m32438d();
    }

    @Override // com.fusion.InterfaceC8680f
    /* renamed from: b */
    public Object mo32411b(Object key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.f26530d.mo32411b(key);
    }

    @Override // com.fusion.InterfaceC8554b
    /* renamed from: c */
    public C8790l mo32412c() {
        C20302a c20302a = this.f26528b;
        if (c20302a != null) {
            return c20302a.m64991g();
        }
        return null;
    }

    @Override // com.fusion.InterfaceC8680f
    /* renamed from: d */
    public void mo32413d(Object key, Object obj) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(obj, "obj");
        this.f26530d.mo32413d(key, obj);
    }

    @Override // com.fusion.InterfaceC8554b
    /* renamed from: e */
    public InterfaceC18791a mo32414e() {
        C8812b c8812bM60474b = mo32421m().m60474b();
        if (c8812bM60474b == null) {
            return null;
        }
        return new C8551a(c8812bM60474b, this.f26549w);
    }

    @Override // com.fusion.InterfaceC8554b
    /* renamed from: f */
    public String mo32415f() {
        String strM64989e;
        C20302a c20302a = this.f26528b;
        return (c20302a == null || (strM64989e = c20302a.m64989e()) == null) ? "" : strM64989e;
    }

    @Override // com.fusion.InterfaceC8554b
    /* renamed from: g */
    public String mo32416g() {
        String strM64988d;
        C20302a c20302a = this.f26528b;
        return (c20302a == null || (strM64988d = c20302a.m64988d()) == null) ? "" : strM64988d;
    }

    @Override // com.fusion.InterfaceC8554b
    public C14208h getLogger() {
        return this.f26527a;
    }

    @Override // com.fusion.InterfaceC8554b
    /* renamed from: h */
    public InterfaceC18448n0 mo32417h() {
        return this.f26546t;
    }

    @Override // com.fusion.InterfaceC8554b
    /* renamed from: i */
    public InterfaceC14312a mo32418i() {
        return null;
    }

    @Override // com.fusion.InterfaceC8680f
    /* renamed from: k */
    public void mo32419k(Object key, Object obj) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(obj, "obj");
        this.f26530d.mo32419k(key, obj);
    }

    @Override // com.fusion.InterfaceC8554b
    /* renamed from: l */
    public InterfaceC8685d mo32420l() {
        return this.f26541o;
    }

    @Override // com.fusion.InterfaceC8554b
    /* renamed from: m */
    public C18794d mo32421m() {
        return this.f26531e;
    }

    @Override // com.fusion.InterfaceC8554b
    /* renamed from: n */
    public void mo32422n(AbstractC8853p.d key, Function1 function) {
        Unit unit;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(function, "function");
        InterfaceC16873a interfaceC16873a = (InterfaceC16873a) this.f26542p.get(key);
        if (interfaceC16873a != null) {
            function.invoke(interfaceC16873a);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            this.f26543q.put(key, function);
        }
    }

    @Override // com.fusion.InterfaceC8680f
    /* renamed from: o */
    public void mo32423o(Object key, Object obj) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(obj, "obj");
        this.f26530d.mo32423o(key, obj);
    }

    @Override // com.fusion.InterfaceC8554b
    /* renamed from: p */
    public InterfaceC18448n0 mo32424p() {
        return this.f26547u;
    }

    @Override // com.fusion.InterfaceC8554b
    /* renamed from: q */
    public Object mo32425q(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.f26532f.get(key);
    }

    @Override // com.fusion.InterfaceC8680f
    /* renamed from: r */
    public Object mo32426r(Object key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.f26530d.mo32426r(key);
    }

    @Override // com.fusion.InterfaceC8554b
    /* renamed from: s */
    public void mo32427s(Function0 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (m32396B()) {
            this.f26548v.add(callback);
        } else {
            callback.invoke();
        }
    }

    public String toString() {
        return Reflection.getOrCreateKotlinClass(FusionContext.class).getSimpleName() + "(rerenderIndex=" + this.f26539m + ", moleculeName=" + mo32416g() + ", moleculeVersion=" + mo32415f() + ")#" + hashCode();
    }

    /* renamed from: u */
    public final void m32428u(AbstractC8853p.d key, InterfaceC16873a stateController) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(stateController, "stateController");
        this.f26542p.put(key, stateController);
        Function1 function1 = (Function1) this.f26543q.remove(key);
        if (function1 != null) {
            function1.invoke(stateController);
        }
    }

    /* renamed from: v */
    public final void m32429v(InterfaceC8789k listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!AbstractC18452o0.m59187h(mo32424p())) {
            throw new IllegalArgumentException("FusionContext is already destroyed");
        }
        this.f26544r.add(listener);
        if (m32397C()) {
            listener.mo33006a();
        }
    }

    /* renamed from: w */
    public final void m32430w() {
        if (m32397C()) {
            m32406L(false);
            AbstractC20555a abstractC20555aM32395A = m32395A();
            ViewNodeFactory viewNodeFactory = abstractC20555aM32395A instanceof ViewNodeFactory ? (ViewNodeFactory) abstractC20555aM32395A : null;
            if (viewNodeFactory != null) {
                viewNodeFactory.m33476z(this);
            }
        }
        AbstractC18452o0.m59184e(mo32424p(), null, 1, null);
        this.f26549w.m33055a();
        Iterator it = this.f26548v.iterator();
        while (it.hasNext()) {
            ((Function0) it.next()).invoke();
        }
        this.f26548v.clear();
    }

    /* renamed from: x */
    public final InterfaceC16873a m32431x(AbstractC8853p.d key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (InterfaceC16873a) this.f26542p.get(key);
    }

    /* renamed from: y */
    public final Function0 m32432y() {
        return this.f26529c;
    }

    /* renamed from: z */
    public final int m32433z() {
        return this.f26539m;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FusionContext(C14208h logger, C20302a molecule) {
        this(logger, molecule, new Function0<Unit>() { // from class: com.fusion.FusionContext.3
            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }
        });
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(molecule, "molecule");
    }
}
