package com.alibaba.aliexpress.gundam.ocean.exception;

import com.aliexpress.service.utils.AbstractC8190i;
import p426n7.AbstractC19397a;

/* loaded from: classes.dex */
public class GdmServerStatusException extends GdmBaseException {
    private static final String TAG = "AerverStatusException";
    private static final long serialVersionUID = 8831634121316777078L;
    public String apiName;
    public int code;

    private GdmServerStatusException() {
    }

    public <T> T getServerError(Class<T> cls) {
        try {
            return (T) AbstractC19397a.m62158b(getMessage(), cls);
        } catch (Exception e11) {
            e11.printStackTrace();
            AbstractC8190i.m30865c(TAG, "parse error:" + getMessage(), new Object[0]);
            return null;
        }
    }

    private GdmServerStatusException(Throwable th2) {
        super(th2);
    }

    public GdmServerStatusException(int i11, String str, String str2) {
        super(str);
        this.code = i11;
        this.apiName = str2;
    }

    public GdmServerStatusException(int i11, String str, Throwable th2, String str2) {
        super(str, th2);
        this.code = i11;
        this.apiName = str2;
    }
}
