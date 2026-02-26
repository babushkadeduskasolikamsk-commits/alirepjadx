package u50;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import java.util.Map;
import r50.C20666b;
import v50.AbstractC22404c;
import v50.C22403b;
import v50.C22407f;

/* renamed from: u50.b */
/* loaded from: classes5.dex */
public final class C22005b {
    /* renamed from: b */
    public static C20666b m70197b(C22407f c22407f, int i11, int i12, int i13) {
        C22403b c22403bM71459a = c22407f.m71459a();
        if (c22403bM71459a == null) {
            throw new IllegalStateException();
        }
        int iM71406e = c22403bM71459a.m71406e();
        int iM71405d = c22403bM71459a.m71405d();
        int i14 = i13 << 1;
        int i15 = iM71406e + i14;
        int i16 = i14 + iM71405d;
        int iMax = Math.max(i11, i15);
        int iMax2 = Math.max(i12, i16);
        int iMin = Math.min(iMax / i15, iMax2 / i16);
        int i17 = (iMax - (iM71406e * iMin)) / 2;
        int i18 = (iMax2 - (iM71405d * iMin)) / 2;
        C20666b c20666b = new C20666b(iMax, iMax2);
        int i19 = 0;
        while (i19 < iM71405d) {
            int i21 = i17;
            int i22 = 0;
            while (i22 < iM71406e) {
                if (c22403bM71459a.m71403b(i22, i19) == 1) {
                    c20666b.m66134n(i21, i18, iMin, iMin);
                }
                i22++;
                i21 += iMin;
            }
            i19++;
            i18 += iMin;
        }
        return c20666b;
    }

    /* renamed from: a */
    public C20666b m70198a(String str, BarcodeFormat barcodeFormat, int i11, int i12, Map map) throws NumberFormatException {
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Found empty contents");
        }
        if (barcodeFormat != BarcodeFormat.QR_CODE) {
            throw new IllegalArgumentException("Can only encode QR_CODE, but got ".concat(String.valueOf(barcodeFormat)));
        }
        if (i11 < 0 || i12 < 0) {
            throw new IllegalArgumentException("Requested dimensions are too small: " + i11 + 'x' + i12);
        }
        ErrorCorrectionLevel errorCorrectionLevelValueOf = ErrorCorrectionLevel.L;
        int i13 = 4;
        if (map != null) {
            EncodeHintType encodeHintType = EncodeHintType.ERROR_CORRECTION;
            if (map.containsKey(encodeHintType)) {
                errorCorrectionLevelValueOf = ErrorCorrectionLevel.valueOf(map.get(encodeHintType).toString());
            }
            EncodeHintType encodeHintType2 = EncodeHintType.MARGIN;
            if (map.containsKey(encodeHintType2)) {
                i13 = Integer.parseInt(map.get(encodeHintType2).toString());
            }
        }
        return m70197b(AbstractC22404c.m71422n(str, errorCorrectionLevelValueOf, map), i11, i12, i13);
    }
}
