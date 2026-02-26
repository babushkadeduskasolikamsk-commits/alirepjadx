package sa0;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlinx.serialization.modules.AbstractC18721b;
import kotlinx.serialization.modules.C18720a;
import qa0.InterfaceC20417b;
import ua0.C22154p2;

/* renamed from: sa0.b */
/* loaded from: classes3.dex */
public abstract class AbstractC21488b {
    /* renamed from: a */
    public static final KClass m68976a(InterfaceC21492f interfaceC21492f) {
        Intrinsics.checkNotNullParameter(interfaceC21492f, "<this>");
        if (interfaceC21492f instanceof C21489c) {
            return ((C21489c) interfaceC21492f).f63722b;
        }
        if (interfaceC21492f instanceof C22154p2) {
            return m68976a(((C22154p2) interfaceC21492f).m70624j());
        }
        return null;
    }

    /* renamed from: b */
    public static final InterfaceC21492f m68977b(AbstractC18721b abstractC18721b, InterfaceC21492f descriptor) {
        InterfaceC20417b interfaceC20417bM60269c;
        Intrinsics.checkNotNullParameter(abstractC18721b, "<this>");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        KClass kClassM68976a = m68976a(descriptor);
        if (kClassM68976a == null || (interfaceC20417bM60269c = AbstractC18721b.m60269c(abstractC18721b, kClassM68976a, null, 2, null)) == null) {
            return null;
        }
        return interfaceC20417bM60269c.getDescriptor();
    }

    /* renamed from: c */
    public static final List m68978c(AbstractC18721b abstractC18721b, InterfaceC21492f descriptor) {
        Intrinsics.checkNotNullParameter(abstractC18721b, "<this>");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        KClass kClassM68976a = m68976a(descriptor);
        if (kClassM68976a == null) {
            return CollectionsKt.emptyList();
        }
        Map map = (Map) ((C18720a) abstractC18721b).f54276b.get(kClassM68976a);
        List listValues = map != null ? map.values() : null;
        if (listValues == null) {
            listValues = CollectionsKt.emptyList();
        }
        Collection collection = listValues;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(collection, 10));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(((InterfaceC20417b) it.next()).getDescriptor());
        }
        return arrayList;
    }

    /* renamed from: d */
    public static final InterfaceC21492f m68979d(InterfaceC21492f interfaceC21492f, KClass context) {
        Intrinsics.checkNotNullParameter(interfaceC21492f, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        return new C21489c(interfaceC21492f, context);
    }
}
