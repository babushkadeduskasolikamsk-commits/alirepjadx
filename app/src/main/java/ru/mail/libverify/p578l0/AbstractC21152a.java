package ru.mail.libverify.p578l0;

import android.content.Context;
import java.io.File;
import ru.mail.libverify.p582o0.AbstractC21229m;

/* renamed from: ru.mail.libverify.l0.a */
/* loaded from: classes6.dex */
public abstract class AbstractC21152a {

    /* renamed from: a */
    public static final C21153d f62869a = new C21153d();

    /* renamed from: b */
    public static File f62870b;

    /* renamed from: a */
    public static boolean m68030a(Context context) {
        C21153d c21153d = f62869a;
        if (f62870b == null) {
            f62870b = new File(AbstractC21229m.m68285o(context), "NOTIFY_INSTALLATION");
        }
        return c21153d.m68032b(f62870b);
    }
}
