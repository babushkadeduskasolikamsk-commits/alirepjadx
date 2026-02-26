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

/* renamed from: aa0.a */
/* loaded from: classes3.dex */
public final class C0157a extends AbstractC21312c {

    /* renamed from: f */
    public final C21313d f343f;

    /* renamed from: g */
    public final ReadOnlyProperty f344g;

    /* renamed from: h */
    public final ReadOnlyProperty f345h;

    /* renamed from: j */
    public static final /* synthetic */ KProperty[] f342j = {Reflection.property1(new PropertyReference1Impl(C0157a.class, "isChecked", "isChecked()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C0157a.class, "statePalettes", "getStatePalettes()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0))};

    /* renamed from: i */
    public static final a f341i = new a(null);

    /* renamed from: aa0.a$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C0157a(C21313d typeId) {
        Intrinsics.checkNotNullParameter(typeId, "typeId");
        this.f343f = typeId;
        PropertyDelegateProvider propertyDelegateProviderM68516d = m68516d(0);
        KProperty<?>[] kPropertyArr = f342j;
        this.f344g = (ReadOnlyProperty) propertyDelegateProviderM68516d.provideDelegate(this, kPropertyArr[0]);
        this.f345h = (ReadOnlyProperty) m68516d(1).provideDelegate(this, kPropertyArr[1]);
    }

    /* renamed from: m */
    private final String m492m(C21316g c21316g) {
        return c21316g.m68541a() + "-" + c21316g.m68542b();
    }

    @Override // p592rx.AbstractC21312c
    /* renamed from: g */
    public C21313d mo493g() {
        return this.f343f;
    }

    /* renamed from: j */
    public final C21316g m494j() {
        return (C21316g) this.f345h.getValue(this, f342j[1]);
    }

    /* renamed from: k */
    public final C21316g m495k() {
        return (C21316g) this.f344g.getValue(this, f342j[0]);
    }

    /* renamed from: l */
    public final String m496l(Object key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return key instanceof C21316g ? m492m((C21316g) key) : key.toString();
    }
}
