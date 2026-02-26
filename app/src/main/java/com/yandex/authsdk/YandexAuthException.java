package com.yandex.authsdk;

import java.io.IOException;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\u0018\u0000 \u00182\u00060\u0001j\u0002`\u0002:\u0001\u0019B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0017\b\u0016\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\u0004\b\u0005\u0010\tB\u0011\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0005\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, m57991d2 = {"Lcom/yandex/authsdk/YandexAuthException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "", "error", "<init>", "(Ljava/lang/String;)V", "", "errors", "([Ljava/lang/String;)V", "Ljava/io/IOException;", "e", "(Ljava/io/IOException;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "[Ljava/lang/String;", "getErrors", "()[Ljava/lang/String;", "Companion", "a", "lib_release"}, m57992k = 1, m57993mv = {1, 8, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final class YandexAuthException extends Exception {

    @NotNull
    public static final String CONNECTION_ERROR = "connection.error";

    @NotNull
    public static final String JWT_AUTHORIZATION_ERROR = "jwt.authorization.error";

    @NotNull
    public static final String SECURITY_ERROR = "security.error";

    @NotNull
    public static final String UNKNOWN_ERROR = "unknown.error";

    @NotNull
    private final String[] errors;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public YandexAuthException(@NotNull String error) {
        this(new String[]{error});
        Intrinsics.checkNotNullParameter(error, "error");
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || !Intrinsics.areEqual(YandexAuthException.class, other.getClass())) {
            return false;
        }
        return Arrays.equals(this.errors, ((YandexAuthException) other).errors);
    }

    @NotNull
    public final String[] getErrors() {
        return this.errors;
    }

    public int hashCode() {
        return Arrays.hashCode(this.errors);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public YandexAuthException(@NotNull String[] errors) {
        Intrinsics.checkNotNullParameter(errors, "errors");
        String string = Arrays.toString(errors);
        Intrinsics.checkNotNullExpressionValue(string, "toString(this)");
        super(string);
        this.errors = errors;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YandexAuthException(@NotNull IOException e11) {
        super(CONNECTION_ERROR, e11);
        Intrinsics.checkNotNullParameter(e11, "e");
        this.errors = new String[]{CONNECTION_ERROR};
    }
}
