package com.p118ta.utdid2.device;

import com.p118ta.utdid2.android.utils.AESUtils;
import com.p118ta.utdid2.android.utils.Base64;
import com.p118ta.utdid2.android.utils.StringUtils;

/* loaded from: classes.dex */
public class UTUtdidHelper2 {
    public String dePack(String str) {
        return AESUtils.decrypt(str);
    }

    public String dePackWithBase64(String str) {
        String strDecrypt = AESUtils.decrypt(str);
        if (!StringUtils.isEmpty(strDecrypt)) {
            try {
                return new String(Base64.decode(strDecrypt, 0));
            } catch (IllegalArgumentException unused) {
            }
        }
        return null;
    }
}
