package com.aliexpress.aer.core.analytics.aer.scheduler;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.InterfaceC18512v1;
import me.C19104a;

/* loaded from: classes.dex */
public final class TimeIntervalScheduler implements InterfaceC4756a {

    /* renamed from: a */
    public final long f17122a;

    /* renamed from: b */
    public final C19104a f17123b = new C19104a(null, 1, null);

    /* renamed from: c */
    public InterfaceC18512v1 f17124c;

    public TimeIntervalScheduler(long j11) {
        this.f17122a = j11;
    }

    @Override // com.aliexpress.aer.core.analytics.aer.scheduler.InterfaceC4756a
    /* renamed from: a */
    public void mo19882a(Function0 onNextCallback) {
        Intrinsics.checkNotNullParameter(onNextCallback, "onNextCallback");
        synchronized (this) {
            try {
                InterfaceC18512v1 interfaceC18512v1 = this.f17124c;
                if (interfaceC18512v1 == null || !interfaceC18512v1.isActive()) {
                    this.f17124c = AbstractC18431j.m59116d(this.f17123b, null, null, new TimeIntervalScheduler$start$1$1(this, onNextCallback, null), 3, null);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.aliexpress.aer.core.analytics.aer.scheduler.InterfaceC4756a
    public void stop() {
        InterfaceC18512v1 interfaceC18512v1 = this.f17124c;
        if (interfaceC18512v1 != null) {
            InterfaceC18512v1.a.m59396a(interfaceC18512v1, null, 1, null);
        }
    }
}
