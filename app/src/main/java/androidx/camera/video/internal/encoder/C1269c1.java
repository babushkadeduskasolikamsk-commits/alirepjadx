package androidx.camera.video.internal.encoder;

import android.util.Range;
import androidx.core.util.AbstractC1614i;

/* renamed from: androidx.camera.video.internal.encoder.c1 */
/* loaded from: classes3.dex */
public class C1269c1 implements InterfaceC1287i1 {

    /* renamed from: a */
    public final InterfaceC1287i1 f4453a;

    public C1269c1(InterfaceC1287i1 interfaceC1287i1) {
        AbstractC1614i.m7162a(interfaceC1287i1.mo147a());
        this.f4453a = interfaceC1287i1;
    }

    @Override // androidx.camera.video.internal.encoder.InterfaceC1287i1
    /* renamed from: a */
    public boolean mo147a() {
        return this.f4453a.mo147a();
    }

    @Override // androidx.camera.video.internal.encoder.InterfaceC1287i1
    /* renamed from: b */
    public Range mo148b(int i11) {
        return this.f4453a.mo154h(i11);
    }

    @Override // androidx.camera.video.internal.encoder.InterfaceC1287i1
    /* renamed from: c */
    public int mo149c() {
        return this.f4453a.mo152f();
    }

    @Override // androidx.camera.video.internal.encoder.InterfaceC1287i1
    /* renamed from: d */
    public boolean mo150d(int i11, int i12) {
        return this.f4453a.mo150d(i12, i11);
    }

    @Override // androidx.camera.video.internal.encoder.InterfaceC1287i1
    /* renamed from: e */
    public /* synthetic */ boolean mo151e(int i11, int i12) {
        return AbstractC1284h1.m5184a(this, i11, i12);
    }

    @Override // androidx.camera.video.internal.encoder.InterfaceC1287i1
    /* renamed from: f */
    public int mo152f() {
        return this.f4453a.mo149c();
    }

    @Override // androidx.camera.video.internal.encoder.InterfaceC1287i1
    /* renamed from: g */
    public Range mo153g() {
        return this.f4453a.mo153g();
    }

    @Override // androidx.camera.video.internal.encoder.InterfaceC1287i1
    /* renamed from: h */
    public Range mo154h(int i11) {
        return this.f4453a.mo148b(i11);
    }

    @Override // androidx.camera.video.internal.encoder.InterfaceC1287i1
    /* renamed from: i */
    public Range mo155i() {
        return this.f4453a.mo156j();
    }

    @Override // androidx.camera.video.internal.encoder.InterfaceC1287i1
    /* renamed from: j */
    public Range mo156j() {
        return this.f4453a.mo155i();
    }
}
