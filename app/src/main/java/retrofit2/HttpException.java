package retrofit2;

import javax.annotation.Nullable;
import p315j$.util.Objects;

/* loaded from: classes6.dex */
public class HttpException extends RuntimeException {
    private final int code;
    private final String message;
    private final transient C20800u<?> response;

    public HttpException(C20800u<?> c20800u) {
        super(getMessage(c20800u));
        this.code = c20800u.m66601b();
        this.message = c20800u.m66605g();
        this.response = c20800u;
    }

    private static String getMessage(C20800u<?> c20800u) {
        Objects.requireNonNull(c20800u, "response == null");
        return "HTTP " + c20800u.m66601b() + " " + c20800u.m66605g();
    }

    public int code() {
        return this.code;
    }

    public String message() {
        return this.message;
    }

    @Nullable
    public C20800u<?> response() {
        return this.response;
    }
}
