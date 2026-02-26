package com.taobao.accs.utl;

import android.app.Application;
import android.content.Context;

/* renamed from: com.taobao.accs.utl.UT */
/* loaded from: classes5.dex */
public interface InterfaceC12814UT {
    public static final int EVENT_ID = 66001;

    void commitEvent(int i11, String str, Object obj);

    void commitEvent(int i11, String str, Object obj, Object obj2);

    void commitEvent(int i11, String str, Object obj, Object obj2, Object obj3);

    void commitEvent(int i11, String str, Object obj, Object obj2, Object obj3, String... strArr);

    String getUtdId(Context context);

    void onCaughException(Throwable th2);

    void start(Application application, String str, String str2, String str3);

    void stop(Context context);
}
