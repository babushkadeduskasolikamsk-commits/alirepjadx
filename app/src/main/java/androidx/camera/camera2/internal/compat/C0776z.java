package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Build;
import java.util.HashMap;
import java.util.Map;
import p047c1.C3514n;

/* renamed from: androidx.camera.camera2.internal.compat.z */
/* loaded from: classes3.dex */
public class C0776z {

    /* renamed from: b */
    public final a f2825b;

    /* renamed from: c */
    public final String f2826c;

    /* renamed from: a */
    public final Map f2824a = new HashMap();

    /* renamed from: d */
    public C0767s0 f2827d = null;

    /* renamed from: androidx.camera.camera2.internal.compat.z$a */
    public interface a {
        /* renamed from: a */
        Object mo3004a(CameraCharacteristics.Key key);
    }

    public C0776z(CameraCharacteristics cameraCharacteristics, String str) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f2825b = new C0773w(cameraCharacteristics);
        } else {
            this.f2825b = new C0774x(cameraCharacteristics);
        }
        this.f2826c = str;
    }

    /* renamed from: e */
    public static C0776z m3006e(CameraCharacteristics cameraCharacteristics, String str) {
        return new C0776z(cameraCharacteristics, str);
    }

    /* renamed from: a */
    public Object m3007a(CameraCharacteristics.Key key) {
        if (m3009c(key)) {
            return this.f2825b.mo3004a(key);
        }
        synchronized (this) {
            try {
                Object obj = this.f2824a.get(key);
                if (obj != null) {
                    return obj;
                }
                Object objMo3004a = this.f2825b.mo3004a(key);
                if (objMo3004a != null) {
                    this.f2824a.put(key, objMo3004a);
                }
                return objMo3004a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: b */
    public C0767s0 m3008b() {
        if (this.f2827d == null) {
            try {
                StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) m3007a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
                if (streamConfigurationMap == null) {
                    throw new IllegalArgumentException("StreamConfigurationMap is null!");
                }
                this.f2827d = C0767s0.m2992e(streamConfigurationMap, new C3514n(this.f2826c));
            } catch (AssertionError | NullPointerException e11) {
                throw new IllegalArgumentException(e11.getMessage());
            }
        }
        return this.f2827d;
    }

    /* renamed from: c */
    public final boolean m3009c(CameraCharacteristics.Key key) {
        return key.equals(CameraCharacteristics.SENSOR_ORIENTATION);
    }

    /* renamed from: d */
    public boolean m3010d() {
        int[] iArr;
        if (Build.VERSION.SDK_INT >= 34 && (iArr = (int[]) this.f2825b.mo3004a(CameraCharacteristics.CONTROL_AVAILABLE_SETTINGS_OVERRIDES)) != null) {
            for (int i11 : iArr) {
                if (i11 == 1) {
                    return true;
                }
            }
        }
        return false;
    }
}
