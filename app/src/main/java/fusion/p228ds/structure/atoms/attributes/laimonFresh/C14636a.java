package fusion.p228ds.structure.atoms.attributes.laimonFresh;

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

/* renamed from: fusion.ds.structure.atoms.attributes.laimonFresh.a */
/* loaded from: classes3.dex */
public final class C14636a extends AbstractC23376a {

    /* renamed from: u */
    public static final /* synthetic */ KProperty[] f43420u = {Reflection.property1(new PropertyReference1Impl(C14636a.class, "isInProgress", "isInProgress()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C14636a.class, UCCore.EVENT_PROGRESS, "getProgress()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C14636a.class, "externalBadge", "getExternalBadge()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C14636a.class, "leftIcon", "getLeftIcon()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C14636a.class, "disabledPalette", "getDisabledPalette()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C14636a.class, "pressedPalette", "getPressedPalette()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C14636a.class, "details", "getDetails()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C14636a.class, "detailsConfig", "getDetailsConfig()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C14636a.class, "detailsLetterSpacing", "getDetailsLetterSpacing()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C14636a.class, "rightIcon", "getRightIcon()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C14636a.class, "internalBadge", "getInternalBadge()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C14636a.class, "isButtonCircular", "isButtonCircular()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0))};

    /* renamed from: h */
    public final C21313d f43421h;

    /* renamed from: i */
    public final ReadOnlyProperty f43422i;

    /* renamed from: j */
    public final ReadOnlyProperty f43423j;

    /* renamed from: k */
    public final ReadOnlyProperty f43424k;

    /* renamed from: l */
    public final ReadOnlyProperty f43425l;

    /* renamed from: m */
    public final ReadOnlyProperty f43426m;

    /* renamed from: n */
    public final ReadOnlyProperty f43427n;

    /* renamed from: o */
    public final ReadOnlyProperty f43428o;

    /* renamed from: p */
    public final ReadOnlyProperty f43429p;

    /* renamed from: q */
    public final ReadOnlyProperty f43430q;

    /* renamed from: r */
    public final ReadOnlyProperty f43431r;

    /* renamed from: s */
    public final ReadOnlyProperty f43432s;

    /* renamed from: t */
    public final ReadOnlyProperty f43433t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14636a(C21313d typeId) {
        super(typeId);
        Intrinsics.checkNotNullParameter(typeId, "typeId");
        this.f43421h = typeId;
        PropertyDelegateProvider propertyDelegateProviderM68516d = m68516d(0);
        KProperty<?>[] kPropertyArr = f43420u;
        this.f43422i = (ReadOnlyProperty) propertyDelegateProviderM68516d.provideDelegate(this, kPropertyArr[0]);
        this.f43423j = (ReadOnlyProperty) m68516d(1).provideDelegate(this, kPropertyArr[1]);
        this.f43424k = (ReadOnlyProperty) m68516d(2).provideDelegate(this, kPropertyArr[2]);
        this.f43425l = (ReadOnlyProperty) m68516d(3).provideDelegate(this, kPropertyArr[3]);
        this.f43426m = (ReadOnlyProperty) m68516d(4).provideDelegate(this, kPropertyArr[4]);
        this.f43427n = (ReadOnlyProperty) m68516d(5).provideDelegate(this, kPropertyArr[5]);
        this.f43428o = (ReadOnlyProperty) m68516d(6).provideDelegate(this, kPropertyArr[6]);
        this.f43429p = (ReadOnlyProperty) m68516d(7).provideDelegate(this, kPropertyArr[7]);
        this.f43430q = (ReadOnlyProperty) m68516d(8).provideDelegate(this, kPropertyArr[8]);
        this.f43431r = (ReadOnlyProperty) m68516d(9).provideDelegate(this, kPropertyArr[9]);
        this.f43432s = (ReadOnlyProperty) m68516d(10).provideDelegate(this, kPropertyArr[10]);
        this.f43433t = (ReadOnlyProperty) m68516d(11).provideDelegate(this, kPropertyArr[11]);
    }

    @Override // p592rx.AbstractC21312c
    /* renamed from: g */
    public C21313d mo493g() {
        return this.f43421h;
    }

    /* renamed from: l */
    public final C21316g m51555l() {
        return (C21316g) this.f43428o.getValue(this, f43420u[6]);
    }

    /* renamed from: m */
    public final C21316g m51556m() {
        return (C21316g) this.f43429p.getValue(this, f43420u[7]);
    }

    /* renamed from: n */
    public final C21316g m51557n() {
        return (C21316g) this.f43430q.getValue(this, f43420u[8]);
    }

    /* renamed from: o */
    public final C21316g m51558o() {
        return (C21316g) this.f43426m.getValue(this, f43420u[4]);
    }

    /* renamed from: p */
    public final C21316g m51559p() {
        return (C21316g) this.f43424k.getValue(this, f43420u[2]);
    }

    /* renamed from: q */
    public final C21316g m51560q() {
        return (C21316g) this.f43432s.getValue(this, f43420u[10]);
    }

    /* renamed from: r */
    public final C21316g m51561r() {
        return (C21316g) this.f43425l.getValue(this, f43420u[3]);
    }

    /* renamed from: s */
    public final C21316g m51562s() {
        return (C21316g) this.f43427n.getValue(this, f43420u[5]);
    }

    /* renamed from: t */
    public final C21316g m51563t() {
        return (C21316g) this.f43423j.getValue(this, f43420u[1]);
    }

    /* renamed from: u */
    public final C21316g m51564u() {
        return (C21316g) this.f43431r.getValue(this, f43420u[9]);
    }

    /* renamed from: v */
    public final C21316g m51565v() {
        return (C21316g) this.f43433t.getValue(this, f43420u[11]);
    }

    /* renamed from: w */
    public final C21316g m51566w() {
        return (C21316g) this.f43422i.getValue(this, f43420u[0]);
    }
}
