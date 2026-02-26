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

/* renamed from: qx.d */
/* loaded from: classes.dex */
public final class C20540d extends AbstractC21312c {

    /* renamed from: i */
    public static final /* synthetic */ KProperty[] f60385i = {Reflection.property1(new PropertyReference1Impl(C20540d.class, "partIndex", "getPartIndex()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20540d.class, "useWhen", "getUseWhen()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0))};

    /* renamed from: f */
    public final C21313d f60386f;

    /* renamed from: g */
    public final ReadOnlyProperty f60387g;

    /* renamed from: h */
    public final ReadOnlyProperty f60388h;

    public C20540d(C21313d typeId) {
        Intrinsics.checkNotNullParameter(typeId, "typeId");
        this.f60386f = typeId;
        PropertyDelegateProvider propertyDelegateProviderM68516d = m68516d(0);
        KProperty<?>[] kPropertyArr = f60385i;
        this.f60387g = (ReadOnlyProperty) propertyDelegateProviderM68516d.provideDelegate(this, kPropertyArr[0]);
        this.f60388h = (ReadOnlyProperty) m68516d(1).provideDelegate(this, kPropertyArr[1]);
    }

    @Override // p592rx.AbstractC21312c
    /* renamed from: g */
    public C21313d mo493g() {
        return this.f60386f;
    }

    /* renamed from: j */
    public final C21316g m65627j() {
        return (C21316g) this.f60387g.getValue(this, f60385i[0]);
    }

    /* renamed from: k */
    public final C21316g m65628k() {
        return (C21316g) this.f60388h.getValue(this, f60385i[1]);
    }
}
