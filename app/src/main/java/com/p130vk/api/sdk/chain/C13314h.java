package com.p130vk.api.sdk.chain;

import com.p130vk.api.sdk.VKApiManager;
import com.p130vk.api.sdk.exceptions.VKApiException;
import com.p130vk.api.sdk.exceptions.VKApiExecutionException;
import com.p130vk.api.sdk.utils.C13366c;
import i60.InterfaceC15325b;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.vk.api.sdk.chain.h */
/* loaded from: classes5.dex */
public final class C13314h extends AbstractC13313g {

    /* renamed from: e */
    public static final a f39666e = new a(null);

    /* renamed from: f */
    public static final C13366c f39667f = new C13366c(1000, 8000, 1.2f, 0.0f, 0.0f, 24, null);

    /* renamed from: c */
    public final InterfaceC15325b f39668c;

    /* renamed from: d */
    public final AbstractC13308b f39669d;

    /* renamed from: com.vk.api.sdk.chain.h$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13314h(VKApiManager manager, int i11, InterfaceC15325b backoff, AbstractC13308b chain) {
        super(manager, i11);
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(backoff, "backoff");
        Intrinsics.checkNotNullParameter(chain, "chain");
        this.f39668c = backoff;
        this.f39669d = chain;
    }

    @Override // com.p130vk.api.sdk.chain.AbstractC13308b
    /* renamed from: a */
    public Object mo47515a(C13307a args) throws InterruptedException, VKApiException {
        Intrinsics.checkNotNullParameter(args, "args");
        int iM47537e = m47537e();
        if (iM47537e >= 0) {
            int i11 = 0;
            while (true) {
                int i12 = i11 + 1;
                C13366c c13366c = f39667f;
                c13366c.m47788h();
                this.f39668c.mo53308a(3, 1000L);
                try {
                    Object objMo47515a = this.f39669d.mo47515a(args);
                    c13366c.m47785e();
                    return objMo47515a;
                } catch (VKApiExecutionException e11) {
                    if (!e11.isTooManyRequestsError()) {
                        throw e11;
                    }
                    m47531c("Too many requests", e11);
                    f39667f.m47784d();
                    if (i11 == iM47537e) {
                        break;
                    }
                    i11 = i12;
                }
            }
        }
        throw new VKApiException("Can't handle too many requests due to retry limit! (retryLimit=" + m47537e() + ')');
    }
}
