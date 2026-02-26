package p535qx;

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

/* renamed from: qx.j */
/* loaded from: classes.dex */
public final class C20546j extends AbstractC21312c {

    /* renamed from: f */
    public final C21313d f60429f;

    /* renamed from: g */
    public final ReadOnlyProperty f60430g;

    /* renamed from: h */
    public final ReadOnlyProperty f60431h;

    /* renamed from: i */
    public final ReadOnlyProperty f60432i;

    /* renamed from: j */
    public final ReadOnlyProperty f60433j;

    /* renamed from: k */
    public final ReadOnlyProperty f60434k;

    /* renamed from: l */
    public final ReadOnlyProperty f60435l;

    /* renamed from: m */
    public final ReadOnlyProperty f60436m;

    /* renamed from: n */
    public final ReadOnlyProperty f60437n;

    /* renamed from: p */
    public static final /* synthetic */ KProperty[] f60428p = {Reflection.property1(new PropertyReference1Impl(C20546j.class, "items", "getItems()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20546j.class, "onItemAppear", "getOnItemAppear()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20546j.class, "partType", "getPartType()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20546j.class, "childIds", "getChildIds()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20546j.class, "onItemDisappear", "getOnItemDisappear()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20546j.class, "supportsArrayAddition", "getSupportsArrayAddition()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20546j.class, "itemsOnlyIndex", "getItemsOnlyIndex()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20546j.class, "isSticky", "isSticky()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0))};

    /* renamed from: o */
    public static final a f60427o = new a(null);

    /* renamed from: qx.j$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C20546j(C21313d typeId) {
        Intrinsics.checkNotNullParameter(typeId, "typeId");
        this.f60429f = typeId;
        PropertyDelegateProvider propertyDelegateProviderM68516d = m68516d(0);
        KProperty<?>[] kPropertyArr = f60428p;
        this.f60430g = (ReadOnlyProperty) propertyDelegateProviderM68516d.provideDelegate(this, kPropertyArr[0]);
        this.f60431h = (ReadOnlyProperty) m68516d(1).provideDelegate(this, kPropertyArr[1]);
        this.f60432i = (ReadOnlyProperty) m68516d(2).provideDelegate(this, kPropertyArr[2]);
        this.f60433j = (ReadOnlyProperty) m68516d(3).provideDelegate(this, kPropertyArr[3]);
        this.f60434k = (ReadOnlyProperty) m68516d(4).provideDelegate(this, kPropertyArr[4]);
        this.f60435l = (ReadOnlyProperty) m68516d(5).provideDelegate(this, kPropertyArr[5]);
        this.f60436m = (ReadOnlyProperty) m68516d(6).provideDelegate(this, kPropertyArr[6]);
        this.f60437n = (ReadOnlyProperty) m68516d(7).provideDelegate(this, kPropertyArr[7]);
    }

    @Override // p592rx.AbstractC21312c
    /* renamed from: g */
    public C21313d mo493g() {
        return this.f60429f;
    }

    /* renamed from: j */
    public final C21316g m65651j() {
        return (C21316g) this.f60433j.getValue(this, f60428p[3]);
    }

    /* renamed from: k */
    public final C21316g m65652k() {
        return (C21316g) this.f60430g.getValue(this, f60428p[0]);
    }

    /* renamed from: l */
    public final C21316g m65653l() {
        return (C21316g) this.f60436m.getValue(this, f60428p[6]);
    }

    /* renamed from: m */
    public final C21316g m65654m() {
        return (C21316g) this.f60431h.getValue(this, f60428p[1]);
    }

    /* renamed from: n */
    public final C21316g m65655n() {
        return (C21316g) this.f60434k.getValue(this, f60428p[4]);
    }

    /* renamed from: o */
    public final C21316g m65656o() {
        return (C21316g) this.f60432i.getValue(this, f60428p[2]);
    }

    /* renamed from: p */
    public final C21316g m65657p() {
        return (C21316g) this.f60435l.getValue(this, f60428p[5]);
    }

    /* renamed from: q */
    public final C21316g m65658q() {
        return (C21316g) this.f60437n.getValue(this, f60428p[7]);
    }
}
