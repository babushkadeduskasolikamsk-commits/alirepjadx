package p535qx;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.PropertyDelegateProvider;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import p592rx.AbstractC21312c;
import p592rx.C21313d;

/* renamed from: qx.m */
/* loaded from: classes.dex */
public final class C20549m extends AbstractC21312c {

    /* renamed from: j */
    public static final /* synthetic */ KProperty[] f60453j = {Reflection.property1(new PropertyReference1Impl(C20549m.class, "templateWidgetId", "getTemplateWidgetId()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20549m.class, "params", "getParams()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20549m.class, "instanceId", "getInstanceId()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0))};

    /* renamed from: f */
    public final C21313d f60454f;

    /* renamed from: g */
    public final ReadOnlyProperty f60455g;

    /* renamed from: h */
    public final ReadOnlyProperty f60456h;

    /* renamed from: i */
    public final ReadOnlyProperty f60457i;

    public C20549m(C21313d typeId) {
        Intrinsics.checkNotNullParameter(typeId, "typeId");
        this.f60454f = typeId;
        PropertyDelegateProvider propertyDelegateProviderM68516d = m68516d(0);
        KProperty<?>[] kPropertyArr = f60453j;
        this.f60455g = (ReadOnlyProperty) propertyDelegateProviderM68516d.provideDelegate(this, kPropertyArr[0]);
        this.f60456h = (ReadOnlyProperty) m68516d(1).provideDelegate(this, kPropertyArr[1]);
        this.f60457i = (ReadOnlyProperty) m68516d(2).provideDelegate(this, kPropertyArr[2]);
    }

    @Override // p592rx.AbstractC21312c
    /* renamed from: g */
    public C21313d mo493g() {
        return this.f60454f;
    }
}
