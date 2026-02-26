package q90;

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

/* renamed from: q90.c */
/* loaded from: classes3.dex */
public final class C20405c extends AbstractC21312c {

    /* renamed from: f */
    public final C21313d f60085f;

    /* renamed from: g */
    public final ReadOnlyProperty f60086g;

    /* renamed from: h */
    public final ReadOnlyProperty f60087h;

    /* renamed from: j */
    public static final /* synthetic */ KProperty[] f60084j = {Reflection.property1(new PropertyReference1Impl(C20405c.class, "text", "getText()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20405c.class, "textConfig", "getTextConfig()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0))};

    /* renamed from: i */
    public static final a f60083i = new a(null);

    /* renamed from: q90.c$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C20405c(C21313d typeId) {
        Intrinsics.checkNotNullParameter(typeId, "typeId");
        this.f60085f = typeId;
        PropertyDelegateProvider propertyDelegateProviderM68516d = m68516d(0);
        KProperty<?>[] kPropertyArr = f60084j;
        this.f60086g = (ReadOnlyProperty) propertyDelegateProviderM68516d.provideDelegate(this, kPropertyArr[0]);
        this.f60087h = (ReadOnlyProperty) m68516d(1).provideDelegate(this, kPropertyArr[1]);
    }

    @Override // p592rx.AbstractC21312c
    /* renamed from: g */
    public C21313d mo493g() {
        return this.f60085f;
    }

    /* renamed from: j */
    public final C21316g m65318j() {
        return (C21316g) this.f60086g.getValue(this, f60084j[0]);
    }

    /* renamed from: k */
    public final C21316g m65319k() {
        return (C21316g) this.f60087h.getValue(this, f60084j[1]);
    }
}
