package androidx.camera.core;

import android.graphics.Rect;
import android.media.Image;
import androidx.camera.core.InterfaceC1197x0;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* renamed from: androidx.camera.core.y */
/* loaded from: classes3.dex */
public abstract class AbstractC1199y implements InterfaceC1197x0 {

    /* renamed from: b */
    public final InterfaceC1197x0 f4135b;

    /* renamed from: a */
    public final Object f4134a = new Object();

    /* renamed from: c */
    public final Set f4136c = new HashSet();

    /* renamed from: androidx.camera.core.y$a */
    public interface a {
        /* renamed from: a */
        void mo3850a(InterfaceC1197x0 interfaceC1197x0);
    }

    public AbstractC1199y(InterfaceC1197x0 interfaceC1197x0) {
        this.f4135b = interfaceC1197x0;
    }

    @Override // androidx.camera.core.InterfaceC1197x0
    /* renamed from: A1 */
    public InterfaceC1182s0 mo3780A1() {
        return this.f4135b.mo3780A1();
    }

    @Override // androidx.camera.core.InterfaceC1197x0
    /* renamed from: J1 */
    public Image mo3781J1() {
        return this.f4135b.mo3781J1();
    }

    @Override // androidx.camera.core.InterfaceC1197x0
    /* renamed from: N0 */
    public InterfaceC1197x0.a[] mo3782N0() {
        return this.f4135b.mo3782N0();
    }

    /* renamed from: a */
    public void m4727a(a aVar) {
        synchronized (this.f4134a) {
            this.f4136c.add(aVar);
        }
    }

    /* renamed from: b */
    public void m4728b() {
        HashSet hashSet;
        synchronized (this.f4134a) {
            hashSet = new HashSet(this.f4136c);
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((a) it.next()).mo3850a(this);
        }
    }

    @Override // androidx.camera.core.InterfaceC1197x0, java.lang.AutoCloseable
    public void close() {
        this.f4135b.close();
        m4728b();
    }

    @Override // androidx.camera.core.InterfaceC1197x0
    public int getFormat() {
        return this.f4135b.getFormat();
    }

    @Override // androidx.camera.core.InterfaceC1197x0
    /* renamed from: p0 */
    public void mo3783p0(Rect rect) {
        this.f4135b.mo3783p0(rect);
    }

    @Override // androidx.camera.core.InterfaceC1197x0
    /* renamed from: q */
    public int mo3784q() {
        return this.f4135b.mo3784q();
    }

    @Override // androidx.camera.core.InterfaceC1197x0
    /* renamed from: r */
    public int mo3785r() {
        return this.f4135b.mo3785r();
    }
}
