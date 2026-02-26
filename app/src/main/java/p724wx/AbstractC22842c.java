package p724wx;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.PropertyDelegateProvider;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: wx.c */
/* loaded from: classes.dex */
public abstract class AbstractC22842c {

    /* renamed from: b */
    public static final a f67762b = new a(null);

    /* renamed from: c */
    public static final Map f67763c = new LinkedHashMap();

    /* renamed from: a */
    public final byte f67764a;

    /* renamed from: wx.c$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: wx.c$b */
    public static final class b implements ReadOnlyProperty {

        /* renamed from: a */
        public final C22840a f67765a;

        public /* synthetic */ b(C22840a c22840a) {
            this.f67765a = c22840a;
        }

        /* renamed from: a */
        public static final /* synthetic */ b m72472a(C22840a c22840a) {
            return new b(c22840a);
        }

        /* renamed from: b */
        public static C22840a m72473b(C22840a id2) {
            Intrinsics.checkNotNullParameter(id2, "id");
            return id2;
        }

        /* renamed from: c */
        public static boolean m72474c(C22840a c22840a, Object obj) {
            return (obj instanceof b) && Intrinsics.areEqual(c22840a, ((b) obj).m72479h());
        }

        /* renamed from: e */
        public static C22840a m72475e(C22840a c22840a, Object obj, KProperty property) {
            Intrinsics.checkNotNullParameter(property, "property");
            return c22840a;
        }

        /* renamed from: f */
        public static int m72476f(C22840a c22840a) {
            return c22840a.hashCode();
        }

        /* renamed from: g */
        public static String m72477g(C22840a c22840a) {
            return "IdDelegate(id=" + c22840a + ")";
        }

        @Override // kotlin.properties.ReadOnlyProperty
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public C22840a getValue(Object obj, KProperty property) {
            Intrinsics.checkNotNullParameter(property, "property");
            return m72475e(this.f67765a, obj, property);
        }

        public boolean equals(Object obj) {
            return m72474c(this.f67765a, obj);
        }

        /* renamed from: h */
        public final /* synthetic */ C22840a m72479h() {
            return this.f67765a;
        }

        public int hashCode() {
            return m72476f(this.f67765a);
        }

        public String toString() {
            return m72477g(this.f67765a);
        }
    }

    public /* synthetic */ AbstractC22842c(byte b11, DefaultConstructorMarker defaultConstructorMarker) {
        this(b11);
    }

    /* renamed from: c */
    public static final ReadOnlyProperty m72470c(C22840a functionId, Object obj, KProperty property) {
        Intrinsics.checkNotNullParameter(functionId, "$functionId");
        Intrinsics.checkNotNullParameter(property, "property");
        Map map = f67763c;
        String name = property.getName();
        String str = (String) map.get(functionId);
        if (str == null || Intrinsics.areEqual(str, name)) {
            map.put(functionId, name);
            return b.m72472a(b.m72473b(functionId));
        }
        throw new IllegalArgumentException("Duplicated attribute id: " + functionId + " " + property.getName() + " is replacing " + str);
    }

    /* renamed from: b */
    public final PropertyDelegateProvider m72471b(int i11) {
        final C22840a c22840a = new C22840a(this.f67764a, i11, null);
        return new PropertyDelegateProvider() { // from class: wx.b
            @Override // kotlin.properties.PropertyDelegateProvider
            public final Object provideDelegate(Object obj, KProperty kProperty) {
                return AbstractC22842c.m72470c(c22840a, obj, kProperty);
            }
        };
    }

    public AbstractC22842c(byte b11) {
        this.f67764a = b11;
    }
}
