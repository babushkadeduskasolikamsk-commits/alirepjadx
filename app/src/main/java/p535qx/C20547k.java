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
import p592rx.C21317h;

/* renamed from: qx.k */
/* loaded from: classes.dex */
public final class C20547k extends AbstractC21312c {

    /* renamed from: f */
    public final C21313d f60440f;

    /* renamed from: g */
    public final ReadOnlyProperty f60441g;

    /* renamed from: h */
    public final ReadOnlyProperty f60442h;

    /* renamed from: i */
    public final ReadOnlyProperty f60443i;

    /* renamed from: j */
    public final ReadOnlyProperty f60444j;

    /* renamed from: k */
    public final ReadOnlyProperty f60445k;

    /* renamed from: l */
    public final ReadOnlyProperty f60446l;

    /* renamed from: m */
    public final ReadOnlyProperty f60447m;

    /* renamed from: n */
    public final ReadOnlyProperty f60448n;

    /* renamed from: o */
    public final ReadOnlyProperty f60449o;

    /* renamed from: p */
    public final ReadOnlyProperty f60450p;

    /* renamed from: q */
    public final ReadOnlyProperty f60451q;

    /* renamed from: s */
    public static final /* synthetic */ KProperty[] f60439s = {Reflection.property1(new PropertyReference1Impl(C20547k.class, "spacing", "getSpacing()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20547k.class, "isScrollIndicatorVisible", "isScrollIndicatorVisible()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20547k.class, "scrollToVisibleSubscribeKey", "getScrollToVisibleSubscribeKey()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20547k.class, "onFirstVisibleItemChanged", "getOnFirstVisibleItemChanged()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20547k.class, "onLastVisibleItemChanged", "getOnLastVisibleItemChanged()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20547k.class, "isScrollEnabled", "isScrollEnabled()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20547k.class, "isItemMarginEnabled", "isItemMarginEnabled()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20547k.class, "initScrollPosition", "getInitScrollPosition()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20547k.class, "scrollToItem", "getScrollToItem()Lcom/fusion/identifiers/atoms/base/StateFunctionId;", 0)), Reflection.property1(new PropertyReference1Impl(C20547k.class, "animateScrollToItem", "getAnimateScrollToItem()Lcom/fusion/identifiers/atoms/base/StateFunctionId;", 0)), Reflection.property1(new PropertyReference1Impl(C20547k.class, "getItemCount", "getGetItemCount()Lcom/fusion/identifiers/atoms/base/StateFunctionId;", 0))};

    /* renamed from: r */
    public static final a f60438r = new a(null);

    /* renamed from: qx.k$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C20547k(C21313d typeId) {
        Intrinsics.checkNotNullParameter(typeId, "typeId");
        this.f60440f = typeId;
        PropertyDelegateProvider propertyDelegateProviderM68516d = m68516d(0);
        KProperty<?>[] kPropertyArr = f60439s;
        this.f60441g = (ReadOnlyProperty) propertyDelegateProviderM68516d.provideDelegate(this, kPropertyArr[0]);
        this.f60442h = (ReadOnlyProperty) m68516d(1).provideDelegate(this, kPropertyArr[1]);
        this.f60443i = (ReadOnlyProperty) m68516d(2).provideDelegate(this, kPropertyArr[2]);
        this.f60444j = (ReadOnlyProperty) m68516d(3).provideDelegate(this, kPropertyArr[3]);
        this.f60445k = (ReadOnlyProperty) m68516d(4).provideDelegate(this, kPropertyArr[4]);
        this.f60446l = (ReadOnlyProperty) m68516d(5).provideDelegate(this, kPropertyArr[5]);
        this.f60447m = (ReadOnlyProperty) m68516d(6).provideDelegate(this, kPropertyArr[6]);
        this.f60448n = (ReadOnlyProperty) m68516d(7).provideDelegate(this, kPropertyArr[7]);
        this.f60449o = (ReadOnlyProperty) m68518h(0L).provideDelegate(this, kPropertyArr[8]);
        this.f60450p = (ReadOnlyProperty) m68518h(1L).provideDelegate(this, kPropertyArr[9]);
        this.f60451q = (ReadOnlyProperty) m68518h(2L).provideDelegate(this, kPropertyArr[10]);
    }

    @Override // p592rx.AbstractC21312c
    /* renamed from: g */
    public C21313d mo493g() {
        return this.f60440f;
    }

    /* renamed from: j */
    public final C21317h m65659j() {
        return (C21317h) this.f60450p.getValue(this, f60439s[9]);
    }

    /* renamed from: k */
    public final C21317h m65660k() {
        return (C21317h) this.f60451q.getValue(this, f60439s[10]);
    }

    /* renamed from: l */
    public final C21316g m65661l() {
        return (C21316g) this.f60448n.getValue(this, f60439s[7]);
    }

    /* renamed from: m */
    public final C21316g m65662m() {
        return (C21316g) this.f60444j.getValue(this, f60439s[3]);
    }

    /* renamed from: n */
    public final C21316g m65663n() {
        return (C21316g) this.f60445k.getValue(this, f60439s[4]);
    }

    /* renamed from: o */
    public final C21317h m65664o() {
        return (C21317h) this.f60449o.getValue(this, f60439s[8]);
    }

    /* renamed from: p */
    public final C21316g m65665p() {
        return (C21316g) this.f60443i.getValue(this, f60439s[2]);
    }

    /* renamed from: q */
    public final C21316g m65666q() {
        return (C21316g) this.f60441g.getValue(this, f60439s[0]);
    }

    /* renamed from: r */
    public final C21316g m65667r() {
        return (C21316g) this.f60447m.getValue(this, f60439s[6]);
    }

    /* renamed from: s */
    public final C21316g m65668s() {
        return (C21316g) this.f60446l.getValue(this, f60439s[5]);
    }

    /* renamed from: t */
    public final C21316g m65669t() {
        return (C21316g) this.f60442h.getValue(this, f60439s[1]);
    }
}
