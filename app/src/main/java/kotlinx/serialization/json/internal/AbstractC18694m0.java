package kotlinx.serialization.json.internal;

import java.lang.annotation.Annotation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.ClassDiscriminatorMode;
import kotlinx.serialization.json.JsonClassDiscriminator;
import qa0.C20425j;
import qa0.InterfaceC20427l;
import sa0.AbstractC21490d;
import sa0.AbstractC21491e;
import sa0.AbstractC21500n;
import sa0.InterfaceC21492f;
import ua0.AbstractC22182w0;
import va0.AbstractC22443a;

/* renamed from: kotlinx.serialization.json.internal.m0 */
/* loaded from: classes3.dex */
public abstract class AbstractC18694m0 {

    /* renamed from: kotlinx.serialization.json.internal.m0$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f54236a;

        static {
            int[] iArr = new int[ClassDiscriminatorMode.values().length];
            try {
                iArr[ClassDiscriminatorMode.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ClassDiscriminatorMode.POLYMORPHIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ClassDiscriminatorMode.ALL_JSON_OBJECTS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f54236a = iArr;
        }
    }

    /* renamed from: b */
    public static final void m60172b(AbstractC21500n kind) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        if (kind instanceof AbstractC21500n.b) {
            throw new IllegalStateException("Enums cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead");
        }
        if (kind instanceof AbstractC21491e) {
            throw new IllegalStateException("Primitives cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead");
        }
        if (kind instanceof AbstractC21490d) {
            throw new IllegalStateException("Actual serializer for polymorphic cannot be polymorphic itself");
        }
    }

    /* renamed from: c */
    public static final String m60173c(InterfaceC21492f interfaceC21492f, AbstractC22443a json) {
        Intrinsics.checkNotNullParameter(interfaceC21492f, "<this>");
        Intrinsics.checkNotNullParameter(json, "json");
        for (Annotation annotation : interfaceC21492f.getAnnotations()) {
            if (annotation instanceof JsonClassDiscriminator) {
                return ((JsonClassDiscriminator) annotation).discriminator();
            }
        }
        return json.m71659f().m71681e();
    }

    /* renamed from: d */
    public static final void m60174d(InterfaceC20427l interfaceC20427l, InterfaceC20427l interfaceC20427l2, String str) {
        if ((interfaceC20427l instanceof C20425j) && AbstractC22182w0.m70676a(interfaceC20427l2.getDescriptor()).contains(str)) {
            String strMo68986h = ((C20425j) interfaceC20427l).getDescriptor().mo68986h();
            throw new IllegalStateException(("Sealed class '" + interfaceC20427l2.getDescriptor().mo68986h() + "' cannot be serialized as base class '" + strMo68986h + "' because it has property name that conflicts with JSON class discriminator '" + str + "'. You can either change class discriminator in JsonConfiguration, rename property with @SerialName annotation or fall back to array polymorphism").toString());
        }
    }
}
