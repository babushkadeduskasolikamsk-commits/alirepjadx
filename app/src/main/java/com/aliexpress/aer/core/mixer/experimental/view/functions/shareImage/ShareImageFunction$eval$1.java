package com.aliexpress.aer.core.mixer.experimental.view.functions.shareImage;

import android.net.Uri;
import com.aliexpress.aer.core.mixer.experimental.view.functions.shareImage.ShareImageFunction;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.AbstractC18199c2;
import kotlinx.coroutines.AbstractC18380h;
import kotlinx.coroutines.C18527z0;
import kotlinx.coroutines.InterfaceC18448n0;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.core.mixer.experimental.view.functions.shareImage.ShareImageFunction$eval$1", m58029f = "ShareImageFunction.kt", m58030i = {}, m58031l = {39}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class ShareImageFunction$eval$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Object $quality;
    final /* synthetic */ ShareImageFunction.AbstractC5052c $source;
    int label;
    final /* synthetic */ ShareImageFunction this$0;

    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
    @DebugMetadata(m58028c = "com.aliexpress.aer.core.mixer.experimental.view.functions.shareImage.ShareImageFunction$eval$1$1", m58029f = "ShareImageFunction.kt", m58030i = {}, m58031l = {}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
    /* renamed from: com.aliexpress.aer.core.mixer.experimental.view.functions.shareImage.ShareImageFunction$eval$1$1 */
    public static final class C50531 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Uri $uri;
        int label;
        final /* synthetic */ ShareImageFunction this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C50531(Uri uri, ShareImageFunction shareImageFunction, Continuation<? super C50531> continuation) {
            super(2, continuation);
            this.$uri = uri;
            this.this$0 = shareImageFunction;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C50531(this.$uri, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Uri uri = this.$uri;
            if (uri != null) {
                this.this$0.m20885g(uri);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
            return ((C50531) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareImageFunction$eval$1(ShareImageFunction shareImageFunction, ShareImageFunction.AbstractC5052c abstractC5052c, Object obj, Continuation<? super ShareImageFunction$eval$1> continuation) {
        super(2, continuation);
        this.this$0 = shareImageFunction;
        this.$source = abstractC5052c;
        this.$quality = obj;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ShareImageFunction$eval$1(this.this$0, this.$source, this.$quality, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.m20883e();
            Uri uriM20886h = this.this$0.m20886h(this.$source, ((Number) this.$quality).intValue());
            AbstractC18199c2 abstractC18199c2M59438c = C18527z0.m59438c();
            C50531 c50531 = new C50531(uriM20886h, this.this$0, null);
            this.label = 1;
            if (AbstractC18380h.m58946g(abstractC18199c2M59438c, c50531, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((ShareImageFunction$eval$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
