package summer;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* renamed from: summer.c */
/* loaded from: classes6.dex */
public class C21609c implements ReadWriteProperty {

    /* renamed from: a */
    public final Function1 f63983a;

    /* renamed from: b */
    public Object f63984b;

    public C21609c(Function1 onSet) {
        Intrinsics.checkNotNullParameter(onSet, "onSet");
        this.f63983a = onSet;
    }

    @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
    public Object getValue(Object obj, KProperty property) {
        Intrinsics.checkNotNullParameter(property, "property");
        return this.f63984b;
    }

    @Override // kotlin.properties.ReadWriteProperty
    public void setValue(Object obj, KProperty property, Object obj2) {
        Intrinsics.checkNotNullParameter(property, "property");
        this.f63984b = obj2;
        this.f63983a.invoke(obj2);
    }
}
