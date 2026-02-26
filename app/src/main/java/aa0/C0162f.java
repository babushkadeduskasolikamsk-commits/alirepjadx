package aa0;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.PropertyDelegateProvider;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import p592rx.AbstractC21312c;
import p592rx.C21313d;
import p592rx.C21316g;

/* renamed from: aa0.f */
/* loaded from: classes3.dex */
public final class C0162f extends AbstractC21312c {

    /* renamed from: i */
    public static final /* synthetic */ KProperty[] f389i = {Reflection.property1(new PropertyReference1Impl(C0162f.class, "shape", "getShape()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C0162f.class, "shimmerColor", "getShimmerColor()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0))};

    /* renamed from: f */
    public final C21313d f390f;

    /* renamed from: g */
    public final ReadOnlyProperty f391g;

    /* renamed from: h */
    public final ReadOnlyProperty f392h;

    public C0162f(C21313d typeId) {
        Intrinsics.checkNotNullParameter(typeId, "typeId");
        this.f390f = typeId;
        PropertyDelegateProvider propertyDelegateProviderM68516d = m68516d(0);
        KProperty<?>[] kPropertyArr = f389i;
        this.f391g = (ReadOnlyProperty) propertyDelegateProviderM68516d.provideDelegate(this, kPropertyArr[0]);
        this.f392h = (ReadOnlyProperty) m68516d(1).provideDelegate(this, kPropertyArr[1]);
    }

    @Override // p592rx.AbstractC21312c
    /* renamed from: g */
    public C21313d mo493g() {
        return this.f390f;
    }

    /* renamed from: j */
    public final C21316g m532j() {
        return (C21316g) this.f391g.getValue(this, f389i[0]);
    }

    /* renamed from: k */
    public final C21316g m533k() {
        return (C21316g) this.f392h.getValue(this, f389i[1]);
    }
}
