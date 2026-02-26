package com.google.android.play.core.appupdate;

import android.content.Context;
import n20.AbstractC19344b0;

/* renamed from: com.google.android.play.core.appupdate.h */
/* loaded from: classes5.dex */
public abstract class AbstractC11133h {

    /* renamed from: a */
    public static InterfaceC11130e f34788a;

    /* renamed from: a */
    public static synchronized InterfaceC11130e m40402a(Context context) {
        try {
            if (f34788a == null) {
                C11132g c11132g = new C11132g(null);
                c11132g.m40401b(new C11138m(AbstractC19344b0.m62084a(context)));
                f34788a = c11132g.m40400a();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f34788a;
    }
}
