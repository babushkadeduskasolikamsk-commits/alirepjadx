package kotlinx.serialization.modules;

import android.support.v4.media.AbstractC0272a;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.reflect.KClass;
import qa0.InterfaceC20416a;
import qa0.InterfaceC20417b;
import qa0.InterfaceC20427l;

/* renamed from: kotlinx.serialization.modules.a */
/* loaded from: classes3.dex */
public final class C18720a extends AbstractC18721b {

    /* renamed from: a */
    public final Map f54275a;

    /* renamed from: b */
    public final Map f54276b;

    /* renamed from: c */
    public final Map f54277c;

    /* renamed from: d */
    public final Map f54278d;

    /* renamed from: e */
    public final Map f54279e;

    /* renamed from: f */
    public final boolean f54280f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18720a(Map class2ContextualFactory, Map polyBase2Serializers, Map polyBase2DefaultSerializerProvider, Map polyBase2NamedSerializers, Map polyBase2DefaultDeserializerProvider, boolean z11) {
        super(null);
        Intrinsics.checkNotNullParameter(class2ContextualFactory, "class2ContextualFactory");
        Intrinsics.checkNotNullParameter(polyBase2Serializers, "polyBase2Serializers");
        Intrinsics.checkNotNullParameter(polyBase2DefaultSerializerProvider, "polyBase2DefaultSerializerProvider");
        Intrinsics.checkNotNullParameter(polyBase2NamedSerializers, "polyBase2NamedSerializers");
        Intrinsics.checkNotNullParameter(polyBase2DefaultDeserializerProvider, "polyBase2DefaultDeserializerProvider");
        this.f54275a = class2ContextualFactory;
        this.f54276b = polyBase2Serializers;
        this.f54277c = polyBase2DefaultSerializerProvider;
        this.f54278d = polyBase2NamedSerializers;
        this.f54279e = polyBase2DefaultDeserializerProvider;
        this.f54280f = z11;
    }

    @Override // kotlinx.serialization.modules.AbstractC18721b
    /* renamed from: a */
    public void mo60264a(InterfaceC18723d collector) {
        Intrinsics.checkNotNullParameter(collector, "collector");
        Iterator it = this.f54275a.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            AbstractC0272a.m854a(entry.getValue());
            throw new NoWhenBranchMatchedException();
        }
        for (Map.Entry entry2 : this.f54276b.entrySet()) {
            KClass kClass = (KClass) entry2.getKey();
            for (Map.Entry entry3 : ((Map) entry2.getValue()).entrySet()) {
                KClass kClass2 = (KClass) entry3.getKey();
                InterfaceC20417b interfaceC20417b = (InterfaceC20417b) entry3.getValue();
                Intrinsics.checkNotNull(kClass, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
                Intrinsics.checkNotNull(kClass2, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
                Intrinsics.checkNotNull(interfaceC20417b, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
                collector.mo60194c(kClass, kClass2, interfaceC20417b);
            }
        }
        for (Map.Entry entry4 : this.f54277c.entrySet()) {
            KClass kClass3 = (KClass) entry4.getKey();
            Function1 function1 = (Function1) entry4.getValue();
            Intrinsics.checkNotNull(kClass3, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
            Intrinsics.checkNotNull(function1, "null cannot be cast to non-null type kotlin.Function1<@[ParameterName(name = \"value\")] kotlin.Any, kotlinx.serialization.SerializationStrategy<kotlin.Any>?>");
            collector.mo60193b(kClass3, (Function1) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function1, 1));
        }
        for (Map.Entry entry5 : this.f54279e.entrySet()) {
            KClass kClass4 = (KClass) entry5.getKey();
            Function1 function12 = (Function1) entry5.getValue();
            Intrinsics.checkNotNull(kClass4, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
            Intrinsics.checkNotNull(function12, "null cannot be cast to non-null type kotlin.Function1<@[ParameterName(name = \"className\")] kotlin.String?, kotlinx.serialization.DeserializationStrategy<kotlin.Any>?>");
            collector.mo60192a(kClass4, (Function1) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function12, 1));
        }
    }

    @Override // kotlinx.serialization.modules.AbstractC18721b
    /* renamed from: b */
    public InterfaceC20417b mo60265b(KClass kClass, List typeArgumentsSerializers) {
        Intrinsics.checkNotNullParameter(kClass, "kClass");
        Intrinsics.checkNotNullParameter(typeArgumentsSerializers, "typeArgumentsSerializers");
        AbstractC0272a.m854a(this.f54275a.get(kClass));
        return null;
    }

    @Override // kotlinx.serialization.modules.AbstractC18721b
    /* renamed from: d */
    public boolean mo60266d() {
        return this.f54280f;
    }

    @Override // kotlinx.serialization.modules.AbstractC18721b
    /* renamed from: e */
    public InterfaceC20416a mo60267e(KClass baseClass, String str) {
        Intrinsics.checkNotNullParameter(baseClass, "baseClass");
        Map map = (Map) this.f54278d.get(baseClass);
        InterfaceC20417b interfaceC20417b = map != null ? (InterfaceC20417b) map.get(str) : null;
        if (!(interfaceC20417b instanceof InterfaceC20417b)) {
            interfaceC20417b = null;
        }
        if (interfaceC20417b != null) {
            return interfaceC20417b;
        }
        Object obj = this.f54279e.get(baseClass);
        Function1 function1 = TypeIntrinsics.isFunctionOfArity(obj, 1) ? (Function1) obj : null;
        if (function1 != null) {
            return (InterfaceC20416a) function1.invoke(str);
        }
        return null;
    }

    @Override // kotlinx.serialization.modules.AbstractC18721b
    /* renamed from: f */
    public InterfaceC20427l mo60268f(KClass baseClass, Object value) {
        Intrinsics.checkNotNullParameter(baseClass, "baseClass");
        Intrinsics.checkNotNullParameter(value, "value");
        if (!baseClass.isInstance(value)) {
            return null;
        }
        Map map = (Map) this.f54276b.get(baseClass);
        InterfaceC20417b interfaceC20417b = map != null ? (InterfaceC20417b) map.get(Reflection.getOrCreateKotlinClass(value.getClass())) : null;
        InterfaceC20417b interfaceC20417b2 = interfaceC20417b instanceof InterfaceC20427l ? interfaceC20417b : null;
        if (interfaceC20417b2 != null) {
            return interfaceC20417b2;
        }
        Object obj = this.f54277c.get(baseClass);
        Function1 function1 = TypeIntrinsics.isFunctionOfArity(obj, 1) ? (Function1) obj : null;
        if (function1 != null) {
            return (InterfaceC20427l) function1.invoke(value);
        }
        return null;
    }
}
