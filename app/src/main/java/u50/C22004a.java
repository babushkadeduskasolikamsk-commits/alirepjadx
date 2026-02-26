package u50;

import com.google.zxing.AbstractC12602f;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.C12596b;
import com.google.zxing.C12601e;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.qrcode.decoder.C12617d;
import com.google.zxing.qrcode.decoder.C12619f;
import com.google.zxing.qrcode.detector.C12624c;
import java.util.List;
import java.util.Map;
import r50.C20666b;
import r50.C20668d;
import r50.C20670f;

/* renamed from: u50.a */
/* loaded from: classes5.dex */
public class C22004a {

    /* renamed from: b */
    public static final AbstractC12602f[] f65469b = new AbstractC12602f[0];

    /* renamed from: a */
    public final C12617d f65470a = new C12617d();

    /* renamed from: b */
    public static C20666b m70194b(C20666b c20666b) throws NotFoundException {
        int[] iArrM66131j = c20666b.m66131j();
        int[] iArrM66129f = c20666b.m66129f();
        if (iArrM66131j == null || iArrM66129f == null) {
            throw NotFoundException.getNotFoundInstance();
        }
        float fM70195c = m70195c(iArrM66131j, c20666b);
        int i11 = iArrM66131j[1];
        int i12 = iArrM66129f[1];
        int i13 = iArrM66131j[0];
        int i14 = iArrM66129f[0];
        if (i13 >= i14 || i11 >= i12) {
            throw NotFoundException.getNotFoundInstance();
        }
        int i15 = i12 - i11;
        if (i15 != i14 - i13 && (i14 = i13 + i15) >= c20666b.m66132l()) {
            throw NotFoundException.getNotFoundInstance();
        }
        int iRound = Math.round(((i14 - i13) + 1) / fM70195c);
        int iRound2 = Math.round((i15 + 1) / fM70195c);
        if (iRound <= 0 || iRound2 <= 0) {
            throw NotFoundException.getNotFoundInstance();
        }
        if (iRound2 != iRound) {
            throw NotFoundException.getNotFoundInstance();
        }
        int i16 = (int) (fM70195c / 2.0f);
        int i17 = i11 + i16;
        int i18 = i13 + i16;
        int i19 = (((int) ((iRound - 1) * fM70195c)) + i18) - i14;
        if (i19 > 0) {
            if (i19 > i16) {
                throw NotFoundException.getNotFoundInstance();
            }
            i18 -= i19;
        }
        int i21 = (((int) ((iRound2 - 1) * fM70195c)) + i17) - i12;
        if (i21 > 0) {
            if (i21 > i16) {
                throw NotFoundException.getNotFoundInstance();
            }
            i17 -= i21;
        }
        C20666b c20666b2 = new C20666b(iRound, iRound2);
        for (int i22 = 0; i22 < iRound2; i22++) {
            int i23 = ((int) (i22 * fM70195c)) + i17;
            for (int i24 = 0; i24 < iRound; i24++) {
                if (c20666b.m66128e(((int) (i24 * fM70195c)) + i18, i23)) {
                    c20666b2.m66133m(i24, i22);
                }
            }
        }
        return c20666b2;
    }

    /* renamed from: c */
    public static float m70195c(int[] iArr, C20666b c20666b) throws NotFoundException {
        int iM66130h = c20666b.m66130h();
        int iM66132l = c20666b.m66132l();
        int i11 = iArr[0];
        boolean z11 = true;
        int i12 = iArr[1];
        int i13 = 0;
        while (i11 < iM66132l && i12 < iM66130h) {
            if (z11 != c20666b.m66128e(i11, i12)) {
                i13++;
                if (i13 == 5) {
                    break;
                }
                z11 = !z11;
            }
            i11++;
            i12++;
        }
        if (i11 == iM66132l || i12 == iM66130h) {
            throw NotFoundException.getNotFoundInstance();
        }
        return (i11 - iArr[0]) / 7.0f;
    }

    /* renamed from: a */
    public final C12601e m70196a(C12596b c12596b, Map map) throws NotFoundException, ChecksumException, FormatException {
        AbstractC12602f[] abstractC12602fArrM66149b;
        C20668d c20668dM45769c;
        if (map == null || !map.containsKey(DecodeHintType.PURE_BARCODE)) {
            C20670f c20670fM45818e = new C12624c(c12596b.m45736a()).m45818e(map);
            C20668d c20668dM45769c2 = this.f65470a.m45769c(c20670fM45818e.m66148a(), map);
            abstractC12602fArrM66149b = c20670fM45818e.m66149b();
            c20668dM45769c = c20668dM45769c2;
        } else {
            c20668dM45769c = this.f65470a.m45769c(m70194b(c12596b.m45736a()), map);
            abstractC12602fArrM66149b = f65469b;
        }
        if (c20668dM45769c.m66140c() instanceof C12619f) {
            ((C12619f) c20668dM45769c.m66140c()).m45775a(abstractC12602fArrM66149b);
        }
        C12601e c12601e = new C12601e(c20668dM45769c.m66144g(), c20668dM45769c.m66141d(), abstractC12602fArrM66149b, BarcodeFormat.QR_CODE);
        List listM66138a = c20668dM45769c.m66138a();
        if (listM66138a != null) {
            c12601e.m45743c(ResultMetadataType.BYTE_SEGMENTS, listM66138a);
        }
        String strM66139b = c20668dM45769c.m66139b();
        if (strM66139b != null) {
            c12601e.m45743c(ResultMetadataType.ERROR_CORRECTION_LEVEL, strM66139b);
        }
        if (c20668dM45769c.m66145h()) {
            c12601e.m45743c(ResultMetadataType.STRUCTURED_APPEND_SEQUENCE, Integer.valueOf(c20668dM45769c.m66143f()));
            c12601e.m45743c(ResultMetadataType.STRUCTURED_APPEND_PARITY, Integer.valueOf(c20668dM45769c.m66142e()));
        }
        return c12601e;
    }
}
