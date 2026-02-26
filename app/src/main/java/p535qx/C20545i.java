package p535qx;

import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentGroupDO;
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

/* renamed from: qx.i */
/* loaded from: classes.dex */
public final class C20545i extends AbstractC21312c {

    /* renamed from: f */
    public final C21313d f60421f;

    /* renamed from: g */
    public final ReadOnlyProperty f60422g;

    /* renamed from: h */
    public final ReadOnlyProperty f60423h;

    /* renamed from: i */
    public final ReadOnlyProperty f60424i;

    /* renamed from: j */
    public final ReadOnlyProperty f60425j;

    /* renamed from: k */
    public final ReadOnlyProperty f60426k;

    /* renamed from: m */
    public static final /* synthetic */ KProperty[] f60420m = {Reflection.property1(new PropertyReference1Impl(C20545i.class, "partIndex", "getPartIndex()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20545i.class, "useWhen", "getUseWhen()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20545i.class, ExperimentGroupDO.COLUMN_KEY, "getKey()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20545i.class, "onExpose", "getOnExpose()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20545i.class, "onPositionChanged", "getOnPositionChanged()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0))};

    /* renamed from: l */
    public static final a f60419l = new a(null);

    /* renamed from: qx.i$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C20545i(C21313d typeId) {
        Intrinsics.checkNotNullParameter(typeId, "typeId");
        this.f60421f = typeId;
        PropertyDelegateProvider propertyDelegateProviderM68516d = m68516d(0);
        KProperty<?>[] kPropertyArr = f60420m;
        this.f60422g = (ReadOnlyProperty) propertyDelegateProviderM68516d.provideDelegate(this, kPropertyArr[0]);
        this.f60423h = (ReadOnlyProperty) m68516d(1).provideDelegate(this, kPropertyArr[1]);
        this.f60424i = (ReadOnlyProperty) m68516d(2).provideDelegate(this, kPropertyArr[2]);
        this.f60425j = (ReadOnlyProperty) m68516d(3).provideDelegate(this, kPropertyArr[3]);
        this.f60426k = (ReadOnlyProperty) m68516d(4).provideDelegate(this, kPropertyArr[4]);
    }

    @Override // p592rx.AbstractC21312c
    /* renamed from: g */
    public C21313d mo493g() {
        return this.f60421f;
    }

    /* renamed from: j */
    public final C21316g m65647j() {
        return (C21316g) this.f60424i.getValue(this, f60420m[2]);
    }

    /* renamed from: k */
    public final C21316g m65648k() {
        return (C21316g) this.f60425j.getValue(this, f60420m[3]);
    }

    /* renamed from: l */
    public final C21316g m65649l() {
        return (C21316g) this.f60426k.getValue(this, f60420m[4]);
    }

    /* renamed from: m */
    public final C21316g m65650m() {
        return (C21316g) this.f60423h.getValue(this, f60420m[1]);
    }
}
