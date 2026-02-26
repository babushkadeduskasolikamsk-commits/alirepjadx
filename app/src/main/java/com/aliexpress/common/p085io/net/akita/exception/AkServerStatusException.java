package com.aliexpress.common.p085io.net.akita.exception;

import com.aliexpress.service.utils.AbstractC8190i;
import p426n7.AbstractC19397a;

/* loaded from: classes.dex */
public class AkServerStatusException extends AkException {
    private static final String TAG = "AkServerStatusException";
    private static final long serialVersionUID = 8831634121316777078L;
    public String apiName;
    public int code;

    private AkServerStatusException() {
    }

    public <T> T getServerError(Class<T> cls) {
        try {
            return (T) AbstractC19397a.m62158b(getMessage(), cls);
        } catch (Exception e11) {
            AbstractC8190i.m30866d("", e11, new Object[0]);
            AbstractC8190i.m30865c(TAG, "parse error:" + getMessage(), new Object[0]);
            return null;
        }
    }

    private AkServerStatusException(Throwable th2) {
        super(th2);
    }

    public AkServerStatusException(int i11, String str, String str2) {
        super(str);
        this.code = i11;
        this.apiName = str2;
    }

    public AkServerStatusException(int i11, String str, Throwable th2, String str2) {
        super(str, th2);
        this.code = i11;
        this.apiName = str2;
    }
}
