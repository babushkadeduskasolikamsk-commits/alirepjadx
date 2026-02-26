package p535qx;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import p592rx.AbstractC21312c;
import p592rx.C21313d;
import p592rx.C21316g;

/* renamed from: qx.f */
/* loaded from: classes.dex */
public final class C20542f extends AbstractC21312c {

    /* renamed from: h */
    public static final /* synthetic */ KProperty[] f60400h = {Reflection.property1(new PropertyReference1Impl(C20542f.class, "isLoadingItem", "isLoadingItem()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0))};

    /* renamed from: f */
    public final C21313d f60401f;

    /* renamed from: g */
    public final ReadOnlyProperty f60402g;

    public C20542f(C21313d typeId) {
        Intrinsics.checkNotNullParameter(typeId, "typeId");
        this.f60401f = typeId;
        this.f60402g = (ReadOnlyProperty) m68516d(0).provideDelegate(this, f60400h[0]);
    }

    @Override // p592rx.AbstractC21312c
    /* renamed from: g */
    public C21313d mo493g() {
        return this.f60401f;
    }

    /* renamed from: j */
    public final C21316g m65637j() {
        return (C21316g) this.f60402g.getValue(this, f60400h[0]);
    }
}
