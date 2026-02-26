package ru.mail.libverify.api;

import android.content.Context;
import gf0.AbstractC14834h;
import ru.mail.libverify.api.VerificationApi;

/* renamed from: ru.mail.libverify.api.z */
/* loaded from: classes6.dex */
public abstract class AbstractC21114z {

    /* renamed from: a */
    public static VerificationApi.FailReason f62752a;

    /* renamed from: b */
    public static VerificationApi.FailReason f62753b;

    /* renamed from: c */
    public static VerificationApi.FailReason f62754c;

    /* renamed from: d */
    public static Context f62755d;

    /* renamed from: a */
    public static VerificationApi.FailReason m67754a() {
        if (f62752a == null) {
            VerificationApi.FailReason failReason = VerificationApi.FailReason.GENERAL_ERROR;
            Context context = f62755d;
            f62752a = failReason.m67402a(context != null ? context.getString(AbstractC14834h.f43840a) : null);
        }
        return f62752a;
    }

    /* renamed from: b */
    public static void m67755b(Context context) {
        f62755d = context;
    }

    /* renamed from: c */
    public static VerificationApi.FailReason m67756c() {
        if (f62754c == null) {
            VerificationApi.FailReason failReason = VerificationApi.FailReason.NETWORK_ERROR;
            Context context = f62755d;
            f62754c = failReason.m67402a(context != null ? context.getString(AbstractC14834h.f43840a) : null);
        }
        return f62754c;
    }

    /* renamed from: d */
    public static VerificationApi.FailReason m67757d() {
        if (f62753b == null) {
            VerificationApi.FailReason failReason = VerificationApi.FailReason.NO_NETWORK;
            Context context = f62755d;
            f62753b = failReason.m67402a(context != null ? context.getString(AbstractC14834h.f43855p) : null);
        }
        return f62753b;
    }
}
