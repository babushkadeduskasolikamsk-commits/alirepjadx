package androidx.camera.core.impl;

import androidx.camera.core.AbstractC0967c1;
import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.InitializationException;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* renamed from: androidx.camera.core.impl.f0 */
/* loaded from: classes3.dex */
public final class C1028f0 {

    /* renamed from: a */
    public final Object f3677a = new Object();

    /* renamed from: b */
    public final Map f3678b = new LinkedHashMap();

    /* renamed from: c */
    public final Set f3679c = new HashSet();

    /* renamed from: a */
    public LinkedHashSet m4083a() {
        LinkedHashSet linkedHashSet;
        synchronized (this.f3677a) {
            linkedHashSet = new LinkedHashSet(this.f3678b.values());
        }
        return linkedHashSet;
    }

    /* renamed from: b */
    public void m4084b(InterfaceC1134z interfaceC1134z) {
        synchronized (this.f3677a) {
            try {
                for (String str : interfaceC1134z.mo3406b()) {
                    AbstractC0967c1.m3806a("CameraRepository", "Added camera: " + str);
                    this.f3678b.put(str, interfaceC1134z.mo3405a(str));
                }
            } catch (CameraUnavailableException e11) {
                throw new InitializationException(e11);
            }
        }
    }
}
