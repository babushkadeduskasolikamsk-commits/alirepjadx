package io.appmetrica.analytics.impl;

import android.content.Context;
import android.text.TextUtils;
import io.appmetrica.analytics.coreutils.internal.p305io.FileUtils;
import org.json.JSONObject;

/* renamed from: io.appmetrica.analytics.impl.L1 */
/* loaded from: classes6.dex */
public final class C15759L1 {

    /* renamed from: a */
    public final C15982U9 f46422a;

    /* renamed from: b */
    public boolean f46423b;

    public C15759L1() {
        this(new C15982U9());
    }

    /* renamed from: a */
    public final synchronized long m53958a(Context context) {
        String strM53707a;
        try {
            this.f46422a.getClass();
            strM53707a = AbstractC15545Ca.m53707a(FileUtils.getFileFromAppStorage(context, "metrica_service_settings.dat"));
        } catch (Throwable unused) {
        }
        return !TextUtils.isEmpty(strM53707a) ? new JSONObject(strM53707a).optLong("delay") : 0L;
    }

    /* renamed from: b */
    public final void m53959b(Context context) {
        synchronized (this) {
        }
        if (this.f46423b) {
            return;
        }
        long jM53958a = m53958a(context);
        if (jM53958a > 0) {
            try {
                Thread.sleep(jM53958a);
            } catch (Throwable unused) {
            }
        }
        this.f46423b = true;
    }

    public C15759L1(C15982U9 c15982u9) {
        this.f46423b = false;
        this.f46422a = c15982u9;
    }
}
