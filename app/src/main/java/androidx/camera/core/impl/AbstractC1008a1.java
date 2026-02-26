package androidx.camera.core.impl;

import java.util.HashMap;
import java.util.Map;

/* renamed from: androidx.camera.core.impl.a1 */
/* loaded from: classes3.dex */
public abstract class AbstractC1008a1 {

    /* renamed from: a */
    public static final Object f3614a = new Object();

    /* renamed from: b */
    public static final Map f3615b = new HashMap();

    /* renamed from: a */
    public static InterfaceC1118v m4047a(Object obj) {
        InterfaceC1118v interfaceC1118v;
        synchronized (f3614a) {
            interfaceC1118v = (InterfaceC1118v) f3615b.get(obj);
        }
        return interfaceC1118v == null ? InterfaceC1118v.f3929a : interfaceC1118v;
    }
}
