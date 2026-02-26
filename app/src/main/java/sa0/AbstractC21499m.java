package sa0;

import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import sa0.AbstractC21501o;
import ua0.AbstractC22144n2;

/* renamed from: sa0.m */
/* loaded from: classes3.dex */
public abstract class AbstractC21499m {
    /* renamed from: c */
    public static final InterfaceC21492f m69003c(String serialName, AbstractC21491e kind) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        Intrinsics.checkNotNullParameter(kind, "kind");
        if (StringsKt.isBlank(serialName)) {
            throw new IllegalArgumentException("Blank serial names are prohibited");
        }
        return AbstractC22144n2.m70594a(serialName, kind);
    }

    /* renamed from: d */
    public static final InterfaceC21492f m69004d(String serialName, InterfaceC21492f[] typeParameters, Function1 builderAction) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        Intrinsics.checkNotNullParameter(typeParameters, "typeParameters");
        Intrinsics.checkNotNullParameter(builderAction, "builderAction");
        if (StringsKt.isBlank(serialName)) {
            throw new IllegalArgumentException("Blank serial names are prohibited");
        }
        C21487a c21487a = new C21487a(serialName);
        builderAction.invoke(c21487a);
        return new C21495i(serialName, AbstractC21501o.a.f63757a, c21487a.m68973f().size(), ArraysKt.toList(typeParameters), c21487a);
    }

    /* renamed from: e */
    public static /* synthetic */ InterfaceC21492f m69005e(String str, InterfaceC21492f[] interfaceC21492fArr, Function1 function1, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            function1 = new Function1() { // from class: sa0.k
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return AbstractC21499m.m69006f((C21487a) obj2);
                }
            };
        }
        return m69004d(str, interfaceC21492fArr, function1);
    }

    /* renamed from: f */
    public static final Unit m69006f(C21487a c21487a) {
        Intrinsics.checkNotNullParameter(c21487a, "<this>");
        return Unit.INSTANCE;
    }

    /* renamed from: g */
    public static final InterfaceC21492f m69007g(String serialName, AbstractC21500n kind, InterfaceC21492f[] typeParameters, Function1 builder) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(typeParameters, "typeParameters");
        Intrinsics.checkNotNullParameter(builder, "builder");
        if (StringsKt.isBlank(serialName)) {
            throw new IllegalArgumentException("Blank serial names are prohibited");
        }
        if (Intrinsics.areEqual(kind, AbstractC21501o.a.f63757a)) {
            throw new IllegalArgumentException("For StructureKind.CLASS please use 'buildClassSerialDescriptor' instead");
        }
        C21487a c21487a = new C21487a(serialName);
        builder.invoke(c21487a);
        return new C21495i(serialName, kind, c21487a.m68973f().size(), ArraysKt.toList(typeParameters), c21487a);
    }

    /* renamed from: h */
    public static /* synthetic */ InterfaceC21492f m69008h(String str, AbstractC21500n abstractC21500n, InterfaceC21492f[] interfaceC21492fArr, Function1 function1, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            function1 = new Function1() { // from class: sa0.l
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return AbstractC21499m.m69009i((C21487a) obj2);
                }
            };
        }
        return m69007g(str, abstractC21500n, interfaceC21492fArr, function1);
    }

    /* renamed from: i */
    public static final Unit m69009i(C21487a c21487a) {
        Intrinsics.checkNotNullParameter(c21487a, "<this>");
        return Unit.INSTANCE;
    }
}
