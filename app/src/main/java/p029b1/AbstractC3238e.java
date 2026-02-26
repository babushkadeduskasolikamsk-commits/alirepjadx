package p029b1;

import androidx.camera.camera2.internal.compat.quirk.CaptureSessionOnClosedNotCalledQuirk;
import androidx.camera.camera2.internal.compat.quirk.CaptureSessionShouldUseMrirQuirk;
import androidx.camera.camera2.internal.compat.quirk.CrashWhenTakingPhotoWithAutoFlashAEModeQuirk;
import androidx.camera.camera2.internal.compat.quirk.ExcludedSupportedSizesQuirk;
import androidx.camera.camera2.internal.compat.quirk.ExtraCroppingQuirk;
import androidx.camera.camera2.internal.compat.quirk.ExtraSupportedOutputSizeQuirk;
import androidx.camera.camera2.internal.compat.quirk.ExtraSupportedSurfaceCombinationsQuirk;
import androidx.camera.camera2.internal.compat.quirk.FlashAvailabilityBufferUnderflowQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCapturePixelHDRPlusQuirk;
import androidx.camera.camera2.internal.compat.quirk.InvalidVideoProfilesQuirk;
import androidx.camera.camera2.internal.compat.quirk.Nexus4AndroidLTargetAspectRatioQuirk;
import androidx.camera.camera2.internal.compat.quirk.Preview3AThreadCrashQuirk;
import androidx.camera.camera2.internal.compat.quirk.PreviewPixelHDRnetQuirk;
import androidx.camera.camera2.internal.compat.quirk.RepeatingStreamConstraintForVideoRecordingQuirk;
import androidx.camera.camera2.internal.compat.quirk.SmallDisplaySizeQuirk;
import androidx.camera.camera2.internal.compat.quirk.StillCaptureFlashStopRepeatingQuirk;
import androidx.camera.camera2.internal.compat.quirk.TextureViewIsClosedQuirk;
import androidx.camera.camera2.internal.compat.quirk.TorchIsClosedAfterImageCapturingQuirk;
import androidx.camera.camera2.internal.compat.quirk.ZslDisablerQuirk;
import androidx.camera.core.impl.C1022d2;
import java.util.ArrayList;
import java.util.List;

/* renamed from: b1.e */
/* loaded from: classes3.dex */
public abstract class AbstractC3238e {
    /* renamed from: a */
    public static List m14900a(C1022d2 c1022d2) {
        ArrayList arrayList = new ArrayList();
        if (c1022d2.m4065a(ImageCapturePixelHDRPlusQuirk.class, ImageCapturePixelHDRPlusQuirk.m2929d())) {
            arrayList.add(new ImageCapturePixelHDRPlusQuirk());
        }
        if (c1022d2.m4065a(ExtraCroppingQuirk.class, ExtraCroppingQuirk.m2897f())) {
            arrayList.add(new ExtraCroppingQuirk());
        }
        if (c1022d2.m4065a(Nexus4AndroidLTargetAspectRatioQuirk.class, Nexus4AndroidLTargetAspectRatioQuirk.m2952e())) {
            arrayList.add(new Nexus4AndroidLTargetAspectRatioQuirk());
        }
        if (c1022d2.m4065a(ExcludedSupportedSizesQuirk.class, ExcludedSupportedSizesQuirk.m2888q())) {
            arrayList.add(new ExcludedSupportedSizesQuirk());
        }
        if (c1022d2.m4065a(CrashWhenTakingPhotoWithAutoFlashAEModeQuirk.class, CrashWhenTakingPhotoWithAutoFlashAEModeQuirk.m2881d())) {
            arrayList.add(new CrashWhenTakingPhotoWithAutoFlashAEModeQuirk());
        }
        if (c1022d2.m4065a(PreviewPixelHDRnetQuirk.class, PreviewPixelHDRnetQuirk.m2957d())) {
            arrayList.add(new PreviewPixelHDRnetQuirk());
        }
        if (c1022d2.m4065a(StillCaptureFlashStopRepeatingQuirk.class, StillCaptureFlashStopRepeatingQuirk.m2969d())) {
            arrayList.add(new StillCaptureFlashStopRepeatingQuirk());
        }
        if (c1022d2.m4065a(ExtraSupportedSurfaceCombinationsQuirk.class, ExtraSupportedSurfaceCombinationsQuirk.m2906i())) {
            arrayList.add(new ExtraSupportedSurfaceCombinationsQuirk());
        }
        if (c1022d2.m4065a(FlashAvailabilityBufferUnderflowQuirk.class, FlashAvailabilityBufferUnderflowQuirk.m2912e())) {
            arrayList.add(new FlashAvailabilityBufferUnderflowQuirk());
        }
        if (c1022d2.m4065a(RepeatingStreamConstraintForVideoRecordingQuirk.class, RepeatingStreamConstraintForVideoRecordingQuirk.m2966e())) {
            arrayList.add(new RepeatingStreamConstraintForVideoRecordingQuirk());
        }
        if (c1022d2.m4065a(TextureViewIsClosedQuirk.class, TextureViewIsClosedQuirk.m2972d())) {
            arrayList.add(new TextureViewIsClosedQuirk());
        }
        if (c1022d2.m4065a(CaptureSessionOnClosedNotCalledQuirk.class, CaptureSessionOnClosedNotCalledQuirk.m2877d())) {
            arrayList.add(new CaptureSessionOnClosedNotCalledQuirk());
        }
        if (c1022d2.m4065a(TorchIsClosedAfterImageCapturingQuirk.class, TorchIsClosedAfterImageCapturingQuirk.m2979d())) {
            arrayList.add(new TorchIsClosedAfterImageCapturingQuirk());
        }
        if (c1022d2.m4065a(ZslDisablerQuirk.class, ZslDisablerQuirk.m2990g())) {
            arrayList.add(new ZslDisablerQuirk());
        }
        if (c1022d2.m4065a(ExtraSupportedOutputSizeQuirk.class, ExtraSupportedOutputSizeQuirk.m2900g())) {
            arrayList.add(new ExtraSupportedOutputSizeQuirk());
        }
        if (c1022d2.m4065a(InvalidVideoProfilesQuirk.class, InvalidVideoProfilesQuirk.m2946q())) {
            arrayList.add(new InvalidVideoProfilesQuirk());
        }
        if (c1022d2.m4065a(Preview3AThreadCrashQuirk.class, Preview3AThreadCrashQuirk.m2954d())) {
            arrayList.add(new Preview3AThreadCrashQuirk());
        }
        if (c1022d2.m4065a(SmallDisplaySizeQuirk.class, SmallDisplaySizeQuirk.m2967e())) {
            arrayList.add(new SmallDisplaySizeQuirk());
        }
        if (c1022d2.m4065a(CaptureSessionShouldUseMrirQuirk.class, CaptureSessionShouldUseMrirQuirk.m2878d())) {
            arrayList.add(new CaptureSessionShouldUseMrirQuirk());
        }
        return arrayList;
    }
}
