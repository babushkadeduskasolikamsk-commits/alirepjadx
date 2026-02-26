package androidx.camera.core.impl;

import androidx.camera.core.AbstractC1156o;
import androidx.camera.core.CameraInfo;
import androidx.camera.core.InterfaceC1159p;
import androidx.core.util.AbstractC1614i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: androidx.camera.core.impl.l1 */
/* loaded from: classes3.dex */
public class C1053l1 implements InterfaceC1159p {

    /* renamed from: b */
    public final int f3767b;

    public C1053l1(int i11) {
        this.f3767b = i11;
    }

    @Override // androidx.camera.core.InterfaceC1159p
    /* renamed from: a */
    public List mo4196a(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            CameraInfo cameraInfo = (CameraInfo) it.next();
            AbstractC1614i.m7163b(cameraInfo instanceof InterfaceC1012b0, "The camera info doesn't contain internal implementation.");
            if (cameraInfo.mo3250e() == this.f3767b) {
                arrayList.add(cameraInfo);
            }
        }
        return arrayList;
    }

    /* renamed from: b */
    public int m4197b() {
        return this.f3767b;
    }

    @Override // androidx.camera.core.InterfaceC1159p
    public /* synthetic */ AbstractC1021d1 getIdentifier() {
        return AbstractC1156o.m4616a(this);
    }
}
