package ru.aliexpress.mixer.fusion.identifiers.atoms;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import p592rx.AbstractC21312c;
import p592rx.C21313d;
import p592rx.C21316g;

/* renamed from: ru.aliexpress.mixer.fusion.identifiers.atoms.b */
/* loaded from: classes3.dex */
public final class C20969b extends AbstractC21312c {

    /* renamed from: h */
    public static final /* synthetic */ KProperty[] f62233h = {Reflection.property1(new PropertyReference1Impl(C20969b.class, "inlineChildren", "getInlineChildren()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0))};

    /* renamed from: f */
    public final C21313d f62234f;

    /* renamed from: g */
    public final ReadOnlyProperty f62235g;

    public C20969b(C21313d typeId) {
        Intrinsics.checkNotNullParameter(typeId, "typeId");
        this.f62234f = typeId;
        this.f62235g = (ReadOnlyProperty) m68516d(1).provideDelegate(this, f62233h[0]);
    }

    @Override // p592rx.AbstractC21312c
    /* renamed from: g */
    public C21313d mo493g() {
        return this.f62234f;
    }

    /* renamed from: j */
    public final C21316g m67196j() {
        return (C21316g) this.f62235g.getValue(this, f62233h[0]);
    }
}
