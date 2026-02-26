package com.alibaba.aliexpress.painter.util;

import java.net.InetAddress;

/* renamed from: com.alibaba.aliexpress.painter.util.g */
/* loaded from: classes4.dex */
public abstract class AbstractC4102g {
    /* renamed from: a */
    public static InetAddress m17322a(String str, String str2) {
        if (str2.startsWith("[") && str2.endsWith("]") && str2.indexOf(58) != -1) {
            str2 = str2.substring(1, str2.length() - 1);
        }
        String[] strArrSplit = str2.split("\\.");
        if (strArrSplit == null || strArrSplit.length <= 0) {
            return null;
        }
        byte[] bArr = new byte[strArrSplit.length];
        int length = strArrSplit.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            bArr[i12] = (byte) Integer.parseInt(strArrSplit[i11]);
            i11++;
            i12++;
        }
        return InetAddress.getByAddress(str, bArr);
    }
}
