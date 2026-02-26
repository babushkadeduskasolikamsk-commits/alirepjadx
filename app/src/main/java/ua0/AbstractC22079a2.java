package ua0;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeParameter;
import kotlin.reflect.KTypeProjection;
import kotlinx.serialization.SerializationException;
import sa0.InterfaceC21492f;

/* renamed from: ua0.a2 */
/* loaded from: classes3.dex */
public abstract class AbstractC22079a2 {

    /* renamed from: a */
    public static final InterfaceC21492f[] f65659a = new InterfaceC21492f[0];

    /* renamed from: a */
    public static final Set m70429a(InterfaceC21492f interfaceC21492f) {
        Intrinsics.checkNotNullParameter(interfaceC21492f, "<this>");
        if (interfaceC21492f instanceof InterfaceC22141n) {
            return ((InterfaceC22141n) interfaceC21492f).mo68995a();
        }
        HashSet hashSet = new HashSet(interfaceC21492f.mo68982d());
        int iMo68982d = interfaceC21492f.mo68982d();
        for (int i11 = 0; i11 < iMo68982d; i11++) {
            hashSet.add(interfaceC21492f.mo68983e(i11));
        }
        return hashSet;
    }

    /* renamed from: b */
    public static final InterfaceC21492f[] m70430b(List list) {
        InterfaceC21492f[] interfaceC21492fArr;
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            list = null;
        }
        return (list == null || (interfaceC21492fArr = (InterfaceC21492f[]) list.toArray(new InterfaceC21492f[0])) == null) ? f65659a : interfaceC21492fArr;
    }

    /* renamed from: c */
    public static final KClass m70431c(KType kType) {
        Intrinsics.checkNotNullParameter(kType, "<this>");
        KClassifier classifier = kType.getClassifier();
        if (classifier instanceof KClass) {
            return (KClass) classifier;
        }
        if (!(classifier instanceof KTypeParameter)) {
            throw new IllegalArgumentException("Only KClass supported as classifier, got " + classifier);
        }
        throw new IllegalArgumentException("Captured type parameter " + classifier + " from generic non-reified function. Such functionality cannot be supported because " + classifier + " is erased, either specify serializer explicitly or make calling function inline with reified " + classifier + '.');
    }

    /* renamed from: d */
    public static final String m70432d(String className) {
        Intrinsics.checkNotNullParameter(className, "className");
        return "Serializer for class '" + className + "' is not found.\nPlease ensure that class is marked as '@Serializable' and that the serialization compiler plugin is applied.\n";
    }

    /* renamed from: e */
    public static final String m70433e(KClass kClass) {
        Intrinsics.checkNotNullParameter(kClass, "<this>");
        String simpleName = kClass.getSimpleName();
        if (simpleName == null) {
            simpleName = "<local class name not available>";
        }
        return m70432d(simpleName);
    }

    /* renamed from: f */
    public static final Void m70434f(KClass kClass) {
        Intrinsics.checkNotNullParameter(kClass, "<this>");
        throw new SerializationException(m70433e(kClass));
    }

    /* renamed from: g */
    public static final KType m70435g(KTypeProjection kTypeProjection) {
        Intrinsics.checkNotNullParameter(kTypeProjection, "<this>");
        KType type = kTypeProjection.getType();
        if (type != null) {
            return type;
        }
        throw new IllegalArgumentException(("Star projections in type arguments are not allowed, but had " + kTypeProjection.getType()).toString());
    }
}
