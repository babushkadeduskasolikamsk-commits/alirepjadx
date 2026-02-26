package com.p130vk.api.sdk.chain;

import com.p130vk.api.sdk.VKApiManager;
import com.p130vk.api.sdk.utils.log.Logger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.vk.api.sdk.chain.b */
/* loaded from: classes5.dex */
public abstract class AbstractC13308b {

    /* renamed from: a */
    public final VKApiManager f39650a;

    public AbstractC13308b(VKApiManager manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.f39650a = manager;
    }

    /* renamed from: a */
    public abstract Object mo47515a(C13307a c13307a);

    /* renamed from: b */
    public final VKApiManager m47530b() {
        return this.f39650a;
    }

    /* renamed from: c */
    public final void m47531c(String msg, Throwable t11) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(t11, "t");
        this.f39650a.m47500f().m47480m().mo47795a(Logger.LogLevel.DEBUG, msg, t11);
    }

    /* renamed from: d */
    public final void m47532d(String msg, Throwable t11) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(t11, "t");
        this.f39650a.m47500f().m47480m().mo47795a(Logger.LogLevel.WARNING, msg, t11);
    }
}
