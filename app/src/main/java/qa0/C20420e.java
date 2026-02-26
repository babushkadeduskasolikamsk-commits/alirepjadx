package qa0;

import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.reflect.KClass;
import kotlin.text.Typography;
import ra0.AbstractC20722a;
import sa0.AbstractC21488b;
import sa0.AbstractC21490d;
import sa0.AbstractC21499m;
import sa0.AbstractC21500n;
import sa0.C21487a;
import sa0.InterfaceC21492f;
import ua0.AbstractC22081b;

/* renamed from: qa0.e */
/* loaded from: classes6.dex */
public final class C20420e extends AbstractC22081b {

    /* renamed from: a */
    public final KClass f60129a;

    /* renamed from: b */
    public List f60130b;

    /* renamed from: c */
    public final Lazy f60131c;

    public C20420e(KClass baseClass) {
        Intrinsics.checkNotNullParameter(baseClass, "baseClass");
        this.f60129a = baseClass;
        this.f60130b = CollectionsKt.emptyList();
        this.f60131c = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: qa0.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C20420e.m65345h(this.f60127a);
            }
        });
    }

    /* renamed from: h */
    public static final InterfaceC21492f m65345h(final C20420e c20420e) {
        return AbstractC21488b.m68979d(AbstractC21499m.m69007g("kotlinx.serialization.Polymorphic", AbstractC21490d.a.f63724a, new InterfaceC21492f[0], new Function1() { // from class: qa0.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C20420e.m65346i(this.f60128a, (C21487a) obj);
            }
        }), c20420e.mo59928e());
    }

    /* renamed from: i */
    public static final Unit m65346i(C20420e c20420e, C21487a buildSerialDescriptor) {
        Intrinsics.checkNotNullParameter(buildSerialDescriptor, "$this$buildSerialDescriptor");
        C21487a.m68968b(buildSerialDescriptor, "type", AbstractC20722a.m66287I(StringCompanionObject.INSTANCE).getDescriptor(), null, false, 12, null);
        C21487a.m68968b(buildSerialDescriptor, "value", AbstractC21499m.m69008h("kotlinx.serialization.Polymorphic<" + c20420e.mo59928e().getSimpleName() + Typography.greater, AbstractC21500n.a.f63755a, new InterfaceC21492f[0], null, 8, null), null, false, 12, null);
        buildSerialDescriptor.m68975h(c20420e.f60130b);
        return Unit.INSTANCE;
    }

    @Override // ua0.AbstractC22081b
    /* renamed from: e */
    public KClass mo59928e() {
        return this.f60129a;
    }

    @Override // qa0.InterfaceC20417b, qa0.InterfaceC20427l, qa0.InterfaceC20416a
    public InterfaceC21492f getDescriptor() {
        return (InterfaceC21492f) this.f60131c.getValue();
    }

    public String toString() {
        return "kotlinx.serialization.PolymorphicSerializer(baseClass: " + mo59928e() + ')';
    }
}
