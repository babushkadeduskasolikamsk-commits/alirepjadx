package q90;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import p592rx.AbstractC21312c;
import p592rx.C21313d;
import p592rx.C21316g;

/* renamed from: q90.j */
/* loaded from: classes3.dex */
public final class C20412j extends AbstractC21312c {

    /* renamed from: h */
    public static final /* synthetic */ KProperty[] f60121h = {Reflection.property1(new PropertyReference1Impl(C20412j.class, "url", "getUrl()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0))};

    /* renamed from: f */
    public final C21313d f60122f;

    /* renamed from: g */
    public final ReadOnlyProperty f60123g;

    public C20412j(C21313d typeId) {
        Intrinsics.checkNotNullParameter(typeId, "typeId");
        this.f60122f = typeId;
        this.f60123g = (ReadOnlyProperty) m68516d(0).provideDelegate(this, f60121h[0]);
    }

    @Override // p592rx.AbstractC21312c
    /* renamed from: g */
    public C21313d mo493g() {
        return this.f60122f;
    }

    /* renamed from: j */
    public final C21316g m65342j() {
        return (C21316g) this.f60123g.getValue(this, f60121h[0]);
    }
}
