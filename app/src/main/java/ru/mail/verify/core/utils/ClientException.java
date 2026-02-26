package ru.mail.verify.core.utils;

import androidx.annotation.NonNull;
import java.io.IOException;

/* loaded from: classes6.dex */
public class ClientException extends Exception {

    /* renamed from: a */
    private final EnumC21280a f63124a;

    /* renamed from: ru.mail.verify.core.utils.ClientException$a */
    public enum EnumC21280a {
        DEFAULT,
        CANCELLED,
        REJECTED_BY_POLICY,
        REJECTED_BY_INTERCEPTOR_ERROR,
        NO_INTERNET_PERMISSION
    }

    public ClientException(@NonNull IOException iOException) {
        super(iOException);
        this.f63124a = EnumC21280a.DEFAULT;
    }

    /* renamed from: a */
    public final EnumC21280a m68367a() {
        return this.f63124a;
    }

    public ClientException(@NonNull SecurityException securityException) {
        super(securityException);
        this.f63124a = EnumC21280a.NO_INTERNET_PERMISSION;
    }

    public ClientException(@NonNull String str, EnumC21280a enumC21280a) {
        super(str);
        this.f63124a = enumC21280a;
    }
}
