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

/* renamed from: q90.f */
/* loaded from: classes3.dex */
public final class C20408f extends AbstractC21312c {

    /* renamed from: j */
    public static final /* synthetic */ KProperty[] f60100j = {Reflection.property1(new PropertyReference1Impl(C20408f.class, "scrollableChildId", "getScrollableChildId()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20408f.class, "stickyChildId", "getStickyChildId()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20408f.class, "stickyChildTargetId", "getStickyChildTargetId()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0))};

    /* renamed from: f */
    public final C21313d f60101f;

    /* renamed from: g */
    public final ReadOnlyProperty f60102g;

    /* renamed from: h */
    public final ReadOnlyProperty f60103h;

    /* renamed from: i */
    public final ReadOnlyProperty f60104i;

    public C20408f(C21313d typeId) {
        Intrinsics.checkNotNullParameter(typeId, "typeId");
        this.f60101f = typeId;
        PropertyDelegateProvider propertyDelegateProviderM68516d = m68516d(0);
        KProperty<?>[] kPropertyArr = f60100j;
        this.f60102g = (ReadOnlyProperty) propertyDelegateProviderM68516d.provideDelegate(this, kPropertyArr[0]);
        this.f60103h = (ReadOnlyProperty) m68516d(1).provideDelegate(this, kPropertyArr[1]);
        this.f60104i = (ReadOnlyProperty) m68516d(2).provideDelegate(this, kPropertyArr[2]);
    }

    @Override // p592rx.AbstractC21312c
    /* renamed from: g */
    public C21313d mo493g() {
        return this.f60101f;
    }

    /* renamed from: j */
    public final C21316g m65327j() {
        return (C21316g) this.f60102g.getValue(this, f60100j[0]);
    }

    /* renamed from: k */
    public final C21316g m65328k() {
        return (C21316g) this.f60103h.getValue(this, f60100j[1]);
    }

    /* renamed from: l */
    public final C21316g m65329l() {
        return (C21316g) this.f60104i.getValue(this, f60100j[2]);
    }
}
