package com.google.android.play.core.review;

import android.content.Context;

/* renamed from: com.google.android.play.core.review.b */
/* loaded from: classes5.dex */
public abstract class AbstractC11154b {
    /* renamed from: a */
    public static InterfaceC11153a m40427a(Context context) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        return new C11156d(new C11161i(context));
    }
}
