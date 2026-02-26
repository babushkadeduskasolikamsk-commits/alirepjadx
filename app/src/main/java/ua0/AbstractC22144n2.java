package ua0;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import qa0.InterfaceC20417b;
import sa0.AbstractC21491e;
import sa0.InterfaceC21492f;

/* renamed from: ua0.n2 */
/* loaded from: classes3.dex */
public abstract class AbstractC22144n2 {

    /* renamed from: a */
    public static final Map f65761a = AbstractC22195z1.m70705i();

    /* renamed from: a */
    public static final InterfaceC21492f m70594a(String serialName, AbstractC21491e kind) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        Intrinsics.checkNotNullParameter(kind, "kind");
        m70596c(serialName);
        return new C22139m2(serialName, kind);
    }

    /* renamed from: b */
    public static final InterfaceC20417b m70595b(KClass kClass) {
        Intrinsics.checkNotNullParameter(kClass, "<this>");
        return (InterfaceC20417b) f65761a.get(kClass);
    }

    /* renamed from: c */
    public static final void m70596c(String str) {
        for (InterfaceC20417b interfaceC20417b : f65761a.values()) {
            if (Intrinsics.areEqual(str, interfaceC20417b.getDescriptor().mo68986h())) {
                throw new IllegalArgumentException(StringsKt.trimIndent("\n                The name of serial descriptor should uniquely identify associated serializer.\n                For serial name " + str + " there already exists " + Reflection.getOrCreateKotlinClass(interfaceC20417b.getClass()).getSimpleName() + ".\n                Please refer to SerialDescriptor documentation for additional information.\n            "));
            }
        }
    }
}
