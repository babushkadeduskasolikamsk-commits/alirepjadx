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

/* renamed from: aa0.g */
/* loaded from: classes3.dex */
public final class C0163g extends AbstractC21312c {

    /* renamed from: f */
    public final C21313d f395f;

    /* renamed from: g */
    public final ReadOnlyProperty f396g;

    /* renamed from: h */
    public final ReadOnlyProperty f397h;

    /* renamed from: i */
    public final ReadOnlyProperty f398i;

    /* renamed from: j */
    public final ReadOnlyProperty f399j;

    /* renamed from: l */
    public static final /* synthetic */ KProperty[] f394l = {Reflection.property1(new PropertyReference1Impl(C0163g.class, "isSwitched", "isSwitched()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C0163g.class, "statePalettes", "getStatePalettes()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C0163g.class, "thumbColor", "getThumbColor()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C0163g.class, "thumbAsset", "getThumbAsset()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0))};

    /* renamed from: k */
    public static final a f393k = new a(null);

    /* renamed from: aa0.g$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C0163g(C21313d typeId) {
        Intrinsics.checkNotNullParameter(typeId, "typeId");
        this.f395f = typeId;
        PropertyDelegateProvider propertyDelegateProviderM68516d = m68516d(0);
        KProperty<?>[] kPropertyArr = f394l;
        this.f396g = (ReadOnlyProperty) propertyDelegateProviderM68516d.provideDelegate(this, kPropertyArr[0]);
        this.f397h = (ReadOnlyProperty) m68516d(1).provideDelegate(this, kPropertyArr[1]);
        this.f398i = (ReadOnlyProperty) m68516d(2).provideDelegate(this, kPropertyArr[2]);
        this.f399j = (ReadOnlyProperty) m68516d(3).provideDelegate(this, kPropertyArr[3]);
    }

    /* renamed from: o */
    private final String m534o(C21316g c21316g) {
        return c21316g.m68541a() + "-" + c21316g.m68542b();
    }

    @Override // p592rx.AbstractC21312c
    /* renamed from: g */
    public C21313d mo493g() {
        return this.f395f;
    }

    /* renamed from: j */
    public final C21316g m535j() {
        return (C21316g) this.f397h.getValue(this, f394l[1]);
    }

    /* renamed from: k */
    public final C21316g m536k() {
        return (C21316g) this.f399j.getValue(this, f394l[3]);
    }

    /* renamed from: l */
    public final C21316g m537l() {
        return (C21316g) this.f398i.getValue(this, f394l[2]);
    }

    /* renamed from: m */
    public final C21316g m538m() {
        return (C21316g) this.f396g.getValue(this, f394l[0]);
    }

    /* renamed from: n */
    public final String m539n(Object key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return key instanceof C21316g ? m534o((C21316g) key) : key.toString();
    }
}
