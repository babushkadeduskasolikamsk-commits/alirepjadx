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

/* renamed from: aa0.h */
/* loaded from: classes3.dex */
public final class C0164h extends AbstractC21312c {

    /* renamed from: f */
    public final C21313d f402f;

    /* renamed from: g */
    public final ReadOnlyProperty f403g;

    /* renamed from: h */
    public final ReadOnlyProperty f404h;

    /* renamed from: i */
    public final ReadOnlyProperty f405i;

    /* renamed from: j */
    public final ReadOnlyProperty f406j;

    /* renamed from: k */
    public final ReadOnlyProperty f407k;

    /* renamed from: l */
    public final ReadOnlyProperty f408l;

    /* renamed from: m */
    public final ReadOnlyProperty f409m;

    /* renamed from: o */
    public static final /* synthetic */ KProperty[] f401o = {Reflection.property1(new PropertyReference1Impl(C0164h.class, "selectedTextConfig", "getSelectedTextConfig()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C0164h.class, "textConfig", "getTextConfig()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C0164h.class, "selectionBorderColor", "getSelectionBorderColor()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C0164h.class, "borderColor", "getBorderColor()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C0164h.class, "items", "getItems()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C0164h.class, "selectedTabIndex", "getSelectedTabIndex()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C0164h.class, "onSelectedTabChange", "getOnSelectedTabChange()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0))};

    /* renamed from: n */
    public static final a f400n = new a(null);

    /* renamed from: aa0.h$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C0164h(C21313d typeId) {
        Intrinsics.checkNotNullParameter(typeId, "typeId");
        this.f402f = typeId;
        PropertyDelegateProvider propertyDelegateProviderM68516d = m68516d(0);
        KProperty<?>[] kPropertyArr = f401o;
        this.f403g = (ReadOnlyProperty) propertyDelegateProviderM68516d.provideDelegate(this, kPropertyArr[0]);
        this.f404h = (ReadOnlyProperty) m68516d(1).provideDelegate(this, kPropertyArr[1]);
        this.f405i = (ReadOnlyProperty) m68516d(2).provideDelegate(this, kPropertyArr[2]);
        this.f406j = (ReadOnlyProperty) m68516d(3).provideDelegate(this, kPropertyArr[3]);
        this.f407k = (ReadOnlyProperty) m68516d(4).provideDelegate(this, kPropertyArr[4]);
        this.f408l = (ReadOnlyProperty) m68516d(5).provideDelegate(this, kPropertyArr[5]);
        this.f409m = (ReadOnlyProperty) m68516d(6).provideDelegate(this, kPropertyArr[6]);
    }

    @Override // p592rx.AbstractC21312c
    /* renamed from: g */
    public C21313d mo493g() {
        return this.f402f;
    }

    /* renamed from: j */
    public final C21316g m540j() {
        return (C21316g) this.f406j.getValue(this, f401o[3]);
    }

    /* renamed from: k */
    public final C21316g m541k() {
        return (C21316g) this.f407k.getValue(this, f401o[4]);
    }

    /* renamed from: l */
    public final C21316g m542l() {
        return (C21316g) this.f409m.getValue(this, f401o[6]);
    }

    /* renamed from: m */
    public final C21316g m543m() {
        return (C21316g) this.f408l.getValue(this, f401o[5]);
    }

    /* renamed from: n */
    public final C21316g m544n() {
        return (C21316g) this.f403g.getValue(this, f401o[0]);
    }

    /* renamed from: o */
    public final C21316g m545o() {
        return (C21316g) this.f405i.getValue(this, f401o[2]);
    }

    /* renamed from: p */
    public final C21316g m546p() {
        return (C21316g) this.f404h.getValue(this, f401o[1]);
    }
}
