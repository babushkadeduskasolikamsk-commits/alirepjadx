package androidx.room.coroutines;

import android.database.SQLException;
import androidx.room.InterfaceC2686l0;
import androidx.room.Transactor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.KotlinNothingValueException;
import kotlin.collections.ArrayDeque;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p032b4.AbstractC3282a;
import p032b4.AbstractC3285d;
import p032b4.InterfaceC3283b;
import p032b4.InterfaceC3286e;
import p803z3.AbstractC23318d;

/* loaded from: classes3.dex */
public final class PooledConnectionImpl implements Transactor, InterfaceC2662i {

    /* renamed from: a */
    public final C2661h f9725a;

    /* renamed from: b */
    public final boolean f9726b;

    /* renamed from: c */
    public final ArrayDeque f9727c;

    /* renamed from: d */
    public final AtomicBoolean f9728d;

    public final class TransactionImpl implements InterfaceC2686l0, InterfaceC2662i {
        public TransactionImpl() {
        }

        @Override // androidx.room.coroutines.InterfaceC2662i
        /* renamed from: c */
        public InterfaceC3283b mo12796c() {
            return PooledConnectionImpl.this.mo12796c();
        }

        @Override // androidx.room.InterfaceC2695q
        /* renamed from: d */
        public Object mo12797d(String str, Function1 function1, Continuation continuation) {
            return PooledConnectionImpl.this.mo12797d(str, function1, continuation);
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /* renamed from: e */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Object m12804e(java.lang.Object r8, kotlin.coroutines.Continuation r9) throws androidx.room.coroutines.ConnectionPool.RollbackException {
            /*
                r7 = this;
                boolean r0 = r9 instanceof androidx.room.coroutines.PooledConnectionImpl$TransactionImpl$rollback$1
                if (r0 == 0) goto L13
                r0 = r9
                androidx.room.coroutines.PooledConnectionImpl$TransactionImpl$rollback$1 r0 = (androidx.room.coroutines.PooledConnectionImpl$TransactionImpl$rollback$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                androidx.room.coroutines.PooledConnectionImpl$TransactionImpl$rollback$1 r0 = new androidx.room.coroutines.PooledConnectionImpl$TransactionImpl$rollback$1
                r0.<init>(r7, r9)
            L18:
                java.lang.Object r9 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 1
                r4 = 0
                if (r2 == 0) goto L3c
                if (r2 == r3) goto L2e
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L2e:
                java.lang.Object r8 = r0.L$2
                kotlinx.coroutines.sync.a r8 = (kotlinx.coroutines.sync.InterfaceC18492a) r8
                java.lang.Object r1 = r0.L$1
                androidx.room.coroutines.PooledConnectionImpl r1 = (androidx.room.coroutines.PooledConnectionImpl) r1
                java.lang.Object r0 = r0.L$0
                kotlin.ResultKt.throwOnFailure(r9)
                goto L7d
            L3c:
                kotlin.ResultKt.throwOnFailure(r9)
                androidx.room.coroutines.PooledConnectionImpl r9 = androidx.room.coroutines.PooledConnectionImpl.this
                boolean r2 = androidx.room.coroutines.PooledConnectionImpl.m12793h(r9)
                r5 = 21
                if (r2 != 0) goto Lad
                kotlin.coroutines.CoroutineContext r2 = r0.getContext()
                androidx.room.coroutines.b$a r6 = androidx.room.coroutines.C2655b.f9736b
                kotlin.coroutines.CoroutineContext$Element r2 = r2.get(r6)
                androidx.room.coroutines.b r2 = (androidx.room.coroutines.C2655b) r2
                if (r2 == 0) goto La2
                androidx.room.coroutines.PooledConnectionImpl r2 = r2.m12817c()
                if (r2 != r9) goto La2
                kotlin.collections.ArrayDeque r2 = androidx.room.coroutines.PooledConnectionImpl.m12792g(r9)
                boolean r2 = r2.isEmpty()
                if (r2 != 0) goto L9a
                androidx.room.coroutines.h r2 = r9.m12800l()
                r0.L$0 = r8
                r0.L$1 = r9
                r0.L$2 = r2
                r0.label = r3
                java.lang.Object r0 = r2.mo12825g(r4, r0)
                if (r0 != r1) goto L7a
                return r1
            L7a:
                r0 = r8
                r1 = r9
                r8 = r2
            L7d:
                kotlin.collections.ArrayDeque r9 = androidx.room.coroutines.PooledConnectionImpl.m12792g(r1)     // Catch: java.lang.Throwable -> L95
                java.lang.Object r9 = r9.last()     // Catch: java.lang.Throwable -> L95
                androidx.room.coroutines.PooledConnectionImpl$b r9 = (androidx.room.coroutines.PooledConnectionImpl.C2651b) r9     // Catch: java.lang.Throwable -> L95
                r9.m12813c(r3)     // Catch: java.lang.Throwable -> L95
                kotlin.Unit r9 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L95
                r8.mo12826h(r4)
                androidx.room.coroutines.ConnectionPool$RollbackException r8 = new androidx.room.coroutines.ConnectionPool$RollbackException
                r8.<init>(r0)
                throw r8
            L95:
                r9 = move-exception
                r8.mo12826h(r4)
                throw r9
            L9a:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "Not in a transaction"
                r8.<init>(r9)
                throw r8
            La2:
                java.lang.String r8 = "Attempted to use connection on a different coroutine"
                p032b4.AbstractC3282a.m14927b(r5, r8)
                kotlin.KotlinNothingValueException r8 = new kotlin.KotlinNothingValueException
                r8.<init>()
                throw r8
            Lad:
                java.lang.String r8 = "Connection is recycled"
                p032b4.AbstractC3282a.m14927b(r5, r8)
                kotlin.KotlinNothingValueException r8 = new kotlin.KotlinNothingValueException
                r8.<init>()
                throw r8
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.room.coroutines.PooledConnectionImpl.TransactionImpl.m12804e(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* renamed from: androidx.room.coroutines.PooledConnectionImpl$a */
    public final class C2650a implements InterfaceC3286e {

        /* renamed from: a */
        public final InterfaceC3286e f9730a;

        /* renamed from: b */
        public final long f9731b;

        /* renamed from: c */
        public final /* synthetic */ PooledConnectionImpl f9732c;

        public C2650a(PooledConnectionImpl pooledConnectionImpl, InterfaceC3286e delegate) {
            Intrinsics.checkNotNullParameter(delegate, "delegate");
            this.f9732c = pooledConnectionImpl;
            this.f9730a = delegate;
            this.f9731b = AbstractC23318d.m73777b();
        }

        @Override // p032b4.InterfaceC3286e
        /* renamed from: T */
        public void mo12805T(int i11, String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            if (this.f9732c.m12802n()) {
                AbstractC3282a.m14927b(21, "Statement is recycled");
                throw new KotlinNothingValueException();
            }
            if (this.f9731b == AbstractC23318d.m73777b()) {
                this.f9730a.mo12805T(i11, value);
            } else {
                AbstractC3282a.m14927b(21, "Attempted to use statement on a different thread");
                throw new KotlinNothingValueException();
            }
        }

        @Override // p032b4.InterfaceC3286e
        /* renamed from: X1 */
        public boolean mo12806X1() {
            if (this.f9732c.m12802n()) {
                AbstractC3282a.m14927b(21, "Statement is recycled");
                throw new KotlinNothingValueException();
            }
            if (this.f9731b == AbstractC23318d.m73777b()) {
                return this.f9730a.mo12806X1();
            }
            AbstractC3282a.m14927b(21, "Attempted to use statement on a different thread");
            throw new KotlinNothingValueException();
        }

        @Override // p032b4.InterfaceC3286e, java.lang.AutoCloseable
        public void close() {
            if (this.f9732c.m12802n()) {
                AbstractC3282a.m14927b(21, "Statement is recycled");
                throw new KotlinNothingValueException();
            }
            if (this.f9731b == AbstractC23318d.m73777b()) {
                this.f9730a.close();
            } else {
                AbstractC3282a.m14927b(21, "Attempted to use statement on a different thread");
                throw new KotlinNothingValueException();
            }
        }

        @Override // p032b4.InterfaceC3286e
        /* renamed from: d */
        public void mo12807d(int i11, long j11) {
            if (this.f9732c.m12802n()) {
                AbstractC3282a.m14927b(21, "Statement is recycled");
                throw new KotlinNothingValueException();
            }
            if (this.f9731b == AbstractC23318d.m73777b()) {
                this.f9730a.mo12807d(i11, j11);
            } else {
                AbstractC3282a.m14927b(21, "Attempted to use statement on a different thread");
                throw new KotlinNothingValueException();
            }
        }

        @Override // p032b4.InterfaceC3286e
        /* renamed from: e1 */
        public /* synthetic */ boolean mo12808e1(int i11) {
            return AbstractC3285d.m14928a(this, i11);
        }

        @Override // p032b4.InterfaceC3286e
        public int getColumnCount() {
            if (this.f9732c.m12802n()) {
                AbstractC3282a.m14927b(21, "Statement is recycled");
                throw new KotlinNothingValueException();
            }
            if (this.f9731b == AbstractC23318d.m73777b()) {
                return this.f9730a.getColumnCount();
            }
            AbstractC3282a.m14927b(21, "Attempted to use statement on a different thread");
            throw new KotlinNothingValueException();
        }

        @Override // p032b4.InterfaceC3286e
        public String getColumnName(int i11) {
            if (this.f9732c.m12802n()) {
                AbstractC3282a.m14927b(21, "Statement is recycled");
                throw new KotlinNothingValueException();
            }
            if (this.f9731b == AbstractC23318d.m73777b()) {
                return this.f9730a.getColumnName(i11);
            }
            AbstractC3282a.m14927b(21, "Attempted to use statement on a different thread");
            throw new KotlinNothingValueException();
        }

        @Override // p032b4.InterfaceC3286e
        public long getLong(int i11) {
            if (this.f9732c.m12802n()) {
                AbstractC3282a.m14927b(21, "Statement is recycled");
                throw new KotlinNothingValueException();
            }
            if (this.f9731b == AbstractC23318d.m73777b()) {
                return this.f9730a.getLong(i11);
            }
            AbstractC3282a.m14927b(21, "Attempted to use statement on a different thread");
            throw new KotlinNothingValueException();
        }

        @Override // p032b4.InterfaceC3286e
        public boolean isNull(int i11) {
            if (this.f9732c.m12802n()) {
                AbstractC3282a.m14927b(21, "Statement is recycled");
                throw new KotlinNothingValueException();
            }
            if (this.f9731b == AbstractC23318d.m73777b()) {
                return this.f9730a.isNull(i11);
            }
            AbstractC3282a.m14927b(21, "Attempted to use statement on a different thread");
            throw new KotlinNothingValueException();
        }

        @Override // p032b4.InterfaceC3286e
        public void reset() {
            if (this.f9732c.m12802n()) {
                AbstractC3282a.m14927b(21, "Statement is recycled");
                throw new KotlinNothingValueException();
            }
            if (this.f9731b == AbstractC23318d.m73777b()) {
                this.f9730a.reset();
            } else {
                AbstractC3282a.m14927b(21, "Attempted to use statement on a different thread");
                throw new KotlinNothingValueException();
            }
        }

        @Override // p032b4.InterfaceC3286e
        /* renamed from: u */
        public void mo12809u(int i11) {
            if (this.f9732c.m12802n()) {
                AbstractC3282a.m14927b(21, "Statement is recycled");
                throw new KotlinNothingValueException();
            }
            if (this.f9731b == AbstractC23318d.m73777b()) {
                this.f9730a.mo12809u(i11);
            } else {
                AbstractC3282a.m14927b(21, "Attempted to use statement on a different thread");
                throw new KotlinNothingValueException();
            }
        }

        @Override // p032b4.InterfaceC3286e
        /* renamed from: y1 */
        public String mo12810y1(int i11) {
            if (this.f9732c.m12802n()) {
                AbstractC3282a.m14927b(21, "Statement is recycled");
                throw new KotlinNothingValueException();
            }
            if (this.f9731b == AbstractC23318d.m73777b()) {
                return this.f9730a.mo12810y1(i11);
            }
            AbstractC3282a.m14927b(21, "Attempted to use statement on a different thread");
            throw new KotlinNothingValueException();
        }
    }

    /* renamed from: androidx.room.coroutines.PooledConnectionImpl$b */
    public static final class C2651b {

        /* renamed from: a */
        public final int f9733a;

        /* renamed from: b */
        public boolean f9734b;

        public C2651b(int i11, boolean z11) {
            this.f9733a = i11;
            this.f9734b = z11;
        }

        /* renamed from: a */
        public final int m12811a() {
            return this.f9733a;
        }

        /* renamed from: b */
        public final boolean m12812b() {
            return this.f9734b;
        }

        /* renamed from: c */
        public final void m12813c(boolean z11) {
            this.f9734b = z11;
        }
    }

    /* renamed from: androidx.room.coroutines.PooledConnectionImpl$c */
    public /* synthetic */ class C2652c {

        /* renamed from: a */
        public static final /* synthetic */ int[] f9735a;

        static {
            int[] iArr = new int[Transactor.SQLiteTransactionType.values().length];
            try {
                iArr[Transactor.SQLiteTransactionType.DEFERRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Transactor.SQLiteTransactionType.IMMEDIATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Transactor.SQLiteTransactionType.EXCLUSIVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f9735a = iArr;
        }
    }

    public PooledConnectionImpl(C2661h delegate, boolean z11) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f9725a = delegate;
        this.f9726b = z11;
        this.f9727c = new ArrayDeque();
        this.f9728d = new AtomicBoolean(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(10:0|2|(2:4|(1:6)(1:7))(0)|8|(1:(1:(1:(2:22|23)(1:(2:15|16)(4:17|78|18|68)))(6:24|80|25|(1:42)|43|(1:63)(1:46)))(1:29))(5:30|(1:32)|33|(1:36)|63)|76|37|(4:40|(0)|43|(0))|63|(2:(1:71)|(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00a4, code lost:
    
        r13 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00a5, code lost:
    
        r13 = r12;
        r12 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00ac, code lost:
    
        r12 = r12.getResult();
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00b2, code lost:
    
        r0.L$0 = r12;
        r0.L$1 = null;
        r0.label = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00bc, code lost:
    
        if (r13.m12799k(false, r0) == r1) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00bf, code lost:
    
        return r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00c2, code lost:
    
        throw r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00c3, code lost:
    
        r14 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00c4, code lost:
    
        r9 = r12;
        r12 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00c6, code lost:
    
        r0.L$0 = r9;
        r0.L$1 = r12;
        r0.label = 5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00d0, code lost:
    
        if (r13.m12799k(false, r0) != r1) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00d3, code lost:
    
        r14 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00d4, code lost:
    
        r13 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00d7, code lost:
    
        kotlin.ExceptionsKt.addSuppressed(r13, r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00db, code lost:
    
        throw r14;
     */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ac A[Catch: all -> 0x00c0, TRY_LEAVE, TryCatch #1 {all -> 0x00c0, blocks: (B:49:0x00a8, B:51:0x00ac), top: B:72:0x00a8 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00d2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00c2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m12795p(androidx.room.Transactor.SQLiteTransactionType r12, kotlin.jvm.functions.Function2 r13, kotlin.coroutines.Continuation r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 220
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.coroutines.PooledConnectionImpl.m12795p(androidx.room.Transactor$SQLiteTransactionType, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // androidx.room.Transactor
    /* renamed from: a */
    public Object mo12692a(Transactor.SQLiteTransactionType sQLiteTransactionType, Function2 function2, Continuation continuation) {
        if (m12802n()) {
            AbstractC3282a.m14927b(21, "Connection is recycled");
            throw new KotlinNothingValueException();
        }
        C2655b c2655b = (C2655b) continuation.getContext().get(C2655b.f9736b);
        if (c2655b != null && c2655b.m12817c() == this) {
            return m12795p(sQLiteTransactionType, function2, continuation);
        }
        AbstractC3282a.m14927b(21, "Attempted to use connection on a different coroutine");
        throw new KotlinNothingValueException();
    }

    @Override // androidx.room.Transactor
    /* renamed from: b */
    public Object mo12693b(Continuation continuation) {
        if (m12802n()) {
            AbstractC3282a.m14927b(21, "Connection is recycled");
            throw new KotlinNothingValueException();
        }
        C2655b c2655b = (C2655b) continuation.getContext().get(C2655b.f9736b);
        if (c2655b != null && c2655b.m12817c() == this) {
            return Boxing.boxBoolean(!this.f9727c.isEmpty());
        }
        AbstractC3282a.m14927b(21, "Attempted to use connection on a different coroutine");
        throw new KotlinNothingValueException();
    }

    @Override // androidx.room.coroutines.InterfaceC2662i
    /* renamed from: c */
    public InterfaceC3283b mo12796c() {
        return this.f9725a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r7v12, types: [kotlinx.coroutines.sync.a] */
    @Override // androidx.room.InterfaceC2695q
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo12797d(java.lang.String r7, kotlin.jvm.functions.Function1 r8, kotlin.coroutines.Continuation r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof androidx.room.coroutines.PooledConnectionImpl$usePrepared$1
            if (r0 == 0) goto L13
            r0 = r9
            androidx.room.coroutines.PooledConnectionImpl$usePrepared$1 r0 = (androidx.room.coroutines.PooledConnectionImpl$usePrepared$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.room.coroutines.PooledConnectionImpl$usePrepared$1 r0 = new androidx.room.coroutines.PooledConnectionImpl$usePrepared$1
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L44
            if (r2 != r3) goto L3c
            java.lang.Object r7 = r0.L$3
            kotlinx.coroutines.sync.a r7 = (kotlinx.coroutines.sync.InterfaceC18492a) r7
            java.lang.Object r8 = r0.L$2
            kotlin.jvm.functions.Function1 r8 = (kotlin.jvm.functions.Function1) r8
            java.lang.Object r1 = r0.L$1
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.L$0
            androidx.room.coroutines.PooledConnectionImpl r0 = (androidx.room.coroutines.PooledConnectionImpl) r0
            kotlin.ResultKt.throwOnFailure(r9)
            r9 = r7
            r7 = r1
            goto L77
        L3c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L44:
            kotlin.ResultKt.throwOnFailure(r9)
            boolean r9 = m12793h(r6)
            r2 = 21
            if (r9 != 0) goto La5
            kotlin.coroutines.CoroutineContext r9 = r0.getContext()
            androidx.room.coroutines.b$a r5 = androidx.room.coroutines.C2655b.f9736b
            kotlin.coroutines.CoroutineContext$Element r9 = r9.get(r5)
            androidx.room.coroutines.b r9 = (androidx.room.coroutines.C2655b) r9
            if (r9 == 0) goto L9a
            androidx.room.coroutines.PooledConnectionImpl r9 = r9.m12817c()
            if (r9 != r6) goto L9a
            androidx.room.coroutines.h r9 = r6.f9725a
            r0.L$0 = r6
            r0.L$1 = r7
            r0.L$2 = r8
            r0.L$3 = r9
            r0.label = r3
            java.lang.Object r0 = r9.mo12825g(r4, r0)
            if (r0 != r1) goto L76
            return r1
        L76:
            r0 = r6
        L77:
            androidx.room.coroutines.PooledConnectionImpl$a r1 = new androidx.room.coroutines.PooledConnectionImpl$a     // Catch: java.lang.Throwable -> L8d
            androidx.room.coroutines.h r2 = r0.f9725a     // Catch: java.lang.Throwable -> L8d
            b4.e r7 = r2.mo12822b2(r7)     // Catch: java.lang.Throwable -> L8d
            r1.<init>(r0, r7)     // Catch: java.lang.Throwable -> L8d
            java.lang.Object r7 = r8.invoke(r1)     // Catch: java.lang.Throwable -> L8f
            kotlin.jdk7.AutoCloseableKt.closeFinally(r1, r4)     // Catch: java.lang.Throwable -> L8d
            r9.mo12826h(r4)
            return r7
        L8d:
            r7 = move-exception
            goto L96
        L8f:
            r7 = move-exception
            throw r7     // Catch: java.lang.Throwable -> L91
        L91:
            r8 = move-exception
            kotlin.jdk7.AutoCloseableKt.closeFinally(r1, r7)     // Catch: java.lang.Throwable -> L8d
            throw r8     // Catch: java.lang.Throwable -> L8d
        L96:
            r9.mo12826h(r4)
            throw r7
        L9a:
            java.lang.String r7 = "Attempted to use connection on a different coroutine"
            p032b4.AbstractC3282a.m14927b(r2, r7)
            kotlin.KotlinNothingValueException r7 = new kotlin.KotlinNothingValueException
            r7.<init>()
            throw r7
        La5:
            java.lang.String r7 = "Connection is recycled"
            p032b4.AbstractC3282a.m14927b(r2, r7)
            kotlin.KotlinNothingValueException r7 = new kotlin.KotlinNothingValueException
            r7.<init>()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.coroutines.PooledConnectionImpl.mo12797d(java.lang.String, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r6v14, types: [kotlinx.coroutines.sync.a] */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m12798j(androidx.room.Transactor.SQLiteTransactionType r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof androidx.room.coroutines.PooledConnectionImpl$beginTransaction$1
            if (r0 == 0) goto L13
            r0 = r7
            androidx.room.coroutines.PooledConnectionImpl$beginTransaction$1 r0 = (androidx.room.coroutines.PooledConnectionImpl$beginTransaction$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.room.coroutines.PooledConnectionImpl$beginTransaction$1 r0 = new androidx.room.coroutines.PooledConnectionImpl$beginTransaction$1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L40
            if (r2 != r3) goto L38
            java.lang.Object r6 = r0.L$2
            kotlinx.coroutines.sync.a r6 = (kotlinx.coroutines.sync.InterfaceC18492a) r6
            java.lang.Object r1 = r0.L$1
            androidx.room.Transactor$SQLiteTransactionType r1 = (androidx.room.Transactor.SQLiteTransactionType) r1
            java.lang.Object r0 = r0.L$0
            androidx.room.coroutines.PooledConnectionImpl r0 = (androidx.room.coroutines.PooledConnectionImpl) r0
            kotlin.ResultKt.throwOnFailure(r7)
            r7 = r6
            r6 = r1
            goto L55
        L38:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L40:
            kotlin.ResultKt.throwOnFailure(r7)
            androidx.room.coroutines.h r7 = r5.f9725a
            r0.L$0 = r5
            r0.L$1 = r6
            r0.L$2 = r7
            r0.label = r3
            java.lang.Object r0 = r7.mo12825g(r4, r0)
            if (r0 != r1) goto L54
            return r1
        L54:
            r0 = r5
        L55:
            kotlin.collections.ArrayDeque r1 = r0.f9727c     // Catch: java.lang.Throwable -> L7b
            int r1 = r1.size()     // Catch: java.lang.Throwable -> L7b
            kotlin.collections.ArrayDeque r2 = r0.f9727c     // Catch: java.lang.Throwable -> L7b
            boolean r2 = r2.isEmpty()     // Catch: java.lang.Throwable -> L7b
            if (r2 == 0) goto L93
            int[] r2 = androidx.room.coroutines.PooledConnectionImpl.C2652c.f9735a     // Catch: java.lang.Throwable -> L7b
            int r6 = r6.ordinal()     // Catch: java.lang.Throwable -> L7b
            r6 = r2[r6]     // Catch: java.lang.Throwable -> L7b
            if (r6 == r3) goto L8b
            r2 = 2
            if (r6 == r2) goto L83
            r2 = 3
            if (r6 != r2) goto L7d
            androidx.room.coroutines.h r6 = r0.f9725a     // Catch: java.lang.Throwable -> L7b
            java.lang.String r2 = "BEGIN EXCLUSIVE TRANSACTION"
            p032b4.AbstractC3282a.m14926a(r6, r2)     // Catch: java.lang.Throwable -> L7b
            goto Lae
        L7b:
            r6 = move-exception
            goto Lbf
        L7d:
            kotlin.NoWhenBranchMatchedException r6 = new kotlin.NoWhenBranchMatchedException     // Catch: java.lang.Throwable -> L7b
            r6.<init>()     // Catch: java.lang.Throwable -> L7b
            throw r6     // Catch: java.lang.Throwable -> L7b
        L83:
            androidx.room.coroutines.h r6 = r0.f9725a     // Catch: java.lang.Throwable -> L7b
            java.lang.String r2 = "BEGIN IMMEDIATE TRANSACTION"
            p032b4.AbstractC3282a.m14926a(r6, r2)     // Catch: java.lang.Throwable -> L7b
            goto Lae
        L8b:
            androidx.room.coroutines.h r6 = r0.f9725a     // Catch: java.lang.Throwable -> L7b
            java.lang.String r2 = "BEGIN DEFERRED TRANSACTION"
            p032b4.AbstractC3282a.m14926a(r6, r2)     // Catch: java.lang.Throwable -> L7b
            goto Lae
        L93:
            androidx.room.coroutines.h r6 = r0.f9725a     // Catch: java.lang.Throwable -> L7b
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L7b
            r2.<init>()     // Catch: java.lang.Throwable -> L7b
            java.lang.String r3 = "SAVEPOINT '"
            r2.append(r3)     // Catch: java.lang.Throwable -> L7b
            r2.append(r1)     // Catch: java.lang.Throwable -> L7b
            r3 = 39
            r2.append(r3)     // Catch: java.lang.Throwable -> L7b
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L7b
            p032b4.AbstractC3282a.m14926a(r6, r2)     // Catch: java.lang.Throwable -> L7b
        Lae:
            kotlin.collections.ArrayDeque r6 = r0.f9727c     // Catch: java.lang.Throwable -> L7b
            androidx.room.coroutines.PooledConnectionImpl$b r0 = new androidx.room.coroutines.PooledConnectionImpl$b     // Catch: java.lang.Throwable -> L7b
            r2 = 0
            r0.<init>(r1, r2)     // Catch: java.lang.Throwable -> L7b
            r6.addLast(r0)     // Catch: java.lang.Throwable -> L7b
            kotlin.Unit r6 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L7b
            r7.mo12826h(r4)
            return r6
        Lbf:
            r7.mo12826h(r4)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.coroutines.PooledConnectionImpl.m12798j(androidx.room.Transactor$SQLiteTransactionType, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m12799k(boolean r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof androidx.room.coroutines.PooledConnectionImpl$endTransaction$1
            if (r0 == 0) goto L13
            r0 = r7
            androidx.room.coroutines.PooledConnectionImpl$endTransaction$1 r0 = (androidx.room.coroutines.PooledConnectionImpl$endTransaction$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.room.coroutines.PooledConnectionImpl$endTransaction$1 r0 = new androidx.room.coroutines.PooledConnectionImpl$endTransaction$1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L34
            boolean r6 = r0.Z$0
            java.lang.Object r1 = r0.L$1
            kotlinx.coroutines.sync.a r1 = (kotlinx.coroutines.sync.InterfaceC18492a) r1
            java.lang.Object r0 = r0.L$0
            androidx.room.coroutines.PooledConnectionImpl r0 = (androidx.room.coroutines.PooledConnectionImpl) r0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L52
        L34:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3c:
            kotlin.ResultKt.throwOnFailure(r7)
            androidx.room.coroutines.h r7 = r5.f9725a
            r0.L$0 = r5
            r0.L$1 = r7
            r0.Z$0 = r6
            r0.label = r3
            java.lang.Object r0 = r7.mo12825g(r4, r0)
            if (r0 != r1) goto L50
            return r1
        L50:
            r0 = r5
            r1 = r7
        L52:
            kotlin.collections.ArrayDeque r7 = r0.f9727c     // Catch: java.lang.Throwable -> L7c
            boolean r7 = r7.isEmpty()     // Catch: java.lang.Throwable -> L7c
            if (r7 != 0) goto Lcf
            kotlin.collections.ArrayDeque r7 = r0.f9727c     // Catch: java.lang.Throwable -> L7c
            java.lang.Object r7 = kotlin.collections.CollectionsKt.removeLast(r7)     // Catch: java.lang.Throwable -> L7c
            androidx.room.coroutines.PooledConnectionImpl$b r7 = (androidx.room.coroutines.PooledConnectionImpl.C2651b) r7     // Catch: java.lang.Throwable -> L7c
            r2 = 39
            if (r6 == 0) goto L9c
            boolean r6 = r7.m12812b()     // Catch: java.lang.Throwable -> L7c
            if (r6 != 0) goto L9c
            kotlin.collections.ArrayDeque r6 = r0.f9727c     // Catch: java.lang.Throwable -> L7c
            boolean r6 = r6.isEmpty()     // Catch: java.lang.Throwable -> L7c
            if (r6 == 0) goto L7e
            androidx.room.coroutines.h r6 = r0.f9725a     // Catch: java.lang.Throwable -> L7c
            java.lang.String r7 = "END TRANSACTION"
            p032b4.AbstractC3282a.m14926a(r6, r7)     // Catch: java.lang.Throwable -> L7c
            goto Lc9
        L7c:
            r6 = move-exception
            goto Ld7
        L7e:
            androidx.room.coroutines.h r6 = r0.f9725a     // Catch: java.lang.Throwable -> L7c
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L7c
            r0.<init>()     // Catch: java.lang.Throwable -> L7c
            java.lang.String r3 = "RELEASE SAVEPOINT '"
            r0.append(r3)     // Catch: java.lang.Throwable -> L7c
            int r7 = r7.m12811a()     // Catch: java.lang.Throwable -> L7c
            r0.append(r7)     // Catch: java.lang.Throwable -> L7c
            r0.append(r2)     // Catch: java.lang.Throwable -> L7c
            java.lang.String r7 = r0.toString()     // Catch: java.lang.Throwable -> L7c
            p032b4.AbstractC3282a.m14926a(r6, r7)     // Catch: java.lang.Throwable -> L7c
            goto Lc9
        L9c:
            kotlin.collections.ArrayDeque r6 = r0.f9727c     // Catch: java.lang.Throwable -> L7c
            boolean r6 = r6.isEmpty()     // Catch: java.lang.Throwable -> L7c
            if (r6 == 0) goto Lac
            androidx.room.coroutines.h r6 = r0.f9725a     // Catch: java.lang.Throwable -> L7c
            java.lang.String r7 = "ROLLBACK TRANSACTION"
            p032b4.AbstractC3282a.m14926a(r6, r7)     // Catch: java.lang.Throwable -> L7c
            goto Lc9
        Lac:
            androidx.room.coroutines.h r6 = r0.f9725a     // Catch: java.lang.Throwable -> L7c
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L7c
            r0.<init>()     // Catch: java.lang.Throwable -> L7c
            java.lang.String r3 = "ROLLBACK TRANSACTION TO SAVEPOINT '"
            r0.append(r3)     // Catch: java.lang.Throwable -> L7c
            int r7 = r7.m12811a()     // Catch: java.lang.Throwable -> L7c
            r0.append(r7)     // Catch: java.lang.Throwable -> L7c
            r0.append(r2)     // Catch: java.lang.Throwable -> L7c
            java.lang.String r7 = r0.toString()     // Catch: java.lang.Throwable -> L7c
            p032b4.AbstractC3282a.m14926a(r6, r7)     // Catch: java.lang.Throwable -> L7c
        Lc9:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L7c
            r1.mo12826h(r4)
            return r6
        Lcf:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L7c
            java.lang.String r7 = "Not in a transaction"
            r6.<init>(r7)     // Catch: java.lang.Throwable -> L7c
            throw r6     // Catch: java.lang.Throwable -> L7c
        Ld7:
            r1.mo12826h(r4)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.coroutines.PooledConnectionImpl.m12799k(boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: l */
    public final C2661h m12800l() {
        return this.f9725a;
    }

    /* renamed from: m */
    public final boolean m12801m() {
        return this.f9726b;
    }

    /* renamed from: n */
    public final boolean m12802n() {
        return this.f9728d.get();
    }

    /* renamed from: o */
    public final void m12803o() throws Exception {
        if (this.f9728d.compareAndSet(false, true)) {
            try {
                AbstractC3282a.m14926a(this.f9725a, "ROLLBACK TRANSACTION");
            } catch (SQLException unused) {
            }
        }
    }
}
