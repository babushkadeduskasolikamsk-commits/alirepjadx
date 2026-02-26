package p029b1;

import androidx.camera.camera2.internal.compat.C0776z;
import androidx.camera.camera2.internal.compat.quirk.AbnormalStreamWhenImageAnalysisBindWithTemplateRecordQuirk;
import androidx.camera.camera2.internal.compat.quirk.AeFpsRangeLegacyQuirk;
import androidx.camera.camera2.internal.compat.quirk.AfRegionFlipHorizontallyQuirk;
import androidx.camera.camera2.internal.compat.quirk.AspectRatioLegacyApi21Quirk;
import androidx.camera.camera2.internal.compat.quirk.CamcorderProfileResolutionQuirk;
import androidx.camera.camera2.internal.compat.quirk.CameraNoResponseWhenEnablingFlashQuirk;
import androidx.camera.camera2.internal.compat.quirk.CaptureNoResponseQuirk;
import androidx.camera.camera2.internal.compat.quirk.CaptureSessionStuckQuirk;
import androidx.camera.camera2.internal.compat.quirk.ConfigureSurfaceToSecondarySessionFailQuirk;
import androidx.camera.camera2.internal.compat.quirk.FlashTooSlowQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureFailWithAutoFlashQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureFailedForVideoSnapshotQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureFailedWhenVideoCaptureIsBoundQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureFlashNotFireQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureWashedOutImageQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureWithFlashUnderexposureQuirk;
import androidx.camera.camera2.internal.compat.quirk.IncorrectCaptureStateQuirk;
import androidx.camera.camera2.internal.compat.quirk.JpegCaptureDownsizingQuirk;
import androidx.camera.camera2.internal.compat.quirk.JpegHalCorruptImageQuirk;
import androidx.camera.camera2.internal.compat.quirk.LegacyCameraOutputConfigNullPointerQuirk;
import androidx.camera.camera2.internal.compat.quirk.LegacyCameraSurfaceCleanupQuirk;
import androidx.camera.camera2.internal.compat.quirk.PreviewDelayWhenVideoCaptureIsBoundQuirk;
import androidx.camera.camera2.internal.compat.quirk.PreviewOrientationIncorrectQuirk;
import androidx.camera.camera2.internal.compat.quirk.PreviewStretchWhenVideoCaptureIsBoundQuirk;
import androidx.camera.camera2.internal.compat.quirk.TemporalNoiseQuirk;
import androidx.camera.camera2.internal.compat.quirk.TorchFlashRequiredFor3aUpdateQuirk;
import androidx.camera.camera2.internal.compat.quirk.YuvImageOnePixelShiftQuirk;
import androidx.camera.core.AbstractC0967c1;
import androidx.camera.core.impl.C1022d2;
import androidx.camera.core.impl.C1026e2;
import androidx.camera.core.impl.C1034g2;
import java.util.ArrayList;

/* renamed from: b1.a */
/* loaded from: classes3.dex */
public abstract class AbstractC3234a {
    /* renamed from: a */
    public static C1034g2 m14894a(String str, C0776z c0776z) {
        C1022d2 c1022d2M4079a = C1026e2.m4078b().m4079a();
        ArrayList arrayList = new ArrayList();
        if (c1022d2M4079a.m4065a(AeFpsRangeLegacyQuirk.class, AeFpsRangeLegacyQuirk.m2866f(c0776z))) {
            arrayList.add(new AeFpsRangeLegacyQuirk(c0776z));
        }
        if (c1022d2M4079a.m4065a(AspectRatioLegacyApi21Quirk.class, AspectRatioLegacyApi21Quirk.m2871e(c0776z))) {
            arrayList.add(new AspectRatioLegacyApi21Quirk());
        }
        if (c1022d2M4079a.m4065a(JpegHalCorruptImageQuirk.class, JpegHalCorruptImageQuirk.m2948d(c0776z))) {
            arrayList.add(new JpegHalCorruptImageQuirk());
        }
        if (c1022d2M4079a.m4065a(JpegCaptureDownsizingQuirk.class, JpegCaptureDownsizingQuirk.m2947d(c0776z))) {
            arrayList.add(new JpegCaptureDownsizingQuirk());
        }
        if (c1022d2M4079a.m4065a(CamcorderProfileResolutionQuirk.class, CamcorderProfileResolutionQuirk.m2873e(c0776z))) {
            arrayList.add(new CamcorderProfileResolutionQuirk(c0776z));
        }
        if (c1022d2M4079a.m4065a(CaptureNoResponseQuirk.class, CaptureNoResponseQuirk.m2876d(c0776z))) {
            arrayList.add(new CaptureNoResponseQuirk());
        }
        if (c1022d2M4079a.m4065a(LegacyCameraOutputConfigNullPointerQuirk.class, LegacyCameraOutputConfigNullPointerQuirk.m2949d(c0776z))) {
            arrayList.add(new LegacyCameraOutputConfigNullPointerQuirk());
        }
        if (c1022d2M4079a.m4065a(LegacyCameraSurfaceCleanupQuirk.class, LegacyCameraSurfaceCleanupQuirk.m2951e(c0776z))) {
            arrayList.add(new LegacyCameraSurfaceCleanupQuirk());
        }
        if (c1022d2M4079a.m4065a(ImageCaptureWashedOutImageQuirk.class, ImageCaptureWashedOutImageQuirk.m2930d(c0776z))) {
            arrayList.add(new ImageCaptureWashedOutImageQuirk());
        }
        if (c1022d2M4079a.m4065a(CameraNoResponseWhenEnablingFlashQuirk.class, CameraNoResponseWhenEnablingFlashQuirk.m2875d(c0776z))) {
            arrayList.add(new CameraNoResponseWhenEnablingFlashQuirk());
        }
        if (c1022d2M4079a.m4065a(YuvImageOnePixelShiftQuirk.class, YuvImageOnePixelShiftQuirk.m2986j(c0776z))) {
            arrayList.add(new YuvImageOnePixelShiftQuirk());
        }
        if (c1022d2M4079a.m4065a(FlashTooSlowQuirk.class, FlashTooSlowQuirk.m2914e(c0776z))) {
            arrayList.add(new FlashTooSlowQuirk());
        }
        if (c1022d2M4079a.m4065a(AfRegionFlipHorizontallyQuirk.class, AfRegionFlipHorizontallyQuirk.m2870d(c0776z))) {
            arrayList.add(new AfRegionFlipHorizontallyQuirk());
        }
        if (c1022d2M4079a.m4065a(ConfigureSurfaceToSecondarySessionFailQuirk.class, ConfigureSurfaceToSecondarySessionFailQuirk.m2880d(c0776z))) {
            arrayList.add(new ConfigureSurfaceToSecondarySessionFailQuirk());
        }
        if (c1022d2M4079a.m4065a(PreviewOrientationIncorrectQuirk.class, PreviewOrientationIncorrectQuirk.m2956d(c0776z))) {
            arrayList.add(new PreviewOrientationIncorrectQuirk());
        }
        if (c1022d2M4079a.m4065a(CaptureSessionStuckQuirk.class, CaptureSessionStuckQuirk.m2879d(c0776z))) {
            arrayList.add(new CaptureSessionStuckQuirk());
        }
        if (c1022d2M4079a.m4065a(ImageCaptureFlashNotFireQuirk.class, ImageCaptureFlashNotFireQuirk.m2928d(c0776z))) {
            arrayList.add(new ImageCaptureFlashNotFireQuirk());
        }
        if (c1022d2M4079a.m4065a(ImageCaptureWithFlashUnderexposureQuirk.class, ImageCaptureWithFlashUnderexposureQuirk.m2931d(c0776z))) {
            arrayList.add(new ImageCaptureWithFlashUnderexposureQuirk());
        }
        if (c1022d2M4079a.m4065a(ImageCaptureFailWithAutoFlashQuirk.class, ImageCaptureFailWithAutoFlashQuirk.m2915d(c0776z))) {
            arrayList.add(new ImageCaptureFailWithAutoFlashQuirk());
        }
        if (c1022d2M4079a.m4065a(IncorrectCaptureStateQuirk.class, IncorrectCaptureStateQuirk.m2932d(c0776z))) {
            arrayList.add(new IncorrectCaptureStateQuirk());
        }
        if (c1022d2M4079a.m4065a(TorchFlashRequiredFor3aUpdateQuirk.class, TorchFlashRequiredFor3aUpdateQuirk.m2977i(c0776z))) {
            arrayList.add(new TorchFlashRequiredFor3aUpdateQuirk(c0776z));
        }
        if (c1022d2M4079a.m4065a(PreviewStretchWhenVideoCaptureIsBoundQuirk.class, PreviewStretchWhenVideoCaptureIsBoundQuirk.m2964j())) {
            arrayList.add(new PreviewStretchWhenVideoCaptureIsBoundQuirk());
        }
        if (c1022d2M4079a.m4065a(PreviewDelayWhenVideoCaptureIsBoundQuirk.class, PreviewDelayWhenVideoCaptureIsBoundQuirk.m2955d())) {
            arrayList.add(new PreviewDelayWhenVideoCaptureIsBoundQuirk());
        }
        if (c1022d2M4079a.m4065a(ImageCaptureFailedWhenVideoCaptureIsBoundQuirk.class, ImageCaptureFailedWhenVideoCaptureIsBoundQuirk.m2926k())) {
            arrayList.add(new ImageCaptureFailedWhenVideoCaptureIsBoundQuirk());
        }
        if (c1022d2M4079a.m4065a(TemporalNoiseQuirk.class, TemporalNoiseQuirk.m2971e(c0776z))) {
            arrayList.add(new TemporalNoiseQuirk());
        }
        if (c1022d2M4079a.m4065a(ImageCaptureFailedForVideoSnapshotQuirk.class, ImageCaptureFailedForVideoSnapshotQuirk.m2918f())) {
            arrayList.add(new ImageCaptureFailedForVideoSnapshotQuirk());
        }
        if (c1022d2M4079a.m4065a(AbnormalStreamWhenImageAnalysisBindWithTemplateRecordQuirk.class, AbnormalStreamWhenImageAnalysisBindWithTemplateRecordQuirk.m2864e())) {
            arrayList.add(new AbnormalStreamWhenImageAnalysisBindWithTemplateRecordQuirk());
        }
        C1034g2 c1034g2 = new C1034g2(arrayList);
        AbstractC0967c1.m3806a("CameraQuirks", "camera2 CameraQuirks = " + C1034g2.m4098d(c1034g2));
        return c1034g2;
    }
}
