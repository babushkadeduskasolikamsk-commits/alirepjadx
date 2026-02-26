package androidx.camera.core.impl;

import androidx.camera.core.ImageCapture;
import com.google.common.util.concurrent.InterfaceFutureC11769o;
import p204f1.InterfaceC14364k;
import p254h1.AbstractC15002n;

/* renamed from: androidx.camera.core.impl.x */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC1126x {

    /* renamed from: androidx.camera.core.impl.x$a */
    public class a implements InterfaceC14364k {

        /* renamed from: a */
        public final /* synthetic */ CameraControlInternal f3935a;

        public a(CameraControlInternal cameraControlInternal) {
            this.f3935a = cameraControlInternal;
        }

        @Override // p204f1.InterfaceC14364k
        /* renamed from: a */
        public InterfaceFutureC11769o mo3451a() {
            return AbstractC15002n.m52420p(null);
        }

        @Override // p204f1.InterfaceC14364k
        /* renamed from: b */
        public InterfaceFutureC11769o mo3452b() {
            return AbstractC15002n.m52420p(null);
        }
    }

    /* renamed from: b */
    public static InterfaceFutureC11769o m4439b(CameraControlInternal cameraControlInternal, int i11, int i12) {
        return AbstractC15002n.m52420p(new a(cameraControlInternal));
    }

    /* renamed from: a */
    public static void m4438a(CameraControlInternal cameraControlInternal) {
    }

    /* renamed from: c */
    public static void m4440c(CameraControlInternal cameraControlInternal) {
    }

    /* renamed from: d */
    public static void m4441d(CameraControlInternal cameraControlInternal, ImageCapture.InterfaceC0943i interfaceC0943i) {
    }
}
