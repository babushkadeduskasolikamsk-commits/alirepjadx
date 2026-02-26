package qa0;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.KotlinNothingValueException;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KType;
import kotlinx.serialization.modules.AbstractC18721b;
import kotlinx.serialization.modules.AbstractC18722c;
import ra0.AbstractC20722a;
import ua0.AbstractC22079a2;
import ua0.AbstractC22144n2;
import ua0.AbstractC22195z1;
import ua0.C22078a1;
import ua0.C22088c1;
import ua0.C22101f;
import ua0.C22147o0;
import ua0.C22157q0;

/* renamed from: qa0.v */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC20437v {
    /* renamed from: b */
    public static final InterfaceC20417b m65377b(KClass kClass, List list, Function0 function0) {
        if (Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(Collection.class)) || Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(List.class)) || Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(List.class)) || Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(ArrayList.class))) {
            return new C22101f((InterfaceC20417b) list.get(0));
        }
        if (Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(HashSet.class))) {
            return new C22157q0((InterfaceC20417b) list.get(0));
        }
        if (Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(Set.class)) || Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(Set.class)) || Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(LinkedHashSet.class))) {
            return new C22088c1((InterfaceC20417b) list.get(0));
        }
        if (Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(HashMap.class))) {
            return new C22147o0((InterfaceC20417b) list.get(0), (InterfaceC20417b) list.get(1));
        }
        if (Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(Map.class)) || Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(Map.class)) || Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(LinkedHashMap.class))) {
            return new C22078a1((InterfaceC20417b) list.get(0), (InterfaceC20417b) list.get(1));
        }
        if (Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(Map.Entry.class))) {
            return AbstractC20722a.m66299j((InterfaceC20417b) list.get(0), (InterfaceC20417b) list.get(1));
        }
        if (Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(Pair.class))) {
            return AbstractC20722a.m66302m((InterfaceC20417b) list.get(0), (InterfaceC20417b) list.get(1));
        }
        if (Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(Triple.class))) {
            return AbstractC20722a.m66305p((InterfaceC20417b) list.get(0), (InterfaceC20417b) list.get(1), (InterfaceC20417b) list.get(2));
        }
        if (!AbstractC22195z1.m70711o(kClass)) {
            return null;
        }
        Object objInvoke = function0.invoke();
        Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
        return AbstractC20722a.m66290a((KClass) objInvoke, (InterfaceC20417b) list.get(0));
    }

    /* renamed from: c */
    public static final InterfaceC20417b m65378c(KClass kClass, List list) {
        InterfaceC20417b[] interfaceC20417bArr = (InterfaceC20417b[]) list.toArray(new InterfaceC20417b[0]);
        return AbstractC22195z1.m70700d(kClass, (InterfaceC20417b[]) Arrays.copyOf(interfaceC20417bArr, interfaceC20417bArr.length));
    }

    /* renamed from: d */
    public static final InterfaceC20417b m65379d(InterfaceC20417b interfaceC20417b, boolean z11) {
        if (z11) {
            return AbstractC20722a.m66310u(interfaceC20417b);
        }
        Intrinsics.checkNotNull(interfaceC20417b, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.SerializersKt__SerializersKt.nullable?>");
        return interfaceC20417b;
    }

    /* renamed from: e */
    public static final InterfaceC20417b m65380e(KClass kClass, List serializers, Function0 elementClassifierIfArray) {
        Intrinsics.checkNotNullParameter(kClass, "<this>");
        Intrinsics.checkNotNullParameter(serializers, "serializers");
        Intrinsics.checkNotNullParameter(elementClassifierIfArray, "elementClassifierIfArray");
        InterfaceC20417b interfaceC20417bM65377b = m65377b(kClass, serializers, elementClassifierIfArray);
        return interfaceC20417bM65377b == null ? m65378c(kClass, serializers) : interfaceC20417bM65377b;
    }

    /* renamed from: f */
    public static final InterfaceC20417b m65381f(KType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return AbstractC20435t.m65372c(AbstractC18722c.m60270a(), type);
    }

    /* renamed from: g */
    public static final InterfaceC20417b m65382g(AbstractC18721b abstractC18721b, KType type) {
        Intrinsics.checkNotNullParameter(abstractC18721b, "<this>");
        Intrinsics.checkNotNullParameter(type, "type");
        InterfaceC20417b interfaceC20417bM65383h = m65383h(abstractC18721b, type, true);
        if (interfaceC20417bM65383h != null) {
            return interfaceC20417bM65383h;
        }
        AbstractC22195z1.m70712p(AbstractC22079a2.m70431c(type));
        throw new KotlinNothingValueException();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0045  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final qa0.InterfaceC20417b m65383h(kotlinx.serialization.modules.AbstractC18721b r6, kotlin.reflect.KType r7, boolean r8) {
        /*
            kotlin.reflect.KClass r0 = ua0.AbstractC22079a2.m70431c(r7)
            boolean r1 = r7.isMarkedNullable()
            java.util.List r7 = r7.getArguments()
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 10
            int r3 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r7, r3)
            r2.<init>(r3)
            java.util.Iterator r7 = r7.iterator()
        L1d:
            boolean r3 = r7.hasNext()
            if (r3 == 0) goto L31
            java.lang.Object r3 = r7.next()
            kotlin.reflect.KTypeProjection r3 = (kotlin.reflect.KTypeProjection) r3
            kotlin.reflect.KType r3 = ua0.AbstractC22079a2.m70435g(r3)
            r2.add(r3)
            goto L1d
        L31:
            boolean r7 = r2.isEmpty()
            r3 = 2
            r4 = 0
            if (r7 == 0) goto L4c
            boolean r7 = ua0.AbstractC22195z1.m70708l(r0)
            if (r7 == 0) goto L47
            qa0.b r7 = kotlinx.serialization.modules.AbstractC18721b.m60269c(r6, r0, r4, r3, r4)
            if (r7 == 0) goto L47
        L45:
            r7 = r4
            goto L60
        L47:
            qa0.b r7 = qa0.AbstractC20434s.m65368m(r0, r1)
            goto L60
        L4c:
            boolean r7 = r6.mo60266d()
            if (r7 == 0) goto L53
            goto L45
        L53:
            java.lang.Object r7 = qa0.AbstractC20434s.m65369n(r0, r2, r1)
            boolean r5 = kotlin.Result.m74323isFailureimpl(r7)
            if (r5 == 0) goto L5e
            r7 = r4
        L5e:
            qa0.b r7 = (qa0.InterfaceC20417b) r7
        L60:
            if (r7 == 0) goto L63
            return r7
        L63:
            boolean r7 = r2.isEmpty()
            if (r7 == 0) goto L84
            qa0.b r7 = qa0.AbstractC20435t.m65373d(r0)
            if (r7 != 0) goto La9
            qa0.b r7 = kotlinx.serialization.modules.AbstractC18721b.m60269c(r6, r0, r4, r3, r4)
            if (r7 != 0) goto La9
            boolean r6 = ua0.AbstractC22195z1.m70708l(r0)
            if (r6 == 0) goto L82
            qa0.e r6 = new qa0.e
            r6.<init>(r0)
        L80:
            r7 = r6
            goto La9
        L82:
            r7 = r4
            goto La9
        L84:
            java.util.List r7 = qa0.AbstractC20435t.m65375f(r6, r2, r8)
            if (r7 != 0) goto L8b
            return r4
        L8b:
            qa0.u r8 = new qa0.u
            r8.<init>()
            qa0.b r8 = qa0.AbstractC20435t.m65370a(r0, r7, r8)
            if (r8 != 0) goto La8
            qa0.b r7 = r6.mo60265b(r0, r7)
            if (r7 != 0) goto La9
            boolean r6 = ua0.AbstractC22195z1.m70708l(r0)
            if (r6 == 0) goto L82
            qa0.e r6 = new qa0.e
            r6.<init>(r0)
            goto L80
        La8:
            r7 = r8
        La9:
            if (r7 == 0) goto Lb0
            qa0.b r6 = m65379d(r7, r1)
            return r6
        Lb0:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: qa0.AbstractC20437v.m65383h(kotlinx.serialization.modules.b, kotlin.reflect.KType, boolean):qa0.b");
    }

    /* renamed from: i */
    public static final KClassifier m65384i(List list) {
        return ((KType) list.get(0)).getClassifier();
    }

    /* renamed from: j */
    public static final InterfaceC20417b m65385j(KClass kClass) {
        Intrinsics.checkNotNullParameter(kClass, "<this>");
        InterfaceC20417b interfaceC20417bM70698b = AbstractC22195z1.m70698b(kClass);
        return interfaceC20417bM70698b == null ? AbstractC22144n2.m70595b(kClass) : interfaceC20417bM70698b;
    }

    /* renamed from: k */
    public static final InterfaceC20417b m65386k(AbstractC18721b abstractC18721b, KType type) {
        Intrinsics.checkNotNullParameter(abstractC18721b, "<this>");
        Intrinsics.checkNotNullParameter(type, "type");
        return m65383h(abstractC18721b, type, false);
    }

    /* renamed from: l */
    public static final List m65387l(AbstractC18721b abstractC18721b, List typeArguments, boolean z11) {
        Intrinsics.checkNotNullParameter(abstractC18721b, "<this>");
        Intrinsics.checkNotNullParameter(typeArguments, "typeArguments");
        if (z11) {
            List list = typeArguments;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(AbstractC20435t.m65372c(abstractC18721b, (KType) it.next()));
            }
            return arrayList;
        }
        List list2 = typeArguments;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            InterfaceC20417b interfaceC20417bM65374e = AbstractC20435t.m65374e(abstractC18721b, (KType) it2.next());
            if (interfaceC20417bM65374e == null) {
                return null;
            }
            arrayList2.add(interfaceC20417bM65374e);
        }
        return arrayList2;
    }
}
