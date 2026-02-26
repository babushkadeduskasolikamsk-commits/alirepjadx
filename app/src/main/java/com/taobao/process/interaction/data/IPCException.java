package com.taobao.process.interaction.data;

import java.io.IOException;

/* loaded from: classes5.dex */
public class IPCException extends IOException {
    public int errorCode;
    public String errorMsg;

    public IPCException() {
    }

    @Override // java.lang.Throwable
    public String toString() {
        return "IPCException{errorCode=" + this.errorCode + ", errorMsg='" + this.errorMsg + "'}";
    }

    public IPCException(String str) {
        super(str);
    }

    public IPCException(String str, Throwable th2) {
        super(str, th2);
    }

    public IPCException(Throwable th2) {
        super(th2);
    }

    public IPCException(int i11, String str) {
        this("errorCode:" + i11 + " errorMsg:" + str);
        this.errorCode = i11;
        this.errorMsg = str;
    }
}
