package ru.mail.libverify.p579m;

import android.net.Uri;
import android.provider.CallLog;

/* renamed from: ru.mail.libverify.m.a */
/* loaded from: classes6.dex */
public abstract class AbstractC21154a {

    /* renamed from: a */
    public static final Uri f62873a = Uri.parse("content://sms");

    /* renamed from: b */
    public static final Uri f62874b;

    /* renamed from: c */
    public static final Uri f62875c;

    static {
        Uri.parse("content://sms/sent");
        f62874b = Uri.parse("content://sms/inbox");
        f62875c = CallLog.Calls.CONTENT_URI;
    }
}
