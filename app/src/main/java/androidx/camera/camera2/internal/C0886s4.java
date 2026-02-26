package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCaptureSession;
import android.view.Surface;
import androidx.camera.camera2.internal.InterfaceC0810h4;
import androidx.camera.camera2.internal.compat.AbstractC0728b;
import androidx.camera.camera2.internal.compat.AbstractC0732d;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* renamed from: androidx.camera.camera2.internal.s4 */
/* loaded from: classes3.dex */
public final class C0886s4 extends InterfaceC0810h4.c {

    /* renamed from: a */
    public final List f3110a;

    public C0886s4(List list) {
        ArrayList arrayList = new ArrayList();
        this.f3110a = arrayList;
        arrayList.addAll(list);
    }

    /* renamed from: w */
    public static InterfaceC0810h4.c m3275w(InterfaceC0810h4.c... cVarArr) {
        return new C0886s4(Arrays.asList(cVarArr));
    }

    @Override // androidx.camera.camera2.internal.InterfaceC0810h4.c
    /* renamed from: o */
    public void mo3177o(InterfaceC0810h4 interfaceC0810h4) {
        Iterator it = this.f3110a.iterator();
        while (it.hasNext()) {
            ((InterfaceC0810h4.c) it.next()).mo3177o(interfaceC0810h4);
        }
    }

    @Override // androidx.camera.camera2.internal.InterfaceC0810h4.c
    /* renamed from: p */
    public void mo3178p(InterfaceC0810h4 interfaceC0810h4) {
        Iterator it = this.f3110a.iterator();
        while (it.hasNext()) {
            ((InterfaceC0810h4.c) it.next()).mo3178p(interfaceC0810h4);
        }
    }

    @Override // androidx.camera.camera2.internal.InterfaceC0810h4.c
    /* renamed from: q */
    public void mo3179q(InterfaceC0810h4 interfaceC0810h4) {
        Iterator it = this.f3110a.iterator();
        while (it.hasNext()) {
            ((InterfaceC0810h4.c) it.next()).mo3179q(interfaceC0810h4);
        }
    }

    @Override // androidx.camera.camera2.internal.InterfaceC0810h4.c
    /* renamed from: r */
    public void mo2724r(InterfaceC0810h4 interfaceC0810h4) {
        Iterator it = this.f3110a.iterator();
        while (it.hasNext()) {
            ((InterfaceC0810h4.c) it.next()).mo2724r(interfaceC0810h4);
        }
    }

    @Override // androidx.camera.camera2.internal.InterfaceC0810h4.c
    /* renamed from: s */
    public void mo2725s(InterfaceC0810h4 interfaceC0810h4) {
        Iterator it = this.f3110a.iterator();
        while (it.hasNext()) {
            ((InterfaceC0810h4.c) it.next()).mo2725s(interfaceC0810h4);
        }
    }

    @Override // androidx.camera.camera2.internal.InterfaceC0810h4.c
    /* renamed from: t */
    public void mo2726t(InterfaceC0810h4 interfaceC0810h4) {
        Iterator it = this.f3110a.iterator();
        while (it.hasNext()) {
            ((InterfaceC0810h4.c) it.next()).mo2726t(interfaceC0810h4);
        }
    }

    @Override // androidx.camera.camera2.internal.InterfaceC0810h4.c
    /* renamed from: u */
    public void mo2727u(InterfaceC0810h4 interfaceC0810h4) {
        Iterator it = this.f3110a.iterator();
        while (it.hasNext()) {
            ((InterfaceC0810h4.c) it.next()).mo2727u(interfaceC0810h4);
        }
    }

    @Override // androidx.camera.camera2.internal.InterfaceC0810h4.c
    /* renamed from: v */
    public void mo3180v(InterfaceC0810h4 interfaceC0810h4, Surface surface) {
        Iterator it = this.f3110a.iterator();
        while (it.hasNext()) {
            ((InterfaceC0810h4.c) it.next()).mo3180v(interfaceC0810h4, surface);
        }
    }

    /* renamed from: androidx.camera.camera2.internal.s4$a */
    public static class a extends InterfaceC0810h4.c {

        /* renamed from: a */
        public final CameraCaptureSession.StateCallback f3111a;

        public a(CameraCaptureSession.StateCallback stateCallback) {
            this.f3111a = stateCallback;
        }

        @Override // androidx.camera.camera2.internal.InterfaceC0810h4.c
        /* renamed from: o */
        public void mo3177o(InterfaceC0810h4 interfaceC0810h4) {
            this.f3111a.onActive(interfaceC0810h4.mo3170m().m2797c());
        }

        @Override // androidx.camera.camera2.internal.InterfaceC0810h4.c
        /* renamed from: p */
        public void mo3178p(InterfaceC0810h4 interfaceC0810h4) {
            AbstractC0732d.m2792a(this.f3111a, interfaceC0810h4.mo3170m().m2797c());
        }

        @Override // androidx.camera.camera2.internal.InterfaceC0810h4.c
        /* renamed from: q */
        public void mo3179q(InterfaceC0810h4 interfaceC0810h4) {
            this.f3111a.onClosed(interfaceC0810h4.mo3170m().m2797c());
        }

        @Override // androidx.camera.camera2.internal.InterfaceC0810h4.c
        /* renamed from: r */
        public void mo2724r(InterfaceC0810h4 interfaceC0810h4) {
            this.f3111a.onConfigureFailed(interfaceC0810h4.mo3170m().m2797c());
        }

        @Override // androidx.camera.camera2.internal.InterfaceC0810h4.c
        /* renamed from: s */
        public void mo2725s(InterfaceC0810h4 interfaceC0810h4) {
            this.f3111a.onConfigured(interfaceC0810h4.mo3170m().m2797c());
        }

        @Override // androidx.camera.camera2.internal.InterfaceC0810h4.c
        /* renamed from: t */
        public void mo2726t(InterfaceC0810h4 interfaceC0810h4) {
            this.f3111a.onReady(interfaceC0810h4.mo3170m().m2797c());
        }

        @Override // androidx.camera.camera2.internal.InterfaceC0810h4.c
        /* renamed from: u */
        public void mo2727u(InterfaceC0810h4 interfaceC0810h4) {
        }

        @Override // androidx.camera.camera2.internal.InterfaceC0810h4.c
        /* renamed from: v */
        public void mo3180v(InterfaceC0810h4 interfaceC0810h4, Surface surface) {
            AbstractC0728b.m2790a(this.f3111a, interfaceC0810h4.mo3170m().m2797c(), surface);
        }

        public a(List list) {
            this(AbstractC0822j2.m3202a(list));
        }
    }
}
