package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import android.util.Range;
import androidx.camera.camera2.internal.compat.C0776z;
import androidx.camera.core.impl.InterfaceC1018c2;

/* loaded from: classes3.dex */
public class AeFpsRangeLegacyQuirk implements InterfaceC1018c2 {

    /* renamed from: a */
    public final Range f2771a;

    public AeFpsRangeLegacyQuirk(C0776z c0776z) {
        this.f2771a = m2869g((Range[]) c0776z.m3007a(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES));
    }

    /* renamed from: f */
    public static boolean m2866f(C0776z c0776z) {
        Integer num = (Integer) c0776z.m3007a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        return num != null && num.intValue() == 2;
    }

    /* renamed from: d */
    public final Range m2867d(Range range) {
        int iIntValue = ((Integer) range.getUpper()).intValue();
        int iIntValue2 = ((Integer) range.getLower()).intValue();
        if (((Integer) range.getUpper()).intValue() >= 1000) {
            iIntValue = ((Integer) range.getUpper()).intValue() / 1000;
        }
        if (((Integer) range.getLower()).intValue() >= 1000) {
            iIntValue2 = ((Integer) range.getLower()).intValue() / 1000;
        }
        return new Range(Integer.valueOf(iIntValue2), Integer.valueOf(iIntValue));
    }

    /* renamed from: e */
    public Range m2868e() {
        return this.f2771a;
    }

    /* renamed from: g */
    public final Range m2869g(Range[] rangeArr) {
        Range range = null;
        if (rangeArr != null && rangeArr.length != 0) {
            for (Range range2 : rangeArr) {
                Range rangeM2867d = m2867d(range2);
                if (((Integer) rangeM2867d.getUpper()).intValue() == 30 && (range == null || ((Integer) rangeM2867d.getLower()).intValue() < ((Integer) range.getLower()).intValue())) {
                    range = rangeM2867d;
                }
            }
        }
        return range;
    }
}
