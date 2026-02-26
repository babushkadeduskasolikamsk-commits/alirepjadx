package com.p118ta.utdid2.device;

import com.p118ta.utdid2.android.utils.AESUtils;
import com.p118ta.utdid2.android.utils.Base64;

/* loaded from: classes.dex */
public class UTUtdidHelper {
    public String dePack(String str) {
        return AESUtils.decrypt(str);
    }

    public String pack(byte[] bArr) {
        return AESUtils.encrypt(Base64.encodeToString(bArr, 2));
    }

    public String packUtdidStr(String str) {
        return AESUtils.encrypt(str);
    }
}
