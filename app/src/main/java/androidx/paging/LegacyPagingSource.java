package androidx.paging;

import androidx.paging.AbstractC2345b1;
import androidx.paging.DataSource;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.AbstractC18380h;
import kotlinx.coroutines.AbstractC18385i0;
import kotlinx.coroutines.InterfaceC18448n0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes3.dex */
public final class LegacyPagingSource extends AbstractC2345b1 {

    /* renamed from: e */
    public static final C2292a f8332e = new C2292a(null);

    /* renamed from: c */
    public int f8333c;

    /* renamed from: d */
    public final AbstractC18385i0 f8334d;

    @Metadata(m57989bv = {1, 0, 3}, m57990d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003\"\b\b\u0001\u0010\u0004*\u00020\u0003¢\u0006\u0002\b\u0005"}, m57991d2 = {"<anonymous>", "", "Key", "", "Value", "invoke"}, m57992k = 3, m57993mv = {1, 4, 2})
    /* renamed from: androidx.paging.LegacyPagingSource$1 */
    final /* synthetic */ class C22891 extends FunctionReferenceImpl implements Function0<Unit> {
        public C22891(LegacyPagingSource legacyPagingSource) {
            super(0, legacyPagingSource, LegacyPagingSource.class, "invalidate", "invalidate()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((LegacyPagingSource) this.receiver).m11166e();
        }
    }

    @Metadata(m57989bv = {1, 0, 3}, m57990d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003\"\b\b\u0001\u0010\u0004*\u00020\u0003H\n¢\u0006\u0002\b\u0005"}, m57991d2 = {"<anonymous>", "", "Key", "", "Value", "invoke"}, m57992k = 3, m57993mv = {1, 4, 2})
    /* renamed from: androidx.paging.LegacyPagingSource$2 */
    final class C22902 extends Lambda implements Function0<Unit> {

        @Metadata(m57989bv = {1, 0, 3}, m57990d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003\"\b\b\u0001\u0010\u0004*\u00020\u0003¢\u0006\u0002\b\u0005"}, m57991d2 = {"<anonymous>", "", "Key", "", "Value", "invoke"}, m57992k = 3, m57993mv = {1, 4, 2})
        /* renamed from: androidx.paging.LegacyPagingSource$2$1, reason: invalid class name */
        public static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Unit> {
            public AnonymousClass1(LegacyPagingSource legacyPagingSource) {
                super(0, legacyPagingSource, LegacyPagingSource.class, "invalidate", "invalidate()V", 0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ((LegacyPagingSource) this.receiver).m11166e();
            }
        }

        public C22902() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            LegacyPagingSource.this.m10986i();
            new C2376m(new AnonymousClass1(LegacyPagingSource.this));
            throw null;
        }
    }

    @Metadata(m57990d1 = {"\u0000\u0014\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000*\u00020\u0003H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m57991d2 = {"", "Key", "Value", "Lkotlinx/coroutines/n0;", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "<anonymous>"}, m57992k = 3, m57993mv = {1, 4, 2})
    @DebugMetadata(m58028c = "androidx.paging.LegacyPagingSource$3", m58029f = "LegacyPagingSource.kt", m58030i = {}, m58031l = {}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
    /* renamed from: androidx.paging.LegacyPagingSource$3 */
    final class C22913 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
        int label;

        public C22913(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> completion) {
            Intrinsics.checkNotNullParameter(completion, "completion");
            return LegacyPagingSource.this.new C22913(completion);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
            return ((C22913) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (LegacyPagingSource.this.m11164a()) {
                return Unit.INSTANCE;
            }
            LegacyPagingSource.this.m10986i();
            throw null;
        }
    }

    /* renamed from: androidx.paging.LegacyPagingSource$a */
    public static final class C2292a {
        public C2292a() {
        }

        public /* synthetic */ C2292a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // androidx.paging.AbstractC2345b1
    /* renamed from: b */
    public boolean mo10983b() {
        throw null;
    }

    @Override // androidx.paging.AbstractC2345b1
    /* renamed from: d */
    public Object mo10984d(C2354e1 state) {
        Intrinsics.checkNotNullParameter(state, "state");
        throw null;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [T, androidx.paging.DataSource$e] */
    @Override // androidx.paging.AbstractC2345b1
    /* renamed from: f */
    public Object mo10985f(AbstractC2345b1.a aVar, Continuation continuation) {
        LoadType loadType;
        if (aVar instanceof AbstractC2345b1.a.d) {
            loadType = LoadType.REFRESH;
        } else if (aVar instanceof AbstractC2345b1.a.C23502a) {
            loadType = LoadType.APPEND;
        } else {
            if (!(aVar instanceof AbstractC2345b1.a.c)) {
                throw new NoWhenBranchMatchedException();
            }
            loadType = LoadType.PREPEND;
        }
        LoadType loadType2 = loadType;
        if (this.f8333c == Integer.MIN_VALUE) {
            System.out.println((Object) "WARNING: pageSize on the LegacyPagingSource is not set.\nWhen using legacy DataSource / DataSourceFactory with Paging3, page size\nshould've been set by the paging library but it is not set yet.\n\nIf you are seeing this message in tests where you are testing DataSource\nin isolation (without a Pager), it is expected and page size will be estimated\nbased on parameters.\n\nIf you are seeing this message despite using a Pager, please file a bug:\nhttps://issuetracker.google.com/issues/new?component=413106");
            this.f8333c = m10987j(aVar);
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new DataSource.C2284e(loadType2, aVar.mo11169a(), aVar.m11170b(), aVar.m11171c(), this.f8333c);
        return AbstractC18380h.m58946g(this.f8334d, new LegacyPagingSource$load$2(this, objectRef, aVar, null), continuation);
    }

    /* renamed from: i */
    public final DataSource m10986i() {
        return null;
    }

    /* renamed from: j */
    public final int m10987j(AbstractC2345b1.a aVar) {
        return ((aVar instanceof AbstractC2345b1.a.d) && aVar.m11170b() % 3 == 0) ? aVar.m11170b() / 3 : aVar.m11170b();
    }

    /* renamed from: k */
    public final void m10988k(int i11) {
        int i12 = this.f8333c;
        if (i12 == Integer.MIN_VALUE || i11 == i12) {
            this.f8333c = i11;
            return;
        }
        throw new IllegalStateException(("Page size is already set to " + this.f8333c + '.').toString());
    }
}
