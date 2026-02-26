package kotlinx.datetime.internal.format;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KMutableProperty1;
import kotlinx.datetime.internal.format.InterfaceC18613b;

/* renamed from: kotlinx.datetime.internal.format.u */
/* loaded from: classes6.dex */
public final class C18650u implements InterfaceC18613b {

    /* renamed from: a */
    public final KMutableProperty1 f54136a;

    public C18650u(KMutableProperty1 property) {
        Intrinsics.checkNotNullParameter(property, "property");
        this.f54136a = property;
    }

    @Override // kotlinx.datetime.internal.format.InterfaceC18613b
    /* renamed from: a */
    public Object mo59857a(Object obj) {
        return this.f54136a.get(obj);
    }

    @Override // kotlinx.datetime.internal.format.InterfaceC18613b
    /* renamed from: b */
    public Object mo59858b(Object obj) {
        return InterfaceC18613b.a.m59859a(this, obj);
    }

    @Override // kotlinx.datetime.internal.format.parser.InterfaceC18631a
    /* renamed from: c */
    public Object mo59844c(Object obj, Object obj2) {
        V v11 = this.f54136a.get(obj);
        if (v11 == 0) {
            this.f54136a.set(obj, obj2);
            return null;
        }
        if (Intrinsics.areEqual(v11, obj2)) {
            return null;
        }
        return v11;
    }

    @Override // kotlinx.datetime.internal.format.parser.InterfaceC18631a
    public String getName() {
        return this.f54136a.getName();
    }
}
