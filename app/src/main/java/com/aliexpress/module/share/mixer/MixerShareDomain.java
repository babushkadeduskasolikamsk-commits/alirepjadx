package com.aliexpress.module.share.mixer;

import androidx.view.AbstractC2174t;
import androidx.view.Lifecycle;
import com.alibaba.aliexpress.painter.util.AbstractC4103h;
import com.aliexpress.aer.aernetwork.core.C4603d;
import com.aliexpress.aer.aernetwork.core.compatibility.AbstractC4595a;
import com.aliexpress.aer.core.network.pojo.Response;
import com.aliexpress.aer.core.network.pojo.Result;
import com.aliexpress.aer.core.network.shared.impl.response.MixerResponse;
import com.aliexpress.module.share.service.ShareConstants;
import com.aliexpress.module.share.service.pojo.message.ShareMessage;
import com.aliexpress.service.task.task.BusinessResult;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.AbstractC18450n2;
import kotlinx.coroutines.AbstractC18452o0;
import kotlinx.coroutines.C18527z0;
import kotlinx.coroutines.InterfaceC18432j0;
import kotlinx.coroutines.InterfaceC18448n0;
import p166dt.AbstractC14079b;
import p166dt.AbstractC14082e;

/* loaded from: classes4.dex */
public final class MixerShareDomain {

    /* renamed from: e */
    public static final C8070a f24838e = new C8070a(null);

    /* renamed from: f */
    public static final Lazy f24839f = LazyKt.lazy(new Function0() { // from class: com.aliexpress.module.share.mixer.d
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MixerShareDomain.m30314j();
        }
    });

    /* renamed from: a */
    public final MixerShareRepository f24840a;

    /* renamed from: b */
    public final InterfaceC18432j0 f24841b;

    /* renamed from: c */
    public final CoroutineContext f24842c;

    /* renamed from: d */
    public final InterfaceC18448n0 f24843d;

    /* renamed from: com.aliexpress.module.share.mixer.MixerShareDomain$a */
    public static final class C8070a {
        public /* synthetic */ C8070a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final MixerShareDomain m30320a() {
            return (MixerShareDomain) MixerShareDomain.f24839f.getValue();
        }

        public C8070a() {
        }
    }

    /* renamed from: com.aliexpress.module.share.mixer.MixerShareDomain$b */
    public static final class C8071b extends AbstractCoroutineContextElement implements InterfaceC18432j0 {
        public C8071b(InterfaceC18432j0.a aVar) {
            super(aVar);
        }

        @Override // kotlinx.coroutines.InterfaceC18432j0
        /* renamed from: N */
        public void mo16075N(CoroutineContext coroutineContext, Throwable th2) {
            AbstractC4103h.m17323a("MixerShareDomain", th2.getMessage(), new Object[0]);
        }
    }

    public MixerShareDomain(MixerShareRepository mixerShareRepository) {
        this.f24840a = mixerShareRepository;
        C8071b c8071b = new C8071b(InterfaceC18432j0.f53654l0);
        this.f24841b = c8071b;
        CoroutineContext coroutineContextPlus = AbstractC18450n2.m59144b(null, 1, null).plus(C18527z0.m59437b()).plus(c8071b);
        this.f24842c = coroutineContextPlus;
        this.f24843d = AbstractC18452o0.m59180a(coroutineContextPlus);
    }

    /* renamed from: g */
    public static final MixerShareDomain m30313g() {
        return f24838e.m30320a();
    }

    /* renamed from: j */
    public static final MixerShareDomain m30314j() {
        return new MixerShareDomain(new MixerShareRepository(AbstractC4595a.m19235a(C4603d.f16735t.m19291n())));
    }

    /* renamed from: h */
    public final void m30315h(Response response, ShareMessage shareMessage, AbstractC14079b abstractC14079b, InterfaceC8075c interfaceC8075c) {
        if (response == null) {
            return;
        }
        Result result = response.getResult();
        if (result instanceof Result.Success) {
            Result.Success success = (Result.Success) result;
            GetShareContentResponse getShareContentResponse = (GetShareContentResponse) success.getData();
            shareMessage.setContent(getShareContentResponse != null ? getShareContentResponse.getContent() : null);
            GetShareContentResponse getShareContentResponse2 = (GetShareContentResponse) success.getData();
            shareMessage.setTitle(getShareContentResponse2 != null ? getShareContentResponse2.getTitle() : null);
            GetShareContentResponse getShareContentResponse3 = (GetShareContentResponse) success.getData();
            AbstractC14082e.m49763c(abstractC14079b, getShareContentResponse3 != null ? getShareContentResponse3.getKey() : null, shareMessage, null, null, null);
            interfaceC8075c.mo30330a(shareMessage);
            return;
        }
        if (Intrinsics.areEqual(result, Result.Error.DeserializationError.INSTANCE)) {
            message = "DeserializationError";
        } else if (result instanceof Result.Error.HasErrorObject) {
            Object error = ((Result.Error.HasErrorObject) result).getError();
            MixerResponse.Error error2 = error instanceof MixerResponse.Error ? (MixerResponse.Error) error : null;
            if (error2 != null) {
                message = error2.getMessage();
            }
        } else if (Intrinsics.areEqual(result, Result.Error.NotSuccessful.INSTANCE)) {
            message = "NotSuccessful";
        } else if (result instanceof Result.Error.ReadError) {
            Throwable reason = ((Result.Error.ReadError) result).getReason();
            if (reason != null) {
                message = reason.getMessage();
            }
        } else {
            message = result instanceof Result.Error.SomethingWentWrong ? ((Result.Error.SomethingWentWrong) result).getReason().getMessage() : "";
        }
        interfaceC8075c.onShareFailed(abstractC14079b, shareMessage, ShareConstants.PARAMS_INVALID, message);
    }

    /* renamed from: i */
    public final void m30316i(BusinessResult businessResult, ShareMessage shareMessage, AbstractC14079b abstractC14079b, InterfaceC8075c interfaceC8075c) {
        if (businessResult == null || !businessResult.isSuccessful()) {
            if (businessResult == null || businessResult.getException() == null) {
                return;
            }
            interfaceC8075c.onShareFailed(abstractC14079b, shareMessage, ShareConstants.PARAMS_INVALID, businessResult.getException().getMessage());
            return;
        }
        if (businessResult.getData() instanceof GetShareContentResponse) {
            Object data = businessResult.getData();
            Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.aliexpress.module.share.mixer.GetShareContentResponse");
            GetShareContentResponse getShareContentResponse = (GetShareContentResponse) data;
            shareMessage.setContent(getShareContentResponse.getContent());
            shareMessage.setTitle(getShareContentResponse.getTitle());
            AbstractC14082e.m49763c(abstractC14079b, getShareContentResponse.getKey(), shareMessage, null, null, null);
            interfaceC8075c.mo30330a(shareMessage);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m30317k(p166dt.AbstractC14079b r14, com.aliexpress.module.share.mixer.InterfaceC8075c r15, com.aliexpress.module.share.service.pojo.message.ShareMessage r16, java.lang.String r17, kotlin.coroutines.Continuation r18) {
        /*
            r13 = this;
            r0 = r18
            boolean r2 = r0 instanceof com.aliexpress.module.share.mixer.MixerShareDomain$mixerShareContent$1
            if (r2 == 0) goto L16
            r2 = r0
            com.aliexpress.module.share.mixer.MixerShareDomain$mixerShareContent$1 r2 = (com.aliexpress.module.share.mixer.MixerShareDomain$mixerShareContent$1) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L16
            int r3 = r3 - r4
            r2.label = r3
        L14:
            r8 = r2
            goto L1c
        L16:
            com.aliexpress.module.share.mixer.MixerShareDomain$mixerShareContent$1 r2 = new com.aliexpress.module.share.mixer.MixerShareDomain$mixerShareContent$1
            r2.<init>(r13, r0)
            goto L14
        L1c:
            java.lang.Object r0 = r8.result
            java.lang.Object r9 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r8.label
            r10 = 2
            r3 = 1
            if (r2 == 0) goto L59
            if (r2 == r3) goto L43
            if (r2 != r10) goto L3b
            long r2 = r8.J$0
            java.lang.Object r4 = r8.L$1
            com.aliexpress.module.share.service.pojo.message.ShareMessage r4 = (com.aliexpress.module.share.service.pojo.message.ShareMessage) r4
            java.lang.Object r5 = r8.L$0
            dt.b r5 = (p166dt.AbstractC14079b) r5
            kotlin.ResultKt.throwOnFailure(r0)
            goto L9f
        L3b:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L43:
            long r2 = r8.J$0
            java.lang.Object r4 = r8.L$2
            com.aliexpress.module.share.service.pojo.message.ShareMessage r4 = (com.aliexpress.module.share.service.pojo.message.ShareMessage) r4
            java.lang.Object r5 = r8.L$1
            com.aliexpress.module.share.mixer.c r5 = (com.aliexpress.module.share.mixer.InterfaceC8075c) r5
            java.lang.Object r6 = r8.L$0
            dt.b r6 = (p166dt.AbstractC14079b) r6
            kotlin.ResultKt.throwOnFailure(r0)
            r11 = r2
            r3 = r4
            r4 = r6
        L57:
            r2 = r0
            goto L7f
        L59:
            kotlin.ResultKt.throwOnFailure(r0)
            long r11 = java.lang.System.currentTimeMillis()
            com.aliexpress.module.share.mixer.MixerShareRepository r0 = r13.f24840a
            r8.L$0 = r14
            r8.L$1 = r15
            r6 = r16
            r8.L$2 = r6
            r8.J$0 = r11
            r8.label = r3
            r4 = r14
            r5 = r15
            r7 = r17
            r3 = r0
            java.lang.Object r0 = r3.m30325e(r4, r5, r6, r7, r8)
            if (r0 != r9) goto L7a
            goto L9b
        L7a:
            r4 = r14
            r5 = r15
            r3 = r16
            goto L57
        L7f:
            kotlinx.coroutines.c2 r7 = kotlinx.coroutines.C18527z0.m59438c()
            com.aliexpress.module.share.mixer.MixerShareDomain$mixerShareContent$2 r0 = new com.aliexpress.module.share.mixer.MixerShareDomain$mixerShareContent$2
            r6 = 0
            r1 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r8.L$0 = r4
            r8.L$1 = r3
            r1 = 0
            r8.L$2 = r1
            r8.J$0 = r11
            r8.label = r10
            java.lang.Object r0 = kotlinx.coroutines.AbstractC18380h.m58946g(r7, r0, r8)
            if (r0 != r9) goto L9c
        L9b:
            return r9
        L9c:
            r5 = r4
            r4 = r3
            r2 = r11
        L9f:
            long r0 = java.lang.System.currentTimeMillis()
            long r0 = r0 - r2
            com.aliexpress.module.share.service.unit.UnitInfo r2 = r5.getUnitInfo()
            r3 = 0
            st.AbstractC21601i.m69278a(r4, r2, r0, r3)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.module.share.mixer.MixerShareDomain.m30317k(dt.b, com.aliexpress.module.share.mixer.c, com.aliexpress.module.share.service.pojo.message.ShareMessage, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: l */
    public final void m30318l(AbstractC14079b shareUnit, Lifecycle lifecycle, InterfaceC8075c callback, ShareMessage targetMessage, String url) {
        Intrinsics.checkNotNullParameter(shareUnit, "shareUnit");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(targetMessage, "targetMessage");
        Intrinsics.checkNotNullParameter(url, "url");
        AbstractC18431j.m59116d(AbstractC2174t.m10419a(lifecycle), C18527z0.m59437b(), null, new MixerShareDomain$mixerShareContentAsync$1(this, shareUnit, callback, targetMessage, url, null), 2, null);
    }

    /* renamed from: m */
    public final void m30319m(Function1 success) {
        Intrinsics.checkNotNullParameter(success, "success");
        AbstractC18431j.m59116d(this.f24843d, null, null, new MixerShareDomain$requestShareChannels$1(this, success, null), 3, null);
    }
}
