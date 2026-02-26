package androidx.camera.core.impl.utils;

import androidx.camera.core.FocusMeteringAction;
import androidx.camera.core.impl.InterfaceC1062n2;
import java.util.ArrayList;

/* renamed from: androidx.camera.core.impl.utils.n */
/* loaded from: classes3.dex */
public abstract class AbstractC1115n {
    /* renamed from: a */
    public static FocusMeteringAction m4399a(InterfaceC1062n2 interfaceC1062n2, FocusMeteringAction focusMeteringAction) {
        boolean z11;
        if (interfaceC1062n2 == null) {
            return focusMeteringAction;
        }
        FocusMeteringAction.C0931a c0931a = new FocusMeteringAction.C0931a(focusMeteringAction);
        boolean z12 = true;
        if (focusMeteringAction.m3526c().isEmpty() || m4400b(interfaceC1062n2, 1, 2)) {
            z11 = false;
        } else {
            c0931a.m3531c(1);
            z11 = true;
        }
        if (!focusMeteringAction.m3525b().isEmpty() && !m4400b(interfaceC1062n2, 3)) {
            c0931a.m3531c(2);
            z11 = true;
        }
        if (focusMeteringAction.m3527d().isEmpty() || m4400b(interfaceC1062n2, 4)) {
            z12 = z11;
        } else {
            c0931a.m3531c(4);
        }
        if (!z12) {
            return focusMeteringAction;
        }
        FocusMeteringAction focusMeteringActionM3530b = c0931a.m3530b();
        if (focusMeteringActionM3530b.m3526c().isEmpty() && focusMeteringActionM3530b.m3525b().isEmpty() && focusMeteringActionM3530b.m3527d().isEmpty()) {
            return null;
        }
        return c0931a.m3530b();
    }

    /* renamed from: b */
    public static boolean m4400b(InterfaceC1062n2 interfaceC1062n2, int... iArr) {
        if (interfaceC1062n2 == null) {
            return true;
        }
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i11 : iArr) {
            arrayList.add(Integer.valueOf(i11));
        }
        return interfaceC1062n2.m4210a().containsAll(arrayList);
    }
}
