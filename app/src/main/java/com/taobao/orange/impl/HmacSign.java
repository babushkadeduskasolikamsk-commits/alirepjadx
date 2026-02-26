package com.taobao.orange.impl;

import android.content.Context;
import android.text.TextUtils;
import com.taobao.orange.OConstant;
import com.taobao.orange.inner.ISign;
import com.taobao.orange.util.OLog;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes5.dex */
public class HmacSign implements ISign {
    private static final char[] DIGITS = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    private static final String HMAC_SHA1 = "HmacSHA1";
    private static final String TAG = "HmacSign";

    private char[] encodeHex(byte[] bArr) {
        char[] cArr = new char[bArr.length << 1];
        int i11 = 0;
        for (byte b11 : bArr) {
            int i12 = i11 + 1;
            char[] cArr2 = DIGITS;
            cArr[i11] = cArr2[(b11 & 240) >>> 4];
            i11 += 2;
            cArr[i12] = cArr2[b11 & 15];
        }
        return cArr;
    }

    private String hmacSha1(String str, String str2) throws NoSuchAlgorithmException, InvalidKeyException {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                Mac mac = Mac.getInstance(HMAC_SHA1);
                mac.init(new SecretKeySpec(str2.getBytes(OConstant.UTF_8), HMAC_SHA1));
                char[] cArrEncodeHex = encodeHex(mac.doFinal(str.getBytes(OConstant.UTF_8)));
                if (cArrEncodeHex != null) {
                    return new String(cArrEncodeHex);
                }
                return null;
            } catch (Exception e11) {
                OLog.m46631e(TAG, "hmacSha1", e11, new Object[0]);
            }
        }
        return null;
    }

    @Override // com.taobao.orange.inner.ISign
    public String sign(Context context, String str, String str2, String str3, String str4) {
        return hmacSha1(str3, str2);
    }
}
