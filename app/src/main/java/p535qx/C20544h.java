package p535qx;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.PropertyDelegateProvider;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import p592rx.AbstractC21312c;
import p592rx.C21313d;
import p592rx.C21316g;

/* renamed from: qx.h */
/* loaded from: classes.dex */
public class C20544h extends AbstractC21312c {

    /* renamed from: o */
    public static final /* synthetic */ KProperty[] f60409o = {Reflection.property1(new PropertyReference1Impl(C20544h.class, "isPullToRefreshMixerTemplateEnabled", "isPullToRefreshMixerTemplateEnabled()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20544h.class, "onPullToRefreshComplete", "getOnPullToRefreshComplete()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20544h.class, "onPullToRefreshError", "getOnPullToRefreshError()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20544h.class, "estimatedItemHeight", "getEstimatedItemHeight()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20544h.class, "onRefresh", "getOnRefresh()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20544h.class, "isRefreshing", "isRefreshing()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20544h.class, "isPullToRefreshEnabled", "isPullToRefreshEnabled()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20544h.class, "useStickyBehavior", "getUseStickyBehavior()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0))};

    /* renamed from: f */
    public final C21313d f60410f;

    /* renamed from: g */
    public final ReadOnlyProperty f60411g;

    /* renamed from: h */
    public final ReadOnlyProperty f60412h;

    /* renamed from: i */
    public final ReadOnlyProperty f60413i;

    /* renamed from: j */
    public final ReadOnlyProperty f60414j;

    /* renamed from: k */
    public final ReadOnlyProperty f60415k;

    /* renamed from: l */
    public final ReadOnlyProperty f60416l;

    /* renamed from: m */
    public final ReadOnlyProperty f60417m;

    /* renamed from: n */
    public final ReadOnlyProperty f60418n;

    public C20544h(C21313d typeId) {
        Intrinsics.checkNotNullParameter(typeId, "typeId");
        this.f60410f = typeId;
        PropertyDelegateProvider propertyDelegateProviderM68516d = m68516d(0);
        KProperty<?>[] kPropertyArr = f60409o;
        this.f60411g = (ReadOnlyProperty) propertyDelegateProviderM68516d.provideDelegate(this, kPropertyArr[0]);
        this.f60412h = (ReadOnlyProperty) m68516d(1).provideDelegate(this, kPropertyArr[1]);
        this.f60413i = (ReadOnlyProperty) m68516d(2).provideDelegate(this, kPropertyArr[2]);
        this.f60414j = (ReadOnlyProperty) m68516d(3).provideDelegate(this, kPropertyArr[3]);
        this.f60415k = (ReadOnlyProperty) m68516d(4).provideDelegate(this, kPropertyArr[4]);
        this.f60416l = (ReadOnlyProperty) m68516d(5).provideDelegate(this, kPropertyArr[5]);
        this.f60417m = (ReadOnlyProperty) m68516d(6).provideDelegate(this, kPropertyArr[6]);
        this.f60418n = (ReadOnlyProperty) m68516d(7).provideDelegate(this, kPropertyArr[7]);
    }

    @Override // p592rx.AbstractC21312c
    /* renamed from: g */
    public C21313d mo493g() {
        return this.f60410f;
    }

    /* renamed from: j */
    public final C21316g m65642j() {
        return (C21316g) this.f60414j.getValue(this, f60409o[3]);
    }

    /* renamed from: k */
    public final C21316g m65643k() {
        return (C21316g) this.f60415k.getValue(this, f60409o[4]);
    }

    /* renamed from: l */
    public final C21316g m65644l() {
        return (C21316g) this.f60418n.getValue(this, f60409o[7]);
    }

    /* renamed from: m */
    public final C21316g m65645m() {
        return (C21316g) this.f60417m.getValue(this, f60409o[6]);
    }

    /* renamed from: n */
    public final C21316g m65646n() {
        return (C21316g) this.f60416l.getValue(this, f60409o[5]);
    }
}
