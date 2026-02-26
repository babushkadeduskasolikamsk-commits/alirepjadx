package com.google.zxing.multi.qrcode;

import com.google.zxing.C12601e;
import com.google.zxing.ResultMetadataType;
import java.io.Serializable;
import java.util.Comparator;
import java.util.Map;

/* loaded from: classes5.dex */
final class QRCodeMultiReader$SAComparator implements Serializable, Comparator<C12601e> {
    private QRCodeMultiReader$SAComparator() {
    }

    @Override // java.util.Comparator
    public int compare(C12601e c12601e, C12601e c12601e2) {
        Map mapM45741a = c12601e.m45741a();
        ResultMetadataType resultMetadataType = ResultMetadataType.STRUCTURED_APPEND_SEQUENCE;
        return Integer.compare(((Integer) mapM45741a.get(resultMetadataType)).intValue(), ((Integer) c12601e2.m45741a().get(resultMetadataType)).intValue());
    }
}
