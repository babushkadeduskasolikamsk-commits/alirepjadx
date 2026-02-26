package ru.aliexpress.mixer.experimental;

import com.alibaba.wireless.security.SecExceptionCode;
import ea0.C14208h;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.aliexpress.mixer.AbstractC20896b;
import ru.aliexpress.mixer.data.MixerRequestMeta;
import ru.aliexpress.mixer.experimental.data.dataSources.C20919c;
import ru.aliexpress.mixer.experimental.data.dataSources.InterfaceC20917a;
import ru.aliexpress.mixer.experimental.data.dataSources.MixerResponseBody;
import ru.aliexpress.mixer.experimental.data.dataSources.response.LayoutResponse;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {1, 9, 0})
@DebugMetadata(m58028c = "ru.aliexpress.mixer.experimental.MetaTemplateFetcher$loadJob$1", m58029f = "MetaTemplateFetcher.kt", m58030i = {0, 1}, m58031l = {SecExceptionCode.SEC_ERROR_INIT_LOAD_INTERFACE_NOT_EXISTED, SecExceptionCode.SEC_ERROR_INIT_RESERVE_DEPENDENCY_NOT_MEET}, m58032m = "invokeSuspend", m58033n = {"requestMeta", "requestMeta"}, m58034s = {"L$0", "L$0"})
/* loaded from: classes3.dex */
public final class MetaTemplateFetcher$loadJob$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ MetaTemplateFetcher this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MetaTemplateFetcher$loadJob$1(MetaTemplateFetcher metaTemplateFetcher, Continuation<? super MetaTemplateFetcher$loadJob$1> continuation) {
        super(2, continuation);
        this.this$0 = metaTemplateFetcher;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new MetaTemplateFetcher$loadJob$1(this.this$0, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v6 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        MixerRequestMeta mixerRequestMeta;
        MetaTemplateFetcher metaTemplateFetcher;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        MixerRequestMeta mixerRequestMeta2 = this.label;
        try {
        } catch (Throwable th2) {
            C14208h.m50248g(AbstractC20896b.m66873a(), "Meta template request " + mixerRequestMeta2.m66879e() + " has failed", null, th2, null, 10, null);
        }
        if (mixerRequestMeta2 == 0) {
            ResultKt.throwOnFailure(obj);
            MixerRequestMeta mixerRequestMetaM66914i = MetaTemplateFetcher.m66914i(this.this$0, null, 1, null);
            InterfaceC20917a interfaceC20917a = this.this$0.f61980a;
            this.L$0 = mixerRequestMetaM66914i;
            this.label = 1;
            obj = interfaceC20917a.mo20538a(mixerRequestMetaM66914i, this);
            mixerRequestMeta = mixerRequestMetaM66914i;
            if (obj == coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (mixerRequestMeta2 != 1) {
            if (mixerRequestMeta2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            metaTemplateFetcher = (MetaTemplateFetcher) this.L$1;
            MixerRequestMeta mixerRequestMeta3 = (MixerRequestMeta) this.L$0;
            ResultKt.throwOnFailure(obj);
            mixerRequestMeta2 = mixerRequestMeta3;
            metaTemplateFetcher.f61986g = (List) obj;
            return Unit.INSTANCE;
        }
        MixerRequestMeta mixerRequestMeta4 = (MixerRequestMeta) this.L$0;
        ResultKt.throwOnFailure(obj);
        mixerRequestMeta = mixerRequestMeta4;
        MixerResponseBody mixerResponseBodyM66998a = ((C20919c) obj).m66998a();
        this.this$0.f61987h = this.this$0.m66917k(mixerResponseBodyM66998a);
        MetaTemplateFetcher metaTemplateFetcher2 = this.this$0;
        LayoutResponse layout = mixerResponseBodyM66998a.getLayout();
        this.L$0 = mixerRequestMeta;
        this.L$1 = metaTemplateFetcher2;
        this.label = 2;
        obj = metaTemplateFetcher2.m66922p(layout, this);
        if (obj != coroutine_suspended) {
            metaTemplateFetcher = metaTemplateFetcher2;
            mixerRequestMeta2 = mixerRequestMeta;
            metaTemplateFetcher.f61986g = (List) obj;
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull InterfaceC18448n0 interfaceC18448n0, @Nullable Continuation<? super Unit> continuation) {
        return ((MetaTemplateFetcher$loadJob$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
