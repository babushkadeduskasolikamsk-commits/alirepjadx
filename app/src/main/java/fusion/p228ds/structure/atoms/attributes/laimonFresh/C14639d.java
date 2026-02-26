package fusion.p228ds.structure.atoms.attributes.laimonFresh;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.PropertyDelegateProvider;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import p592rx.AbstractC21312c;
import p592rx.C21313d;
import p592rx.C21316g;

/* renamed from: fusion.ds.structure.atoms.attributes.laimonFresh.d */
/* loaded from: classes3.dex */
public final class C14639d extends AbstractC21312c {

    /* renamed from: k */
    public static final /* synthetic */ KProperty[] f43458k = {Reflection.property1(new PropertyReference1Impl(C14639d.class, "color", "getColor()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C14639d.class, "backgroundColor", "getBackgroundColor()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C14639d.class, "strokeWidth", "getStrokeWidth()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C14639d.class, "isStrokeRound", "isStrokeRound()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0))};

    /* renamed from: f */
    public final C21313d f43459f;

    /* renamed from: g */
    public final ReadOnlyProperty f43460g;

    /* renamed from: h */
    public final ReadOnlyProperty f43461h;

    /* renamed from: i */
    public final ReadOnlyProperty f43462i;

    /* renamed from: j */
    public final ReadOnlyProperty f43463j;

    public C14639d(C21313d typeId) {
        Intrinsics.checkNotNullParameter(typeId, "typeId");
        this.f43459f = typeId;
        PropertyDelegateProvider propertyDelegateProviderM68516d = m68516d(0);
        KProperty<?>[] kPropertyArr = f43458k;
        this.f43460g = (ReadOnlyProperty) propertyDelegateProviderM68516d.provideDelegate(this, kPropertyArr[0]);
        this.f43461h = (ReadOnlyProperty) m68516d(1).provideDelegate(this, kPropertyArr[1]);
        this.f43462i = (ReadOnlyProperty) m68516d(2).provideDelegate(this, kPropertyArr[2]);
        this.f43463j = (ReadOnlyProperty) m68516d(3).provideDelegate(this, kPropertyArr[3]);
    }

    @Override // p592rx.AbstractC21312c
    /* renamed from: g */
    public C21313d mo493g() {
        return this.f43459f;
    }

    /* renamed from: j */
    public final C21316g m51585j() {
        return (C21316g) this.f43461h.getValue(this, f43458k[1]);
    }

    /* renamed from: k */
    public final C21316g m51586k() {
        return (C21316g) this.f43460g.getValue(this, f43458k[0]);
    }

    /* renamed from: l */
    public final C21316g m51587l() {
        return (C21316g) this.f43462i.getValue(this, f43458k[2]);
    }

    /* renamed from: m */
    public final C21316g m51588m() {
        return (C21316g) this.f43463j.getValue(this, f43458k[3]);
    }
}
