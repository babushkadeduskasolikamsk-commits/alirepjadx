package p540r1;

import androidx.camera.core.impl.AbstractC1017c1;
import androidx.camera.core.impl.InterfaceC1012b0;
import androidx.camera.core.impl.utils.AbstractC1117p;
import java.util.UUID;

/* renamed from: r1.p */
/* loaded from: classes3.dex */
public class C20603p extends AbstractC1017c1 {

    /* renamed from: b */
    public final String f60699b;

    /* renamed from: c */
    public int f60700c;

    public C20603p(InterfaceC1012b0 interfaceC1012b0) {
        super(interfaceC1012b0);
        this.f60699b = "virtual-" + interfaceC1012b0.mo3248c() + "-" + UUID.randomUUID().toString();
    }

    @Override // androidx.camera.core.impl.AbstractC1017c1, androidx.camera.core.CameraInfo
    /* renamed from: a */
    public int mo3246a() {
        return mo3260o(0);
    }

    @Override // androidx.camera.core.impl.AbstractC1017c1, androidx.camera.core.impl.InterfaceC1012b0
    /* renamed from: c */
    public String mo3248c() {
        return this.f60699b;
    }

    @Override // androidx.camera.core.impl.AbstractC1017c1, androidx.camera.core.CameraInfo
    /* renamed from: o */
    public int mo3260o(int i11) {
        return AbstractC1117p.m4426v(super.mo3260o(i11) - this.f60700c);
    }

    /* renamed from: r */
    public void m65901r(int i11) {
        this.f60700c = i11;
    }
}
