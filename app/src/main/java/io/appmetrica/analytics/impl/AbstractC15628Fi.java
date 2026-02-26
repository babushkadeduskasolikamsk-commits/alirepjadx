package io.appmetrica.analytics.impl;

import com.adjust.sdk.Constants;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* renamed from: io.appmetrica.analytics.impl.Fi */
/* loaded from: classes6.dex */
public abstract class AbstractC15628Fi {
    /* renamed from: a */
    public static byte[] m53809a(String str) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance("MD5");
        messageDigest.reset();
        messageDigest.update(str.getBytes(Constants.ENCODING));
        return messageDigest.digest();
    }
}
