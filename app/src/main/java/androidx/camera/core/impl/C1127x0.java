package androidx.camera.core.impl;

import androidx.camera.core.DynamicRange;
import androidx.core.util.AbstractC1614i;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.camera.core.impl.x0 */
/* loaded from: classes3.dex */
public final class C1127x0 {

    /* renamed from: a */
    public static final C1127x0 f3936a = new C1127x0();

    /* renamed from: c */
    public static final boolean m4442c(DynamicRange dynamicRangeToTest, Set fullySpecifiedDynamicRanges) {
        Object next;
        Intrinsics.checkNotNullParameter(dynamicRangeToTest, "dynamicRangeToTest");
        Intrinsics.checkNotNullParameter(fullySpecifiedDynamicRanges, "fullySpecifiedDynamicRanges");
        if (dynamicRangeToTest.m3523e()) {
            return fullySpecifiedDynamicRanges.contains(dynamicRangeToTest);
        }
        Iterator it = fullySpecifiedDynamicRanges.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (f3936a.m4445d(dynamicRangeToTest, (DynamicRange) next)) {
                break;
            }
        }
        return next != null;
    }

    /* renamed from: a */
    public final boolean m4443a(DynamicRange dynamicRange, DynamicRange dynamicRange2) {
        AbstractC1614i.m7171j(dynamicRange2.m3523e(), "Fully specified range is not actually fully specified.");
        return dynamicRange.m3520a() == 0 || dynamicRange.m3520a() == dynamicRange2.m3520a();
    }

    /* renamed from: b */
    public final boolean m4444b(DynamicRange dynamicRange, DynamicRange dynamicRange2) {
        AbstractC1614i.m7171j(dynamicRange2.m3523e(), "Fully specified range is not actually fully specified.");
        int iM3521b = dynamicRange.m3521b();
        if (iM3521b == 0) {
            return true;
        }
        int iM3521b2 = dynamicRange2.m3521b();
        return (iM3521b == 2 && iM3521b2 != 1) || iM3521b == iM3521b2;
    }

    /* renamed from: d */
    public final boolean m4445d(DynamicRange dynamicRange, DynamicRange dynamicRange2) {
        return m4443a(dynamicRange, dynamicRange2) && m4444b(dynamicRange, dynamicRange2);
    }
}
