package kotlinx.serialization.json.internal;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlinx.serialization.modules.InterfaceC18723d;
import qa0.InterfaceC20417b;
import sa0.AbstractC21490d;
import sa0.AbstractC21491e;
import sa0.AbstractC21500n;
import sa0.AbstractC21501o;
import sa0.InterfaceC21492f;

/* renamed from: kotlinx.serialization.json.internal.n0 */
/* loaded from: classes3.dex */
public final class C18696n0 implements InterfaceC18723d {

    /* renamed from: a */
    public final boolean f54239a;

    /* renamed from: b */
    public final String f54240b;

    public C18696n0(boolean z11, String discriminator) {
        Intrinsics.checkNotNullParameter(discriminator, "discriminator");
        this.f54239a = z11;
        this.f54240b = discriminator;
    }

    @Override // kotlinx.serialization.modules.InterfaceC18723d
    /* renamed from: a */
    public void mo60192a(KClass baseClass, Function1 defaultDeserializerProvider) {
        Intrinsics.checkNotNullParameter(baseClass, "baseClass");
        Intrinsics.checkNotNullParameter(defaultDeserializerProvider, "defaultDeserializerProvider");
    }

    @Override // kotlinx.serialization.modules.InterfaceC18723d
    /* renamed from: b */
    public void mo60193b(KClass baseClass, Function1 defaultSerializerProvider) {
        Intrinsics.checkNotNullParameter(baseClass, "baseClass");
        Intrinsics.checkNotNullParameter(defaultSerializerProvider, "defaultSerializerProvider");
    }

    @Override // kotlinx.serialization.modules.InterfaceC18723d
    /* renamed from: c */
    public void mo60194c(KClass baseClass, KClass actualClass, InterfaceC20417b actualSerializer) {
        Intrinsics.checkNotNullParameter(baseClass, "baseClass");
        Intrinsics.checkNotNullParameter(actualClass, "actualClass");
        Intrinsics.checkNotNullParameter(actualSerializer, "actualSerializer");
        InterfaceC21492f descriptor = actualSerializer.getDescriptor();
        m60196e(descriptor, actualClass);
        if (this.f54239a) {
            return;
        }
        m60195d(descriptor, actualClass);
    }

    /* renamed from: d */
    public final void m60195d(InterfaceC21492f interfaceC21492f, KClass kClass) {
        int iMo68982d = interfaceC21492f.mo68982d();
        for (int i11 = 0; i11 < iMo68982d; i11++) {
            String strMo68983e = interfaceC21492f.mo68983e(i11);
            if (Intrinsics.areEqual(strMo68983e, this.f54240b)) {
                throw new IllegalArgumentException("Polymorphic serializer for " + kClass + " has property '" + strMo68983e + "' that conflicts with JSON class discriminator. You can either change class discriminator in JsonConfiguration, rename property with @SerialName annotation or fall back to array polymorphism");
            }
        }
    }

    /* renamed from: e */
    public final void m60196e(InterfaceC21492f interfaceC21492f, KClass kClass) {
        AbstractC21500n kind = interfaceC21492f.getKind();
        if ((kind instanceof AbstractC21490d) || Intrinsics.areEqual(kind, AbstractC21500n.a.f63755a)) {
            throw new IllegalArgumentException("Serializer for " + kClass.getSimpleName() + " can't be registered as a subclass for polymorphic serialization because its kind " + kind + " is not concrete. To work with multiple hierarchies, register it as a base class.");
        }
        if (this.f54239a) {
            return;
        }
        if (Intrinsics.areEqual(kind, AbstractC21501o.b.f63758a) || Intrinsics.areEqual(kind, AbstractC21501o.c.f63759a) || (kind instanceof AbstractC21491e) || (kind instanceof AbstractC21500n.b)) {
            throw new IllegalArgumentException("Serializer for " + kClass.getSimpleName() + " of kind " + kind + " cannot be serialized polymorphically with class discriminator.");
        }
    }
}
