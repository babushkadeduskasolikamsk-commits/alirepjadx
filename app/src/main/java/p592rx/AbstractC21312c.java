package p592rx;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.PropertyDelegateProvider;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: rx.c */
/* loaded from: classes.dex */
public abstract class AbstractC21312c {

    /* renamed from: c */
    public static final b f63253c = new b(null);

    /* renamed from: d */
    public static final Map f63254d = new LinkedHashMap();

    /* renamed from: e */
    public static final Map f63255e = new LinkedHashMap();

    /* renamed from: a */
    public int f63256a;

    /* renamed from: b */
    public int f63257b;

    /* renamed from: rx.c$a */
    public static final class a implements ReadOnlyProperty {

        /* renamed from: a */
        public final C21316g f63258a;

        public /* synthetic */ a(C21316g c21316g) {
            this.f63258a = c21316g;
        }

        /* renamed from: a */
        public static final /* synthetic */ a m68519a(C21316g c21316g) {
            return new a(c21316g);
        }

        /* renamed from: b */
        public static C21316g m68520b(C21316g id2) {
            Intrinsics.checkNotNullParameter(id2, "id");
            return id2;
        }

        /* renamed from: c */
        public static boolean m68521c(C21316g c21316g, Object obj) {
            return (obj instanceof a) && Intrinsics.areEqual(c21316g, ((a) obj).m68526h());
        }

        /* renamed from: e */
        public static C21316g m68522e(C21316g c21316g, Object obj, KProperty property) {
            Intrinsics.checkNotNullParameter(property, "property");
            return c21316g;
        }

        /* renamed from: f */
        public static int m68523f(C21316g c21316g) {
            return c21316g.hashCode();
        }

        /* renamed from: g */
        public static String m68524g(C21316g c21316g) {
            return "AttributeIdDelegate(id=" + c21316g + ")";
        }

        @Override // kotlin.properties.ReadOnlyProperty
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public C21316g getValue(Object obj, KProperty property) {
            Intrinsics.checkNotNullParameter(property, "property");
            return m68522e(this.f63258a, obj, property);
        }

        public boolean equals(Object obj) {
            return m68521c(this.f63258a, obj);
        }

        /* renamed from: h */
        public final /* synthetic */ C21316g m68526h() {
            return this.f63258a;
        }

        public int hashCode() {
            return m68523f(this.f63258a);
        }

        public String toString() {
            return m68524g(this.f63258a);
        }
    }

    /* renamed from: rx.c$b */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final String m68527a(C21316g id2) {
            Intrinsics.checkNotNullParameter(id2, "id");
            return (String) AbstractC21312c.f63254d.get(id2);
        }

        public b() {
        }
    }

    /* renamed from: rx.c$c */
    public static final class c implements ReadOnlyProperty {

        /* renamed from: a */
        public final C21317h f63259a;

        public /* synthetic */ c(C21317h c21317h) {
            this.f63259a = c21317h;
        }

        /* renamed from: a */
        public static final /* synthetic */ c m68528a(C21317h c21317h) {
            return new c(c21317h);
        }

        /* renamed from: b */
        public static C21317h m68529b(C21317h id2) {
            Intrinsics.checkNotNullParameter(id2, "id");
            return id2;
        }

        /* renamed from: c */
        public static boolean m68530c(C21317h c21317h, Object obj) {
            return (obj instanceof c) && Intrinsics.areEqual(c21317h, ((c) obj).m68535h());
        }

        /* renamed from: e */
        public static C21317h m68531e(C21317h c21317h, Object obj, KProperty property) {
            Intrinsics.checkNotNullParameter(property, "property");
            return c21317h;
        }

        /* renamed from: f */
        public static int m68532f(C21317h c21317h) {
            return c21317h.hashCode();
        }

        /* renamed from: g */
        public static String m68533g(C21317h c21317h) {
            return "StateFunctionIdDelegate(id=" + c21317h + ")";
        }

        @Override // kotlin.properties.ReadOnlyProperty
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public C21317h getValue(Object obj, KProperty property) {
            Intrinsics.checkNotNullParameter(property, "property");
            return m68531e(this.f63259a, obj, property);
        }

        public boolean equals(Object obj) {
            return m68530c(this.f63259a, obj);
        }

        /* renamed from: h */
        public final /* synthetic */ C21317h m68535h() {
            return this.f63259a;
        }

        public int hashCode() {
            return m68532f(this.f63259a);
        }

        public String toString() {
            return m68533g(this.f63259a);
        }
    }

    /* renamed from: e */
    public static final ReadOnlyProperty m68514e(C21316g attributeId, AbstractC21312c this$0, Object obj, KProperty property) {
        Intrinsics.checkNotNullParameter(attributeId, "$attributeId");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(property, "property");
        Map map = f63254d;
        String name = property.getName();
        String str = (String) map.get(attributeId);
        if (str == null || Intrinsics.areEqual(str, name)) {
            map.put(attributeId, name);
            return a.m68519a(a.m68520b(attributeId));
        }
        throw new IllegalArgumentException("Duplicated attribute id: " + this$0.mo493g() + " " + property.getName() + " is replacing " + str);
    }

    /* renamed from: i */
    public static final ReadOnlyProperty m68515i(C21317h stateFunctionId, AbstractC21312c this$0, Object obj, KProperty property) {
        Intrinsics.checkNotNullParameter(stateFunctionId, "$stateFunctionId");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(property, "property");
        Map map = f63255e;
        String name = property.getName();
        String str = (String) map.get(stateFunctionId);
        if (str == null || Intrinsics.areEqual(str, name)) {
            map.put(stateFunctionId, name);
            return c.m68528a(c.m68529b(stateFunctionId));
        }
        throw new IllegalArgumentException("Duplicated state function id: " + this$0.mo493g() + " " + property.getName() + " is replacing " + str);
    }

    /* renamed from: d */
    public final PropertyDelegateProvider m68516d(int i11) {
        final C21316g c21316g = new C21316g(mo493g(), i11);
        this.f63256a++;
        this.f63257b = Math.max(i11, this.f63257b);
        return new PropertyDelegateProvider() { // from class: rx.a
            @Override // kotlin.properties.PropertyDelegateProvider
            public final Object provideDelegate(Object obj, KProperty kProperty) {
                return AbstractC21312c.m68514e(c21316g, this, obj, kProperty);
            }
        };
    }

    /* renamed from: f */
    public final int m68517f() {
        return this.f63257b;
    }

    /* renamed from: g */
    public abstract C21313d mo493g();

    /* renamed from: h */
    public final PropertyDelegateProvider m68518h(long j11) {
        final C21317h c21317h = new C21317h(mo493g(), j11);
        return new PropertyDelegateProvider() { // from class: rx.b
            @Override // kotlin.properties.PropertyDelegateProvider
            public final Object provideDelegate(Object obj, KProperty kProperty) {
                return AbstractC21312c.m68515i(c21317h, this, obj, kProperty);
            }
        };
    }
}
