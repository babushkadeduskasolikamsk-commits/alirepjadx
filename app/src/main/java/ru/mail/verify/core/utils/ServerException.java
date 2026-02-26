package ru.mail.verify.core.utils;

/* loaded from: classes6.dex */
public class ServerException extends Exception {

    /* renamed from: a */
    private final int f63125a;

    public ServerException(int i11) {
        super("response code is " + i11);
        this.f63125a = i11;
    }

    /* renamed from: a */
    public final int m68370a() {
        return this.f63125a;
    }
}
