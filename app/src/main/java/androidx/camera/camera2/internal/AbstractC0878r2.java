package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCaptureSession;
import androidx.camera.core.impl.AbstractC1059n;
import androidx.camera.core.impl.AbstractC1063o;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: androidx.camera.camera2.internal.r2 */
/* loaded from: classes3.dex */
public abstract class AbstractC0878r2 {
    /* renamed from: a */
    public static CameraCaptureSession.CaptureCallback m3239a(AbstractC1059n abstractC1059n) {
        if (abstractC1059n == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        m3240b(abstractC1059n, arrayList);
        return arrayList.size() == 1 ? (CameraCaptureSession.CaptureCallback) arrayList.get(0) : AbstractC0888t0.m3276a(arrayList);
    }

    /* renamed from: b */
    public static void m3240b(AbstractC1059n abstractC1059n, List list) {
        if (abstractC1059n instanceof AbstractC1063o.a) {
            Iterator it = ((AbstractC1063o.a) abstractC1059n).m4220e().iterator();
            while (it.hasNext()) {
                m3240b((AbstractC1059n) it.next(), list);
            }
        } else if (abstractC1059n instanceof C0871q2) {
            list.add(((C0871q2) abstractC1059n).m3236f());
        } else {
            list.add(new C0864p2(abstractC1059n));
        }
    }
}
