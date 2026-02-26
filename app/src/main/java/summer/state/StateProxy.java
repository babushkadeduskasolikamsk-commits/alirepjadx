package summer.state;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.PropertyDelegateProvider;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KMutableProperty0;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.Nullable;
import summer.InterfaceC21634i;

/* loaded from: classes6.dex */
public final class StateProxy implements ReadWriteProperty {

    /* renamed from: a */
    public final KProperty f63995a;

    /* renamed from: b */
    public final Object f63996b;

    /* renamed from: c */
    public final InterfaceC21634i f63997c;

    /* renamed from: d */
    public final Object f63998d;

    /* renamed from: e */
    public final InterfaceC21636a f63999e;

    /* renamed from: f */
    public final InterfaceC21637b f64000f;

    /* renamed from: g */
    public final C21638c f64001g;

    /* renamed from: summer.state.StateProxy$a */
    public static final class C21635a implements PropertyDelegateProvider {

        /* renamed from: a */
        public final Function1 f64002a;

        /* renamed from: b */
        public final Object f64003b;

        /* renamed from: c */
        public final InterfaceC21634i f64004c;

        /* renamed from: d */
        public final Object f64005d;

        /* renamed from: e */
        public final InterfaceC21636a f64006e;

        /* renamed from: f */
        public final InterfaceC21637b f64007f;

        /* renamed from: g */
        public final Function1 f64008g;

        public C21635a(Function1 function1, Object obj, InterfaceC21634i viewStateProvider, Object obj2, InterfaceC21636a interfaceC21636a, InterfaceC21637b strategy, Function1 proxyCreated) {
            Intrinsics.checkNotNullParameter(viewStateProvider, "viewStateProvider");
            Intrinsics.checkNotNullParameter(strategy, "strategy");
            Intrinsics.checkNotNullParameter(proxyCreated, "proxyCreated");
            this.f64002a = function1;
            this.f64003b = obj;
            this.f64004c = viewStateProvider;
            this.f64005d = obj2;
            this.f64006e = interfaceC21636a;
            this.f64007f = strategy;
            this.f64008g = proxyCreated;
        }

        @Override // kotlin.properties.PropertyDelegateProvider
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public StateProxy provideDelegate(Object obj, KProperty property) {
            Intrinsics.checkNotNullParameter(property, "property");
            StateProxy stateProxy = new StateProxy(property, this.f64002a, this.f64003b, this.f64004c, this.f64005d, this.f64006e, this.f64007f);
            this.f64008g.invoke(stateProxy);
            return stateProxy;
        }
    }

    public StateProxy(KProperty proxyProperty, Function1 function1, Object obj, InterfaceC21634i viewStateProvider, Object obj2, InterfaceC21636a interfaceC21636a, InterfaceC21637b strategy) {
        Intrinsics.checkNotNullParameter(proxyProperty, "proxyProperty");
        Intrinsics.checkNotNullParameter(viewStateProvider, "viewStateProvider");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        this.f63995a = proxyProperty;
        this.f63996b = obj;
        this.f63997c = viewStateProvider;
        this.f63998d = obj2;
        this.f63999e = interfaceC21636a;
        this.f64000f = strategy;
        this.f64001g = new C21638c(function1, new Function3<Object, Object, KMutableProperty0<Object>, Unit>() { // from class: summer.state.StateProxy$viewProperty$1
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Object obj3, Object obj4, KMutableProperty0<Object> kMutableProperty0) {
                invoke2(obj3, obj4, kMutableProperty0);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Object obj3, Object obj4, @Nullable KMutableProperty0<Object> kMutableProperty0) {
                InterfaceC21636a interfaceC21636a2 = this.this$0.f63999e;
                if (interfaceC21636a2 != null) {
                    interfaceC21636a2.mo21588a(obj3, this.this$0.f63996b, this.this$0.f63995a, kMutableProperty0, obj4, this.this$0.f63998d, this.this$0.f64000f);
                }
            }
        });
    }

    /* renamed from: f */
    public final void m69364f() {
        this.f64000f.mo57928a(this.f63996b, this.f64001g, this.f63995a, this.f63998d, this.f63997c);
    }

    @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
    public Object getValue(Object obj, KProperty property) {
        Intrinsics.checkNotNullParameter(property, "property");
        return this.f64000f.mo57930c(this.f63996b, this.f64001g, this.f63995a, this.f63998d, this.f63997c);
    }

    @Override // kotlin.properties.ReadWriteProperty
    public void setValue(Object obj, KProperty property, Object obj2) {
        Intrinsics.checkNotNullParameter(property, "property");
        this.f64000f.mo57929b(obj2, this.f63996b, this.f64001g, this.f63995a, this.f63998d, this.f63997c);
        InterfaceC21636a interfaceC21636a = this.f63999e;
        if (interfaceC21636a != null) {
            interfaceC21636a.mo21589b(obj2, this.f63996b, property, this.f63998d, this.f64000f);
        }
    }
}
