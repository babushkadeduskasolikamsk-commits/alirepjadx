package androidx.camera.core.impl;

import androidx.view.LiveData;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

/* renamed from: androidx.camera.core.impl.c1 */
/* loaded from: classes3.dex */
public abstract class AbstractC1017c1 implements InterfaceC1012b0 {

    /* renamed from: a */
    public final InterfaceC1012b0 f3638a;

    public AbstractC1017c1(InterfaceC1012b0 interfaceC1012b0) {
        this.f3638a = interfaceC1012b0;
    }

    @Override // androidx.camera.core.CameraInfo
    /* renamed from: a */
    public int mo3246a() {
        return this.f3638a.mo3246a();
    }

    @Override // androidx.camera.core.impl.InterfaceC1012b0
    /* renamed from: b */
    public Set mo3247b() {
        return this.f3638a.mo3247b();
    }

    @Override // androidx.camera.core.impl.InterfaceC1012b0
    /* renamed from: c */
    public String mo3248c() {
        return this.f3638a.mo3248c();
    }

    @Override // androidx.camera.core.impl.InterfaceC1012b0
    /* renamed from: d */
    public void mo3249d(Executor executor, AbstractC1059n abstractC1059n) {
        this.f3638a.mo3249d(executor, abstractC1059n);
    }

    @Override // androidx.camera.core.CameraInfo
    /* renamed from: e */
    public int mo3250e() {
        return this.f3638a.mo3250e();
    }

    @Override // androidx.camera.core.impl.InterfaceC1012b0
    /* renamed from: f */
    public List mo3251f(int i11) {
        return this.f3638a.mo3251f(i11);
    }

    @Override // androidx.camera.core.impl.InterfaceC1012b0
    /* renamed from: g */
    public C1034g2 mo3252g() {
        return this.f3638a.mo3252g();
    }

    @Override // androidx.camera.core.impl.InterfaceC1012b0
    /* renamed from: h */
    public List mo3253h(int i11) {
        return this.f3638a.mo3253h(i11);
    }

    @Override // androidx.camera.core.impl.InterfaceC1012b0
    /* renamed from: i */
    public void mo3254i(AbstractC1059n abstractC1059n) {
        this.f3638a.mo3254i(abstractC1059n);
    }

    @Override // androidx.camera.core.impl.InterfaceC1012b0
    /* renamed from: j */
    public boolean mo3255j() {
        return this.f3638a.mo3255j();
    }

    @Override // androidx.camera.core.CameraInfo
    /* renamed from: k */
    public LiveData mo3256k() {
        return this.f3638a.mo3256k();
    }

    @Override // androidx.camera.core.impl.InterfaceC1012b0
    /* renamed from: l */
    public InterfaceC1012b0 mo3257l() {
        return this.f3638a.mo3257l();
    }

    @Override // androidx.camera.core.impl.InterfaceC1012b0
    /* renamed from: m */
    public Timebase mo3258m() {
        return this.f3638a.mo3258m();
    }

    @Override // androidx.camera.core.CameraInfo
    /* renamed from: n */
    public String mo3259n() {
        return this.f3638a.mo3259n();
    }

    @Override // androidx.camera.core.CameraInfo
    /* renamed from: o */
    public int mo3260o(int i11) {
        return this.f3638a.mo3260o(i11);
    }

    @Override // androidx.camera.core.impl.InterfaceC1012b0
    /* renamed from: p */
    public InterfaceC1131y0 mo3261p() {
        return this.f3638a.mo3261p();
    }

    @Override // androidx.camera.core.CameraInfo
    /* renamed from: q */
    public LiveData mo3262q() {
        return this.f3638a.mo3262q();
    }
}
