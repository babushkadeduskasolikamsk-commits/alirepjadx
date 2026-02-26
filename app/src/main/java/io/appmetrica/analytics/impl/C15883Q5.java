package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.networktasks.internal.BaseRequestConfig;

/* renamed from: io.appmetrica.analytics.impl.Q5 */
/* loaded from: classes6.dex */
public class C15883Q5 extends BaseRequestConfig {

    /* renamed from: a */
    public String f46730a;

    /* renamed from: b */
    public String f46731b;

    /* renamed from: c */
    public C16539ql f46732c;

    /* renamed from: b */
    public final String m54144b() {
        return this.f46731b;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.BaseRequestConfig
    public String toString() {
        return "CoreRequestConfig{mAppDebuggable='" + this.f46730a + "', mAppSystem='" + this.f46731b + "', startupState=" + this.f46732c + '}';
    }

    @NonNull
    /* renamed from: a */
    public final String m54143a() {
        return this.f46730a;
    }
}
