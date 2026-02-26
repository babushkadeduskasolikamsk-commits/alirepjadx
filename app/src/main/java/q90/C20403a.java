package q90;

import com.p125uc.webview.export.extension.UCCore;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.PropertyDelegateProvider;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import p592rx.AbstractC21312c;
import p592rx.C21313d;
import p592rx.C21316g;

/* renamed from: q90.a */
/* loaded from: classes3.dex */
public final class C20403a extends AbstractC21312c {

    /* renamed from: l */
    public static final /* synthetic */ KProperty[] f60072l = {Reflection.property1(new PropertyReference1Impl(C20403a.class, UCCore.EVENT_PROGRESS, "getProgress()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20403a.class, "unfilledColor", "getUnfilledColor()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20403a.class, "filledColor", "getFilledColor()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20403a.class, "lineWidth", "getLineWidth()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20403a.class, "animationDurationMillis", "getAnimationDurationMillis()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0))};

    /* renamed from: f */
    public final C21313d f60073f;

    /* renamed from: g */
    public final ReadOnlyProperty f60074g;

    /* renamed from: h */
    public final ReadOnlyProperty f60075h;

    /* renamed from: i */
    public final ReadOnlyProperty f60076i;

    /* renamed from: j */
    public final ReadOnlyProperty f60077j;

    /* renamed from: k */
    public final ReadOnlyProperty f60078k;

    public C20403a(C21313d typeId) {
        Intrinsics.checkNotNullParameter(typeId, "typeId");
        this.f60073f = typeId;
        PropertyDelegateProvider propertyDelegateProviderM68516d = m68516d(0);
        KProperty<?>[] kPropertyArr = f60072l;
        this.f60074g = (ReadOnlyProperty) propertyDelegateProviderM68516d.provideDelegate(this, kPropertyArr[0]);
        this.f60075h = (ReadOnlyProperty) m68516d(1).provideDelegate(this, kPropertyArr[1]);
        this.f60076i = (ReadOnlyProperty) m68516d(2).provideDelegate(this, kPropertyArr[2]);
        this.f60077j = (ReadOnlyProperty) m68516d(3).provideDelegate(this, kPropertyArr[3]);
        this.f60078k = (ReadOnlyProperty) m68516d(4).provideDelegate(this, kPropertyArr[4]);
    }

    @Override // p592rx.AbstractC21312c
    /* renamed from: g */
    public C21313d mo493g() {
        return this.f60073f;
    }

    /* renamed from: j */
    public final C21316g m65311j() {
        return (C21316g) this.f60078k.getValue(this, f60072l[4]);
    }

    /* renamed from: k */
    public final C21316g m65312k() {
        return (C21316g) this.f60076i.getValue(this, f60072l[2]);
    }

    /* renamed from: l */
    public final C21316g m65313l() {
        return (C21316g) this.f60077j.getValue(this, f60072l[3]);
    }

    /* renamed from: m */
    public final C21316g m65314m() {
        return (C21316g) this.f60074g.getValue(this, f60072l[0]);
    }

    /* renamed from: n */
    public final C21316g m65315n() {
        return (C21316g) this.f60075h.getValue(this, f60072l[1]);
    }
}
