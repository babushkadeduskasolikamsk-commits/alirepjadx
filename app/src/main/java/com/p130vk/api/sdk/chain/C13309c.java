package com.p130vk.api.sdk.chain;

import com.p130vk.api.sdk.VKApiManager;
import com.p130vk.api.sdk.exceptions.VKApiException;
import com.p130vk.api.sdk.exceptions.VKApiExecutionException;
import com.p130vk.api.sdk.exceptions.VKApiIllegalResponseException;
import com.p130vk.api.sdk.exceptions.VKInternalServerErrorException;
import com.p130vk.api.sdk.utils.C13366c;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.vk.api.sdk.chain.c */
/* loaded from: classes5.dex */
public final class C13309c extends AbstractC13313g {

    /* renamed from: c */
    public final AbstractC13308b f39651c;

    /* renamed from: d */
    public final C13366c f39652d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13309c(VKApiManager manager, int i11, AbstractC13308b chain) {
        super(manager, i11);
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(chain, "chain");
        this.f39651c = chain;
        this.f39652d = new C13366c(1000L, 60000L, 1.5f, 0.0f, 0.0f, 24, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v5, types: [com.vk.api.sdk.exceptions.VKInternalServerErrorException, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v6, types: [com.vk.api.sdk.exceptions.VKApiIllegalResponseException, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [com.vk.api.sdk.exceptions.VKApiExecutionException, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r4v0, types: [com.vk.api.sdk.chain.b, com.vk.api.sdk.chain.c, com.vk.api.sdk.chain.g] */
    @Override // com.p130vk.api.sdk.chain.AbstractC13308b
    /* renamed from: a */
    public Object mo47515a(C13307a args) throws InterruptedException, VKApiException {
        Intrinsics.checkNotNullParameter(args, "args");
        ?? e11 = 0;
        while (true) {
            if (m47537e() >= 0 && this.f39652d.m47782b() > m47537e()) {
                if (e11 == 0) {
                    throw new VKApiException("api-call failed due to retry limits, but no exception has tracked");
                }
                throw e11;
            }
            if (this.f39652d.m47786f()) {
                Thread.sleep(this.f39652d.m47781a());
            }
            try {
                return this.f39651c.mo47515a(args);
            } catch (VKApiExecutionException e12) {
                e11 = e12;
                if (!e11.isInternalServerError()) {
                    throw e11;
                }
                m47532d("", e11);
                this.f39652d.m47784d();
            } catch (VKApiIllegalResponseException e13) {
                e11 = e13;
                m47532d("", e11);
                this.f39652d.m47784d();
            } catch (VKInternalServerErrorException e14) {
                e11 = e14;
                m47532d("", e11);
                this.f39652d.m47784d();
            }
        }
    }
}
