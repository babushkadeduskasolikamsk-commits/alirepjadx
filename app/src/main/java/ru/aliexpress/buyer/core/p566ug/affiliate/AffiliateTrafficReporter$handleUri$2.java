package ru.aliexpress.buyer.core.p566ug.affiliate;

import android.net.Uri;
import com.p125uc.webview.export.extension.UCCore;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;
import p502q.InterfaceC20330q;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "ru.aliexpress.buyer.core.ug.affiliate.AffiliateTrafficReporter$handleUri$2", m58029f = "AffiliateTrafficReporter.kt", m58030i = {}, m58031l = {UCCore.DELETE_CORE_POLICY_ALL, InterfaceC20330q.FROM_UC_WEBVIEW}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes6.dex */
public final class AffiliateTrafficReporter$handleUri$2 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isFromApp;
    final /* synthetic */ String $referer;
    final /* synthetic */ String $srcApp;
    final /* synthetic */ Uri $uri;
    int label;
    final /* synthetic */ AffiliateTrafficReporter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AffiliateTrafficReporter$handleUri$2(AffiliateTrafficReporter affiliateTrafficReporter, Uri uri, boolean z11, String str, String str2, Continuation<? super AffiliateTrafficReporter$handleUri$2> continuation) {
        super(2, continuation);
        this.this$0 = affiliateTrafficReporter;
        this.$uri = uri;
        this.$isFromApp = z11;
        this.$referer = str;
        this.$srcApp = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AffiliateTrafficReporter$handleUri$2(this.this$0, this.$uri, this.$isFromApp, this.$referer, this.$srcApp, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x007a, code lost:
    
        if (r7 == r0) goto L20;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 1
            r3 = 2
            if (r1 == 0) goto L1e
            if (r1 == r2) goto L1a
            if (r1 != r3) goto L12
            kotlin.ResultKt.throwOnFailure(r7)
            goto L7d
        L12:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L1a:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L2e
        L1e:
            kotlin.ResultKt.throwOnFailure(r7)
            ru.aliexpress.buyer.core.ug.affiliate.AffiliateTrafficReporter r7 = r6.this$0
            android.net.Uri r1 = r6.$uri
            r6.label = r2
            java.lang.Object r7 = ru.aliexpress.buyer.core.p566ug.affiliate.AffiliateTrafficReporter.m66836c(r7, r1, r6)
            if (r7 != r0) goto L2e
            goto L7c
        L2e:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L9e
            boolean r7 = r6.$isFromApp
            if (r7 == 0) goto L5f
            s30.i r7 = s30.C21415i.m68740b()
            java.lang.String r1 = "getInstance(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r1)
            ru.aliexpress.buyer.core.ug.affiliate.AffiliateTrafficReporter$InternalAffiliateLinkException r1 = new ru.aliexpress.buyer.core.ug.affiliate.AffiliateTrafficReporter$InternalAffiliateLinkException
            android.net.Uri r2 = r6.$uri
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "Affiliate link opened inside of app: "
            r4.append(r5)
            r4.append(r2)
            java.lang.String r2 = r4.toString()
            r1.<init>(r2)
            r2 = 0
            com.aliexpress.aer.core.firebase.utils.AbstractC4882b.m20318f(r7, r1, r2, r3, r2)
        L5f:
            ru.aliexpress.buyer.core.ug.affiliate.AffiliateTrafficReporter r7 = r6.this$0
            ru.aliexpress.buyer.core.ug.affiliate.repo.a r7 = ru.aliexpress.buyer.core.p566ug.affiliate.AffiliateTrafficReporter.m66835b(r7)
            android.net.Uri r1 = r6.$uri
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            java.lang.String r2 = r6.$referer
            java.lang.String r4 = r6.$srcApp
            r6.label = r3
            java.lang.Object r7 = r7.mo66870a(r1, r2, r4, r6)
            if (r7 != r0) goto L7d
        L7c:
            return r0
        L7d:
            ru.aliexpress.buyer.core.ug.affiliate.model.a r7 = (ru.aliexpress.buyer.core.p566ug.affiliate.model.AbstractC20893a) r7
            boolean r0 = r7 instanceof ru.aliexpress.buyer.core.p566ug.affiliate.model.AbstractC20893a.a
            if (r0 != 0) goto L8e
            boolean r7 = r7 instanceof ru.aliexpress.buyer.core.p566ug.affiliate.model.AbstractC20893a.b
            if (r7 == 0) goto L88
            goto L9e
        L88:
            kotlin.NoWhenBranchMatchedException r7 = new kotlin.NoWhenBranchMatchedException
            r7.<init>()
            throw r7
        L8e:
            ru.aliexpress.buyer.core.ug.affiliate.AffiliateReportingException r0 = new ru.aliexpress.buyer.core.ug.affiliate.AffiliateReportingException
            ru.aliexpress.buyer.core.ug.affiliate.model.a$a r7 = (ru.aliexpress.buyer.core.p566ug.affiliate.model.AbstractC20893a.a) r7
            java.lang.String r1 = r7.m66869b()
            java.lang.Exception r7 = r7.m66868a()
            r0.<init>(r1, r7)
            throw r0
        L9e:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.aliexpress.buyer.core.p566ug.affiliate.AffiliateTrafficReporter$handleUri$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((AffiliateTrafficReporter$handleUri$2) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
