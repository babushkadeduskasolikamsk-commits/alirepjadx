package p800z0;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import androidx.camera.core.InterfaceC1193w;
import androidx.camera.core.impl.C1085t1;
import androidx.camera.core.impl.C1132y1;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.InterfaceC1081s1;
import p174e1.C14117j;

/* renamed from: z0.a */
/* loaded from: classes3.dex */
public final class C23288a extends C14117j {

    /* renamed from: J */
    public static final Config.AbstractC0993a f69325J = Config.AbstractC0993a.m3900a("camera2.captureRequest.templateType", Integer.TYPE);

    /* renamed from: K */
    public static final Config.AbstractC0993a f69326K = Config.AbstractC0993a.m3900a("camera2.cameraCaptureSession.streamUseCase", Long.TYPE);

    /* renamed from: L */
    public static final Config.AbstractC0993a f69327L = Config.AbstractC0993a.m3900a("camera2.cameraDevice.stateCallback", CameraDevice.StateCallback.class);

    /* renamed from: M */
    public static final Config.AbstractC0993a f69328M = Config.AbstractC0993a.m3900a("camera2.cameraCaptureSession.stateCallback", CameraCaptureSession.StateCallback.class);

    /* renamed from: N */
    public static final Config.AbstractC0993a f69329N = Config.AbstractC0993a.m3900a("camera2.cameraCaptureSession.captureCallback", CameraCaptureSession.CaptureCallback.class);

    /* renamed from: O */
    public static final Config.AbstractC0993a f69330O = Config.AbstractC0993a.m3900a("camera2.captureRequest.tag", Object.class);

    /* renamed from: P */
    public static final Config.AbstractC0993a f69331P = Config.AbstractC0993a.m3900a("camera2.cameraCaptureSession.physicalCameraId", String.class);

    /* renamed from: z0.a$a */
    public static final class a implements InterfaceC1193w {

        /* renamed from: a */
        public final C1085t1 f69332a = C1085t1.m4272V();

        @Override // androidx.camera.core.InterfaceC1193w
        /* renamed from: a */
        public InterfaceC1081s1 mo3562a() {
            return this.f69332a;
        }

        /* renamed from: b */
        public C23288a m73675b() {
            return new C23288a(C1132y1.m4449U(this.f69332a));
        }

        /* renamed from: c */
        public a m73676c(Config config) {
            m73677d(config, Config.OptionPriority.OPTIONAL);
            return this;
        }

        /* renamed from: d */
        public a m73677d(Config config, Config.OptionPriority optionPriority) {
            for (Config.AbstractC0993a abstractC0993a : config.mo2768c()) {
                this.f69332a.mo4264k(abstractC0993a, optionPriority, config.mo2766a(abstractC0993a));
            }
            return this;
        }

        /* renamed from: f */
        public a m73678f(CaptureRequest.Key key, Object obj) {
            this.f69332a.mo4265o(C23288a.m73667S(key), obj);
            return this;
        }

        /* renamed from: g */
        public a m73679g(CaptureRequest.Key key, Object obj, Config.OptionPriority optionPriority) {
            this.f69332a.mo4264k(C23288a.m73667S(key), optionPriority, obj);
            return this;
        }
    }

    public C23288a(Config config) {
        super(config);
    }

    /* renamed from: S */
    public static Config.AbstractC0993a m73667S(CaptureRequest.Key key) {
        return Config.AbstractC0993a.m3901b("camera2.captureRequest.option." + key.getName(), Object.class, key);
    }

    /* renamed from: T */
    public C14117j m73668T() {
        return C14117j.a.m49881d(getConfig()).m49882c();
    }

    /* renamed from: U */
    public int m73669U(int i11) {
        return ((Integer) getConfig().mo2769d(f69325J, Integer.valueOf(i11))).intValue();
    }

    /* renamed from: V */
    public CameraDevice.StateCallback m73670V(CameraDevice.StateCallback stateCallback) {
        return (CameraDevice.StateCallback) getConfig().mo2769d(f69327L, stateCallback);
    }

    /* renamed from: W */
    public String m73671W(String str) {
        return (String) getConfig().mo2769d(f69331P, str);
    }

    /* renamed from: X */
    public CameraCaptureSession.CaptureCallback m73672X(CameraCaptureSession.CaptureCallback captureCallback) {
        return (CameraCaptureSession.CaptureCallback) getConfig().mo2769d(f69329N, captureCallback);
    }

    /* renamed from: Y */
    public CameraCaptureSession.StateCallback m73673Y(CameraCaptureSession.StateCallback stateCallback) {
        return (CameraCaptureSession.StateCallback) getConfig().mo2769d(f69328M, stateCallback);
    }

    /* renamed from: Z */
    public long m73674Z(long j11) {
        return ((Long) getConfig().mo2769d(f69326K, Long.valueOf(j11))).longValue();
    }
}
