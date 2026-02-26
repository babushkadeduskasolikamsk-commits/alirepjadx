package kotlinx.coroutines.flow;

import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.AbstractC18520x1;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.InterfaceC18514w;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharingDeferred$1", m58029f = "Share.kt", m58030i = {0}, m58031l = {337}, m58032m = "invokeSuspend", m58033n = {"state"}, m58034s = {"L$0"})
/* loaded from: classes6.dex */
public final class FlowKt__ShareKt$launchSharingDeferred$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ InterfaceC18514w $result;
    final /* synthetic */ InterfaceC18294d $upstream;
    private /* synthetic */ Object L$0;
    int label;

    /* renamed from: kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharingDeferred$1$a */
    public static final class C18268a implements InterfaceC18297e {

        /* renamed from: a */
        public final /* synthetic */ Ref.ObjectRef f53470a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC18448n0 f53471b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC18514w f53472c;

        public C18268a(Ref.ObjectRef objectRef, InterfaceC18448n0 interfaceC18448n0, InterfaceC18514w interfaceC18514w) {
            this.f53470a = objectRef;
            this.f53471b = interfaceC18448n0;
            this.f53472c = interfaceC18514w;
        }

        /* JADX WARN: Type inference failed for: r4v1, types: [T, kotlinx.coroutines.flow.h1, kotlinx.coroutines.flow.w0] */
        @Override // kotlinx.coroutines.flow.InterfaceC18297e
        public final Object emit(Object obj, Continuation continuation) {
            Ref.ObjectRef objectRef = this.f53470a;
            InterfaceC18369w0 interfaceC18369w0 = (InterfaceC18369w0) objectRef.element;
            if (interfaceC18369w0 != null) {
                interfaceC18369w0.setValue(obj);
            } else {
                InterfaceC18448n0 interfaceC18448n0 = this.f53471b;
                InterfaceC18514w interfaceC18514w = this.f53472c;
                ?? M58842a = AbstractC18311i1.m58842a(obj);
                Result.Companion companion = Result.INSTANCE;
                interfaceC18514w.mo59406I(Result.m74316boximpl(Result.m74317constructorimpl(new C18373y0(M58842a, AbstractC18520x1.m59424k(interfaceC18448n0.getCoroutineContext())))));
                objectRef.element = M58842a;
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowKt__ShareKt$launchSharingDeferred$1(InterfaceC18294d interfaceC18294d, InterfaceC18514w interfaceC18514w, Continuation<? super FlowKt__ShareKt$launchSharingDeferred$1> continuation) {
        super(2, continuation);
        this.$upstream = interfaceC18294d;
        this.$result = interfaceC18514w;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FlowKt__ShareKt$launchSharingDeferred$1 flowKt__ShareKt$launchSharingDeferred$1 = new FlowKt__ShareKt$launchSharingDeferred$1(this.$upstream, this.$result, continuation);
        flowKt__ShareKt$launchSharingDeferred$1.L$0 = obj;
        return flowKt__ShareKt$launchSharingDeferred$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Ref.ObjectRef objectRef;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                InterfaceC18448n0 interfaceC18448n0 = (InterfaceC18448n0) this.L$0;
                Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                InterfaceC18294d interfaceC18294d = this.$upstream;
                C18268a c18268a = new C18268a(objectRef2, interfaceC18448n0, this.$result);
                this.L$0 = objectRef2;
                this.label = 1;
                if (interfaceC18294d.mo7947a(c18268a, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef = objectRef2;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                objectRef = (Ref.ObjectRef) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            if (objectRef.element == 0) {
                InterfaceC18514w interfaceC18514w = this.$result;
                Result.Companion companion = Result.INSTANCE;
                interfaceC18514w.mo59406I(Result.m74316boximpl(Result.m74317constructorimpl(ResultKt.createFailure(new NoSuchElementException("Flow is empty")))));
            }
            return Unit.INSTANCE;
        } catch (Throwable th2) {
            this.$result.mo59405G(th2);
            throw th2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((FlowKt__ShareKt$launchSharingDeferred$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
