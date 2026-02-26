package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.control.Toggle;
import io.appmetrica.analytics.coreapi.internal.control.ToggleObserver;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.locationapi.internal.LocationControllerObserver;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: io.appmetrica.analytics.impl.Eb */
/* loaded from: classes6.dex */
public final class C15596Eb implements InterfaceC16754zb, ToggleObserver {

    /* renamed from: a */
    public final ArrayList f46057a = new ArrayList();

    /* renamed from: b */
    public final IHandlerExecutor f46058b = C16278ga.m54855h().m54876u().m53643c();

    /* renamed from: c */
    public C15732Jm f46059c;

    /* renamed from: d */
    public boolean f46060d;

    @Override // io.appmetrica.analytics.coreapi.internal.control.ToggleObserver
    public final void onStateChanged(boolean z11) {
        this.f46058b.execute(new RunnableC15546Cb(this, z11));
    }

    /* renamed from: b */
    public final void m53778b(@NotNull Object obj) {
        C15732Jm c15732Jm = this.f46059c;
        if (c15732Jm == null) {
            Intrinsics.throwUninitializedPropertyAccessException("togglesHolder");
            c15732Jm = null;
        }
        c15732Jm.f46367b.m53757b(obj);
    }

    /* renamed from: a */
    public final void m53774a(@Nullable Toggle toggle) {
        C15732Jm c15732Jm = new C15732Jm(toggle);
        this.f46059c = c15732Jm;
        c15732Jm.f46368c.registerObserver(this, true);
    }

    /* renamed from: a */
    public final void m53775a(@NotNull LocationControllerObserver locationControllerObserver, boolean z11) {
        this.f46058b.execute(new RunnableC15571Db(this, locationControllerObserver, z11));
    }

    /* renamed from: a */
    public final void m53776a(@NotNull Object obj) {
        C15732Jm c15732Jm = this.f46059c;
        if (c15732Jm == null) {
            Intrinsics.throwUninitializedPropertyAccessException("togglesHolder");
            c15732Jm = null;
        }
        c15732Jm.f46367b.m53756a(obj);
    }

    /* renamed from: a */
    public final void m53777a(boolean z11) {
        C15732Jm c15732Jm = this.f46059c;
        if (c15732Jm == null) {
            Intrinsics.throwUninitializedPropertyAccessException("togglesHolder");
            c15732Jm = null;
        }
        c15732Jm.f46366a.m54727a(z11);
    }
}
