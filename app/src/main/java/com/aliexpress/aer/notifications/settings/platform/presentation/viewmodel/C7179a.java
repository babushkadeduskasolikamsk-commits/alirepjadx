package com.aliexpress.aer.notifications.settings.platform.presentation.viewmodel;

import androidx.view.AbstractC2165o0;
import androidx.view.AbstractC2171r0;
import androidx.view.C2169q0;
import com.aliexpress.aer.notifications.settings.platform.data.repository.InterfaceC7157a;
import kotlin.jvm.internal.Intrinsics;
import om.InterfaceC19834d;
import p483p3.AbstractC20042a;

/* renamed from: com.aliexpress.aer.notifications.settings.platform.presentation.viewmodel.a */
/* loaded from: classes4.dex */
public final class C7179a implements C2169q0.b {

    /* renamed from: a */
    public final InterfaceC7157a f22573a;

    /* renamed from: b */
    public final InterfaceC19834d f22574b;

    /* renamed from: c */
    public final long f22575c;

    public C7179a(InterfaceC7157a repository, InterfaceC19834d analytics, long j11) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.f22573a = repository;
        this.f22574b = analytics;
        this.f22575c = j11;
    }

    @Override // androidx.view.C2169q0.b
    public /* synthetic */ AbstractC2165o0 create(Class cls, AbstractC20042a abstractC20042a) {
        return AbstractC2171r0.m10417b(this, cls, abstractC20042a);
    }

    @Override // androidx.view.C2169q0.b
    public AbstractC2165o0 create(Class modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (modelClass.isAssignableFrom(NotificationSettingsViewModel.class)) {
            return new NotificationSettingsViewModel(this.f22573a, this.f22574b, this.f22575c);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
