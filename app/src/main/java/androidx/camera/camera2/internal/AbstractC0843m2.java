package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCharacteristics;
import androidx.camera.camera2.internal.compat.C0751m0;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import androidx.camera.core.CameraInfo;
import androidx.camera.core.CameraSelector;
import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.InitializationException;
import androidx.camera.core.impl.InterfaceC1012b0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* renamed from: androidx.camera.camera2.internal.m2 */
/* loaded from: classes3.dex */
public abstract class AbstractC0843m2 {
    /* renamed from: a */
    public static String m3211a(C0751m0 c0751m0, Integer num, List list) {
        if (num != null && list.contains("0") && list.contains("1")) {
            if (num.intValue() == 1) {
                if (((Integer) c0751m0.m2824c("0").m3007a(CameraCharacteristics.LENS_FACING)).intValue() == 1) {
                    return "1";
                }
            } else if (num.intValue() == 0 && ((Integer) c0751m0.m2824c("1").m3007a(CameraCharacteristics.LENS_FACING)).intValue() == 0) {
                return "0";
            }
        }
        return null;
    }

    /* renamed from: b */
    public static List m3212b(C0911x c0911x, CameraSelector cameraSelector) throws InitializationException {
        String strM3211a;
        try {
            ArrayList arrayList = new ArrayList();
            List<String> listAsList = Arrays.asList(c0911x.mo3407c().m2825d());
            if (cameraSelector == null) {
                Iterator it = listAsList.iterator();
                while (it.hasNext()) {
                    arrayList.add((String) it.next());
                }
            } else {
                try {
                    strM3211a = m3211a(c0911x.mo3407c(), cameraSelector.m3491d(), listAsList);
                } catch (IllegalStateException unused) {
                    strM3211a = null;
                }
                ArrayList arrayList2 = new ArrayList();
                for (String str : listAsList) {
                    if (!str.equals(strM3211a)) {
                        arrayList2.add(c0911x.m3410f(str));
                    }
                }
                Iterator it2 = cameraSelector.m3489b(arrayList2).iterator();
                while (it2.hasNext()) {
                    arrayList.add(((InterfaceC1012b0) ((CameraInfo) it2.next())).mo3248c());
                }
            }
            return arrayList;
        } catch (CameraAccessExceptionCompat e11) {
            throw new InitializationException(AbstractC0857o2.m3227a(e11));
        } catch (CameraUnavailableException e12) {
            throw new InitializationException(e12);
        }
    }
}
