package p040bl;

import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: bl.l */
/* loaded from: classes4.dex */
public final class C3423l implements ReadOnlyProperty {

    /* renamed from: a */
    public final Class f11987a;

    public C3423l(Class navigatorClass) {
        Intrinsics.checkNotNullParameter(navigatorClass, "navigatorClass");
        this.f11987a = navigatorClass;
    }

    @Override // kotlin.properties.ReadOnlyProperty
    public Object getValue(Object thisRef, KProperty property) {
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        return C3424m.f11988a.m15281b(this.f11987a);
    }
}
