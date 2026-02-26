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

/* renamed from: q90.b */
/* loaded from: classes3.dex */
public final class C20404b extends AbstractC21312c {

    /* renamed from: i */
    public static final /* synthetic */ KProperty[] f60079i = {Reflection.property1(new PropertyReference1Impl(C20404b.class, "attr1", "getAttr1()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20404b.class, "attr2", "getAttr2()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0))};

    /* renamed from: f */
    public final C21313d f60080f;

    /* renamed from: g */
    public final ReadOnlyProperty f60081g;

    /* renamed from: h */
    public final ReadOnlyProperty f60082h;

    public C20404b(C21313d typeId) {
        Intrinsics.checkNotNullParameter(typeId, "typeId");
        this.f60080f = typeId;
        PropertyDelegateProvider propertyDelegateProviderM68516d = m68516d(0);
        KProperty<?>[] kPropertyArr = f60079i;
        this.f60081g = (ReadOnlyProperty) propertyDelegateProviderM68516d.provideDelegate(this, kPropertyArr[0]);
        this.f60082h = (ReadOnlyProperty) m68516d(1).provideDelegate(this, kPropertyArr[1]);
    }

    @Override // p592rx.AbstractC21312c
    /* renamed from: g */
    public C21313d mo493g() {
        return this.f60080f;
    }

    /* renamed from: j */
    public final C21316g m65316j() {
        return (C21316g) this.f60081g.getValue(this, f60079i[0]);
    }

    /* renamed from: k */
    public final C21316g m65317k() {
        return (C21316g) this.f60082h.getValue(this, f60079i[1]);
    }
}
