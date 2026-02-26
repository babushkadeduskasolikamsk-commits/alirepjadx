package p729x1;

import androidx.camera.core.impl.C1022d2;
import androidx.camera.video.internal.compat.quirk.AudioEncoderIgnoresInputTimestampQuirk;
import androidx.camera.video.internal.compat.quirk.AudioTimestampFramePositionIncorrectQuirk;
import androidx.camera.video.internal.compat.quirk.CameraUseInconsistentTimebaseQuirk;
import androidx.camera.video.internal.compat.quirk.CodecStuckOnFlushQuirk;
import androidx.camera.video.internal.compat.quirk.DeactivateEncoderSurfaceBeforeStopEncoderQuirk;
import androidx.camera.video.internal.compat.quirk.EncoderNotUsePersistentInputSurfaceQuirk;
import androidx.camera.video.internal.compat.quirk.ExcludeStretchedVideoQualityQuirk;
import androidx.camera.video.internal.compat.quirk.ExtraSupportedQualityQuirk;
import androidx.camera.video.internal.compat.quirk.ExtraSupportedResolutionQuirk;
import androidx.camera.video.internal.compat.quirk.MediaCodecInfoReportIncorrectInfoQuirk;
import androidx.camera.video.internal.compat.quirk.MediaFormatMustNotUseFrameRateToFindEncoderQuirk;
import androidx.camera.video.internal.compat.quirk.MediaStoreVideoCannotWrite;
import androidx.camera.video.internal.compat.quirk.NegativeLatLongSavesIncorrectlyQuirk;
import androidx.camera.video.internal.compat.quirk.ReportedVideoQualityNotSupportedQuirk;
import androidx.camera.video.internal.compat.quirk.SignalEosOutputBufferNotComeQuirk;
import androidx.camera.video.internal.compat.quirk.SizeCannotEncodeVideoQuirk;
import androidx.camera.video.internal.compat.quirk.StopCodecAfterSurfaceRemovalCrashMediaServerQuirk;
import androidx.camera.video.internal.compat.quirk.StretchedVideoResolutionQuirk;
import androidx.camera.video.internal.compat.quirk.VideoEncoderCrashQuirk;
import androidx.camera.video.internal.compat.quirk.VideoEncoderSuspendDoesNotIncludeSuspendTimeQuirk;
import java.util.ArrayList;
import java.util.List;

/* renamed from: x1.d */
/* loaded from: classes3.dex */
public abstract class AbstractC22874d {
    /* renamed from: a */
    public static List m72511a(C1022d2 c1022d2) {
        ArrayList arrayList = new ArrayList();
        if (c1022d2.m4065a(MediaFormatMustNotUseFrameRateToFindEncoderQuirk.class, MediaFormatMustNotUseFrameRateToFindEncoderQuirk.m5032d())) {
            arrayList.add(new MediaFormatMustNotUseFrameRateToFindEncoderQuirk());
        }
        if (c1022d2.m4065a(MediaCodecInfoReportIncorrectInfoQuirk.class, MediaCodecInfoReportIncorrectInfoQuirk.m5031m())) {
            arrayList.add(new MediaCodecInfoReportIncorrectInfoQuirk());
        }
        if (c1022d2.m4065a(DeactivateEncoderSurfaceBeforeStopEncoderQuirk.class, DeactivateEncoderSurfaceBeforeStopEncoderQuirk.m5004d())) {
            arrayList.add(new DeactivateEncoderSurfaceBeforeStopEncoderQuirk());
        }
        if (c1022d2.m4065a(CameraUseInconsistentTimebaseQuirk.class, CameraUseInconsistentTimebaseQuirk.m4999f())) {
            arrayList.add(new CameraUseInconsistentTimebaseQuirk());
        }
        if (c1022d2.m4065a(ReportedVideoQualityNotSupportedQuirk.class, ReportedVideoQualityNotSupportedQuirk.m5042i())) {
            arrayList.add(new ReportedVideoQualityNotSupportedQuirk());
        }
        if (c1022d2.m4065a(EncoderNotUsePersistentInputSurfaceQuirk.class, EncoderNotUsePersistentInputSurfaceQuirk.m5005d())) {
            arrayList.add(new EncoderNotUsePersistentInputSurfaceQuirk());
        }
        if (c1022d2.m4065a(VideoEncoderCrashQuirk.class, VideoEncoderCrashQuirk.m5056e())) {
            arrayList.add(new VideoEncoderCrashQuirk());
        }
        if (c1022d2.m4065a(ExcludeStretchedVideoQualityQuirk.class, ExcludeStretchedVideoQualityQuirk.m5013k())) {
            arrayList.add(new ExcludeStretchedVideoQualityQuirk());
        }
        if (c1022d2.m4065a(MediaStoreVideoCannotWrite.class, MediaStoreVideoCannotWrite.m5035f())) {
            arrayList.add(new MediaStoreVideoCannotWrite());
        }
        if (c1022d2.m4065a(AudioEncoderIgnoresInputTimestampQuirk.class, AudioEncoderIgnoresInputTimestampQuirk.m4988e())) {
            arrayList.add(new AudioEncoderIgnoresInputTimestampQuirk());
        }
        if (c1022d2.m4065a(VideoEncoderSuspendDoesNotIncludeSuspendTimeQuirk.class, VideoEncoderSuspendDoesNotIncludeSuspendTimeQuirk.m5057d())) {
            arrayList.add(new VideoEncoderSuspendDoesNotIncludeSuspendTimeQuirk());
        }
        if (c1022d2.m4065a(NegativeLatLongSavesIncorrectlyQuirk.class, NegativeLatLongSavesIncorrectlyQuirk.m5036d())) {
            arrayList.add(new NegativeLatLongSavesIncorrectlyQuirk());
        }
        if (c1022d2.m4065a(AudioTimestampFramePositionIncorrectQuirk.class, AudioTimestampFramePositionIncorrectQuirk.m4996k())) {
            arrayList.add(new AudioTimestampFramePositionIncorrectQuirk());
        }
        if (c1022d2.m4065a(ExtraSupportedResolutionQuirk.class, ExtraSupportedResolutionQuirk.m5021e())) {
            arrayList.add(new ExtraSupportedResolutionQuirk());
        }
        if (c1022d2.m4065a(StretchedVideoResolutionQuirk.class, StretchedVideoResolutionQuirk.m5053f())) {
            arrayList.add(new StretchedVideoResolutionQuirk());
        }
        if (c1022d2.m4065a(CodecStuckOnFlushQuirk.class, CodecStuckOnFlushQuirk.m5002f())) {
            arrayList.add(new CodecStuckOnFlushQuirk());
        }
        if (c1022d2.m4065a(StopCodecAfterSurfaceRemovalCrashMediaServerQuirk.class, StopCodecAfterSurfaceRemovalCrashMediaServerQuirk.m5051e())) {
            arrayList.add(new StopCodecAfterSurfaceRemovalCrashMediaServerQuirk());
        }
        if (c1022d2.m4065a(ExtraSupportedQualityQuirk.class, ExtraSupportedQualityQuirk.m5017h())) {
            arrayList.add(new ExtraSupportedQualityQuirk());
        }
        if (c1022d2.m4065a(SignalEosOutputBufferNotComeQuirk.class, SignalEosOutputBufferNotComeQuirk.m5044e())) {
            arrayList.add(new SignalEosOutputBufferNotComeQuirk());
        }
        if (c1022d2.m4065a(SizeCannotEncodeVideoQuirk.class, SizeCannotEncodeVideoQuirk.m5047h())) {
            arrayList.add(new SizeCannotEncodeVideoQuirk());
        }
        return arrayList;
    }
}
