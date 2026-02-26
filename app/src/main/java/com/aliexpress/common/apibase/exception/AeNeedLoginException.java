package com.aliexpress.common.apibase.exception;

import com.aliexpress.common.p085io.net.akita.exception.AkException;

/* loaded from: classes.dex */
public class AeNeedLoginException extends AkException {
    private AeNeedLoginException() {
    }

    private AeNeedLoginException(Throwable th2) {
        super(th2);
    }

    public AeNeedLoginException(String str) {
        super(str);
    }

    public AeNeedLoginException(String str, Throwable th2) {
        super(str, th2);
    }
}
