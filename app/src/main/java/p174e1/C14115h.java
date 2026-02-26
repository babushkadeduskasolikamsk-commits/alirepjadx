package p174e1;

import androidx.camera.camera2.internal.C0882s0;
import androidx.camera.core.CameraInfo;
import androidx.camera.core.impl.InterfaceC1012b0;
import androidx.core.util.AbstractC1614i;

/* renamed from: e1.h */
/* loaded from: classes3.dex */
public final class C14115h {

    /* renamed from: a */
    public C0882s0 f41710a;

    public C14115h(C0882s0 c0882s0) {
        this.f41710a = c0882s0;
    }

    /* renamed from: a */
    public static C14115h m49878a(CameraInfo cameraInfo) {
        InterfaceC1012b0 interfaceC1012b0Mo3257l = ((InterfaceC1012b0) cameraInfo).mo3257l();
        AbstractC1614i.m7163b(interfaceC1012b0Mo3257l instanceof C0882s0, "CameraInfo doesn't contain Camera2 implementation.");
        return ((C0882s0) interfaceC1012b0Mo3257l).m3263r();
    }

    /* renamed from: b */
    public String m49879b() {
        return this.f41710a.mo3248c();
    }
}
