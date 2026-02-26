package p535qx;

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

/* renamed from: qx.c */
/* loaded from: classes.dex */
public final class C20539c extends AbstractC21312c {

    /* renamed from: f */
    public final C21313d f60379f;

    /* renamed from: g */
    public final ReadOnlyProperty f60380g;

    /* renamed from: h */
    public final ReadOnlyProperty f60381h;

    /* renamed from: i */
    public final ReadOnlyProperty f60382i;

    /* renamed from: j */
    public final ReadOnlyProperty f60383j;

    /* renamed from: k */
    public final ReadOnlyProperty f60384k;

    /* renamed from: m */
    public static final /* synthetic */ KProperty[] f60378m = {Reflection.property1(new PropertyReference1Impl(C20539c.class, "parts", "getParts()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20539c.class, "maxLinesCount", "getMaxLinesCount()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20539c.class, "horizontalSpacing", "getHorizontalSpacing()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20539c.class, "verticalSpacing", "getVerticalSpacing()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20539c.class, "visibleItemCount", "getVisibleItemCount()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0))};

    /* renamed from: l */
    public static final a f60377l = new a(null);

    /* renamed from: qx.c$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C20539c(C21313d typeId) {
        Intrinsics.checkNotNullParameter(typeId, "typeId");
        this.f60379f = typeId;
        PropertyDelegateProvider propertyDelegateProviderM68516d = m68516d(0);
        KProperty<?>[] kPropertyArr = f60378m;
        this.f60380g = (ReadOnlyProperty) propertyDelegateProviderM68516d.provideDelegate(this, kPropertyArr[0]);
        this.f60381h = (ReadOnlyProperty) m68516d(1).provideDelegate(this, kPropertyArr[1]);
        this.f60382i = (ReadOnlyProperty) m68516d(2).provideDelegate(this, kPropertyArr[2]);
        this.f60383j = (ReadOnlyProperty) m68516d(3).provideDelegate(this, kPropertyArr[3]);
        this.f60384k = (ReadOnlyProperty) m68516d(4).provideDelegate(this, kPropertyArr[4]);
    }

    @Override // p592rx.AbstractC21312c
    /* renamed from: g */
    public C21313d mo493g() {
        return this.f60379f;
    }

    /* renamed from: j */
    public final C21316g m65622j() {
        return (C21316g) this.f60382i.getValue(this, f60378m[2]);
    }

    /* renamed from: k */
    public final C21316g m65623k() {
        return (C21316g) this.f60381h.getValue(this, f60378m[1]);
    }

    /* renamed from: l */
    public final C21316g m65624l() {
        return (C21316g) this.f60380g.getValue(this, f60378m[0]);
    }

    /* renamed from: m */
    public final C21316g m65625m() {
        return (C21316g) this.f60383j.getValue(this, f60378m[3]);
    }

    /* renamed from: n */
    public final C21316g m65626n() {
        return (C21316g) this.f60384k.getValue(this, f60378m[4]);
    }
}
