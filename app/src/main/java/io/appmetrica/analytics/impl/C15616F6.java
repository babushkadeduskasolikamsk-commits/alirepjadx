package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.coreapi.internal.control.DataSendingRestrictionController;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import java.util.HashSet;

/* renamed from: io.appmetrica.analytics.impl.F6 */
/* loaded from: classes6.dex */
public final class C15616F6 implements DataSendingRestrictionController {

    /* renamed from: a */
    public final InterfaceC15566D6 f46097a;

    /* renamed from: b */
    public Boolean f46098b;

    /* renamed from: c */
    public final HashSet f46099c = new HashSet();

    /* renamed from: d */
    public final HashSet f46100d = new HashSet();

    public C15616F6(@NonNull InterfaceC15566D6 interfaceC15566D6) {
        this.f46097a = interfaceC15566D6;
        this.f46098b = ((C15591E6) interfaceC15566D6).m53767a();
    }

    /* renamed from: a */
    public final synchronized void m53797a(@Nullable Boolean bool) {
        try {
            if (AbstractC16391kn.m55072a(bool) || this.f46098b == null) {
                boolean zEquals = Boolean.FALSE.equals(bool);
                this.f46098b = Boolean.valueOf(zEquals);
                ((C15591E6) this.f46097a).f46045a.m55514b(zEquals).m55441b();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // io.appmetrica.analytics.coreapi.internal.control.DataSendingRestrictionController
    public final boolean isRestrictedForBackgroundDataCollection() {
        Boolean bool = this.f46098b;
        return bool == null ? !this.f46099c.isEmpty() || this.f46100d.isEmpty() : bool.booleanValue();
    }

    @Override // io.appmetrica.analytics.coreapi.internal.control.DataSendingRestrictionController
    public final synchronized boolean isRestrictedForReporter() {
        Boolean bool;
        try {
            bool = this.f46098b;
        } finally {
        }
        return bool == null ? this.f46100d.isEmpty() && this.f46099c.isEmpty() : bool.booleanValue();
    }

    @Override // io.appmetrica.analytics.coreapi.internal.control.DataSendingRestrictionController
    public final synchronized boolean isRestrictedForSdk() {
        Boolean bool;
        try {
            bool = this.f46098b;
        } catch (Throwable th2) {
            throw th2;
        }
        return bool == null ? this.f46100d.isEmpty() : bool.booleanValue();
    }

    /* renamed from: a */
    public final synchronized void m53798a(@NonNull String str, @Nullable Boolean bool) {
        try {
            if (AbstractC16391kn.m55072a(bool) || (!this.f46100d.contains(str) && !this.f46099c.contains(str))) {
                if (((Boolean) WrapUtils.getOrDefault(bool, Boolean.TRUE)).booleanValue()) {
                    this.f46100d.add(str);
                    this.f46099c.remove(str);
                } else {
                    this.f46099c.add(str);
                    this.f46100d.remove(str);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
