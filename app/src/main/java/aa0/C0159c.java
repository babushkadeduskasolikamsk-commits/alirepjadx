package aa0;

import com.p125uc.webview.export.extension.UCCore;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.PropertyDelegateProvider;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import p592rx.C21313d;
import p592rx.C21316g;
import z90.AbstractC23376a;

/* renamed from: aa0.c */
/* loaded from: classes3.dex */
public final class C0159c extends AbstractC23376a {

    /* renamed from: r */
    public static final /* synthetic */ KProperty[] f352r = {Reflection.property1(new PropertyReference1Impl(C0159c.class, "isInProgress", "isInProgress()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C0159c.class, UCCore.EVENT_PROGRESS, "getProgress()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C0159c.class, "outsideBadge", "getOutsideBadge()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C0159c.class, "leftIcon", "getLeftIcon()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C0159c.class, "disabledPalette", "getDisabledPalette()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C0159c.class, "pressedPalette", "getPressedPalette()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C0159c.class, "details", "getDetails()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C0159c.class, "detailsConfig", "getDetailsConfig()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C0159c.class, "detailsLetterSpacing", "getDetailsLetterSpacing()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0))};

    /* renamed from: h */
    public final C21313d f353h;

    /* renamed from: i */
    public final ReadOnlyProperty f354i;

    /* renamed from: j */
    public final ReadOnlyProperty f355j;

    /* renamed from: k */
    public final ReadOnlyProperty f356k;

    /* renamed from: l */
    public final ReadOnlyProperty f357l;

    /* renamed from: m */
    public final ReadOnlyProperty f358m;

    /* renamed from: n */
    public final ReadOnlyProperty f359n;

    /* renamed from: o */
    public final ReadOnlyProperty f360o;

    /* renamed from: p */
    public final ReadOnlyProperty f361p;

    /* renamed from: q */
    public final ReadOnlyProperty f362q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0159c(C21313d typeId) {
        super(typeId);
        Intrinsics.checkNotNullParameter(typeId, "typeId");
        this.f353h = typeId;
        PropertyDelegateProvider propertyDelegateProviderM68516d = m68516d(0);
        KProperty<?>[] kPropertyArr = f352r;
        this.f354i = (ReadOnlyProperty) propertyDelegateProviderM68516d.provideDelegate(this, kPropertyArr[0]);
        this.f355j = (ReadOnlyProperty) m68516d(1).provideDelegate(this, kPropertyArr[1]);
        this.f356k = (ReadOnlyProperty) m68516d(2).provideDelegate(this, kPropertyArr[2]);
        this.f357l = (ReadOnlyProperty) m68516d(3).provideDelegate(this, kPropertyArr[3]);
        this.f358m = (ReadOnlyProperty) m68516d(4).provideDelegate(this, kPropertyArr[4]);
        this.f359n = (ReadOnlyProperty) m68516d(5).provideDelegate(this, kPropertyArr[5]);
        this.f360o = (ReadOnlyProperty) m68516d(6).provideDelegate(this, kPropertyArr[6]);
        this.f361p = (ReadOnlyProperty) m68516d(7).provideDelegate(this, kPropertyArr[7]);
        this.f362q = (ReadOnlyProperty) m68516d(8).provideDelegate(this, kPropertyArr[8]);
    }

    @Override // p592rx.AbstractC21312c
    /* renamed from: g */
    public C21313d mo493g() {
        return this.f353h;
    }

    /* renamed from: l */
    public final C21316g m501l() {
        return (C21316g) this.f360o.getValue(this, f352r[6]);
    }

    /* renamed from: m */
    public final C21316g m502m() {
        return (C21316g) this.f361p.getValue(this, f352r[7]);
    }

    /* renamed from: n */
    public final C21316g m503n() {
        return (C21316g) this.f362q.getValue(this, f352r[8]);
    }

    /* renamed from: o */
    public final C21316g m504o() {
        return (C21316g) this.f358m.getValue(this, f352r[4]);
    }

    /* renamed from: p */
    public final C21316g m505p() {
        return (C21316g) this.f357l.getValue(this, f352r[3]);
    }

    /* renamed from: q */
    public final C21316g m506q() {
        return (C21316g) this.f356k.getValue(this, f352r[2]);
    }

    /* renamed from: r */
    public final C21316g m507r() {
        return (C21316g) this.f359n.getValue(this, f352r[5]);
    }

    /* renamed from: s */
    public final C21316g m508s() {
        return (C21316g) this.f355j.getValue(this, f352r[1]);
    }

    /* renamed from: t */
    public final C21316g m509t() {
        return (C21316g) this.f354i.getValue(this, f352r[0]);
    }
}
