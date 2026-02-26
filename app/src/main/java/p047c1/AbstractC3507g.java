package p047c1;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import androidx.camera.camera2.internal.compat.quirk.FlashAvailabilityBufferUnderflowQuirk;
import androidx.camera.core.AbstractC0967c1;
import java.nio.BufferUnderflowException;
import p029b1.AbstractC3237d;

/* renamed from: c1.g */
/* loaded from: classes3.dex */
public abstract class AbstractC3507g {
    /* renamed from: a */
    public static boolean m15471a(InterfaceC3503c interfaceC3503c) {
        return m15472b(false, interfaceC3503c);
    }

    /* renamed from: b */
    public static boolean m15472b(boolean z11, InterfaceC3503c interfaceC3503c) {
        Boolean bool;
        try {
            bool = (Boolean) interfaceC3503c.mo3359a(CameraCharacteristics.FLASH_INFO_AVAILABLE);
        } catch (BufferUnderflowException e11) {
            if (AbstractC3237d.m14898b(FlashAvailabilityBufferUnderflowQuirk.class) != null) {
                AbstractC0967c1.m3806a("FlashAvailability", String.format("Device is known to throw an exception while checking flash availability. Flash is not available. [Manufacturer: %s, Model: %s, API Level: %d].", Build.MANUFACTURER, Build.MODEL, Integer.valueOf(Build.VERSION.SDK_INT)));
            } else {
                AbstractC0967c1.m3809d("FlashAvailability", String.format("Exception thrown while checking for flash availability on device not known to throw exceptions during this check. Please file an issue at https://issuetracker.google.com/issues/new?component=618491&template=1257717 with this error message [Manufacturer: %s, Model: %s, API Level: %d].\nFlash is not available.", Build.MANUFACTURER, Build.MODEL, Integer.valueOf(Build.VERSION.SDK_INT)), e11);
            }
            if (z11) {
                throw e11;
            }
            bool = Boolean.FALSE;
        }
        if (bool == null) {
            AbstractC0967c1.m3817l("FlashAvailability", "Characteristics did not contain key FLASH_INFO_AVAILABLE. Flash is not available.");
        }
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }
}
