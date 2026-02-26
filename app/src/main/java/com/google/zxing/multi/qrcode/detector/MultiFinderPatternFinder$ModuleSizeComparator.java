package com.google.zxing.multi.qrcode.detector;

import com.google.zxing.qrcode.detector.C12625d;
import java.io.Serializable;
import java.util.Comparator;

/* loaded from: classes5.dex */
final class MultiFinderPatternFinder$ModuleSizeComparator implements Serializable, Comparator<C12625d> {
    private MultiFinderPatternFinder$ModuleSizeComparator() {
    }

    @Override // java.util.Comparator
    public int compare(C12625d c12625d, C12625d c12625d2) {
        double dM45826i = c12625d2.m45826i() - c12625d.m45826i();
        if (dM45826i < 0.0d) {
            return -1;
        }
        return dM45826i > 0.0d ? 1 : 0;
    }
}
