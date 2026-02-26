package androidx.camera.camera2;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.camera.camera2.Camera2Config;
import androidx.camera.camera2.internal.C0787e2;
import androidx.camera.camera2.internal.C0808h2;
import androidx.camera.camera2.internal.C0911x;
import androidx.camera.core.C1187u;
import androidx.camera.core.CameraSelector;
import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.InitializationException;
import androidx.camera.core.impl.AbstractC1044j0;
import androidx.camera.core.impl.InterfaceC1130y;
import androidx.camera.core.impl.InterfaceC1134z;
import androidx.camera.core.impl.UseCaseConfigFactory;
import java.util.Set;

/* loaded from: classes3.dex */
public abstract class Camera2Config {

    @RestrictTo
    public static final class DefaultProvider implements C1187u.b {
        @Override // androidx.camera.core.C1187u.b
        @NonNull
        public C1187u getCameraXConfig() {
            return Camera2Config.m2574c();
        }
    }

    /* renamed from: a */
    public static /* synthetic */ UseCaseConfigFactory m2572a(Context context) {
        return new C0808h2(context);
    }

    /* renamed from: b */
    public static /* synthetic */ InterfaceC1130y m2573b(Context context, Object obj, Set set) throws InitializationException {
        try {
            return new C0787e2(context, obj, set);
        } catch (CameraUnavailableException e11) {
            throw new InitializationException(e11);
        }
    }

    /* renamed from: c */
    public static C1187u m2574c() {
        InterfaceC1134z.a aVar = new InterfaceC1134z.a() { // from class: y0.a
            @Override // androidx.camera.core.impl.InterfaceC1134z.a
            /* renamed from: a */
            public final InterfaceC1134z mo4479a(Context context, AbstractC1044j0 abstractC1044j0, CameraSelector cameraSelector, long j11) {
                return new C0911x(context, abstractC1044j0, cameraSelector, j11);
            }
        };
        InterfaceC1130y.a aVar2 = new InterfaceC1130y.a() { // from class: y0.b
            @Override // androidx.camera.core.impl.InterfaceC1130y.a
            /* renamed from: a */
            public final InterfaceC1130y mo4446a(Context context, Object obj, Set set) {
                return Camera2Config.m2573b(context, obj, set);
            }
        };
        return new C1187u.a().m4717c(aVar).m4718d(aVar2).m4721g(new UseCaseConfigFactory.InterfaceC1005b() { // from class: y0.c
            @Override // androidx.camera.core.impl.UseCaseConfigFactory.InterfaceC1005b
            /* renamed from: a */
            public final UseCaseConfigFactory mo4036a(Context context) {
                return Camera2Config.m2572a(context);
            }
        }).m4715a();
    }
}
