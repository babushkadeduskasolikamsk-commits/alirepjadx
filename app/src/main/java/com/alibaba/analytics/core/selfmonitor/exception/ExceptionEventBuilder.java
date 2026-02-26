package com.alibaba.analytics.core.selfmonitor.exception;

import android.support.v4.media.AbstractC0272a;
import com.alibaba.appmonitor.event.AbstractC4264g;
import com.alibaba.appmonitor.event.EventType;
import p453o9.C19606a;

/* loaded from: classes4.dex */
public abstract class ExceptionEventBuilder {

    public enum ExceptionType {
        UT,
        AP,
        COMMON
    }

    /* renamed from: a */
    public static void m17861a(ExceptionType exceptionType, Throwable th2) {
        if (th2 == null) {
            return;
        }
        try {
            AbstractC0272a.m854a(C19606a.m62617a().m62620d(AbstractC4264g.class, new Object[0]));
            EventType.ALARM.getEventId();
            throw null;
        } catch (Throwable th3) {
            th3.printStackTrace();
        }
    }
}
