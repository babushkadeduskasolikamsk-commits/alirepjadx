package androidx.sqlite.p023db.framework;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;
import android.database.sqlite.SQLiteStatement;
import android.database.sqlite.SQLiteTransactionListener;
import android.os.CancellationSignal;
import android.text.TextUtils;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p050c4.C3591a;
import p050c4.InterfaceC3594d;
import p050c4.InterfaceC3597g;
import p050c4.InterfaceC3598h;

/* renamed from: androidx.sqlite.db.framework.f */
/* loaded from: classes.dex */
public final class C2798f implements InterfaceC3594d {

    /* renamed from: b */
    public static final a f10028b = new a(null);

    /* renamed from: c */
    public static final String[] f10029c = {"", " OR ROLLBACK ", " OR ABORT ", " OR FAIL ", " OR IGNORE ", " OR REPLACE "};

    /* renamed from: d */
    public static final String[] f10030d = new String[0];

    /* renamed from: e */
    public static final Lazy f10031e;

    /* renamed from: f */
    public static final Lazy f10032f;

    /* renamed from: a */
    public final SQLiteDatabase f10033a;

    /* renamed from: androidx.sqlite.db.framework.f$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: c */
        public final Method m13178c() {
            return (Method) C2798f.f10032f.getValue();
        }

        /* renamed from: d */
        public final Method m13179d() {
            return (Method) C2798f.f10031e.getValue();
        }

        public a() {
        }
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        f10031e = LazyKt.lazy(lazyThreadSafetyMode, new Function0() { // from class: androidx.sqlite.db.framework.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C2798f.m13171m();
            }
        });
        f10032f = LazyKt.lazy(lazyThreadSafetyMode, new Function0() { // from class: androidx.sqlite.db.framework.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C2798f.m13170j();
            }
        });
    }

    public C2798f(SQLiteDatabase delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f10033a = delegate;
    }

    /* renamed from: E */
    public static final Cursor m13161E(Function4 function4, SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
        return (Cursor) function4.invoke(sQLiteDatabase, sQLiteCursorDriver, str, sQLiteQuery);
    }

    /* renamed from: G */
    public static final Cursor m13162G(InterfaceC3597g interfaceC3597g, SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
        Intrinsics.checkNotNull(sQLiteQuery);
        interfaceC3597g.mo12682a(new C2802j(sQLiteQuery));
        return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
    }

    /* renamed from: j */
    public static final Method m13170j() {
        Class<?> returnType;
        try {
            Method methodM13179d = f10028b.m13179d();
            if (methodM13179d == null || (returnType = methodM13179d.getReturnType()) == null) {
                return null;
            }
            Class<?> cls = Integer.TYPE;
            return returnType.getDeclaredMethod("beginTransaction", cls, SQLiteTransactionListener.class, cls, CancellationSignal.class);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: m */
    public static final Method m13171m() {
        try {
            Method declaredMethod = SQLiteDatabase.class.getDeclaredMethod("getThreadSession", null);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: t */
    public static final SQLiteCursor m13172t(InterfaceC3597g interfaceC3597g, SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
        Intrinsics.checkNotNull(sQLiteQuery);
        interfaceC3597g.mo12682a(new C2802j(sQLiteQuery));
        return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
    }

    @Override // p050c4.InterfaceC3594d
    /* renamed from: B */
    public void mo12945B(String sql) throws SQLException {
        Intrinsics.checkNotNullParameter(sql, "sql");
        this.f10033a.execSQL(sql);
    }

    @Override // p050c4.InterfaceC3594d
    /* renamed from: C1 */
    public Cursor mo12946C1(final InterfaceC3597g query) {
        Intrinsics.checkNotNullParameter(query, "query");
        final Function4 function4 = new Function4() { // from class: androidx.sqlite.db.framework.b
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return C2798f.m13172t(query, (SQLiteDatabase) obj, (SQLiteCursorDriver) obj2, (String) obj3, (SQLiteQuery) obj4);
            }
        };
        Cursor cursorRawQueryWithFactory = this.f10033a.rawQueryWithFactory(new SQLiteDatabase.CursorFactory() { // from class: androidx.sqlite.db.framework.c
            @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
            public final Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
                return C2798f.m13161E(function4, sQLiteDatabase, sQLiteCursorDriver, str, sQLiteQuery);
            }
        }, query.mo12683b(), f10030d, null);
        Intrinsics.checkNotNullExpressionValue(cursorRawQueryWithFactory, "rawQueryWithFactory(...)");
        return cursorRawQueryWithFactory;
    }

    @Override // p050c4.InterfaceC3594d
    /* renamed from: D */
    public boolean mo12947D() {
        return this.f10033a.isDatabaseIntegrityOk();
    }

    @Override // p050c4.InterfaceC3594d
    /* renamed from: H1 */
    public boolean mo12948H1() {
        return this.f10033a.inTransaction();
    }

    @Override // p050c4.InterfaceC3594d
    /* renamed from: R0 */
    public void mo12949R0(int i11) {
        this.f10033a.setVersion(i11);
    }

    @Override // p050c4.InterfaceC3594d
    /* renamed from: R1 */
    public boolean mo12950R1() {
        return this.f10033a.isWriteAheadLoggingEnabled();
    }

    @Override // p050c4.InterfaceC3594d
    /* renamed from: U1 */
    public void mo12951U1(long j11) {
        this.f10033a.setPageSize(j11);
    }

    @Override // p050c4.InterfaceC3594d
    /* renamed from: V */
    public long mo12952V() {
        return this.f10033a.getPageSize();
    }

    @Override // p050c4.InterfaceC3594d
    /* renamed from: X0 */
    public InterfaceC3598h mo12953X0(String sql) throws SQLException {
        Intrinsics.checkNotNullParameter(sql, "sql");
        SQLiteStatement sQLiteStatementCompileStatement = this.f10033a.compileStatement(sql);
        Intrinsics.checkNotNullExpressionValue(sQLiteStatementCompileStatement, "compileStatement(...)");
        return new C2803k(sQLiteStatementCompileStatement);
    }

    @Override // p050c4.InterfaceC3594d
    /* renamed from: Y */
    public void mo12954Y() {
        this.f10033a.setTransactionSuccessful();
    }

    @Override // p050c4.InterfaceC3594d
    /* renamed from: Z */
    public void mo12955Z(String sql, Object[] bindArgs) throws SQLException {
        Intrinsics.checkNotNullParameter(sql, "sql");
        Intrinsics.checkNotNullParameter(bindArgs, "bindArgs");
        this.f10033a.execSQL(sql, bindArgs);
    }

    @Override // p050c4.InterfaceC3594d
    /* renamed from: a0 */
    public void mo12956a0() {
        this.f10033a.beginTransactionNonExclusive();
    }

    @Override // p050c4.InterfaceC3594d
    /* renamed from: b1 */
    public void mo12957b1() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        m13174n(null);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f10033a.close();
    }

    @Override // p050c4.InterfaceC3594d
    /* renamed from: d1 */
    public boolean mo12958d1() {
        return this.f10033a.isReadOnly();
    }

    @Override // p050c4.InterfaceC3594d
    public String getPath() {
        return this.f10033a.getPath();
    }

    @Override // p050c4.InterfaceC3594d
    public int getVersion() {
        return this.f10033a.getVersion();
    }

    @Override // p050c4.InterfaceC3594d
    /* renamed from: i1 */
    public long mo12959i1() {
        return this.f10033a.getMaximumSize();
    }

    @Override // p050c4.InterfaceC3594d
    public boolean isOpen() {
        return this.f10033a.isOpen();
    }

    @Override // p050c4.InterfaceC3594d
    /* renamed from: j0 */
    public boolean mo12960j0() {
        return this.f10033a.isDbLockedByCurrentThread();
    }

    @Override // p050c4.InterfaceC3594d
    /* renamed from: j1 */
    public int mo12961j1(String table, int i11, ContentValues values, String str, Object[] objArr) throws SQLException {
        Intrinsics.checkNotNullParameter(table, "table");
        Intrinsics.checkNotNullParameter(values, "values");
        if (values.size() == 0) {
            throw new IllegalArgumentException("Empty values");
        }
        int size = values.size();
        int length = objArr == null ? size : objArr.length + size;
        Object[] objArr2 = new Object[length];
        StringBuilder sb2 = new StringBuilder();
        sb2.append("UPDATE ");
        sb2.append(f10029c[i11]);
        sb2.append(table);
        sb2.append(" SET ");
        int i12 = 0;
        for (String str2 : values.keySet()) {
            sb2.append(i12 > 0 ? "," : "");
            sb2.append(str2);
            objArr2[i12] = values.get(str2);
            sb2.append("=?");
            i12++;
        }
        if (objArr != null) {
            for (int i13 = size; i13 < length; i13++) {
                objArr2[i13] = objArr[i13 - size];
            }
        }
        if (!TextUtils.isEmpty(str)) {
            sb2.append(" WHERE ");
            sb2.append(str);
        }
        InterfaceC3598h interfaceC3598hMo12953X0 = mo12953X0(sb2.toString());
        C3591a.f12352c.m15684b(interfaceC3598hMo12953X0, objArr2);
        return interfaceC3598hMo12953X0.mo12978F();
    }

    /* renamed from: k */
    public void m13173k(SQLiteTransactionListener transactionListener) {
        Intrinsics.checkNotNullParameter(transactionListener, "transactionListener");
        this.f10033a.beginTransactionWithListener(transactionListener);
    }

    @Override // p050c4.InterfaceC3594d
    /* renamed from: k0 */
    public void mo12962k0() {
        this.f10033a.endTransaction();
    }

    /* renamed from: n */
    public final void m13174n(SQLiteTransactionListener sQLiteTransactionListener) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        a aVar = f10028b;
        if (aVar.m13178c() == null || aVar.m13179d() == null) {
            if (sQLiteTransactionListener != null) {
                m13173k(sQLiteTransactionListener);
                return;
            } else {
                mo12966v();
                return;
            }
        }
        Method methodM13178c = aVar.m13178c();
        Intrinsics.checkNotNull(methodM13178c);
        Method methodM13179d = aVar.m13179d();
        Intrinsics.checkNotNull(methodM13179d);
        Object objInvoke = methodM13179d.invoke(this.f10033a, null);
        if (objInvoke == null) {
            throw new IllegalStateException("Required value was null.");
        }
        methodM13178c.invoke(objInvoke, 0, sQLiteTransactionListener, 0, null);
    }

    @Override // p050c4.InterfaceC3594d
    /* renamed from: p1 */
    public boolean mo12964p1() {
        return this.f10033a.yieldIfContendedSafely();
    }

    /* renamed from: s */
    public final boolean m13175s(SQLiteDatabase sqLiteDatabase) {
        Intrinsics.checkNotNullParameter(sqLiteDatabase, "sqLiteDatabase");
        return Intrinsics.areEqual(this.f10033a, sqLiteDatabase);
    }

    @Override // p050c4.InterfaceC3594d
    /* renamed from: s1 */
    public Cursor mo12965s1(String query) {
        Intrinsics.checkNotNullParameter(query, "query");
        return mo12946C1(new C3591a(query));
    }

    @Override // p050c4.InterfaceC3594d
    /* renamed from: v */
    public void mo12966v() {
        this.f10033a.beginTransaction();
    }

    @Override // p050c4.InterfaceC3594d
    /* renamed from: x */
    public Cursor mo12967x(final InterfaceC3597g query, CancellationSignal cancellationSignal) {
        Intrinsics.checkNotNullParameter(query, "query");
        SQLiteDatabase sQLiteDatabase = this.f10033a;
        SQLiteDatabase.CursorFactory cursorFactory = new SQLiteDatabase.CursorFactory() { // from class: androidx.sqlite.db.framework.a
            @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
            public final Cursor newCursor(SQLiteDatabase sQLiteDatabase2, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
                return C2798f.m13162G(query, sQLiteDatabase2, sQLiteCursorDriver, str, sQLiteQuery);
            }
        };
        String strMo12683b = query.mo12683b();
        String[] strArr = f10030d;
        Intrinsics.checkNotNull(cancellationSignal);
        Cursor cursorRawQueryWithFactory = sQLiteDatabase.rawQueryWithFactory(cursorFactory, strMo12683b, strArr, null, cancellationSignal);
        Intrinsics.checkNotNullExpressionValue(cursorRawQueryWithFactory, "rawQueryWithFactory(...)");
        return cursorRawQueryWithFactory;
    }

    @Override // p050c4.InterfaceC3594d
    /* renamed from: y */
    public List mo12968y() {
        return this.f10033a.getAttachedDbs();
    }
}
