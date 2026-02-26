package androidx.camera.camera2.internal;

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

/* renamed from: androidx.camera.camera2.internal.h */
/* loaded from: classes3.dex */
public class C0805h implements InterfaceC1071q {

    /* renamed from: a */
    public final C1082s2 f2929a;

    /* renamed from: b */
    public final CaptureResult f2930b;

    public C0805h(C1082s2 c1082s2, CaptureResult captureResult) {
        this.f2929a = c1082s2;
        this.f2930b = captureResult;
    }

    @Override // androidx.camera.core.impl.InterfaceC1071q
    /* renamed from: a */
    public void mo3148a(ExifData.C1092b c1092b) {
        Integer num;
        AbstractC1067p.m4231b(this, c1092b);
        try {
            Integer num2 = (Integer) this.f2930b.get(CaptureResult.JPEG_ORIENTATION);
            if (num2 != null) {
                c1092b.m4298m(num2.intValue());
            }
        } catch (BufferUnderflowException unused) {
            AbstractC0967c1.m3817l("C2CameraCaptureResult", "Failed to get JPEG orientation.");
        }
        Long l11 = (Long) this.f2930b.get(CaptureResult.SENSOR_EXPOSURE_TIME);
        if (l11 != null) {
            c1092b.m4291f(l11.longValue());
        }
        Float f11 = (Float) this.f2930b.get(CaptureResult.LENS_APERTURE);
        if (f11 != null) {
            c1092b.m4297l(f11.floatValue());
        }
        Integer numValueOf = (Integer) this.f2930b.get(CaptureResult.SENSOR_SENSITIVITY);
        if (numValueOf != null) {
            if (Build.VERSION.SDK_INT >= 24 && (num = (Integer) this.f2930b.get(CaptureResult.CONTROL_POST_RAW_SENSITIVITY_BOOST)) != null) {
                numValueOf = Integer.valueOf(numValueOf.intValue() * ((int) (num.intValue() / 100.0f)));
            }
            c1092b.m4296k(numValueOf.intValue());
        }
        Float f12 = (Float) this.f2930b.get(CaptureResult.LENS_FOCAL_LENGTH);
        if (f12 != null) {
            c1092b.m4293h(f12.floatValue());
        }
        Integer num3 = (Integer) this.f2930b.get(CaptureResult.CONTROL_AWB_MODE);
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
        return this.f2929a;
    }

    @Override // androidx.camera.core.impl.InterfaceC1071q
    /* renamed from: c */
    public CameraCaptureMetaData$FlashState mo3150c() {
        Integer num = (Integer) this.f2930b.get(CaptureResult.FLASH_STATE);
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
        AbstractC0967c1.m3808c("C2CameraCaptureResult", "Undefined flash state: " + num);
        return CameraCaptureMetaData$FlashState.UNKNOWN;
    }

    @Override // androidx.camera.core.impl.InterfaceC1071q
    /* renamed from: d */
    public CameraCaptureMetaData$AwbMode mo3151d() {
        Integer num = (Integer) this.f2930b.get(CaptureResult.CONTROL_AWB_MODE);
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
        return this.f2930b;
    }

    @Override // androidx.camera.core.impl.InterfaceC1071q
    /* renamed from: f */
    public CameraCaptureMetaData$AeMode mo3153f() {
        Integer num = (Integer) this.f2930b.get(CaptureResult.CONTROL_AE_MODE);
        if (num == null) {
            return CameraCaptureMetaData$AeMode.UNKNOWN;
        }
        int iIntValue = num.intValue();
        return iIntValue != 0 ? iIntValue != 1 ? iIntValue != 2 ? iIntValue != 3 ? iIntValue != 4 ? iIntValue != 5 ? CameraCaptureMetaData$AeMode.UNKNOWN : Build.VERSION.SDK_INT >= 28 ? CameraCaptureMetaData$AeMode.ON_EXTERNAL_FLASH : CameraCaptureMetaData$AeMode.UNKNOWN : CameraCaptureMetaData$AeMode.ON_AUTO_FLASH_REDEYE : CameraCaptureMetaData$AeMode.ON_ALWAYS_FLASH : CameraCaptureMetaData$AeMode.ON_AUTO_FLASH : CameraCaptureMetaData$AeMode.ON : CameraCaptureMetaData$AeMode.OFF;
    }

    @Override // androidx.camera.core.impl.InterfaceC1071q
    /* renamed from: g */
    public CameraCaptureMetaData$AfState mo3154g() {
        Integer num = (Integer) this.f2930b.get(CaptureResult.CONTROL_AF_STATE);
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
                AbstractC0967c1.m3808c("C2CameraCaptureResult", "Undefined af state: " + num);
                break;
        }
        return CameraCaptureMetaData$AfState.UNKNOWN;
    }

    @Override // androidx.camera.core.impl.InterfaceC1071q
    public long getTimestamp() {
        Long l11 = (Long) this.f2930b.get(CaptureResult.SENSOR_TIMESTAMP);
        if (l11 == null) {
            return -1L;
        }
        return l11.longValue();
    }

    @Override // androidx.camera.core.impl.InterfaceC1071q
    /* renamed from: h */
    public CameraCaptureMetaData$AwbState mo3155h() {
        Integer num = (Integer) this.f2930b.get(CaptureResult.CONTROL_AWB_STATE);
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
        AbstractC0967c1.m3808c("C2CameraCaptureResult", "Undefined awb state: " + num);
        return CameraCaptureMetaData$AwbState.UNKNOWN;
    }

    @Override // androidx.camera.core.impl.InterfaceC1071q
    /* renamed from: i */
    public CameraCaptureMetaData$AfMode mo3156i() {
        Integer num = (Integer) this.f2930b.get(CaptureResult.CONTROL_AF_MODE);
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
                AbstractC0967c1.m3808c("C2CameraCaptureResult", "Undefined af mode: " + num);
                return CameraCaptureMetaData$AfMode.UNKNOWN;
            }
        }
        return CameraCaptureMetaData$AfMode.OFF;
    }

    @Override // androidx.camera.core.impl.InterfaceC1071q
    /* renamed from: j */
    public CameraCaptureMetaData$AeState mo3157j() {
        Integer num = (Integer) this.f2930b.get(CaptureResult.CONTROL_AE_STATE);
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
                AbstractC0967c1.m3808c("C2CameraCaptureResult", "Undefined ae state: " + num);
                return CameraCaptureMetaData$AeState.UNKNOWN;
            }
        }
        return CameraCaptureMetaData$AeState.SEARCHING;
    }

    public C0805h(CaptureResult captureResult) {
        this(C1082s2.m4267b(), captureResult);
    }
}
