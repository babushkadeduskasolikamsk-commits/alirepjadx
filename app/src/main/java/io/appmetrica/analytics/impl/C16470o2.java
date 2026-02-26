package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.applicationstate.ApplicationState;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.applicationstate.ApplicationStateObserver;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.applicationstate.ApplicationStateProvider;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: io.appmetrica.analytics.impl.o2 */
/* loaded from: classes6.dex */
public final class C16470o2 implements InterfaceC15529Bj, ApplicationStateProvider {

    /* renamed from: a */
    public final HashSet f48251a = new HashSet();

    /* renamed from: b */
    public final HashSet f48252b = new HashSet();

    /* renamed from: c */
    public volatile ApplicationState f48253c = ApplicationState.UNKNOWN;

    /* renamed from: d */
    public final CopyOnWriteArraySet f48254d = new CopyOnWriteArraySet();

    /* renamed from: a */
    public final void m55172a(int i11) {
        this.f48251a.remove(Integer.valueOf(i11));
        m55171a();
    }

    /* renamed from: b */
    public final void m55173b(int i11) {
        this.f48252b.add(Integer.valueOf(i11));
        this.f48251a.remove(Integer.valueOf(i11));
        m55171a();
    }

    /* renamed from: c */
    public final void m55174c(int i11) {
        this.f48251a.add(Integer.valueOf(i11));
        this.f48252b.remove(Integer.valueOf(i11));
        m55171a();
    }

    @Override // io.appmetrica.analytics.coreapi.internal.servicecomponents.applicationstate.ApplicationStateProvider
    @NonNull
    public final ApplicationState getCurrentState() {
        return this.f48253c;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15529Bj
    public final void onCreate() {
        m55171a();
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15529Bj
    public final void onDestroy() {
        if (this.f48253c == ApplicationState.VISIBLE) {
            this.f48253c = ApplicationState.BACKGROUND;
        }
    }

    @Override // io.appmetrica.analytics.coreapi.internal.servicecomponents.applicationstate.ApplicationStateProvider
    @NonNull
    public final ApplicationState registerStickyObserver(@Nullable ApplicationStateObserver applicationStateObserver) {
        if (applicationStateObserver != null) {
            this.f48254d.add(applicationStateObserver);
        }
        return this.f48253c;
    }

    /* renamed from: a */
    public final void m55171a() {
        ApplicationState applicationState = ApplicationState.UNKNOWN;
        if (!this.f48251a.isEmpty()) {
            applicationState = ApplicationState.VISIBLE;
        } else if (!this.f48252b.isEmpty()) {
            applicationState = ApplicationState.BACKGROUND;
        }
        if (this.f48253c != applicationState) {
            this.f48253c = applicationState;
            Iterator it = this.f48254d.iterator();
            while (it.hasNext()) {
                ((ApplicationStateObserver) it.next()).onApplicationStateChanged(this.f48253c);
            }
        }
    }
}
