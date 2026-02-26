package ru.mail.auth.sdk;

/* loaded from: classes6.dex */
enum RequestCodeOffset {
    LOGIN(1);

    private final int mCode;

    RequestCodeOffset(int i11) {
        this.mCode = i11;
    }

    public int toRequestCode() {
        return MailRuAuthSdk.m67335b().m67340e() + this.mCode;
    }
}
