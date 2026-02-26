package aa0;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.PropertyDelegateProvider;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import p592rx.AbstractC21312c;
import p592rx.C21313d;
import p592rx.C21316g;

/* renamed from: aa0.e */
/* loaded from: classes3.dex */
public final class C0161e extends AbstractC21312c {

    /* renamed from: f */
    public final C21313d f386f;

    /* renamed from: g */
    public final ReadOnlyProperty f387g;

    /* renamed from: h */
    public final ReadOnlyProperty f388h;

    /* renamed from: j */
    public static final /* synthetic */ KProperty[] f385j = {Reflection.property1(new PropertyReference1Impl(C0161e.class, "isChecked", "isChecked()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C0161e.class, "statePalettes", "getStatePalettes()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0))};

    /* renamed from: i */
    public static final a f384i = new a(null);

    /* renamed from: aa0.e$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C0161e(C21313d typeId) {
        Intrinsics.checkNotNullParameter(typeId, "typeId");
        this.f386f = typeId;
        PropertyDelegateProvider propertyDelegateProviderM68516d = m68516d(0);
        KProperty<?>[] kPropertyArr = f385j;
        this.f387g = (ReadOnlyProperty) propertyDelegateProviderM68516d.provideDelegate(this, kPropertyArr[0]);
        this.f388h = (ReadOnlyProperty) m68516d(1).provideDelegate(this, kPropertyArr[1]);
    }

    /* renamed from: m */
    private final String m528m(C21316g c21316g) {
        return c21316g.m68541a() + "-" + c21316g.m68542b();
    }

    @Override // p592rx.AbstractC21312c
    /* renamed from: g */
    public C21313d mo493g() {
        return this.f386f;
    }

    /* renamed from: j */
    public final C21316g m529j() {
        return (C21316g) this.f388h.getValue(this, f385j[1]);
    }

    /* renamed from: k */
    public final C21316g m530k() {
        return (C21316g) this.f387g.getValue(this, f385j[0]);
    }

    /* renamed from: l */
    public final String m531l(Object key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return key instanceof C21316g ? m528m((C21316g) key) : key.toString();
    }
}
