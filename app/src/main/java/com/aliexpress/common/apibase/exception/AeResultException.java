package com.aliexpress.common.apibase.exception;

import com.aliexpress.common.p085io.net.akita.exception.AkException;
import com.aliexpress.service.app.AbstractC8160a;
import com.aliexpress.service.utils.AbstractC8194m;
import p563rq.AbstractC20861f;

/* loaded from: classes.dex */
public class AeResultException extends AkException {
    public static final String CODE_99999 = "AddressList Empty";
    public String apiName;
    public String code;
    public String serverErrorCode;
    public String traceId;

    private AeResultException() {
    }

    @Override // java.lang.Throwable
    public String getLocalizedMessage() {
        return "url: " + this.apiName + ", code: " + this.code + ", message: " + getMessage();
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String message = super.getMessage();
        return (!AbstractC8194m.m30885f(message) || AbstractC8160a.m30717b() == null) ? message : AbstractC8160a.m30717b().getString(AbstractC20861f.f61762E);
    }

    private AeResultException(Throwable th2) {
        super(th2);
    }

    public AeResultException(String str, String str2) {
        super(str);
        this.code = "500";
        this.apiName = str2;
    }

    public AeResultException(String str, String str2, String str3) {
        super(str2);
        this.code = str;
        this.apiName = str3;
    }

    public AeResultException(String str, String str2, String str3, String str4) {
        super(str2);
        this.code = str;
        this.serverErrorCode = str3;
        this.apiName = str4;
    }

    public AeResultException(String str, String str2, String str3, String str4, String str5) {
        super(str2);
        this.code = str;
        this.serverErrorCode = str3;
        this.traceId = str4;
        this.apiName = str5;
    }
}
