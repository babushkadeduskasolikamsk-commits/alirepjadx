package q90;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.PropertyDelegateProvider;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import p592rx.AbstractC21312c;
import p592rx.C21313d;
import p592rx.C21316g;

/* renamed from: q90.d */
/* loaded from: classes3.dex */
public final class C20406d extends AbstractC21312c {

    /* renamed from: m */
    public static final /* synthetic */ KProperty[] f60088m = {Reflection.property1(new PropertyReference1Impl(C20406d.class, "tabsStickyOffset", "getTabsStickyOffset()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20406d.class, "onFirstVisibleItemChanged", "getOnFirstVisibleItemChanged()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20406d.class, "onRefresh", "getOnRefresh()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20406d.class, "isRefreshing", "isRefreshing()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20406d.class, "isPullToRefreshEnabled", "isPullToRefreshEnabled()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20406d.class, "onLastVisibleItemChanged", "getOnLastVisibleItemChanged()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0))};

    /* renamed from: f */
    public final C21313d f60089f;

    /* renamed from: g */
    public final ReadOnlyProperty f60090g;

    /* renamed from: h */
    public final ReadOnlyProperty f60091h;

    /* renamed from: i */
    public final ReadOnlyProperty f60092i;

    /* renamed from: j */
    public final ReadOnlyProperty f60093j;

    /* renamed from: k */
    public final ReadOnlyProperty f60094k;

    /* renamed from: l */
    public final ReadOnlyProperty f60095l;

    public C20406d(C21313d typeId) {
        Intrinsics.checkNotNullParameter(typeId, "typeId");
        this.f60089f = typeId;
        PropertyDelegateProvider propertyDelegateProviderM68516d = m68516d(0);
        KProperty<?>[] kPropertyArr = f60088m;
        this.f60090g = (ReadOnlyProperty) propertyDelegateProviderM68516d.provideDelegate(this, kPropertyArr[0]);
        this.f60091h = (ReadOnlyProperty) m68516d(1).provideDelegate(this, kPropertyArr[1]);
        this.f60092i = (ReadOnlyProperty) m68516d(2).provideDelegate(this, kPropertyArr[2]);
        this.f60093j = (ReadOnlyProperty) m68516d(3).provideDelegate(this, kPropertyArr[3]);
        this.f60094k = (ReadOnlyProperty) m68516d(4).provideDelegate(this, kPropertyArr[4]);
        this.f60095l = (ReadOnlyProperty) m68516d(5).provideDelegate(this, kPropertyArr[5]);
    }

    @Override // p592rx.AbstractC21312c
    /* renamed from: g */
    public C21313d mo493g() {
        return this.f60089f;
    }

    /* renamed from: j */
    public final C21316g m65320j() {
        return (C21316g) this.f60091h.getValue(this, f60088m[1]);
    }

    /* renamed from: k */
    public final C21316g m65321k() {
        return (C21316g) this.f60095l.getValue(this, f60088m[5]);
    }

    /* renamed from: l */
    public final C21316g m65322l() {
        return (C21316g) this.f60092i.getValue(this, f60088m[2]);
    }

    /* renamed from: m */
    public final C21316g m65323m() {
        return (C21316g) this.f60090g.getValue(this, f60088m[0]);
    }

    /* renamed from: n */
    public final C21316g m65324n() {
        return (C21316g) this.f60094k.getValue(this, f60088m[4]);
    }

    /* renamed from: o */
    public final C21316g m65325o() {
        return (C21316g) this.f60093j.getValue(this, f60088m[3]);
    }
}
