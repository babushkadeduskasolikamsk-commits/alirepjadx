package qa0;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.Grouping;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.reflect.KClass;
import kotlin.text.Typography;
import ra0.AbstractC20722a;
import sa0.AbstractC21490d;
import sa0.AbstractC21499m;
import sa0.AbstractC21500n;
import sa0.C21487a;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21829c;
import ta0.InterfaceC21832f;
import ua0.AbstractC22081b;

/* renamed from: qa0.j */
/* loaded from: classes6.dex */
public final class C20425j extends AbstractC22081b {

    /* renamed from: a */
    public final KClass f60136a;

    /* renamed from: b */
    public List f60137b;

    /* renamed from: c */
    public final Lazy f60138c;

    /* renamed from: d */
    public final Map f60139d;

    /* renamed from: e */
    public final Map f60140e;

    /* renamed from: qa0.j$a */
    public static final class a implements Grouping {

        /* renamed from: a */
        public final /* synthetic */ Iterable f60141a;

        public a(Iterable iterable) {
            this.f60141a = iterable;
        }

        @Override // kotlin.collections.Grouping
        public Object keyOf(Object obj) {
            return ((InterfaceC20417b) ((Map.Entry) obj).getValue()).getDescriptor().mo68986h();
        }

        @Override // kotlin.collections.Grouping
        public Iterator sourceIterator() {
            return this.f60141a.iterator();
        }
    }

    public C20425j(final String serialName, KClass baseClass, KClass[] subclasses, InterfaceC20417b[] subclassSerializers) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        Intrinsics.checkNotNullParameter(baseClass, "baseClass");
        Intrinsics.checkNotNullParameter(subclasses, "subclasses");
        Intrinsics.checkNotNullParameter(subclassSerializers, "subclassSerializers");
        this.f60136a = baseClass;
        this.f60137b = CollectionsKt.emptyList();
        this.f60138c = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: qa0.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C20425j.m65352i(serialName, this);
            }
        });
        if (subclasses.length != subclassSerializers.length) {
            throw new IllegalArgumentException("All subclasses of sealed class " + mo59928e().getSimpleName() + " should be marked @Serializable");
        }
        Map map = MapsKt.toMap(ArraysKt.zip(subclasses, subclassSerializers));
        this.f60139d = map;
        a aVar = new a(map.entrySet());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator itSourceIterator = aVar.sourceIterator();
        while (itSourceIterator.hasNext()) {
            Object next = itSourceIterator.next();
            Object objKeyOf = aVar.keyOf(next);
            Object obj = linkedHashMap.get(objKeyOf);
            if (obj == null) {
                linkedHashMap.containsKey(objKeyOf);
            }
            Map.Entry entry = (Map.Entry) next;
            Map.Entry entry2 = (Map.Entry) obj;
            String str = (String) objKeyOf;
            if (entry2 != null) {
                throw new IllegalStateException(("Multiple sealed subclasses of '" + mo59928e() + "' have the same serial name '" + str + "': '" + entry2.getKey() + "', '" + entry.getKey() + '\'').toString());
            }
            linkedHashMap.put(objKeyOf, entry);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap.size()));
        for (Map.Entry entry3 : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry3.getKey(), (InterfaceC20417b) ((Map.Entry) entry3.getValue()).getValue());
        }
        this.f60140e = linkedHashMap2;
    }

    /* renamed from: i */
    public static final InterfaceC21492f m65352i(String str, final C20425j c20425j) {
        return AbstractC21499m.m69007g(str, AbstractC21490d.b.f63725a, new InterfaceC21492f[0], new Function1() { // from class: qa0.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C20425j.m65353j(this.f60134a, (C21487a) obj);
            }
        });
    }

    /* renamed from: j */
    public static final Unit m65353j(final C20425j c20425j, C21487a buildSerialDescriptor) {
        Intrinsics.checkNotNullParameter(buildSerialDescriptor, "$this$buildSerialDescriptor");
        C21487a.m68968b(buildSerialDescriptor, "type", AbstractC20722a.m66287I(StringCompanionObject.INSTANCE).getDescriptor(), null, false, 12, null);
        C21487a.m68968b(buildSerialDescriptor, "value", AbstractC21499m.m69007g("kotlinx.serialization.Sealed<" + c20425j.mo59928e().getSimpleName() + Typography.greater, AbstractC21500n.a.f63755a, new InterfaceC21492f[0], new Function1() { // from class: qa0.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C20425j.m65354k(this.f60135a, (C21487a) obj);
            }
        }), null, false, 12, null);
        buildSerialDescriptor.m68975h(c20425j.f60137b);
        return Unit.INSTANCE;
    }

    /* renamed from: k */
    public static final Unit m65354k(C20425j c20425j, C21487a buildSerialDescriptor) {
        Intrinsics.checkNotNullParameter(buildSerialDescriptor, "$this$buildSerialDescriptor");
        for (Map.Entry entry : c20425j.f60140e.entrySet()) {
            C21487a.m68968b(buildSerialDescriptor, (String) entry.getKey(), ((InterfaceC20417b) entry.getValue()).getDescriptor(), null, false, 12, null);
        }
        return Unit.INSTANCE;
    }

    @Override // ua0.AbstractC22081b
    /* renamed from: c */
    public InterfaceC20416a mo59926c(InterfaceC21829c decoder, String str) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        InterfaceC20417b interfaceC20417b = (InterfaceC20417b) this.f60140e.get(str);
        return interfaceC20417b != null ? interfaceC20417b : super.mo59926c(decoder, str);
    }

    @Override // ua0.AbstractC22081b
    /* renamed from: d */
    public InterfaceC20427l mo59927d(InterfaceC21832f encoder, Object value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC20417b interfaceC20417b = (InterfaceC20417b) this.f60139d.get(Reflection.getOrCreateKotlinClass(value.getClass()));
        InterfaceC20417b interfaceC20417bMo59927d = interfaceC20417b != null ? interfaceC20417b : super.mo59927d(encoder, value);
        if (interfaceC20417bMo59927d != null) {
            return interfaceC20417bMo59927d;
        }
        return null;
    }

    @Override // ua0.AbstractC22081b
    /* renamed from: e */
    public KClass mo59928e() {
        return this.f60136a;
    }

    @Override // qa0.InterfaceC20417b, qa0.InterfaceC20427l, qa0.InterfaceC20416a
    public InterfaceC21492f getDescriptor() {
        return (InterfaceC21492f) this.f60138c.getValue();
    }
}
