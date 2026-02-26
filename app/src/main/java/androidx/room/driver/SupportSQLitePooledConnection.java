package androidx.room.driver;

import androidx.room.InterfaceC2686l0;
import androidx.room.Transactor;
import androidx.room.coroutines.InterfaceC2662i;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p032b4.InterfaceC3283b;

/* loaded from: classes3.dex */
public final class SupportSQLitePooledConnection implements Transactor, InterfaceC2662i {

    /* renamed from: a */
    public final C2667a f9773a;

    /* renamed from: b */
    public Transactor.SQLiteTransactionType f9774b;

    /* renamed from: androidx.room.driver.SupportSQLitePooledConnection$a */
    public final class C2665a implements InterfaceC2686l0, InterfaceC2662i {
        public C2665a() {
        }

        @Override // androidx.room.coroutines.InterfaceC2662i
        /* renamed from: c */
        public InterfaceC3283b mo12796c() {
            return SupportSQLitePooledConnection.this.mo12796c();
        }

        @Override // androidx.room.InterfaceC2695q
        /* renamed from: d */
        public Object mo12797d(String str, Function1 function1, Continuation continuation) {
            return SupportSQLitePooledConnection.this.mo12797d(str, function1, continuation);
        }
    }

    /* renamed from: androidx.room.driver.SupportSQLitePooledConnection$b */
    public /* synthetic */ class C2666b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f9776a;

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
            f9776a = iArr;
        }
    }

    public SupportSQLitePooledConnection(C2667a delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f9773a = delegate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r6v0, types: [androidx.room.Transactor$SQLiteTransactionType, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r6v1, types: [c4.d] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r7v0, types: [kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r7v1, types: [androidx.room.driver.SupportSQLitePooledConnection] */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m12835f(androidx.room.Transactor.SQLiteTransactionType r6, kotlin.jvm.functions.Function2 r7, kotlin.coroutines.Continuation r8) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r8 instanceof androidx.room.driver.SupportSQLitePooledConnection$transaction$1
            if (r0 == 0) goto L13
            r0 = r8
            androidx.room.driver.SupportSQLitePooledConnection$transaction$1 r0 = (androidx.room.driver.SupportSQLitePooledConnection$transaction$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.room.driver.SupportSQLitePooledConnection$transaction$1 r0 = new androidx.room.driver.SupportSQLitePooledConnection$transaction$1
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L40
            if (r2 != r4) goto L38
            java.lang.Object r6 = r0.L$1
            c4.d r6 = (p050c4.InterfaceC3594d) r6
            java.lang.Object r7 = r0.L$0
            androidx.room.driver.SupportSQLitePooledConnection r7 = (androidx.room.driver.SupportSQLitePooledConnection) r7
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L32 androidx.room.coroutines.ConnectionPool.RollbackException -> L35
            goto L88
        L32:
            r8 = move-exception
            goto Lb2
        L35:
            r8 = move-exception
            goto La2
        L38:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L40:
            kotlin.ResultKt.throwOnFailure(r8)
            androidx.room.driver.a r8 = r5.f9773a
            c4.d r8 = r8.m12836a()
            boolean r2 = r8.mo12948H1()
            if (r2 != 0) goto L51
            r5.f9774b = r6
        L51:
            int[] r2 = androidx.room.driver.SupportSQLitePooledConnection.C2666b.f9776a
            int r6 = r6.ordinal()
            r6 = r2[r6]
            if (r6 == r4) goto L6f
            r2 = 2
            if (r6 == r2) goto L6b
            r2 = 3
            if (r6 != r2) goto L65
            r8.mo12966v()
            goto L72
        L65:
            kotlin.NoWhenBranchMatchedException r6 = new kotlin.NoWhenBranchMatchedException
            r6.<init>()
            throw r6
        L6b:
            r8.mo12956a0()
            goto L72
        L6f:
            r8.mo12957b1()
        L72:
            androidx.room.driver.SupportSQLitePooledConnection$a r6 = new androidx.room.driver.SupportSQLitePooledConnection$a     // Catch: java.lang.Throwable -> L97 androidx.room.coroutines.ConnectionPool.RollbackException -> L9d
            r6.<init>()     // Catch: java.lang.Throwable -> L97 androidx.room.coroutines.ConnectionPool.RollbackException -> L9d
            r0.L$0 = r5     // Catch: java.lang.Throwable -> L97 androidx.room.coroutines.ConnectionPool.RollbackException -> L9d
            r0.L$1 = r8     // Catch: java.lang.Throwable -> L97 androidx.room.coroutines.ConnectionPool.RollbackException -> L9d
            r0.label = r4     // Catch: java.lang.Throwable -> L97 androidx.room.coroutines.ConnectionPool.RollbackException -> L9d
            java.lang.Object r6 = r7.invoke(r6, r0)     // Catch: java.lang.Throwable -> L97 androidx.room.coroutines.ConnectionPool.RollbackException -> L9d
            if (r6 != r1) goto L84
            return r1
        L84:
            r7 = r8
            r8 = r6
            r6 = r7
            r7 = r5
        L88:
            r6.mo12954Y()     // Catch: java.lang.Throwable -> L32 androidx.room.coroutines.ConnectionPool.RollbackException -> L35
            r6.mo12962k0()
            boolean r6 = r6.mo12948H1()
            if (r6 != 0) goto L96
            r7.f9774b = r3
        L96:
            return r8
        L97:
            r6 = move-exception
            r7 = r8
            r8 = r6
            r6 = r7
            r7 = r5
            goto Lb2
        L9d:
            r6 = move-exception
            r7 = r8
            r8 = r6
            r6 = r7
            r7 = r5
        La2:
            java.lang.Object r8 = r8.getResult()     // Catch: java.lang.Throwable -> L32
            r6.mo12962k0()
            boolean r6 = r6.mo12948H1()
            if (r6 != 0) goto Lb1
            r7.f9774b = r3
        Lb1:
            return r8
        Lb2:
            r6.mo12962k0()
            boolean r6 = r6.mo12948H1()
            if (r6 != 0) goto Lbd
            r7.f9774b = r3
        Lbd:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.driver.SupportSQLitePooledConnection.m12835f(androidx.room.Transactor$SQLiteTransactionType, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // androidx.room.Transactor
    /* renamed from: a */
    public Object mo12692a(Transactor.SQLiteTransactionType sQLiteTransactionType, Function2 function2, Continuation continuation) {
        return m12835f(sQLiteTransactionType, function2, continuation);
    }

    @Override // androidx.room.Transactor
    /* renamed from: b */
    public Object mo12693b(Continuation continuation) {
        return Boxing.boxBoolean(this.f9773a.m12836a().mo12948H1());
    }

    @Override // androidx.room.coroutines.InterfaceC2662i
    /* renamed from: c */
    public InterfaceC3283b mo12796c() {
        return this.f9773a;
    }

    @Override // androidx.room.InterfaceC2695q
    /* renamed from: d */
    public Object mo12797d(String str, Function1 function1, Continuation continuation) throws Exception {
        AbstractC2670d abstractC2670dMo12822b2 = this.f9773a.mo12822b2(str);
        try {
            Object objInvoke = function1.invoke(abstractC2670dMo12822b2);
            AutoCloseableKt.closeFinally(abstractC2670dMo12822b2, null);
            return objInvoke;
        } finally {
        }
    }
}
