package com.google.android.play.core.splitcompat;

import android.app.Application;
import android.content.Context;
import s20.C21385a;

/* loaded from: classes5.dex */
public class SplitCompatApplication extends Application {
    @Override // android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
        C21385a.m68666a(this);
    }
}
