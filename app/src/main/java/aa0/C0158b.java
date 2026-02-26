package aa0;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.PropertyDelegateProvider;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import p592rx.AbstractC21312c;
import p592rx.C21313d;
import p592rx.C21316g;

/* renamed from: aa0.b */
/* loaded from: classes3.dex */
public final class C0158b extends AbstractC21312c {

    /* renamed from: k */
    public static final /* synthetic */ KProperty[] f346k = {Reflection.property1(new PropertyReference1Impl(C0158b.class, "color", "getColor()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C0158b.class, "backgroundColor", "getBackgroundColor()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C0158b.class, "strokeWidth", "getStrokeWidth()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C0158b.class, "isStrokeRound", "isStrokeRound()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0))};

    /* renamed from: f */
    public final C21313d f347f;

    /* renamed from: g */
    public final ReadOnlyProperty f348g;

    /* renamed from: h */
    public final ReadOnlyProperty f349h;

    /* renamed from: i */
    public final ReadOnlyProperty f350i;

    /* renamed from: j */
    public final ReadOnlyProperty f351j;

    public C0158b(C21313d typeId) {
        Intrinsics.checkNotNullParameter(typeId, "typeId");
        this.f347f = typeId;
        PropertyDelegateProvider propertyDelegateProviderM68516d = m68516d(0);
        KProperty<?>[] kPropertyArr = f346k;
        this.f348g = (ReadOnlyProperty) propertyDelegateProviderM68516d.provideDelegate(this, kPropertyArr[0]);
        this.f349h = (ReadOnlyProperty) m68516d(1).provideDelegate(this, kPropertyArr[1]);
        this.f350i = (ReadOnlyProperty) m68516d(2).provideDelegate(this, kPropertyArr[2]);
        this.f351j = (ReadOnlyProperty) m68516d(3).provideDelegate(this, kPropertyArr[3]);
    }

    @Override // p592rx.AbstractC21312c
    /* renamed from: g */
    public C21313d mo493g() {
        return this.f347f;
    }

    /* renamed from: j */
    public final C21316g m497j() {
        return (C21316g) this.f349h.getValue(this, f346k[1]);
    }

    /* renamed from: k */
    public final C21316g m498k() {
        return (C21316g) this.f348g.getValue(this, f346k[0]);
    }

    /* renamed from: l */
    public final C21316g m499l() {
        return (C21316g) this.f350i.getValue(this, f346k[2]);
    }

    /* renamed from: m */
    public final C21316g m500m() {
        return (C21316g) this.f351j.getValue(this, f346k[3]);
    }
}
