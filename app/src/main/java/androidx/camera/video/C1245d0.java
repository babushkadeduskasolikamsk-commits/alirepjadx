package androidx.camera.video;

import android.util.Size;
import androidx.camera.core.DynamicRange;
import androidx.camera.core.impl.C1034g2;
import androidx.camera.core.impl.C1127x0;
import androidx.camera.core.impl.InterfaceC1012b0;
import androidx.camera.core.impl.InterfaceC1131y0;
import androidx.core.util.AbstractC1614i;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p006a2.C0065a;
import p006a2.C0066b;
import p006a2.C0067c;
import p632u0.InterfaceC21967a;
import p694w1.AbstractC22624f;
import p694w1.C22620b;
import p694w1.C22622d;
import p694w1.C22623e;
import p729x1.AbstractC22873c;

/* renamed from: androidx.camera.video.d0 */
/* loaded from: classes3.dex */
public final class C1245d0 implements InterfaceC1249f0 {

    /* renamed from: b */
    public final InterfaceC1131y0 f4328b;

    /* renamed from: c */
    public final boolean f4329c;

    /* renamed from: d */
    public final Map f4330d = new HashMap();

    /* renamed from: e */
    public final Map f4331e = new HashMap();

    public C1245d0(int i11, InterfaceC1012b0 interfaceC1012b0, InterfaceC21967a interfaceC21967a) {
        InterfaceC21967a interfaceC21967a2;
        AbstractC1614i.m7163b(i11 == 0 || i11 == 1, "Not a supported video capabilities source: " + i11);
        InterfaceC1131y0 interfaceC1131y0Mo3261p = interfaceC1012b0.mo3261p();
        C1034g2 c1034g2M72510c = AbstractC22873c.m72510c();
        InterfaceC1131y0 c0065a = new C0065a(interfaceC1131y0Mo3261p, c1034g2M72510c, interfaceC1012b0, interfaceC21967a);
        if (i11 == 1) {
            interfaceC21967a2 = interfaceC21967a;
            c0065a = new C22623e(c0065a, AbstractC1324j.m5191b(), Collections.singleton(DynamicRange.f3305d), interfaceC1012b0.mo3253h(34), interfaceC21967a2);
        } else {
            interfaceC21967a2 = interfaceC21967a;
        }
        InterfaceC1131y0 c0066b = new C0066b(c0065a, c1034g2M72510c);
        this.f4328b = new C0067c(m4955h(interfaceC1012b0) ? new C22620b(c0066b, interfaceC21967a2) : c0066b, interfaceC1012b0, c1034g2M72510c);
        for (DynamicRange dynamicRange : interfaceC1012b0.mo3247b()) {
            C1252h c1252h = new C1252h(new C22622d(this.f4328b, dynamicRange));
            if (!c1252h.m4984f().isEmpty()) {
                this.f4330d.put(dynamicRange, c1252h);
            }
        }
        this.f4329c = interfaceC1012b0.mo3255j();
    }

    /* renamed from: h */
    public static boolean m4955h(InterfaceC1012b0 interfaceC1012b0) {
        for (DynamicRange dynamicRange : interfaceC1012b0.mo3247b()) {
            Integer numValueOf = Integer.valueOf(dynamicRange.m3521b());
            int iM3520a = dynamicRange.m3520a();
            if (numValueOf.equals(3) && iM3520a == 10) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.camera.video.InterfaceC1249f0
    /* renamed from: a */
    public AbstractC22624f mo4956a(Size size, DynamicRange dynamicRange) {
        C1252h c1252hM4961f = m4961f(dynamicRange);
        if (c1252hM4961f == null) {
            return null;
        }
        return c1252hM4961f.m4980b(size);
    }

    @Override // androidx.camera.video.InterfaceC1249f0
    /* renamed from: b */
    public List mo4957b(DynamicRange dynamicRange) {
        C1252h c1252hM4961f = m4961f(dynamicRange);
        return c1252hM4961f == null ? new ArrayList() : c1252hM4961f.m4984f();
    }

    @Override // androidx.camera.video.InterfaceC1249f0
    /* renamed from: c */
    public AbstractC22624f mo4958c(AbstractC1324j abstractC1324j, DynamicRange dynamicRange) {
        C1252h c1252hM4961f = m4961f(dynamicRange);
        if (c1252hM4961f == null) {
            return null;
        }
        return c1252hM4961f.m4983e(abstractC1324j);
    }

    @Override // androidx.camera.video.InterfaceC1249f0
    /* renamed from: d */
    public AbstractC1324j mo4959d(Size size, DynamicRange dynamicRange) {
        C1252h c1252hM4961f = m4961f(dynamicRange);
        return c1252hM4961f == null ? AbstractC1324j.f4545g : c1252hM4961f.m4981c(size);
    }

    /* renamed from: e */
    public final C1252h m4960e(DynamicRange dynamicRange) {
        if (C1127x0.m4442c(dynamicRange, m4962g())) {
            return new C1252h(new C22622d(this.f4328b, dynamicRange));
        }
        return null;
    }

    /* renamed from: f */
    public final C1252h m4961f(DynamicRange dynamicRange) {
        if (dynamicRange.m3523e()) {
            return (C1252h) this.f4330d.get(dynamicRange);
        }
        if (this.f4331e.containsKey(dynamicRange)) {
            return (C1252h) this.f4331e.get(dynamicRange);
        }
        C1252h c1252hM4960e = m4960e(dynamicRange);
        this.f4331e.put(dynamicRange, c1252hM4960e);
        return c1252hM4960e;
    }

    /* renamed from: g */
    public Set m4962g() {
        return this.f4330d.keySet();
    }
}
