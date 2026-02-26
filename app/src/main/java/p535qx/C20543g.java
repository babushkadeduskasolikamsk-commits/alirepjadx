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

/* renamed from: qx.g */
/* loaded from: classes.dex */
public final class C20543g extends AbstractC21312c {

    /* renamed from: k */
    public static final /* synthetic */ KProperty[] f60403k = {Reflection.property1(new PropertyReference1Impl(C20543g.class, "forEach", "getForEach()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20543g.class, "isLoading", "isLoading()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20543g.class, "isBlurred", "isBlurred()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20543g.class, "forEachIndexOnly", "getForEachIndexOnly()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0))};

    /* renamed from: f */
    public final C21313d f60404f;

    /* renamed from: g */
    public final ReadOnlyProperty f60405g;

    /* renamed from: h */
    public final ReadOnlyProperty f60406h;

    /* renamed from: i */
    public final ReadOnlyProperty f60407i;

    /* renamed from: j */
    public final ReadOnlyProperty f60408j;

    public C20543g(C21313d typeId) {
        Intrinsics.checkNotNullParameter(typeId, "typeId");
        this.f60404f = typeId;
        PropertyDelegateProvider propertyDelegateProviderM68516d = m68516d(0);
        KProperty<?>[] kPropertyArr = f60403k;
        this.f60405g = (ReadOnlyProperty) propertyDelegateProviderM68516d.provideDelegate(this, kPropertyArr[0]);
        this.f60406h = (ReadOnlyProperty) m68516d(1).provideDelegate(this, kPropertyArr[1]);
        this.f60407i = (ReadOnlyProperty) m68516d(2).provideDelegate(this, kPropertyArr[2]);
        this.f60408j = (ReadOnlyProperty) m68516d(3).provideDelegate(this, kPropertyArr[3]);
    }

    @Override // p592rx.AbstractC21312c
    /* renamed from: g */
    public C21313d mo493g() {
        return this.f60404f;
    }

    /* renamed from: j */
    public final C21316g m65638j() {
        return (C21316g) this.f60405g.getValue(this, f60403k[0]);
    }

    /* renamed from: k */
    public final C21316g m65639k() {
        return (C21316g) this.f60408j.getValue(this, f60403k[3]);
    }

    /* renamed from: l */
    public final C21316g m65640l() {
        return (C21316g) this.f60407i.getValue(this, f60403k[2]);
    }

    /* renamed from: m */
    public final C21316g m65641m() {
        return (C21316g) this.f60406h.getValue(this, f60403k[1]);
    }
}
