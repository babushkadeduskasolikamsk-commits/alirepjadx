package ru.mail.libverify.api;

import ru.mail.verify.core.utils.Gsonable;

/* loaded from: classes6.dex */
public enum VerifyRoute implements Gsonable {
    SMS,
    PUSH,
    CALL,
    CALLUI,
    CALLIN,
    VKCLogin;

    public static class InvalidRoute extends RuntimeException {
    }
}
