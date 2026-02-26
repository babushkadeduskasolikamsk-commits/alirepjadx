package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.regex.Pattern;

/* renamed from: io.appmetrica.analytics.impl.Ai */
/* loaded from: classes6.dex */
public final class C15503Ai implements InterfaceC16399l6 {

    /* renamed from: a */
    public static final C15503Ai f45884a = new C15503Ai();

    @Override // io.appmetrica.analytics.impl.InterfaceC16399l6
    /* renamed from: a */
    public final boolean mo53640a(Throwable th2) {
        String string;
        Pattern pattern = AbstractC15603Ei.f46066a;
        if (th2 != null) {
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            th2.printStackTrace(printWriter);
            string = stringWriter.toString();
            printWriter.close();
        } else {
            string = "";
        }
        return !TextUtils.isEmpty(string) && AbstractC15603Ei.f46067b.matcher(string).find();
    }
}
