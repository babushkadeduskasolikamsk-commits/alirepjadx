package com.aliexpress.common.apibase.util;

import com.aliexpress.common.apibase.exception.AeBusinessException;
import com.aliexpress.service.utils.AbstractC8191j;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Locale;

/* loaded from: classes4.dex */
public class PriceUtil {
    public static String cent2Currency(long j11) {
        return AbstractC8191j.m30871a(div(j11, 100L, 2), 2);
    }

    private static double div(long j11, long j12, int i11) {
        return new BigDecimal(j11).divide(new BigDecimal(j12), i11, 4).doubleValue();
    }

    public static String xform2Currency(float f11) {
        return AbstractC8191j.m30872b(f11, 2);
    }

    public static float xform2Float(String str) throws AeBusinessException {
        NumberFormat numberFormat = NumberFormat.getInstance(Locale.US);
        numberFormat.setGroupingUsed(true);
        try {
            return numberFormat.parse(str).floatValue();
        } catch (Exception e11) {
            throw new AeBusinessException("Currency priceHtml cannot parsed to number.", e11);
        }
    }

    public static String xform2Currency(String str) throws AeBusinessException {
        return xform2Currency(xform2Float(str));
    }
}
