package fusion.p228ds.structure.atoms.attributes.laimonFresh;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.PropertyDelegateProvider;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import p592rx.AbstractC21312c;
import p592rx.C21313d;
import p592rx.C21316g;

/* renamed from: fusion.ds.structure.atoms.attributes.laimonFresh.c */
/* loaded from: classes3.dex */
public final class C14638c extends AbstractC21312c {

    /* renamed from: f */
    public final C21313d f43452f;

    /* renamed from: g */
    public final ReadOnlyProperty f43453g;

    /* renamed from: h */
    public final ReadOnlyProperty f43454h;

    /* renamed from: i */
    public final ReadOnlyProperty f43455i;

    /* renamed from: j */
    public final ReadOnlyProperty f43456j;

    /* renamed from: k */
    public final ReadOnlyProperty f43457k;

    /* renamed from: m */
    public static final /* synthetic */ KProperty[] f43451m = {Reflection.property1(new PropertyReference1Impl(C14638c.class, "text", "getText()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C14638c.class, "textConfig", "getTextConfig()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C14638c.class, "listenedText", "getListenedText()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C14638c.class, "isFocusChanged", "isFocusChanged()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C14638c.class, "isNeedAnimate", "isNeedAnimate()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0))};

    /* renamed from: l */
    public static final a f43450l = new a(null);

    /* renamed from: fusion.ds.structure.atoms.attributes.laimonFresh.c$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C14638c(C21313d typeId) {
        Intrinsics.checkNotNullParameter(typeId, "typeId");
        this.f43452f = typeId;
        PropertyDelegateProvider propertyDelegateProviderM68516d = m68516d(0);
        KProperty<?>[] kPropertyArr = f43451m;
        this.f43453g = (ReadOnlyProperty) propertyDelegateProviderM68516d.provideDelegate(this, kPropertyArr[0]);
        this.f43454h = (ReadOnlyProperty) m68516d(1).provideDelegate(this, kPropertyArr[1]);
        this.f43455i = (ReadOnlyProperty) m68516d(2).provideDelegate(this, kPropertyArr[2]);
        this.f43456j = (ReadOnlyProperty) m68516d(3).provideDelegate(this, kPropertyArr[3]);
        this.f43457k = (ReadOnlyProperty) m68516d(4).provideDelegate(this, kPropertyArr[4]);
    }

    @Override // p592rx.AbstractC21312c
    /* renamed from: g */
    public C21313d mo493g() {
        return this.f43452f;
    }

    /* renamed from: j */
    public final C21316g m51580j() {
        return (C21316g) this.f43455i.getValue(this, f43451m[2]);
    }

    /* renamed from: k */
    public final C21316g m51581k() {
        return (C21316g) this.f43453g.getValue(this, f43451m[0]);
    }

    /* renamed from: l */
    public final C21316g m51582l() {
        return (C21316g) this.f43454h.getValue(this, f43451m[1]);
    }

    /* renamed from: m */
    public final C21316g m51583m() {
        return (C21316g) this.f43456j.getValue(this, f43451m[3]);
    }

    /* renamed from: n */
    public final C21316g m51584n() {
        return (C21316g) this.f43457k.getValue(this, f43451m[4]);
    }
}
