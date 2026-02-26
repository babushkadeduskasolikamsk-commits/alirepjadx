package ru.aliexpress.mixer.fusion.identifiers.atoms;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.PropertyDelegateProvider;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import p592rx.AbstractC21312c;
import p592rx.C21313d;
import p592rx.C21316g;

/* renamed from: ru.aliexpress.mixer.fusion.identifiers.atoms.c */
/* loaded from: classes3.dex */
public final class C20970c extends AbstractC21312c {

    /* renamed from: j */
    public static final /* synthetic */ KProperty[] f62236j = {Reflection.property1(new PropertyReference1Impl(C20970c.class, "templateWidgetId", "getTemplateWidgetId()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20970c.class, "params", "getParams()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20970c.class, "instanceId", "getInstanceId()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0))};

    /* renamed from: f */
    public final C21313d f62237f;

    /* renamed from: g */
    public final ReadOnlyProperty f62238g;

    /* renamed from: h */
    public final ReadOnlyProperty f62239h;

    /* renamed from: i */
    public final ReadOnlyProperty f62240i;

    public C20970c(C21313d typeId) {
        Intrinsics.checkNotNullParameter(typeId, "typeId");
        this.f62237f = typeId;
        PropertyDelegateProvider propertyDelegateProviderM68516d = m68516d(0);
        KProperty<?>[] kPropertyArr = f62236j;
        this.f62238g = (ReadOnlyProperty) propertyDelegateProviderM68516d.provideDelegate(this, kPropertyArr[0]);
        this.f62239h = (ReadOnlyProperty) m68516d(1).provideDelegate(this, kPropertyArr[1]);
        this.f62240i = (ReadOnlyProperty) m68516d(2).provideDelegate(this, kPropertyArr[2]);
    }

    @Override // p592rx.AbstractC21312c
    /* renamed from: g */
    public C21313d mo493g() {
        return this.f62237f;
    }

    /* renamed from: j */
    public final C21316g m67197j() {
        return (C21316g) this.f62240i.getValue(this, f62236j[2]);
    }

    /* renamed from: k */
    public final C21316g m67198k() {
        return (C21316g) this.f62239h.getValue(this, f62236j[1]);
    }

    /* renamed from: l */
    public final C21316g m67199l() {
        return (C21316g) this.f62238g.getValue(this, f62236j[0]);
    }
}
