package io.appmetrica.analytics.identifiers.impl;

import android.content.Context;
import androidx.annotation.VisibleForTesting;
import io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus;
import org.android.agoo.common.AgooConstants;
import org.jetbrains.annotations.NotNull;

/* renamed from: io.appmetrica.analytics.identifiers.impl.j */
/* loaded from: classes5.dex */
public final class C15472j implements InterfaceC15464b {

    /* renamed from: a */
    public final C15468f f45844a;

    @VisibleForTesting
    public C15472j(@NotNull C15468f c15468f) {
        this.f45844a = c15468f;
    }

    @Override // io.appmetrica.analytics.identifiers.impl.InterfaceC15464b
    @NotNull
    /* renamed from: a */
    public final C15465c mo53604a(@NotNull Context context) {
        C15465c c15465c;
        C15468f c15468f;
        try {
            try {
                try {
                    C15475m c15475m = (C15475m) ((InterfaceC15477o) this.f45844a.m53606a(context));
                    c15465c = new C15465c(IdentifierStatus.OK, new C15463a(AgooConstants.MESSAGE_SYSTEM_SOURCE_HUAWEI, c15475m.m53609a(), Boolean.valueOf(c15475m.m53610b())), null, 4);
                    c15468f = this.f45844a;
                } finally {
                    c15468f.m53607b(context);
                }
            } catch (C15469g e11) {
                String message = e11.getMessage();
                if (message == null) {
                    message = "unknown exception during binding huawei services";
                }
                c15465c = new C15465c(IdentifierStatus.IDENTIFIER_PROVIDER_UNAVAILABLE, null, message);
                c15468f = this.f45844a;
            }
            c15468f.m53607b(context);
            return c15465c;
        } catch (Throwable th2) {
            try {
                this.f45844a.m53607b(context);
            } catch (Throwable unused) {
            }
        }
    }

    public C15472j() {
        this(new C15468f(AbstractC15473k.f45845a, C15471i.f45843a, AgooConstants.MESSAGE_SYSTEM_SOURCE_HUAWEI));
    }
}
