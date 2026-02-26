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

/* renamed from: qx.p */
/* loaded from: classes.dex */
public final class C20552p extends AbstractC21312c {

    /* renamed from: f */
    public final C21313d f60480f;

    /* renamed from: g */
    public final ReadOnlyProperty f60481g;

    /* renamed from: h */
    public final ReadOnlyProperty f60482h;

    /* renamed from: i */
    public final ReadOnlyProperty f60483i;

    /* renamed from: j */
    public final ReadOnlyProperty f60484j;

    /* renamed from: k */
    public final ReadOnlyProperty f60485k;

    /* renamed from: l */
    public final ReadOnlyProperty f60486l;

    /* renamed from: m */
    public final ReadOnlyProperty f60487m;

    /* renamed from: n */
    public final ReadOnlyProperty f60488n;

    /* renamed from: o */
    public final ReadOnlyProperty f60489o;

    /* renamed from: p */
    public final ReadOnlyProperty f60490p;

    /* renamed from: q */
    public final ReadOnlyProperty f60491q;

    /* renamed from: s */
    public static final /* synthetic */ KProperty[] f60479s = {Reflection.property1(new PropertyReference1Impl(C20552p.class, "text", "getText()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20552p.class, "textConfig", "getTextConfig()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20552p.class, "align", "getAlign()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20552p.class, "overflow", "getOverflow()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20552p.class, "maxLines", "getMaxLines()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20552p.class, "lineHeight", "getLineHeight()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20552p.class, "letterSpacing", "getLetterSpacing()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20552p.class, "onTextOverflowStateChanged", "getOnTextOverflowStateChanged()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20552p.class, "multiplierForChineseBracesSize", "getMultiplierForChineseBracesSize()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20552p.class, "onTextLayoutChanged", "getOnTextLayoutChanged()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20552p.class, "lineHeightStyleTrim", "getLineHeightStyleTrim()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0))};

    /* renamed from: r */
    public static final a f60478r = new a(null);

    /* renamed from: qx.p$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C20552p(C21313d typeId) {
        Intrinsics.checkNotNullParameter(typeId, "typeId");
        this.f60480f = typeId;
        PropertyDelegateProvider propertyDelegateProviderM68516d = m68516d(0);
        KProperty<?>[] kPropertyArr = f60479s;
        this.f60481g = (ReadOnlyProperty) propertyDelegateProviderM68516d.provideDelegate(this, kPropertyArr[0]);
        this.f60482h = (ReadOnlyProperty) m68516d(1).provideDelegate(this, kPropertyArr[1]);
        this.f60483i = (ReadOnlyProperty) m68516d(2).provideDelegate(this, kPropertyArr[2]);
        this.f60484j = (ReadOnlyProperty) m68516d(3).provideDelegate(this, kPropertyArr[3]);
        this.f60485k = (ReadOnlyProperty) m68516d(4).provideDelegate(this, kPropertyArr[4]);
        this.f60486l = (ReadOnlyProperty) m68516d(5).provideDelegate(this, kPropertyArr[5]);
        this.f60487m = (ReadOnlyProperty) m68516d(6).provideDelegate(this, kPropertyArr[6]);
        this.f60488n = (ReadOnlyProperty) m68516d(7).provideDelegate(this, kPropertyArr[7]);
        this.f60489o = (ReadOnlyProperty) m68516d(8).provideDelegate(this, kPropertyArr[8]);
        this.f60490p = (ReadOnlyProperty) m68516d(9).provideDelegate(this, kPropertyArr[9]);
        this.f60491q = (ReadOnlyProperty) m68516d(10).provideDelegate(this, kPropertyArr[10]);
    }

    @Override // p592rx.AbstractC21312c
    /* renamed from: g */
    public C21313d mo493g() {
        return this.f60480f;
    }

    /* renamed from: j */
    public final C21316g m65686j() {
        return (C21316g) this.f60483i.getValue(this, f60479s[2]);
    }

    /* renamed from: k */
    public final C21316g m65687k() {
        return (C21316g) this.f60487m.getValue(this, f60479s[6]);
    }

    /* renamed from: l */
    public final C21316g m65688l() {
        return (C21316g) this.f60486l.getValue(this, f60479s[5]);
    }

    /* renamed from: m */
    public final C21316g m65689m() {
        return (C21316g) this.f60491q.getValue(this, f60479s[10]);
    }

    /* renamed from: n */
    public final C21316g m65690n() {
        return (C21316g) this.f60485k.getValue(this, f60479s[4]);
    }

    /* renamed from: o */
    public final C21316g m65691o() {
        return (C21316g) this.f60489o.getValue(this, f60479s[8]);
    }

    /* renamed from: p */
    public final C21316g m65692p() {
        return (C21316g) this.f60490p.getValue(this, f60479s[9]);
    }

    /* renamed from: q */
    public final C21316g m65693q() {
        return (C21316g) this.f60488n.getValue(this, f60479s[7]);
    }

    /* renamed from: r */
    public final C21316g m65694r() {
        return (C21316g) this.f60484j.getValue(this, f60479s[3]);
    }

    /* renamed from: s */
    public final C21316g m65695s() {
        return (C21316g) this.f60481g.getValue(this, f60479s[0]);
    }

    /* renamed from: t */
    public final C21316g m65696t() {
        return (C21316g) this.f60482h.getValue(this, f60479s[1]);
    }
}
