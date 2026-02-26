package q90;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import p592rx.AbstractC21312c;
import p592rx.C21313d;
import p592rx.C21316g;

/* renamed from: q90.e */
/* loaded from: classes3.dex */
public final class C20407e extends AbstractC21312c {

    /* renamed from: f */
    public final C21313d f60098f;

    /* renamed from: g */
    public final ReadOnlyProperty f60099g;

    /* renamed from: i */
    public static final /* synthetic */ KProperty[] f60097i = {Reflection.property1(new PropertyReference1Impl(C20407e.class, "onTabScrollChanged", "getOnTabScrollChanged()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0))};

    /* renamed from: h */
    public static final a f60096h = new a(null);

    /* renamed from: q90.e$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C20407e(C21313d typeId) {
        Intrinsics.checkNotNullParameter(typeId, "typeId");
        this.f60098f = typeId;
        this.f60099g = (ReadOnlyProperty) m68516d(0).provideDelegate(this, f60097i[0]);
    }

    @Override // p592rx.AbstractC21312c
    /* renamed from: g */
    public C21313d mo493g() {
        return this.f60098f;
    }

    /* renamed from: j */
    public final C21316g m65326j() {
        return (C21316g) this.f60099g.getValue(this, f60097i[0]);
    }
}
