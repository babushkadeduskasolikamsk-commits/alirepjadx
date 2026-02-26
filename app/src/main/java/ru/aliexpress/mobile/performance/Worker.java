package ru.aliexpress.mobile.performance;

import android.support.v4.media.AbstractC0272a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.Duration;
import kotlin.time.TimeSource;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.InterfaceC18512v1;
import kotlinx.coroutines.channels.AbstractC18212i;
import kotlinx.coroutines.channels.InterfaceC18210g;
import kotlinx.coroutines.selects.AbstractC18477b;
import kotlinx.coroutines.selects.InterfaceC18478c;

/* loaded from: classes3.dex */
public final class Worker {

    /* renamed from: k */
    public static final C20980a f62291k = new C20980a(null);

    /* renamed from: a */
    public final InterfaceC20981b f62292a;

    /* renamed from: b */
    public final InterfaceC18448n0 f62293b;

    /* renamed from: c */
    public final TimeSource.Monotonic f62294c;

    /* renamed from: d */
    public final Lazy f62295d;

    /* renamed from: e */
    public final InterfaceC18210g f62296e;

    /* renamed from: f */
    public final InterfaceC18512v1 f62297f;

    /* renamed from: g */
    public boolean f62298g;

    /* renamed from: h */
    public HashMap f62299h;

    /* renamed from: i */
    public HashMap f62300i;

    /* renamed from: j */
    public final Set f62301j;

    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
    @DebugMetadata(m58028c = "ru.aliexpress.mobile.performance.Worker$1", m58029f = "Worker.kt", m58030i = {0, 1}, m58031l = {184, 54, 57}, m58032m = "invokeSuspend", m58033n = {"prevSendTime", "prevSendTime"}, m58034s = {"L$0", "L$0"})
    @SourceDebugExtension({"SMAP\nWorker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Worker.kt\nru/aliexpress/mobile/performance/Worker$1\n+ 2 Select.kt\nkotlinx/coroutines/selects/SelectKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,179:1\n54#2,5:180\n1#3:185\n*S KotlinDebug\n*F\n+ 1 Worker.kt\nru/aliexpress/mobile/performance/Worker$1\n*L\n42#1:180,5\n*E\n"})
    /* renamed from: ru.aliexpress.mobile.performance.Worker$1 */
    public static final class C209791 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        public C209791(Continuation<? super C209791> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Worker.this.new C209791(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:31:0x00cd, code lost:
        
            if (r1.mo67281d("https://aemetrics.aliexpress.ru/mobile-performance", r15, r14) == r0) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x0047, code lost:
        
            if (r1 == null) goto L13;
         */
        /* JADX WARN: Path cross not found for [B:13:0x0047, B:20:0x009c], limit reached: 33 */
        /* JADX WARN: Path cross not found for [B:20:0x009c, B:13:0x0047], limit reached: 33 */
        /* JADX WARN: Path cross not found for [B:24:0x00a4, B:23:0x00a3], limit reached: 33 */
        /* JADX WARN: Path cross not found for [B:25:0x00a6, B:13:0x0047], limit reached: 33 */
        /* JADX WARN: Removed duplicated region for block: B:15:0x004f  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x009c  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x00b7  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x009a -> B:13:0x0047). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00b4 -> B:13:0x0047). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                r14 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r14.label
                java.lang.String r2 = "https://aemetrics.aliexpress.ru/mobile-performance"
                r3 = 3
                r4 = 2
                r5 = 1
                r6 = 0
                if (r1 == 0) goto L33
                if (r1 == r5) goto L2a
                if (r1 == r4) goto L21
                if (r1 != r3) goto L19
                kotlin.ResultKt.throwOnFailure(r15)
                goto Ld0
            L19:
                java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r15.<init>(r0)
                throw r15
            L21:
                java.lang.Object r1 = r14.L$0
                kotlin.jvm.internal.Ref$LongRef r1 = (kotlin.jvm.internal.Ref.LongRef) r1
                kotlin.ResultKt.throwOnFailure(r15)
                r15 = r1
                goto L47
            L2a:
                java.lang.Object r1 = r14.L$0
                kotlin.jvm.internal.Ref$LongRef r1 = (kotlin.jvm.internal.Ref.LongRef) r1
                kotlin.ResultKt.throwOnFailure(r15)
                r15 = r1
                goto L88
            L33:
                kotlin.ResultKt.throwOnFailure(r15)
                kotlin.jvm.internal.Ref$LongRef r15 = new kotlin.jvm.internal.Ref$LongRef
                r15.<init>()
                ru.aliexpress.mobile.performance.Worker r1 = ru.aliexpress.mobile.performance.Worker.this
                kotlin.time.TimeSource$Monotonic r1 = ru.aliexpress.mobile.performance.Worker.m67263b(r1)
                long r7 = r1.m75768markNowz9LOYto()
                r15.element = r7
            L47:
                ru.aliexpress.mobile.performance.Worker r1 = ru.aliexpress.mobile.performance.Worker.this
                boolean r1 = ru.aliexpress.mobile.performance.Worker.m67268g(r1)
                if (r1 != 0) goto Lb7
                ru.aliexpress.mobile.performance.Worker r7 = ru.aliexpress.mobile.performance.Worker.this
                kotlinx.coroutines.selects.SelectImplementation r8 = new kotlinx.coroutines.selects.SelectImplementation
                kotlin.coroutines.CoroutineContext r1 = r14.getContext()
                r8.<init>(r1)
                long r9 = r15.element
                kotlin.time.Duration$Companion r1 = kotlin.time.Duration.INSTANCE
                r1 = 5
                kotlin.time.DurationUnit r11 = kotlin.time.DurationUnit.SECONDS
                long r11 = kotlin.time.DurationKt.toDuration(r1, r11)
                ru.aliexpress.mobile.performance.Worker$1$1$1 r13 = new ru.aliexpress.mobile.performance.Worker$1$1$1
                r13.<init>(r6)
                ru.aliexpress.mobile.performance.Worker.m67269h(r7, r8, r9, r11, r13)
                kotlinx.coroutines.channels.g r1 = ru.aliexpress.mobile.performance.Worker.m67266e(r7)
                kotlinx.coroutines.selects.g r1 = r1.mo58442r()
                ru.aliexpress.mobile.performance.Worker$1$1$2 r7 = new ru.aliexpress.mobile.performance.Worker$1$1$2
                r7.<init>(r6)
                r8.mo59282g(r1, r7)
                r14.L$0 = r15
                r14.label = r5
                java.lang.Object r1 = r8.m59286p(r14)
                if (r1 != r0) goto L88
                goto Lcf
            L88:
                ru.aliexpress.mobile.performance.Worker r1 = ru.aliexpress.mobile.performance.Worker.this
                kotlin.time.TimeSource$Monotonic r1 = ru.aliexpress.mobile.performance.Worker.m67263b(r1)
                long r7 = r1.m75768markNowz9LOYto()
                r15.element = r7
                ru.aliexpress.mobile.performance.Worker r1 = ru.aliexpress.mobile.performance.Worker.this
                ru.aliexpress.mobile.performance.Batch r1 = ru.aliexpress.mobile.performance.Worker.m67270i(r1)
                if (r1 == 0) goto L47
                boolean r7 = r1.m67206f()
                if (r7 != 0) goto La3
                goto La4
            La3:
                r1 = r6
            La4:
                if (r1 == 0) goto L47
                ru.aliexpress.mobile.performance.Worker r7 = ru.aliexpress.mobile.performance.Worker.this
                ru.aliexpress.mobile.performance.Worker$b r7 = ru.aliexpress.mobile.performance.Worker.m67265d(r7)
                r14.L$0 = r15
                r14.label = r4
                java.lang.Object r1 = r7.mo67281d(r2, r1, r14)
                if (r1 != r0) goto L47
                goto Lcf
            Lb7:
                ru.aliexpress.mobile.performance.Worker r15 = ru.aliexpress.mobile.performance.Worker.this
                ru.aliexpress.mobile.performance.Batch r15 = ru.aliexpress.mobile.performance.Worker.m67270i(r15)
                if (r15 == 0) goto Ld0
                ru.aliexpress.mobile.performance.Worker r1 = ru.aliexpress.mobile.performance.Worker.this
                ru.aliexpress.mobile.performance.Worker$b r1 = ru.aliexpress.mobile.performance.Worker.m67265d(r1)
                r14.L$0 = r6
                r14.label = r3
                java.lang.Object r15 = r1.mo67281d(r2, r15, r14)
                if (r15 != r0) goto Ld0
            Lcf:
                return r0
            Ld0:
                kotlin.Unit r15 = kotlin.Unit.INSTANCE
                return r15
            */
            throw new UnsupportedOperationException("Method not decompiled: ru.aliexpress.mobile.performance.Worker.C209791.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
            return ((C209791) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* renamed from: ru.aliexpress.mobile.performance.Worker$a */
    public static final class C20980a {
        public /* synthetic */ C20980a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C20980a() {
        }
    }

    /* renamed from: ru.aliexpress.mobile.performance.Worker$b */
    public interface InterfaceC20981b {
        /* renamed from: d */
        Object mo67281d(String str, Batch batch, Continuation continuation);

        /* renamed from: e */
        C20982a mo67282e();
    }

    public Worker(InterfaceC20981b delegate, InterfaceC18448n0 scope) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.f62292a = delegate;
        this.f62293b = scope;
        this.f62294c = TimeSource.Monotonic.INSTANCE;
        this.f62295d = LazyKt.lazy(new Function0() { // from class: ru.aliexpress.mobile.performance.k0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Worker.m67272k(this.f62327a);
            }
        });
        this.f62296e = AbstractC18212i.m58545b(0, null, null, 6, null);
        this.f62299h = new HashMap();
        this.f62300i = new HashMap();
        this.f62301j = new LinkedHashSet();
        this.f62297f = AbstractC18431j.m59116d(scope, null, null, new C209791(null), 3, null);
    }

    /* renamed from: k */
    public static final C20982a m67272k(Worker worker) {
        return worker.f62292a.mo67282e();
    }

    /* renamed from: l */
    public final void m67274l() {
        this.f62296e.mo58426f(Unit.INSTANCE);
    }

    /* renamed from: m */
    public final C20982a m67275m() {
        return (C20982a) this.f62295d.getValue();
    }

    /* renamed from: n */
    public final InterfaceC18512v1 m67276n(String name, String str, List labels, int i11) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(labels, "labels");
        return AbstractC18431j.m59116d(this.f62293b, null, null, new Worker$incrementCounter$1(name, str, labels, this, i11, null), 3, null);
    }

    /* renamed from: o */
    public final void m67277o(InterfaceC18478c interfaceC18478c, long j11, long j12, Function1 function1) {
        AbstractC18477b.m59300b(interfaceC18478c, Duration.m75684minusLRDsOJo(j12, TimeSource.Monotonic.ValueTimeMark.m75779minus6eNON_k(this.f62294c.m75768markNowz9LOYto(), j11)), function1);
    }

    /* renamed from: p */
    public final InterfaceC18512v1 m67278p(String name, String str, List labels, double d11, int i11) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(labels, "labels");
        return AbstractC18431j.m59116d(this.f62293b, null, null, new Worker$record$1(name, str, labels, this, d11, i11, null), 3, null);
    }

    /* renamed from: r */
    public final Batch m67279r() {
        ArrayList arrayList;
        ArrayList arrayList2;
        HashMap map = this.f62299h;
        HashMap map2 = this.f62300i;
        this.f62299h = new HashMap();
        this.f62300i = new HashMap();
        if (map.isEmpty()) {
            map = null;
        }
        if (map != null) {
            ArrayList arrayList3 = new ArrayList(map.size());
            for (Map.Entry entry : map.entrySet()) {
                C21000j c21000j = (C21000j) entry.getKey();
                C20998i c20998i = (C20998i) entry.getValue();
                arrayList3.add(new Histogram(c21000j.m67310b(), c21000j.m67311c(), AbstractC21010r.m67326a(c21000j.m67309a()), c20998i.m67306a(), c20998i.m67308c()));
            }
            arrayList = arrayList3;
        } else {
            arrayList = null;
        }
        if (map2.isEmpty()) {
            map2 = null;
        }
        if (map2 != null) {
            ArrayList arrayList4 = new ArrayList(map2.size());
            for (Map.Entry entry2 : map2.entrySet()) {
                C21000j c21000j2 = (C21000j) entry2.getKey();
                arrayList4.add(new Counter(c21000j2.m67310b(), c21000j2.m67311c(), AbstractC21010r.m67326a(c21000j2.m67309a()), ((C20992f) entry2.getValue()).m67298a()));
            }
            arrayList2 = arrayList4;
        } else {
            arrayList2 = null;
        }
        if (arrayList == null && arrayList2 == null) {
            return null;
        }
        return new Batch(m67275m().m67284b(), m67275m().m67283a(), m67275m().m67285c(), arrayList, arrayList2);
    }

    /* renamed from: s */
    public final void m67280s(String str, String str2, List list, Double d11, int i11) {
        Iterator it = this.f62301j.iterator();
        if (it.hasNext()) {
            AbstractC0272a.m854a(it.next());
            throw null;
        }
    }
}
