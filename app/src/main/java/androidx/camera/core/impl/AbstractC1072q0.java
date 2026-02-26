package androidx.camera.core.impl;

import androidx.camera.core.AbstractC0967c1;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Set;

/* renamed from: androidx.camera.core.impl.q0 */
/* loaded from: classes3.dex */
public abstract class AbstractC1072q0 {

    /* renamed from: a */
    public static final Set f3805a = Collections.unmodifiableSet(EnumSet.of(CameraCaptureMetaData$AfState.PASSIVE_FOCUSED, CameraCaptureMetaData$AfState.PASSIVE_NOT_FOCUSED, CameraCaptureMetaData$AfState.LOCKED_FOCUSED, CameraCaptureMetaData$AfState.LOCKED_NOT_FOCUSED));

    /* renamed from: b */
    public static final Set f3806b = Collections.unmodifiableSet(EnumSet.of(CameraCaptureMetaData$AwbState.CONVERGED, CameraCaptureMetaData$AwbState.UNKNOWN));

    /* renamed from: c */
    public static final Set f3807c;

    /* renamed from: d */
    public static final Set f3808d;

    static {
        CameraCaptureMetaData$AeState cameraCaptureMetaData$AeState = CameraCaptureMetaData$AeState.CONVERGED;
        CameraCaptureMetaData$AeState cameraCaptureMetaData$AeState2 = CameraCaptureMetaData$AeState.FLASH_REQUIRED;
        CameraCaptureMetaData$AeState cameraCaptureMetaData$AeState3 = CameraCaptureMetaData$AeState.UNKNOWN;
        Set setUnmodifiableSet = Collections.unmodifiableSet(EnumSet.of(cameraCaptureMetaData$AeState, cameraCaptureMetaData$AeState2, cameraCaptureMetaData$AeState3));
        f3807c = setUnmodifiableSet;
        EnumSet enumSetCopyOf = EnumSet.copyOf((Collection) setUnmodifiableSet);
        enumSetCopyOf.remove(cameraCaptureMetaData$AeState2);
        enumSetCopyOf.remove(cameraCaptureMetaData$AeState3);
        f3808d = Collections.unmodifiableSet(enumSetCopyOf);
    }

    /* renamed from: a */
    public static boolean m4236a(InterfaceC1071q interfaceC1071q, boolean z11) {
        boolean z12 = interfaceC1071q.mo3156i() == CameraCaptureMetaData$AfMode.OFF || interfaceC1071q.mo3156i() == CameraCaptureMetaData$AfMode.UNKNOWN || f3805a.contains(interfaceC1071q.mo3154g());
        boolean z13 = interfaceC1071q.mo3153f() == CameraCaptureMetaData$AeMode.OFF;
        boolean z14 = !z11 ? !(z13 || f3807c.contains(interfaceC1071q.mo3157j())) : !(z13 || f3808d.contains(interfaceC1071q.mo3157j()));
        boolean z15 = interfaceC1071q.mo3151d() == CameraCaptureMetaData$AwbMode.OFF || f3806b.contains(interfaceC1071q.mo3155h());
        AbstractC0967c1.m3806a("ConvergenceUtils", "checkCaptureResult, AE=" + interfaceC1071q.mo3157j() + " AF =" + interfaceC1071q.mo3154g() + " AWB=" + interfaceC1071q.mo3155h());
        return z12 && z14 && z15;
    }
}
