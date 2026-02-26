package com.alibaba.wireless.security.open;

import java.io.PrintStream;
import java.io.PrintWriter;

/* loaded from: classes.dex */
public class SecException extends Exception {
    public static final int ERROR_NULL_CONTEXT = -100;

    /* renamed from: a */
    private int f16505a;

    public SecException(int i11) {
        this.f16505a = i11;
    }

    public int getErrorCode() {
        return this.f16505a;
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        printStream.println("ErrorCode = " + getErrorCode());
        super.printStackTrace(printStream);
    }

    public void setErrorCode(int i11) {
        this.f16505a = i11;
    }

    public SecException(String str, int i11) {
        super(str);
        this.f16505a = i11;
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        printWriter.println("ErrorCode = " + getErrorCode());
        super.printStackTrace(printWriter);
    }

    public SecException(String str, Throwable th2, int i11) {
        super(str, th2);
        this.f16505a = i11;
    }

    public SecException(Throwable th2, int i11) {
        super(th2);
        this.f16505a = i11;
    }
}
