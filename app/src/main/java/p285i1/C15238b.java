package p285i1;

import androidx.camera.core.InterfaceC1182s0;
import androidx.camera.core.impl.C1082s2;
import androidx.camera.core.impl.InterfaceC1071q;
import androidx.camera.core.impl.utils.ExifData;

/* renamed from: i1.b */
/* loaded from: classes3.dex */
public final class C15238b implements InterfaceC1182s0 {

    /* renamed from: a */
    public final InterfaceC1071q f45146a;

    public C15238b(InterfaceC1071q interfaceC1071q) {
        this.f45146a = interfaceC1071q;
    }

    @Override // androidx.camera.core.InterfaceC1182s0
    /* renamed from: a */
    public void mo3791a(ExifData.C1092b c1092b) {
        this.f45146a.mo3148a(c1092b);
    }

    @Override // androidx.camera.core.InterfaceC1182s0
    /* renamed from: b */
    public C1082s2 mo3792b() {
        return this.f45146a.mo3149b();
    }

    @Override // androidx.camera.core.InterfaceC1182s0
    /* renamed from: c */
    public int mo3793c() {
        return 0;
    }

    /* renamed from: d */
    public InterfaceC1071q m53108d() {
        return this.f45146a;
    }

    @Override // androidx.camera.core.InterfaceC1182s0
    public long getTimestamp() {
        return this.f45146a.getTimestamp();
    }
}
