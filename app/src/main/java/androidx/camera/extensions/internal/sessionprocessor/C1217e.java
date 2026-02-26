package androidx.camera.extensions.internal.sessionprocessor;

import android.hardware.camera2.CaptureResult;
import android.os.Build;
import androidx.camera.core.AbstractC0967c1;
import androidx.camera.core.impl.AbstractC1067p;
import androidx.camera.core.impl.C1082s2;
import androidx.camera.core.impl.CameraCaptureMetaData$AeMode;
import androidx.camera.core.impl.CameraCaptureMetaData$AeState;
import androidx.camera.core.impl.CameraCaptureMetaData$AfMode;
import androidx.camera.core.impl.CameraCaptureMetaData$AfState;
import androidx.camera.core.impl.CameraCaptureMetaData$AwbMode;
import androidx.camera.core.impl.CameraCaptureMetaData$AwbState;
import androidx.camera.core.impl.CameraCaptureMetaData$FlashState;
import androidx.camera.core.impl.InterfaceC1071q;
import androidx.camera.core.impl.utils.ExifData;
import java.nio.BufferUnderflowException;
import java.util.Map;

/* renamed from: androidx.camera.extensions.internal.sessionprocessor.e */
/* loaded from: classes3.dex */
public class C1217e implements InterfaceC1071q {

    /* renamed from: a */
    public final Map f4151a;

    /* renamed from: b */
    public C1082s2 f4152b;

    /* renamed from: c */
    public final long f4153c;

    public C1217e(long j11, C1082s2 c1082s2, Map map) {
        this.f4151a = map;
        this.f4152b = c1082s2;
        this.f4153c = j11;
    }

    @Override // androidx.camera.core.impl.InterfaceC1071q
    /* renamed from: a */
    public void mo3148a(ExifData.C1092b c1092b) {
        Integer num;
        AbstractC1067p.m4231b(this, c1092b);
        try {
            Integer num2 = (Integer) this.f4151a.get(CaptureResult.JPEG_ORIENTATION);
            if (num2 != null) {
                c1092b.m4298m(num2.intValue());
            }
        } catch (BufferUnderflowException unused) {
            AbstractC0967c1.m3817l("KeyValueMapCameraCaptureResult", "Failed to get JPEG orientation.");
        }
        Long l11 = (Long) this.f4151a.get(CaptureResult.SENSOR_EXPOSURE_TIME);
        if (l11 != null) {
            c1092b.m4291f(l11.longValue());
        }
        Float f11 = (Float) this.f4151a.get(CaptureResult.LENS_APERTURE);
        if (f11 != null) {
            c1092b.m4297l(f11.floatValue());
        }
        Integer numValueOf = (Integer) this.f4151a.get(CaptureResult.SENSOR_SENSITIVITY);
        if (numValueOf != null) {
            if (Build.VERSION.SDK_INT >= 24 && (num = (Integer) this.f4151a.get(CaptureResult.CONTROL_POST_RAW_SENSITIVITY_BOOST)) != null) {
                numValueOf = Integer.valueOf(numValueOf.intValue() * ((int) (num.intValue() / 100.0f)));
            }
            c1092b.m4296k(numValueOf.intValue());
        }
        Float f12 = (Float) this.f4151a.get(CaptureResult.LENS_FOCAL_LENGTH);
        if (f12 != null) {
            c1092b.m4293h(f12.floatValue());
        }
        Integer num3 = (Integer) this.f4151a.get(CaptureResult.CONTROL_AWB_MODE);
        if (num3 != null) {
            ExifData.WhiteBalanceMode whiteBalanceMode = ExifData.WhiteBalanceMode.AUTO;
            if (num3.intValue() == 0) {
                whiteBalanceMode = ExifData.WhiteBalanceMode.MANUAL;
            }
            c1092b.m4299n(whiteBalanceMode);
        }
    }

    @Override // androidx.camera.core.impl.InterfaceC1071q
    /* renamed from: b */
    public C1082s2 mo3149b() {
        return this.f4152b;
    }

    @Override // androidx.camera.core.impl.InterfaceC1071q
    /* renamed from: c */
    public CameraCaptureMetaData$FlashState mo3150c() {
        Integer num = (Integer) this.f4151a.get(CaptureResult.FLASH_STATE);
        if (num == null) {
            return CameraCaptureMetaData$FlashState.UNKNOWN;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0 || iIntValue == 1) {
            return CameraCaptureMetaData$FlashState.NONE;
        }
        if (iIntValue == 2) {
            return CameraCaptureMetaData$FlashState.READY;
        }
        if (iIntValue == 3 || iIntValue == 4) {
            return CameraCaptureMetaData$FlashState.FIRED;
        }
        AbstractC0967c1.m3808c("KeyValueMapCameraCaptureResult", "Undefined flash state: " + num);
        return CameraCaptureMetaData$FlashState.UNKNOWN;
    }

    @Override // androidx.camera.core.impl.InterfaceC1071q
    /* renamed from: d */
    public CameraCaptureMetaData$AwbMode mo3151d() {
        Integer num = (Integer) this.f4151a.get(CaptureResult.CONTROL_AWB_MODE);
        if (num == null) {
            return CameraCaptureMetaData$AwbMode.UNKNOWN;
        }
        switch (num.intValue()) {
        }
        return CameraCaptureMetaData$AwbMode.UNKNOWN;
    }

    @Override // androidx.camera.core.impl.InterfaceC1071q
    /* renamed from: e */
    public CaptureResult mo3152e() {
        return null;
    }

    @Override // androidx.camera.core.impl.InterfaceC1071q
    /* renamed from: f */
    public CameraCaptureMetaData$AeMode mo3153f() {
        Integer num = (Integer) this.f4151a.get(CaptureResult.CONTROL_AE_MODE);
        if (num == null) {
            return CameraCaptureMetaData$AeMode.UNKNOWN;
        }
        int iIntValue = num.intValue();
        return iIntValue != 0 ? iIntValue != 1 ? iIntValue != 2 ? iIntValue != 3 ? iIntValue != 4 ? iIntValue != 5 ? CameraCaptureMetaData$AeMode.UNKNOWN : CameraCaptureMetaData$AeMode.ON_EXTERNAL_FLASH : CameraCaptureMetaData$AeMode.ON_AUTO_FLASH_REDEYE : CameraCaptureMetaData$AeMode.ON_ALWAYS_FLASH : CameraCaptureMetaData$AeMode.ON_AUTO_FLASH : CameraCaptureMetaData$AeMode.ON : CameraCaptureMetaData$AeMode.OFF;
    }

    @Override // androidx.camera.core.impl.InterfaceC1071q
    /* renamed from: g */
    public CameraCaptureMetaData$AfState mo3154g() {
        Integer num = (Integer) this.f4151a.get(CaptureResult.CONTROL_AF_STATE);
        if (num == null) {
            return CameraCaptureMetaData$AfState.UNKNOWN;
        }
        switch (num.intValue()) {
            case 0:
                break;
            case 1:
            case 3:
                break;
            case 2:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            default:
                AbstractC0967c1.m3808c("KeyValueMapCameraCaptureResult", "Undefined af state: " + num);
                break;
        }
        return CameraCaptureMetaData$AfState.UNKNOWN;
    }

    @Override // androidx.camera.core.impl.InterfaceC1071q
    public long getTimestamp() {
        return this.f4153c;
    }

    @Override // androidx.camera.core.impl.InterfaceC1071q
    /* renamed from: h */
    public CameraCaptureMetaData$AwbState mo3155h() {
        Integer num = (Integer) this.f4151a.get(CaptureResult.CONTROL_AWB_STATE);
        if (num == null) {
            return CameraCaptureMetaData$AwbState.UNKNOWN;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return CameraCaptureMetaData$AwbState.INACTIVE;
        }
        if (iIntValue == 1) {
            return CameraCaptureMetaData$AwbState.METERING;
        }
        if (iIntValue == 2) {
            return CameraCaptureMetaData$AwbState.CONVERGED;
        }
        if (iIntValue == 3) {
            return CameraCaptureMetaData$AwbState.LOCKED;
        }
        AbstractC0967c1.m3808c("KeyValueMapCameraCaptureResult", "Undefined awb state: " + num);
        return CameraCaptureMetaData$AwbState.UNKNOWN;
    }

    @Override // androidx.camera.core.impl.InterfaceC1071q
    /* renamed from: i */
    public CameraCaptureMetaData$AfMode mo3156i() {
        Integer num = (Integer) this.f4151a.get(CaptureResult.CONTROL_AF_MODE);
        if (num == null) {
            return CameraCaptureMetaData$AfMode.UNKNOWN;
        }
        int iIntValue = num.intValue();
        if (iIntValue != 0) {
            if (iIntValue == 1 || iIntValue == 2) {
                return CameraCaptureMetaData$AfMode.ON_MANUAL_AUTO;
            }
            if (iIntValue == 3 || iIntValue == 4) {
                return CameraCaptureMetaData$AfMode.ON_CONTINUOUS_AUTO;
            }
            if (iIntValue != 5) {
                AbstractC0967c1.m3808c("KeyValueMapCameraCaptureResult", "Undefined af mode: " + num);
                return CameraCaptureMetaData$AfMode.UNKNOWN;
            }
        }
        return CameraCaptureMetaData$AfMode.OFF;
    }

    @Override // androidx.camera.core.impl.InterfaceC1071q
    /* renamed from: j */
    public CameraCaptureMetaData$AeState mo3157j() {
        Integer num = (Integer) this.f4151a.get(CaptureResult.CONTROL_AE_STATE);
        if (num == null) {
            return CameraCaptureMetaData$AeState.UNKNOWN;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return CameraCaptureMetaData$AeState.INACTIVE;
        }
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                return CameraCaptureMetaData$AeState.CONVERGED;
            }
            if (iIntValue == 3) {
                return CameraCaptureMetaData$AeState.LOCKED;
            }
            if (iIntValue == 4) {
                return CameraCaptureMetaData$AeState.FLASH_REQUIRED;
            }
            if (iIntValue != 5) {
                AbstractC0967c1.m3808c("KeyValueMapCameraCaptureResult", "Undefined ae state: " + num);
                return CameraCaptureMetaData$AeState.UNKNOWN;
            }
        }
        return CameraCaptureMetaData$AeState.SEARCHING;
    }
}
