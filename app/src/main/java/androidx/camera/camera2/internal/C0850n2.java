package androidx.camera.camera2.internal;

import androidx.camera.core.AbstractC0967c1;
import androidx.camera.core.CameraState;
import androidx.camera.core.impl.C1040i0;
import androidx.camera.core.impl.CameraInternal;
import androidx.view.C2141c0;
import androidx.view.LiveData;
import p315j$.util.Objects;

/* renamed from: androidx.camera.camera2.internal.n2 */
/* loaded from: classes3.dex */
public class C0850n2 {

    /* renamed from: a */
    public final C1040i0 f3011a;

    /* renamed from: b */
    public final C2141c0 f3012b;

    /* renamed from: androidx.camera.camera2.internal.n2$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f3013a;

        static {
            int[] iArr = new int[CameraInternal.State.values().length];
            f3013a = iArr;
            try {
                iArr[CameraInternal.State.PENDING_OPEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3013a[CameraInternal.State.OPENING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3013a[CameraInternal.State.OPEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3013a[CameraInternal.State.CONFIGURED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f3013a[CameraInternal.State.CLOSING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f3013a[CameraInternal.State.RELEASING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f3013a[CameraInternal.State.CLOSED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f3013a[CameraInternal.State.RELEASED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public C0850n2(C1040i0 c1040i0) {
        this.f3011a = c1040i0;
        C2141c0 c2141c0 = new C2141c0();
        this.f3012b = c2141c0;
        c2141c0.mo10281m(CameraState.m3495a(CameraState.Type.CLOSED));
    }

    /* renamed from: a */
    public LiveData m3214a() {
        return this.f3012b;
    }

    /* renamed from: b */
    public final CameraState m3215b() {
        return this.f3011a.m4114c() ? CameraState.m3495a(CameraState.Type.OPENING) : CameraState.m3495a(CameraState.Type.PENDING_OPEN);
    }

    /* renamed from: c */
    public void m3216c(CameraInternal.State state, CameraState.AbstractC0930a abstractC0930a) {
        CameraState cameraStateM3215b;
        switch (a.f3013a[state.ordinal()]) {
            case 1:
                cameraStateM3215b = m3215b();
                break;
            case 2:
                cameraStateM3215b = CameraState.m3496b(CameraState.Type.OPENING, abstractC0930a);
                break;
            case 3:
            case 4:
                cameraStateM3215b = CameraState.m3496b(CameraState.Type.OPEN, abstractC0930a);
                break;
            case 5:
            case 6:
                cameraStateM3215b = CameraState.m3496b(CameraState.Type.CLOSING, abstractC0930a);
                break;
            case 7:
            case 8:
                cameraStateM3215b = CameraState.m3496b(CameraState.Type.CLOSED, abstractC0930a);
                break;
            default:
                throw new IllegalStateException("Unknown internal camera state: " + state);
        }
        AbstractC0967c1.m3806a("CameraStateMachine", "New public camera state " + cameraStateM3215b + " from " + state + " and " + abstractC0930a);
        if (Objects.equals((CameraState) this.f3012b.mo3271f(), cameraStateM3215b)) {
            return;
        }
        AbstractC0967c1.m3806a("CameraStateMachine", "Publishing new public camera state " + cameraStateM3215b);
        this.f3012b.mo10281m(cameraStateM3215b);
    }
}
