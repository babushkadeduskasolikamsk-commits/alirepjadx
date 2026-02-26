package p592rx;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.PropertyDelegateProvider;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: rx.f */
/* loaded from: classes.dex */
public abstract class AbstractC21315f {

    /* renamed from: b */
    public static final a f63264b = new a(null);

    /* renamed from: c */
    public static final Map f63265c = new LinkedHashMap();

    /* renamed from: a */
    public final byte f63266a;

    /* renamed from: rx.f$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: rx.f$b */
    public static final class b implements ReadOnlyProperty {

        /* renamed from: a */
        public final AbstractC21312c f63267a;

        public b(AbstractC21312c structure) {
            Intrinsics.checkNotNullParameter(structure, "structure");
            this.f63267a = structure;
        }

        @Override // kotlin.properties.ReadOnlyProperty
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AbstractC21312c getValue(Object obj, KProperty property) {
            Intrinsics.checkNotNullParameter(property, "property");
            return this.f63267a;
        }
    }

    public /* synthetic */ AbstractC21315f(byte b11, DefaultConstructorMarker defaultConstructorMarker) {
        this(b11);
    }

    /* renamed from: c */
    public static final ReadOnlyProperty m68538c(AbstractC21312c structure, C21313d typeId, Object obj, KProperty property) {
        Intrinsics.checkNotNullParameter(structure, "$structure");
        Intrinsics.checkNotNullParameter(typeId, "$typeId");
        Intrinsics.checkNotNullParameter(property, "property");
        Map map = f63265c;
        C21313d c21313dMo493g = structure.mo493g();
        String name = property.getName();
        String str = (String) map.get(c21313dMo493g);
        if (str == null || Intrinsics.areEqual(str, name)) {
            map.put(c21313dMo493g, name);
            return new b(structure);
        }
        throw new IllegalArgumentException("Duplicated atom id: " + typeId + " " + property.getName() + " is replacing " + str);
    }

    /* renamed from: b */
    public final PropertyDelegateProvider m68539b(int i11, Function1 makeStructure) {
        Intrinsics.checkNotNullParameter(makeStructure, "makeStructure");
        final C21313d c21313d = new C21313d(this.f63266a, i11, null);
        final AbstractC21312c abstractC21312c = (AbstractC21312c) makeStructure.invoke(c21313d);
        return new PropertyDelegateProvider() { // from class: rx.e
            @Override // kotlin.properties.PropertyDelegateProvider
            public final Object provideDelegate(Object obj, KProperty kProperty) {
                return AbstractC21315f.m68538c(abstractC21312c, c21313d, obj, kProperty);
            }
        };
    }

    public AbstractC21315f(byte b11) {
        this.f63266a = b11;
    }
}
