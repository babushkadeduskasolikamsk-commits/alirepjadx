package io.appmetrica.analytics.impl;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;

/* renamed from: io.appmetrica.analytics.impl.E1 */
/* loaded from: classes6.dex */
public final class C15586E1 implements InterfaceC16594t1 {

    /* renamed from: a */
    public final ICommonExecutor f46040a;

    /* renamed from: b */
    public final InterfaceC16594t1 f46041b;

    /* renamed from: c */
    public boolean f46042c;

    public C15586E1(@NonNull InterfaceC16594t1 interfaceC16594t1) {
        this(C16278ga.m54855h().m54876u().m53642b(), interfaceC16594t1);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16594t1
    /* renamed from: a */
    public final void mo53762a(Intent intent, int i11) {
        this.f46040a.execute(new C16669w1(this, intent, i11));
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16594t1
    /* renamed from: b */
    public final void mo53765b(Intent intent) {
        this.f46040a.execute(new C15486A1(this, intent));
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16594t1
    /* renamed from: c */
    public final void mo53766c(Intent intent) {
        this.f46040a.execute(new C16744z1(this, intent));
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16594t1
    public final void onConfigurationChanged(@NonNull Configuration configuration) {
        this.f46040a.execute(new C16619u1(this, configuration));
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16594t1
    public final synchronized void onCreate() {
        this.f46042c = true;
        this.f46040a.execute(new C16644v1(this));
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16594t1
    public final void onDestroy() {
        this.f46040a.removeAll();
        synchronized (this) {
            this.f46042c = false;
        }
        this.f46041b.onDestroy();
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16594t1
    public final void pauseUserSession(@NonNull Bundle bundle) {
        this.f46040a.execute(new C15561D1(this, bundle));
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16594t1
    public final void reportData(int i11, Bundle bundle) {
        this.f46040a.execute(new C15511B1(this, i11, bundle));
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16594t1
    public final void resumeUserSession(@NonNull Bundle bundle) {
        this.f46040a.execute(new C15536C1(this, bundle));
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16594t1
    /* renamed from: a */
    public final void mo53763a(Intent intent, int i11, int i12) {
        this.f46040a.execute(new C16694x1(this, intent, i11, i12));
    }

    public C15586E1(IHandlerExecutor iHandlerExecutor, InterfaceC16594t1 interfaceC16594t1) {
        this.f46042c = false;
        this.f46040a = iHandlerExecutor;
        this.f46041b = interfaceC16594t1;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16594t1
    /* renamed from: a */
    public final void mo53761a(Intent intent) {
        this.f46040a.execute(new C16719y1(this, intent));
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16594t1
    /* renamed from: a */
    public final void mo53764a(@NonNull InterfaceC16569s1 interfaceC16569s1) {
        this.f46041b.mo53764a(interfaceC16569s1);
    }
}
