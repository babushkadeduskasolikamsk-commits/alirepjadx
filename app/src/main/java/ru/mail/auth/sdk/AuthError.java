package ru.mail.auth.sdk;

import androidx.annotation.StringRes;
import ef0.AbstractC14235e;

/* loaded from: classes6.dex */
public enum AuthError {
    NETWORK_ERROR(1, AbstractC14235e.f42050b),
    USER_CANCELLED(0, AbstractC14235e.f42054f),
    ACCESS_DENIED(2, AbstractC14235e.f42055g);


    @StringRes
    private int mRepresentation;
    private int mStatusCode;

    AuthError(int i11, int i12) {
        this.mStatusCode = i11;
        this.mRepresentation = i12;
    }

    public static AuthError fromCode(int i11) {
        for (AuthError authError : values()) {
            if (authError.mStatusCode == i11) {
                return authError;
            }
        }
        throw new IllegalStateException("Unknown error code " + i11);
    }

    public String getErrorReason() {
        return MailRuAuthSdk.m67335b().m67337a().getString(this.mRepresentation);
    }
}
