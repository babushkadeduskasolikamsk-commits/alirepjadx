package com.alibaba.aliexpress.gundam.ocean.exception;

/* loaded from: classes3.dex */
public class GdmNeedLoginException extends GdmBaseException {
    private GdmNeedLoginException() {
    }

    private GdmNeedLoginException(Throwable th2) {
        super(th2);
    }

    public GdmNeedLoginException(String str) {
        super(str);
    }

    public GdmNeedLoginException(String str, Throwable th2) {
        super(str, th2);
    }
}
