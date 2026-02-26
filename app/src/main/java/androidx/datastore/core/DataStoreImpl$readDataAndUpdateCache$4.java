package androidx.datastore.core;

import com.alibaba.wireless.security.SecExceptionCode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0004\u0012\u00020\u00010\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m57991d2 = {"T", "", "locked", "Lkotlin/Pair;", "Landroidx/datastore/core/v;", "<anonymous>", "(Z)Lkotlin/Pair;"}, m57992k = 3, m57993mv = {1, 8, 0})
@DebugMetadata(m58028c = "androidx.datastore.core.DataStoreImpl$readDataAndUpdateCache$4", m58029f = "DataStoreImpl.kt", m58030i = {0, 1}, m58031l = {SecExceptionCode.SEC_ERROR_STA_KEY_NOT_EXISTED, SecExceptionCode.SEC_ERROR_STA_NO_SUCH_INDEX}, m58032m = "invokeSuspend", m58033n = {"locked", "locked"}, m58034s = {"Z$0", "Z$0"})
/* loaded from: classes3.dex */
public final class DataStoreImpl$readDataAndUpdateCache$4 extends SuspendLambda implements Function2<Boolean, Continuation<? super Pair<? extends AbstractC1780v, ? extends Boolean>>, Object> {
    final /* synthetic */ int $cachedVersion;
    Object L$0;
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ DataStoreImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataStoreImpl$readDataAndUpdateCache$4(DataStoreImpl dataStoreImpl, int i11, Continuation<? super DataStoreImpl$readDataAndUpdateCache$4> continuation) {
        super(2, continuation);
        this.this$0 = dataStoreImpl;
        this.$cachedVersion = i11;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        DataStoreImpl$readDataAndUpdateCache$4 dataStoreImpl$readDataAndUpdateCache$4 = new DataStoreImpl$readDataAndUpdateCache$4(this.this$0, this.$cachedVersion, continuation);
        dataStoreImpl$readDataAndUpdateCache$4.Z$0 = ((Boolean) obj).booleanValue();
        return dataStoreImpl$readDataAndUpdateCache$4;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Pair<? extends AbstractC1780v, ? extends Boolean>> continuation) {
        return invoke(bool.booleanValue(), (Continuation<? super Pair<? extends AbstractC1780v, Boolean>>) continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v9 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Throwable th2;
        int iIntValue;
        boolean z11;
        AbstractC1780v abstractC1780v;
        boolean z12;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        boolean z13 = this.label;
        try {
        } catch (Throwable th3) {
            if (z13 != 0) {
                InterfaceC1765n interfaceC1765nM7938r = this.this$0.m7938r();
                this.L$0 = th3;
                this.Z$0 = z13;
                this.label = 2;
                Object objMo7962a = interfaceC1765nM7938r.mo7962a(this);
                if (objMo7962a != coroutine_suspended) {
                    z11 = z13;
                    th2 = th3;
                    obj = objMo7962a;
                }
            } else {
                boolean z14 = z13;
                th2 = th3;
                iIntValue = this.$cachedVersion;
                z11 = z14;
            }
        }
        if (z13 == 0) {
            ResultKt.throwOnFailure(obj);
            boolean z15 = this.Z$0;
            DataStoreImpl dataStoreImpl = this.this$0;
            this.Z$0 = z15;
            this.label = 1;
            obj = dataStoreImpl.m7945y(z15, this);
            z13 = z15;
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (z13 != 1) {
                if (z13 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z11 = this.Z$0;
                th2 = (Throwable) this.L$0;
                ResultKt.throwOnFailure(obj);
                iIntValue = ((Number) obj).intValue();
                C1777s c1777s = new C1777s(th2, iIntValue);
                z12 = z11;
                abstractC1780v = c1777s;
                return TuplesKt.m57998to(abstractC1780v, Boxing.boxBoolean(z12));
            }
            boolean z16 = this.Z$0;
            ResultKt.throwOnFailure(obj);
            z13 = z16;
        }
        abstractC1780v = (AbstractC1780v) obj;
        z12 = z13;
        return TuplesKt.m57998to(abstractC1780v, Boxing.boxBoolean(z12));
    }

    @Nullable
    public final Object invoke(boolean z11, @Nullable Continuation<? super Pair<? extends AbstractC1780v, Boolean>> continuation) {
        return ((DataStoreImpl$readDataAndUpdateCache$4) create(Boolean.valueOf(z11), continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
