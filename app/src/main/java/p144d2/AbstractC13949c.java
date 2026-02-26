package p144d2;

import androidx.camera.core.impl.C1022d2;
import androidx.camera.view.internal.compat.quirk.SurfaceViewNotCroppedByParentQuirk;
import androidx.camera.view.internal.compat.quirk.SurfaceViewStretchedQuirk;
import java.util.ArrayList;
import java.util.List;

/* renamed from: d2.c */
/* loaded from: classes3.dex */
public abstract class AbstractC13949c {
    /* renamed from: a */
    public static List m49388a(C1022d2 c1022d2) {
        ArrayList arrayList = new ArrayList();
        if (c1022d2.m4065a(SurfaceViewStretchedQuirk.class, SurfaceViewStretchedQuirk.m5431g())) {
            arrayList.add(new SurfaceViewStretchedQuirk());
        }
        if (c1022d2.m4065a(SurfaceViewNotCroppedByParentQuirk.class, SurfaceViewNotCroppedByParentQuirk.m5427d())) {
            arrayList.add(new SurfaceViewNotCroppedByParentQuirk());
        }
        return arrayList;
    }
}
