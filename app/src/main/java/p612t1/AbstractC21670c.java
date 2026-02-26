package p612t1;

import androidx.camera.core.impl.C1022d2;
import androidx.camera.extensions.internal.compat.quirk.CaptureOutputSurfaceOccupiedQuirk;
import androidx.camera.extensions.internal.compat.quirk.CrashWhenOnDisableTooSoon;
import androidx.camera.extensions.internal.compat.quirk.ExtensionDisabledQuirk;
import androidx.camera.extensions.internal.compat.quirk.GetAvailableKeysNeedsOnInit;
import java.util.ArrayList;
import java.util.List;

/* renamed from: t1.c */
/* loaded from: classes3.dex */
public abstract class AbstractC21670c {
    /* renamed from: a */
    public static List m69415a(C1022d2 c1022d2) {
        ArrayList arrayList = new ArrayList();
        if (c1022d2.m4065a(ExtensionDisabledQuirk.class, ExtensionDisabledQuirk.m4738g())) {
            arrayList.add(new ExtensionDisabledQuirk());
        }
        if (c1022d2.m4065a(CrashWhenOnDisableTooSoon.class, CrashWhenOnDisableTooSoon.m4734d())) {
            arrayList.add(new CrashWhenOnDisableTooSoon());
        }
        if (c1022d2.m4065a(GetAvailableKeysNeedsOnInit.class, GetAvailableKeysNeedsOnInit.m4739d())) {
            arrayList.add(new GetAvailableKeysNeedsOnInit());
        }
        if (c1022d2.m4065a(CaptureOutputSurfaceOccupiedQuirk.class, CaptureOutputSurfaceOccupiedQuirk.m4733d())) {
            arrayList.add(new CaptureOutputSurfaceOccupiedQuirk());
        }
        return arrayList;
    }
}
