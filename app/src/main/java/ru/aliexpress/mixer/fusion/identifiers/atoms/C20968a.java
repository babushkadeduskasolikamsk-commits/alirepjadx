package ru.aliexpress.mixer.fusion.identifiers.atoms;

import com.p125uc.webview.export.media.MessageID;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.PropertyDelegateProvider;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import p592rx.AbstractC21312c;
import p592rx.C21313d;
import p592rx.C21316g;

/* renamed from: ru.aliexpress.mixer.fusion.identifiers.atoms.a */
/* loaded from: classes3.dex */
public final class C20968a extends AbstractC21312c {

    /* renamed from: m */
    public static final /* synthetic */ KProperty[] f62225m = {Reflection.property1(new PropertyReference1Impl(C20968a.class, "onCreate", "getOnCreate()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20968a.class, "onStart", "getOnStart()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20968a.class, MessageID.onStop, "getOnStop()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20968a.class, "onDestroy", "getOnDestroy()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20968a.class, "onWidgetUpdate", "getOnWidgetUpdate()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20968a.class, "onWidgetData", "getOnWidgetData()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0))};

    /* renamed from: f */
    public final C21313d f62226f;

    /* renamed from: g */
    public final ReadOnlyProperty f62227g;

    /* renamed from: h */
    public final ReadOnlyProperty f62228h;

    /* renamed from: i */
    public final ReadOnlyProperty f62229i;

    /* renamed from: j */
    public final ReadOnlyProperty f62230j;

    /* renamed from: k */
    public final ReadOnlyProperty f62231k;

    /* renamed from: l */
    public final ReadOnlyProperty f62232l;

    public C20968a(C21313d typeId) {
        Intrinsics.checkNotNullParameter(typeId, "typeId");
        this.f62226f = typeId;
        PropertyDelegateProvider propertyDelegateProviderM68516d = m68516d(0);
        KProperty<?>[] kPropertyArr = f62225m;
        this.f62227g = (ReadOnlyProperty) propertyDelegateProviderM68516d.provideDelegate(this, kPropertyArr[0]);
        this.f62228h = (ReadOnlyProperty) m68516d(1).provideDelegate(this, kPropertyArr[1]);
        this.f62229i = (ReadOnlyProperty) m68516d(2).provideDelegate(this, kPropertyArr[2]);
        this.f62230j = (ReadOnlyProperty) m68516d(3).provideDelegate(this, kPropertyArr[3]);
        this.f62231k = (ReadOnlyProperty) m68516d(4).provideDelegate(this, kPropertyArr[4]);
        this.f62232l = (ReadOnlyProperty) m68516d(5).provideDelegate(this, kPropertyArr[5]);
    }

    @Override // p592rx.AbstractC21312c
    /* renamed from: g */
    public C21313d mo493g() {
        return this.f62226f;
    }

    /* renamed from: j */
    public final C21316g m67190j() {
        return (C21316g) this.f62227g.getValue(this, f62225m[0]);
    }

    /* renamed from: k */
    public final C21316g m67191k() {
        return (C21316g) this.f62230j.getValue(this, f62225m[3]);
    }

    /* renamed from: l */
    public final C21316g m67192l() {
        return (C21316g) this.f62228h.getValue(this, f62225m[1]);
    }

    /* renamed from: m */
    public final C21316g m67193m() {
        return (C21316g) this.f62229i.getValue(this, f62225m[2]);
    }

    /* renamed from: n */
    public final C21316g m67194n() {
        return (C21316g) this.f62232l.getValue(this, f62225m[5]);
    }

    /* renamed from: o */
    public final C21316g m67195o() {
        return (C21316g) this.f62231k.getValue(this, f62225m[4]);
    }
}
