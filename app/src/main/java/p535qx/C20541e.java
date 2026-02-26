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

/* renamed from: qx.e */
/* loaded from: classes.dex */
public final class C20541e extends AbstractC21312c {

    /* renamed from: f */
    public final C21313d f60391f;

    /* renamed from: g */
    public final ReadOnlyProperty f60392g;

    /* renamed from: h */
    public final ReadOnlyProperty f60393h;

    /* renamed from: i */
    public final ReadOnlyProperty f60394i;

    /* renamed from: j */
    public final ReadOnlyProperty f60395j;

    /* renamed from: k */
    public final ReadOnlyProperty f60396k;

    /* renamed from: l */
    public final ReadOnlyProperty f60397l;

    /* renamed from: m */
    public final ReadOnlyProperty f60398m;

    /* renamed from: n */
    public final ReadOnlyProperty f60399n;

    /* renamed from: p */
    public static final /* synthetic */ KProperty[] f60390p = {Reflection.property1(new PropertyReference1Impl(C20541e.class, "source", "getSource()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20541e.class, "placeholder", "getPlaceholder()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20541e.class, "tintColor", "getTintColor()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20541e.class, "resizeMode", "getResizeMode()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20541e.class, "animateChanges", "getAnimateChanges()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20541e.class, "placeholderTintColor", "getPlaceholderTintColor()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20541e.class, "errorPlaceholder", "getErrorPlaceholder()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20541e.class, "errorPlaceholderTintColor", "getErrorPlaceholderTintColor()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0))};

    /* renamed from: o */
    public static final a f60389o = new a(null);

    /* renamed from: qx.e$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C20541e(C21313d typeId) {
        Intrinsics.checkNotNullParameter(typeId, "typeId");
        this.f60391f = typeId;
        PropertyDelegateProvider propertyDelegateProviderM68516d = m68516d(0);
        KProperty<?>[] kPropertyArr = f60390p;
        this.f60392g = (ReadOnlyProperty) propertyDelegateProviderM68516d.provideDelegate(this, kPropertyArr[0]);
        this.f60393h = (ReadOnlyProperty) m68516d(1).provideDelegate(this, kPropertyArr[1]);
        this.f60394i = (ReadOnlyProperty) m68516d(2).provideDelegate(this, kPropertyArr[2]);
        this.f60395j = (ReadOnlyProperty) m68516d(3).provideDelegate(this, kPropertyArr[3]);
        this.f60396k = (ReadOnlyProperty) m68516d(4).provideDelegate(this, kPropertyArr[4]);
        this.f60397l = (ReadOnlyProperty) m68516d(5).provideDelegate(this, kPropertyArr[5]);
        this.f60398m = (ReadOnlyProperty) m68516d(6).provideDelegate(this, kPropertyArr[6]);
        this.f60399n = (ReadOnlyProperty) m68516d(7).provideDelegate(this, kPropertyArr[7]);
    }

    @Override // p592rx.AbstractC21312c
    /* renamed from: g */
    public C21313d mo493g() {
        return this.f60391f;
    }

    /* renamed from: j */
    public final C21316g m65629j() {
        return (C21316g) this.f60396k.getValue(this, f60390p[4]);
    }

    /* renamed from: k */
    public final C21316g m65630k() {
        return (C21316g) this.f60398m.getValue(this, f60390p[6]);
    }

    /* renamed from: l */
    public final C21316g m65631l() {
        return (C21316g) this.f60399n.getValue(this, f60390p[7]);
    }

    /* renamed from: m */
    public final C21316g m65632m() {
        return (C21316g) this.f60393h.getValue(this, f60390p[1]);
    }

    /* renamed from: n */
    public final C21316g m65633n() {
        return (C21316g) this.f60397l.getValue(this, f60390p[5]);
    }

    /* renamed from: o */
    public final C21316g m65634o() {
        return (C21316g) this.f60395j.getValue(this, f60390p[3]);
    }

    /* renamed from: p */
    public final C21316g m65635p() {
        return (C21316g) this.f60392g.getValue(this, f60390p[0]);
    }

    /* renamed from: q */
    public final C21316g m65636q() {
        return (C21316g) this.f60394i.getValue(this, f60390p[2]);
    }
}
