package com.p130vk.api.sdk.chain;

import com.p130vk.api.sdk.C13333o;
import com.p130vk.api.sdk.VKApiManager;
import com.p130vk.api.sdk.utils.InterfaceC13365b;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes5.dex */
public final class ApiMethodPriorityChainCall extends AbstractC13308b {

    /* renamed from: b */
    public final AbstractC13308b f39641b;

    /* renamed from: c */
    public final C13333o f39642c;

    /* renamed from: d */
    public final InterfaceC13365b f39643d;

    /* renamed from: e */
    public final Lazy f39644e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApiMethodPriorityChainCall(VKApiManager manager, AbstractC13308b chain, C13333o call, InterfaceC13365b priorityBackoff) {
        super(manager);
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(chain, "chain");
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(priorityBackoff, "priorityBackoff");
        this.f39641b = chain;
        this.f39642c = call;
        this.f39643d = priorityBackoff;
        this.f39644e = LazyKt.lazy(new Function0<Integer>() { // from class: com.vk.api.sdk.chain.ApiMethodPriorityChainCall$chainId$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Integer invoke() {
                return Integer.valueOf(this.this$0.f39643d.mo47779c());
            }
        });
    }

    @Override // com.p130vk.api.sdk.chain.AbstractC13308b
    /* renamed from: a */
    public Object mo47515a(C13307a args) throws InterruptedException {
        Intrinsics.checkNotNullParameter(args, "args");
        if (!this.f39643d.isActive()) {
            return this.f39641b.mo47515a(args);
        }
        String strM47578c = this.f39642c.m47578c();
        while (this.f39643d.mo47778b(strM47578c)) {
            if (Thread.interrupted()) {
                throw new InterruptedException("request interrupted");
            }
            this.f39643d.mo47777a(m47516f(), strM47578c);
        }
        return this.f39641b.mo47515a(args);
    }

    /* renamed from: f */
    public final int m47516f() {
        return ((Number) this.f39644e.getValue()).intValue();
    }
}
