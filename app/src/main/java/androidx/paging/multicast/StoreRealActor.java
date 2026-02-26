package androidx.paging.multicast;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18522y;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.InterfaceC18514w;
import kotlinx.coroutines.channels.AbstractC18212i;
import kotlinx.coroutines.channels.InterfaceC18210g;
import kotlinx.coroutines.channels.InterfaceC18221r;
import kotlinx.coroutines.flow.AbstractC18300f;
import kotlinx.coroutines.flow.InterfaceC18297e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes3.dex */
public abstract class StoreRealActor {

    /* renamed from: a */
    public final InterfaceC18210g f8572a;

    /* renamed from: b */
    public final InterfaceC18514w f8573b;

    /* renamed from: c */
    public final AtomicBoolean f8574c;

    /* renamed from: e */
    public static final C2386a f8571e = new C2386a(null);

    /* renamed from: d */
    public static final Object f8570d = new Object();

    @Metadata(m57989bv = {1, 0, 3}, m57990d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m57991d2 = {"<anonymous>", "", "T", "msg", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, m57992k = 3, m57993mv = {1, 4, 2})
    @DebugMetadata(m58028c = "androidx.paging.multicast.StoreRealActor$1", m58029f = "StoreRealActor.kt", m58030i = {}, m58031l = {45}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
    /* renamed from: androidx.paging.multicast.StoreRealActor$1 */
    public static final class C23841 extends SuspendLambda implements Function2<Object, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C23841(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> completion) {
            Intrinsics.checkNotNullParameter(completion, "completion");
            C23841 c23841 = StoreRealActor.this.new C23841(completion);
            c23841.L$0 = obj;
            return c23841;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Continuation<? super Unit> continuation) {
            return ((C23841) create(obj, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = this.label;
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                Object obj2 = this.L$0;
                if (obj2 == StoreRealActor.f8571e.m11280a()) {
                    StoreRealActor.this.m11278d();
                } else {
                    StoreRealActor storeRealActor = StoreRealActor.this;
                    this.label = 1;
                    if (storeRealActor.mo11237e(obj2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\b\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, m57991d2 = {"T", "Lkotlinx/coroutines/flow/e;", "", "", "it", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "<anonymous>"}, m57992k = 3, m57993mv = {1, 4, 2})
    @DebugMetadata(m58028c = "androidx.paging.multicast.StoreRealActor$2", m58029f = "StoreRealActor.kt", m58030i = {}, m58031l = {}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
    /* renamed from: androidx.paging.multicast.StoreRealActor$2 */
    public static final class C23852 extends SuspendLambda implements Function3<InterfaceC18297e, Throwable, Continuation<? super Unit>, Object> {
        int label;

        public C23852(Continuation continuation) {
            super(3, continuation);
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull InterfaceC18297e create, @Nullable Throwable th2, @NotNull Continuation<? super Unit> continuation) {
            Intrinsics.checkNotNullParameter(create, "$this$create");
            Intrinsics.checkNotNullParameter(continuation, "continuation");
            return StoreRealActor.this.new C23852(continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(InterfaceC18297e interfaceC18297e, Throwable th2, Continuation<? super Unit> continuation) {
            return ((C23852) create(interfaceC18297e, th2, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            StoreRealActor.this.m11278d();
            return Unit.INSTANCE;
        }
    }

    /* renamed from: androidx.paging.multicast.StoreRealActor$a */
    public static final class C2386a {
        public C2386a() {
        }

        /* renamed from: a */
        public final Object m11280a() {
            return StoreRealActor.f8570d;
        }

        public /* synthetic */ C2386a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public StoreRealActor(InterfaceC18448n0 scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        InterfaceC18210g interfaceC18210gM58545b = AbstractC18212i.m58545b(0, null, null, 6, null);
        this.f8572a = interfaceC18210gM58545b;
        this.f8573b = AbstractC18522y.m59429b(null, 1, null);
        this.f8574c = new AtomicBoolean(false);
        AbstractC18300f.m58792P(AbstractC18300f.m58797U(AbstractC18300f.m58798V(AbstractC18300f.m58829p(interfaceC18210gM58545b), new C23841(null)), new C23852(null)), scope);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x005a, code lost:
    
        if (r6.mo59218k(r0) == r1) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m11277c(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof androidx.paging.multicast.StoreRealActor$close$1
            if (r0 == 0) goto L13
            r0 = r6
            androidx.paging.multicast.StoreRealActor$close$1 r0 = (androidx.paging.multicast.StoreRealActor$close$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.paging.multicast.StoreRealActor$close$1 r0 = new androidx.paging.multicast.StoreRealActor$close$1
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r6)
            goto L5d
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L34:
            java.lang.Object r2 = r0.L$0
            androidx.paging.multicast.StoreRealActor r2 = (androidx.paging.multicast.StoreRealActor) r2
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4f
        L3c:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlinx.coroutines.channels.g r6 = r5.f8572a
            java.lang.Object r2 = androidx.paging.multicast.StoreRealActor.f8570d
            r0.L$0 = r5
            r0.label = r4
            java.lang.Object r6 = r6.mo11151B(r2, r0)
            if (r6 != r1) goto L4e
            goto L5c
        L4e:
            r2 = r5
        L4f:
            kotlinx.coroutines.w r6 = r2.f8573b
            r2 = 0
            r0.L$0 = r2
            r0.label = r3
            java.lang.Object r6 = r6.mo59218k(r0)
            if (r6 != r1) goto L5d
        L5c:
            return r1
        L5d:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.multicast.StoreRealActor.m11277c(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: d */
    public final void m11278d() {
        if (this.f8574c.compareAndSet(false, true)) {
            try {
                mo11238f();
            } finally {
                InterfaceC18221r.a.m58603a(this.f8572a, null, 1, null);
                this.f8573b.mo59406I(Unit.INSTANCE);
            }
        }
    }

    /* renamed from: e */
    public abstract Object mo11237e(Object obj, Continuation continuation);

    /* renamed from: f */
    public abstract void mo11238f();

    /* renamed from: g */
    public final Object m11279g(Object obj, Continuation continuation) {
        Object objMo11151B = this.f8572a.mo11151B(obj, continuation);
        return objMo11151B == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo11151B : Unit.INSTANCE;
    }
}
