package com.alibaba.aliexpress.gundam.ocean.exception;

/* loaded from: classes.dex */
public class GdmRequestException extends GdmBaseException {
    public static final int CODE_IO_EXCEPTION = 1005;
    public static final int CODE_JSONPROCESS_EXCEPTION = 1004;
    public static final int CODE_NO_NETWORK = 65530;
    public static final int CODE_UNKOWN_ERROR = 1099;
    private static final long serialVersionUID = -2431196726844826744L;
    public String apiName;
    public int code;

    private GdmRequestException() {
        this.code = 0;
        this.apiName = "";
    }

    @Override // java.lang.Throwable
    public String toString() {
        return "[" + this.code + "] " + super.toString();
    }

    private GdmRequestException(Throwable th2) {
        super(th2);
        this.code = 0;
        this.apiName = "";
    }

    public GdmRequestException(int i11, String str, String str2) {
        super(str);
        this.code = i11;
        this.apiName = str2;
    }

    public GdmRequestException(int i11, String str, Throwable th2, String str2) {
        super(str, th2);
        this.code = i11;
        this.apiName = str2;
    }
}
