package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.internal.CombineKt;

@Metadata(m57990d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m57991d2 = {"R", "Lkotlinx/coroutines/flow/e;", "", "<anonymous>", "(Lkotlinx/coroutines/flow/e;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$7", m58029f = "Zip.kt", m58030i = {}, m58031l = {304}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes6.dex */
public final class FlowKt__ZipKt$combineTransform$7 extends SuspendLambda implements Function2<InterfaceC18297e, Continuation<? super Unit>, Object> {
    final /* synthetic */ InterfaceC18294d[] $flowArray;
    final /* synthetic */ Function3<InterfaceC18297e, Object[], Continuation<? super Unit>, Object> $transform;
    private /* synthetic */ Object L$0;
    int label;

    @Metadata(m57990d1 = {"\u0000\u0016\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000\"\u0006\b\u0001\u0010\u0001\u0018\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m57991d2 = {"R", "T", "Lkotlinx/coroutines/flow/e;", "", "it", "", "<anonymous>", "(Lkotlinx/coroutines/flow/e;Lkotlin/Array;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
    @DebugMetadata(m58028c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$7$2", m58029f = "Zip.kt", m58030i = {}, m58031l = {304}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
    /* renamed from: kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$7$2 */
    public static final class C182792 extends SuspendLambda implements Function3<InterfaceC18297e, Object[], Continuation<? super Unit>, Object> {
        final /* synthetic */ Function3<InterfaceC18297e, Object[], Continuation<? super Unit>, Object> $transform;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C182792(Function3<? super InterfaceC18297e, ? super Object[], ? super Continuation<? super Unit>, ? extends Object> function3, Continuation<? super C182792> continuation) {
            super(3, continuation);
            this.$transform = function3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = this.label;
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                InterfaceC18297e interfaceC18297e = (InterfaceC18297e) this.L$0;
                Object[] objArr = (Object[]) this.L$1;
                Function3<InterfaceC18297e, Object[], Continuation<? super Unit>, Object> function3 = this.$transform;
                this.L$0 = null;
                this.label = 1;
                if (function3.invoke(interfaceC18297e, objArr, this) == coroutine_suspended) {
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

        public final Object invokeSuspend$$forInline(Object obj) {
            this.$transform.invoke((InterfaceC18297e) this.L$0, (Object[]) this.L$1, this);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(InterfaceC18297e interfaceC18297e, Object[] objArr, Continuation<? super Unit> continuation) {
            Intrinsics.needClassReification();
            C182792 c182792 = new C182792(this.$transform, continuation);
            c182792.L$0 = interfaceC18297e;
            c182792.L$1 = objArr;
            return c182792.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* renamed from: kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$7$a */
    public static final class C18280a implements Function0 {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC18294d[] f53483a;

        public C18280a(InterfaceC18294d[] interfaceC18294dArr) {
            this.f53483a = interfaceC18294dArr;
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object[] invoke() {
            int length = this.f53483a.length;
            Intrinsics.reifiedOperationMarker(0, "T?");
            return new Object[length];
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FlowKt__ZipKt$combineTransform$7(InterfaceC18294d[] interfaceC18294dArr, Function3<? super InterfaceC18297e, ? super Object[], ? super Continuation<? super Unit>, ? extends Object> function3, Continuation<? super FlowKt__ZipKt$combineTransform$7> continuation) {
        super(2, continuation);
        this.$flowArray = interfaceC18294dArr;
        this.$transform = function3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FlowKt__ZipKt$combineTransform$7 flowKt__ZipKt$combineTransform$7 = new FlowKt__ZipKt$combineTransform$7(this.$flowArray, this.$transform, continuation);
        flowKt__ZipKt$combineTransform$7.L$0 = obj;
        return flowKt__ZipKt$combineTransform$7;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            InterfaceC18297e interfaceC18297e = (InterfaceC18297e) this.L$0;
            InterfaceC18294d[] interfaceC18294dArr = this.$flowArray;
            Intrinsics.needClassReification();
            C18280a c18280a = new C18280a(this.$flowArray);
            Intrinsics.needClassReification();
            C182792 c182792 = new C182792(this.$transform, null);
            this.label = 1;
            if (CombineKt.m58855a(interfaceC18297e, interfaceC18294dArr, c18280a, c182792, this) == coroutine_suspended) {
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

    public final Object invokeSuspend$$forInline(Object obj) {
        InterfaceC18297e interfaceC18297e = (InterfaceC18297e) this.L$0;
        InterfaceC18294d[] interfaceC18294dArr = this.$flowArray;
        Intrinsics.needClassReification();
        C18280a c18280a = new C18280a(this.$flowArray);
        Intrinsics.needClassReification();
        C182792 c182792 = new C182792(this.$transform, null);
        InlineMarker.mark(0);
        CombineKt.m58855a(interfaceC18297e, interfaceC18294dArr, c18280a, c182792, this);
        InlineMarker.mark(1);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18297e interfaceC18297e, Continuation<? super Unit> continuation) {
        return ((FlowKt__ZipKt$combineTransform$7) create(interfaceC18297e, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
