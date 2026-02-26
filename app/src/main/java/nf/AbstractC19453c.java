package nf;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: nf.c */
/* loaded from: classes.dex */
public abstract class AbstractC19453c {
    /* renamed from: a */
    public static final String m62390a(InterfaceC19457g interfaceC19457g) {
        Intrinsics.checkNotNullParameter(interfaceC19457g, "<this>");
        if (interfaceC19457g instanceof C19452b) {
            return ((C19452b) interfaceC19457g).m62389b();
        }
        return null;
    }

    /* renamed from: b */
    public static final InterfaceC19457g m62391b(InterfaceC19457g interfaceC19457g, String key) {
        Intrinsics.checkNotNullParameter(interfaceC19457g, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        return new C19452b(key, interfaceC19457g);
    }
}
