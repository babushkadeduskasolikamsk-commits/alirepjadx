package androidx.camera.core;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p315j$.util.Objects;

/* renamed from: androidx.camera.core.a0 */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC0958a0 {
    /* renamed from: a */
    public static /* synthetic */ List m3789a(Object[] objArr) {
        ArrayList arrayList = new ArrayList(objArr.length);
        for (Object obj : objArr) {
            Objects.requireNonNull(obj);
            arrayList.add(obj);
        }
        return Collections.unmodifiableList(arrayList);
    }
}
