package org.android.spdy;

/* loaded from: classes3.dex */
public class SpdyErrorException extends RuntimeException {
    private int error;

    public SpdyErrorException(int i11) {
        this.error = i11;
    }

    public int SpdyErrorGetCode() {
        return this.error;
    }

    public SpdyErrorException(String str, int i11) {
        super(str);
        this.error = i11;
    }

    public SpdyErrorException(String str, Throwable th2, int i11) {
        super(str, th2);
        this.error = i11;
    }

    public SpdyErrorException(Throwable th2, int i11) {
        super(th2);
        this.error = i11;
    }
}
