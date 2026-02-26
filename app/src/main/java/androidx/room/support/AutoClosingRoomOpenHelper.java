package androidx.room.support;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.database.CharArrayBuffer;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import androidx.room.InterfaceC2671e;
import androidx.room.support.AutoClosingRoomOpenHelper;
import java.util.Arrays;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import p050c4.AbstractC3593c;
import p050c4.InterfaceC3594d;
import p050c4.InterfaceC3595e;
import p050c4.InterfaceC3596f;
import p050c4.InterfaceC3597g;
import p050c4.InterfaceC3598h;

/* loaded from: classes3.dex */
public final class AutoClosingRoomOpenHelper implements InterfaceC3595e, InterfaceC2671e {

    /* renamed from: a */
    public final InterfaceC3595e f9842a;

    /* renamed from: b */
    public final AutoCloser f9843b;

    /* renamed from: c */
    public final AutoClosingSupportSQLiteDatabase f9844c;

    public static final class AutoClosingSupportSQLiteDatabase implements InterfaceC3594d {

        /* renamed from: a */
        public final AutoCloser f9845a;

        public AutoClosingSupportSQLiteDatabase(AutoCloser autoCloser) {
            Intrinsics.checkNotNullParameter(autoCloser, "autoCloser");
            this.f9845a = autoCloser;
        }

        /* renamed from: i */
        public static final Object m12939i(long j11, InterfaceC3594d db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            db2.mo12951U1(j11);
            return null;
        }

        /* renamed from: j */
        public static final Unit m12940j(int i11, InterfaceC3594d db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            db2.mo12949R0(i11);
            return Unit.INSTANCE;
        }

        /* renamed from: k */
        public static final Unit m12941k(String str, InterfaceC3594d db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            db2.mo12945B(str);
            return Unit.INSTANCE;
        }

        /* renamed from: m */
        public static final Unit m12942m(String str, Object[] objArr, InterfaceC3594d db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            db2.mo12955Z(str, objArr);
            return Unit.INSTANCE;
        }

        /* renamed from: s */
        public static final Object m12943s(InterfaceC3594d it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return null;
        }

        /* renamed from: t */
        public static final int m12944t(String str, int i11, ContentValues contentValues, String str2, Object[] objArr, InterfaceC3594d db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            return db2.mo12961j1(str, i11, contentValues, str2, objArr);
        }

        @Override // p050c4.InterfaceC3594d
        /* renamed from: B */
        public void mo12945B(final String sql) {
            Intrinsics.checkNotNullParameter(sql, "sql");
            this.f9845a.m12924h(new Function1() { // from class: androidx.room.support.f
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.m12941k(sql, (InterfaceC3594d) obj);
                }
            });
        }

        @Override // p050c4.InterfaceC3594d
        /* renamed from: C1 */
        public Cursor mo12946C1(InterfaceC3597g query) {
            Intrinsics.checkNotNullParameter(query, "query");
            try {
                return new C2713b(this.f9845a.m12926j().mo12946C1(query), this.f9845a);
            } catch (Throwable th2) {
                this.f9845a.m12923g();
                throw th2;
            }
        }

        @Override // p050c4.InterfaceC3594d
        /* renamed from: D */
        public boolean mo12947D() {
            return ((Boolean) this.f9845a.m12924h(new PropertyReference1Impl() { // from class: androidx.room.support.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$isDatabaseIntegrityOk$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return Boolean.valueOf(((InterfaceC3594d) obj).mo12947D());
                }
            })).booleanValue();
        }

        @Override // p050c4.InterfaceC3594d
        /* renamed from: H1 */
        public boolean mo12948H1() {
            if (this.f9845a.m12925i() == null) {
                return false;
            }
            return ((Boolean) this.f9845a.m12924h(C2701x5693171d.INSTANCE)).booleanValue();
        }

        @Override // p050c4.InterfaceC3594d
        /* renamed from: R0 */
        public void mo12949R0(final int i11) {
            this.f9845a.m12924h(new Function1() { // from class: androidx.room.support.b
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.m12940j(i11, (InterfaceC3594d) obj);
                }
            });
        }

        @Override // p050c4.InterfaceC3594d
        /* renamed from: R1 */
        public boolean mo12950R1() {
            return ((Boolean) this.f9845a.m12924h(new PropertyReference1Impl() { // from class: androidx.room.support.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$isWriteAheadLoggingEnabled$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return Boolean.valueOf(((InterfaceC3594d) obj).mo12950R1());
                }
            })).booleanValue();
        }

        @Override // p050c4.InterfaceC3594d
        /* renamed from: U1 */
        public void mo12951U1(final long j11) {
            this.f9845a.m12924h(new Function1() { // from class: androidx.room.support.d
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.m12939i(j11, (InterfaceC3594d) obj);
                }
            });
        }

        @Override // p050c4.InterfaceC3594d
        /* renamed from: V */
        public long mo12952V() {
            return ((Number) this.f9845a.m12924h(new MutablePropertyReference1Impl() { // from class: androidx.room.support.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$pageSize$1
                @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return Long.valueOf(((InterfaceC3594d) obj).mo12952V());
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
                public void set(Object obj, Object obj2) {
                    ((InterfaceC3594d) obj).mo12951U1(((Number) obj2).longValue());
                }
            })).longValue();
        }

        @Override // p050c4.InterfaceC3594d
        /* renamed from: X0 */
        public InterfaceC3598h mo12953X0(String sql) {
            Intrinsics.checkNotNullParameter(sql, "sql");
            return new C2712a(sql, this.f9845a);
        }

        @Override // p050c4.InterfaceC3594d
        /* renamed from: Y */
        public void mo12954Y() {
            InterfaceC3594d interfaceC3594dM12925i = this.f9845a.m12925i();
            Intrinsics.checkNotNull(interfaceC3594dM12925i);
            interfaceC3594dM12925i.mo12954Y();
        }

        @Override // p050c4.InterfaceC3594d
        /* renamed from: Z */
        public void mo12955Z(final String sql, final Object[] bindArgs) {
            Intrinsics.checkNotNullParameter(sql, "sql");
            Intrinsics.checkNotNullParameter(bindArgs, "bindArgs");
            this.f9845a.m12924h(new Function1() { // from class: androidx.room.support.g
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.m12942m(sql, bindArgs, (InterfaceC3594d) obj);
                }
            });
        }

        @Override // p050c4.InterfaceC3594d
        /* renamed from: a0 */
        public void mo12956a0() {
            try {
                this.f9845a.m12926j().mo12956a0();
            } catch (Throwable th2) {
                this.f9845a.m12923g();
                throw th2;
            }
        }

        @Override // p050c4.InterfaceC3594d
        /* renamed from: b1 */
        public /* synthetic */ void mo12957b1() {
            AbstractC3593c.m15686a(this);
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f9845a.m12922f();
        }

        @Override // p050c4.InterfaceC3594d
        /* renamed from: d1 */
        public boolean mo12958d1() {
            return ((Boolean) this.f9845a.m12924h(new PropertyReference1Impl() { // from class: androidx.room.support.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$isReadOnly$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return Boolean.valueOf(((InterfaceC3594d) obj).mo12958d1());
                }
            })).booleanValue();
        }

        @Override // p050c4.InterfaceC3594d
        public String getPath() {
            return (String) this.f9845a.m12924h(new PropertyReference1Impl() { // from class: androidx.room.support.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$path$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((InterfaceC3594d) obj).getPath();
                }
            });
        }

        @Override // p050c4.InterfaceC3594d
        public int getVersion() {
            return ((Number) this.f9845a.m12924h(new MutablePropertyReference1Impl() { // from class: androidx.room.support.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$version$1
                @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return Integer.valueOf(((InterfaceC3594d) obj).getVersion());
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
                public void set(Object obj, Object obj2) {
                    ((InterfaceC3594d) obj).mo12949R0(((Number) obj2).intValue());
                }
            })).intValue();
        }

        @Override // p050c4.InterfaceC3594d
        /* renamed from: i1 */
        public long mo12959i1() {
            return ((Number) this.f9845a.m12924h(new PropertyReference1Impl() { // from class: androidx.room.support.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$maximumSize$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return Long.valueOf(((InterfaceC3594d) obj).mo12959i1());
                }
            })).longValue();
        }

        @Override // p050c4.InterfaceC3594d
        public boolean isOpen() {
            InterfaceC3594d interfaceC3594dM12925i = this.f9845a.m12925i();
            if (interfaceC3594dM12925i != null) {
                return interfaceC3594dM12925i.isOpen();
            }
            return false;
        }

        @Override // p050c4.InterfaceC3594d
        /* renamed from: j0 */
        public boolean mo12960j0() {
            if (this.f9845a.m12925i() == null) {
                return false;
            }
            return ((Boolean) this.f9845a.m12924h(new PropertyReference1Impl() { // from class: androidx.room.support.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$isDbLockedByCurrentThread$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return Boolean.valueOf(((InterfaceC3594d) obj).mo12960j0());
                }
            })).booleanValue();
        }

        @Override // p050c4.InterfaceC3594d
        /* renamed from: j1 */
        public int mo12961j1(final String table, final int i11, final ContentValues values, final String str, final Object[] objArr) {
            Intrinsics.checkNotNullParameter(table, "table");
            Intrinsics.checkNotNullParameter(values, "values");
            return ((Number) this.f9845a.m12924h(new Function1() { // from class: androidx.room.support.e
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Integer.valueOf(AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.m12944t(table, i11, values, str, objArr, (InterfaceC3594d) obj));
                }
            })).intValue();
        }

        @Override // p050c4.InterfaceC3594d
        /* renamed from: k0 */
        public void mo12962k0() {
            try {
                InterfaceC3594d interfaceC3594dM12925i = this.f9845a.m12925i();
                Intrinsics.checkNotNull(interfaceC3594dM12925i);
                interfaceC3594dM12925i.mo12962k0();
            } finally {
                this.f9845a.m12923g();
            }
        }

        /* renamed from: n */
        public final void m12963n() {
            this.f9845a.m12924h(new Function1() { // from class: androidx.room.support.c
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.m12943s((InterfaceC3594d) obj);
                }
            });
        }

        @Override // p050c4.InterfaceC3594d
        /* renamed from: p1 */
        public boolean mo12964p1() {
            return ((Boolean) this.f9845a.m12924h(C2710x2da6dfee.INSTANCE)).booleanValue();
        }

        @Override // p050c4.InterfaceC3594d
        /* renamed from: s1 */
        public Cursor mo12965s1(String query) {
            Intrinsics.checkNotNullParameter(query, "query");
            try {
                return new C2713b(this.f9845a.m12926j().mo12965s1(query), this.f9845a);
            } catch (Throwable th2) {
                this.f9845a.m12923g();
                throw th2;
            }
        }

        @Override // p050c4.InterfaceC3594d
        /* renamed from: v */
        public void mo12966v() {
            try {
                this.f9845a.m12926j().mo12966v();
            } catch (Throwable th2) {
                this.f9845a.m12923g();
                throw th2;
            }
        }

        @Override // p050c4.InterfaceC3594d
        /* renamed from: x */
        public Cursor mo12967x(InterfaceC3597g query, CancellationSignal cancellationSignal) {
            Intrinsics.checkNotNullParameter(query, "query");
            try {
                return new C2713b(this.f9845a.m12926j().mo12967x(query, cancellationSignal), this.f9845a);
            } catch (Throwable th2) {
                this.f9845a.m12923g();
                throw th2;
            }
        }

        @Override // p050c4.InterfaceC3594d
        /* renamed from: y */
        public List mo12968y() {
            return (List) this.f9845a.m12924h(new PropertyReference1Impl() { // from class: androidx.room.support.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$attachedDbs$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((InterfaceC3594d) obj).mo12968y();
                }
            });
        }
    }

    /* renamed from: androidx.room.support.AutoClosingRoomOpenHelper$a */
    public static final class C2712a implements InterfaceC3598h {

        /* renamed from: h */
        public static final a f9846h = new a(null);

        /* renamed from: a */
        public final String f9847a;

        /* renamed from: b */
        public final AutoCloser f9848b;

        /* renamed from: c */
        public int[] f9849c;

        /* renamed from: d */
        public long[] f9850d;

        /* renamed from: e */
        public double[] f9851e;

        /* renamed from: f */
        public String[] f9852f;

        /* renamed from: g */
        public byte[][] f9853g;

        /* renamed from: androidx.room.support.AutoClosingRoomOpenHelper$a$a */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public a() {
            }
        }

        public C2712a(String sql, AutoCloser autoCloser) {
            Intrinsics.checkNotNullParameter(sql, "sql");
            Intrinsics.checkNotNullParameter(autoCloser, "autoCloser");
            this.f9847a = sql;
            this.f9848b = autoCloser;
            this.f9849c = new int[0];
            this.f9850d = new long[0];
            this.f9851e = new double[0];
            this.f9852f = new String[0];
            this.f9853g = new byte[0][];
        }

        /* renamed from: g */
        private final void m12973g(InterfaceC3596f interfaceC3596f) {
            int length = this.f9849c.length;
            for (int i11 = 1; i11 < length; i11++) {
                int i12 = this.f9849c[i11];
                if (i12 == 1) {
                    interfaceC3596f.mo12684d(i11, this.f9850d[i11]);
                } else if (i12 == 2) {
                    interfaceC3596f.mo12680H(i11, this.f9851e[i11]);
                } else if (i12 == 3) {
                    String str = this.f9852f[i11];
                    Intrinsics.checkNotNull(str);
                    interfaceC3596f.mo12681S0(i11, str);
                } else if (i12 == 4) {
                    byte[] bArr = this.f9853g[i11];
                    Intrinsics.checkNotNull(bArr);
                    interfaceC3596f.mo12688l1(i11, bArr);
                } else if (i12 == 5) {
                    interfaceC3596f.mo12689u(i11);
                }
            }
        }

        /* renamed from: j */
        public static final Unit m12974j(InterfaceC3598h statement) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            statement.execute();
            return Unit.INSTANCE;
        }

        /* renamed from: k */
        public static final long m12975k(InterfaceC3598h obj) {
            Intrinsics.checkNotNullParameter(obj, "obj");
            return obj.mo12979K0();
        }

        /* renamed from: m */
        public static final int m12976m(InterfaceC3598h obj) {
            Intrinsics.checkNotNullParameter(obj, "obj");
            return obj.mo12978F();
        }

        /* renamed from: s */
        public static final Object m12977s(C2712a c2712a, Function1 function1, InterfaceC3594d db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            InterfaceC3598h interfaceC3598hMo12953X0 = db2.mo12953X0(c2712a.f9847a);
            c2712a.m12973g(interfaceC3598hMo12953X0);
            return function1.invoke(interfaceC3598hMo12953X0);
        }

        @Override // p050c4.InterfaceC3598h
        /* renamed from: F */
        public int mo12978F() {
            return ((Number) m12982n(new Function1() { // from class: androidx.room.support.h
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Integer.valueOf(AutoClosingRoomOpenHelper.C2712a.m12976m((InterfaceC3598h) obj));
                }
            })).intValue();
        }

        @Override // p050c4.InterfaceC3596f
        /* renamed from: H */
        public void mo12680H(int i11, double d11) {
            m12981i(2, i11);
            this.f9849c[i11] = 2;
            this.f9851e[i11] = d11;
        }

        @Override // p050c4.InterfaceC3598h
        /* renamed from: K0 */
        public long mo12979K0() {
            return ((Number) m12982n(new Function1() { // from class: androidx.room.support.i
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Long.valueOf(AutoClosingRoomOpenHelper.C2712a.m12975k((InterfaceC3598h) obj));
                }
            })).longValue();
        }

        @Override // p050c4.InterfaceC3596f
        /* renamed from: S0 */
        public void mo12681S0(int i11, String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            m12981i(3, i11);
            this.f9849c[i11] = 3;
            this.f9852f[i11] = value;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            m12980h();
        }

        @Override // p050c4.InterfaceC3596f
        /* renamed from: d */
        public void mo12684d(int i11, long j11) {
            m12981i(1, i11);
            this.f9849c[i11] = 1;
            this.f9850d[i11] = j11;
        }

        @Override // p050c4.InterfaceC3598h
        public void execute() {
            m12982n(new Function1() { // from class: androidx.room.support.j
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AutoClosingRoomOpenHelper.C2712a.m12974j((InterfaceC3598h) obj);
                }
            });
        }

        /* renamed from: h */
        public void m12980h() {
            this.f9849c = new int[0];
            this.f9850d = new long[0];
            this.f9851e = new double[0];
            this.f9852f = new String[0];
            this.f9853g = new byte[0][];
        }

        /* renamed from: i */
        public final void m12981i(int i11, int i12) {
            int i13 = i12 + 1;
            int[] iArr = this.f9849c;
            if (iArr.length < i13) {
                int[] iArrCopyOf = Arrays.copyOf(iArr, i13);
                Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
                this.f9849c = iArrCopyOf;
            }
            if (i11 == 1) {
                long[] jArr = this.f9850d;
                if (jArr.length < i13) {
                    long[] jArrCopyOf = Arrays.copyOf(jArr, i13);
                    Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "copyOf(...)");
                    this.f9850d = jArrCopyOf;
                    return;
                }
                return;
            }
            if (i11 == 2) {
                double[] dArr = this.f9851e;
                if (dArr.length < i13) {
                    double[] dArrCopyOf = Arrays.copyOf(dArr, i13);
                    Intrinsics.checkNotNullExpressionValue(dArrCopyOf, "copyOf(...)");
                    this.f9851e = dArrCopyOf;
                    return;
                }
                return;
            }
            if (i11 == 3) {
                String[] strArr = this.f9852f;
                if (strArr.length < i13) {
                    Object[] objArrCopyOf = Arrays.copyOf(strArr, i13);
                    Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
                    this.f9852f = (String[]) objArrCopyOf;
                    return;
                }
                return;
            }
            if (i11 != 4) {
                return;
            }
            byte[][] bArr = this.f9853g;
            if (bArr.length < i13) {
                Object[] objArrCopyOf2 = Arrays.copyOf(bArr, i13);
                Intrinsics.checkNotNullExpressionValue(objArrCopyOf2, "copyOf(...)");
                this.f9853g = (byte[][]) objArrCopyOf2;
            }
        }

        @Override // p050c4.InterfaceC3596f
        /* renamed from: l1 */
        public void mo12688l1(int i11, byte[] value) {
            Intrinsics.checkNotNullParameter(value, "value");
            m12981i(4, i11);
            this.f9849c[i11] = 4;
            this.f9853g[i11] = value;
        }

        /* renamed from: n */
        public final Object m12982n(final Function1 function1) {
            return this.f9848b.m12924h(new Function1() { // from class: androidx.room.support.k
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AutoClosingRoomOpenHelper.C2712a.m12977s(this.f9866a, function1, (InterfaceC3594d) obj);
                }
            });
        }

        @Override // p050c4.InterfaceC3596f
        /* renamed from: u */
        public void mo12689u(int i11) {
            m12981i(5, i11);
            this.f9849c[i11] = 5;
        }
    }

    /* renamed from: androidx.room.support.AutoClosingRoomOpenHelper$b */
    public static final class C2713b implements Cursor {

        /* renamed from: a */
        public final Cursor f9854a;

        /* renamed from: b */
        public final AutoCloser f9855b;

        public C2713b(Cursor delegate, AutoCloser autoCloser) {
            Intrinsics.checkNotNullParameter(delegate, "delegate");
            Intrinsics.checkNotNullParameter(autoCloser, "autoCloser");
            this.f9854a = delegate;
            this.f9855b = autoCloser;
        }

        @Override // android.database.Cursor, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f9854a.close();
            this.f9855b.m12923g();
        }

        @Override // android.database.Cursor
        public void copyStringToBuffer(int i11, CharArrayBuffer charArrayBuffer) {
            this.f9854a.copyStringToBuffer(i11, charArrayBuffer);
        }

        @Override // android.database.Cursor
        public void deactivate() {
            this.f9854a.deactivate();
        }

        @Override // android.database.Cursor
        public byte[] getBlob(int i11) {
            return this.f9854a.getBlob(i11);
        }

        @Override // android.database.Cursor
        public int getColumnCount() {
            return this.f9854a.getColumnCount();
        }

        @Override // android.database.Cursor
        public int getColumnIndex(String str) {
            return this.f9854a.getColumnIndex(str);
        }

        @Override // android.database.Cursor
        public int getColumnIndexOrThrow(String str) {
            return this.f9854a.getColumnIndexOrThrow(str);
        }

        @Override // android.database.Cursor
        public String getColumnName(int i11) {
            return this.f9854a.getColumnName(i11);
        }

        @Override // android.database.Cursor
        public String[] getColumnNames() {
            return this.f9854a.getColumnNames();
        }

        @Override // android.database.Cursor
        public int getCount() {
            return this.f9854a.getCount();
        }

        @Override // android.database.Cursor
        public double getDouble(int i11) {
            return this.f9854a.getDouble(i11);
        }

        @Override // android.database.Cursor
        public Bundle getExtras() {
            return this.f9854a.getExtras();
        }

        @Override // android.database.Cursor
        public float getFloat(int i11) {
            return this.f9854a.getFloat(i11);
        }

        @Override // android.database.Cursor
        public int getInt(int i11) {
            return this.f9854a.getInt(i11);
        }

        @Override // android.database.Cursor
        public long getLong(int i11) {
            return this.f9854a.getLong(i11);
        }

        @Override // android.database.Cursor
        public Uri getNotificationUri() {
            return this.f9854a.getNotificationUri();
        }

        @Override // android.database.Cursor
        public int getPosition() {
            return this.f9854a.getPosition();
        }

        @Override // android.database.Cursor
        public short getShort(int i11) {
            return this.f9854a.getShort(i11);
        }

        @Override // android.database.Cursor
        public String getString(int i11) {
            return this.f9854a.getString(i11);
        }

        @Override // android.database.Cursor
        public int getType(int i11) {
            return this.f9854a.getType(i11);
        }

        @Override // android.database.Cursor
        public boolean getWantsAllOnMoveCalls() {
            return this.f9854a.getWantsAllOnMoveCalls();
        }

        @Override // android.database.Cursor
        public boolean isAfterLast() {
            return this.f9854a.isAfterLast();
        }

        @Override // android.database.Cursor
        public boolean isBeforeFirst() {
            return this.f9854a.isBeforeFirst();
        }

        @Override // android.database.Cursor
        public boolean isClosed() {
            return this.f9854a.isClosed();
        }

        @Override // android.database.Cursor
        public boolean isFirst() {
            return this.f9854a.isFirst();
        }

        @Override // android.database.Cursor
        public boolean isLast() {
            return this.f9854a.isLast();
        }

        @Override // android.database.Cursor
        public boolean isNull(int i11) {
            return this.f9854a.isNull(i11);
        }

        @Override // android.database.Cursor
        public boolean move(int i11) {
            return this.f9854a.move(i11);
        }

        @Override // android.database.Cursor
        public boolean moveToFirst() {
            return this.f9854a.moveToFirst();
        }

        @Override // android.database.Cursor
        public boolean moveToLast() {
            return this.f9854a.moveToLast();
        }

        @Override // android.database.Cursor
        public boolean moveToNext() {
            return this.f9854a.moveToNext();
        }

        @Override // android.database.Cursor
        public boolean moveToPosition(int i11) {
            return this.f9854a.moveToPosition(i11);
        }

        @Override // android.database.Cursor
        public boolean moveToPrevious() {
            return this.f9854a.moveToPrevious();
        }

        @Override // android.database.Cursor
        public void registerContentObserver(ContentObserver contentObserver) {
            this.f9854a.registerContentObserver(contentObserver);
        }

        @Override // android.database.Cursor
        public void registerDataSetObserver(DataSetObserver dataSetObserver) {
            this.f9854a.registerDataSetObserver(dataSetObserver);
        }

        @Override // android.database.Cursor
        public boolean requery() {
            return this.f9854a.requery();
        }

        @Override // android.database.Cursor
        public Bundle respond(Bundle bundle) {
            return this.f9854a.respond(bundle);
        }

        @Override // android.database.Cursor
        public void setExtras(Bundle bundle) {
            this.f9854a.setExtras(bundle);
        }

        @Override // android.database.Cursor
        public void setNotificationUri(ContentResolver contentResolver, Uri uri) {
            this.f9854a.setNotificationUri(contentResolver, uri);
        }

        @Override // android.database.Cursor
        public void unregisterContentObserver(ContentObserver contentObserver) {
            this.f9854a.unregisterContentObserver(contentObserver);
        }

        @Override // android.database.Cursor
        public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
            this.f9854a.unregisterDataSetObserver(dataSetObserver);
        }
    }

    public AutoClosingRoomOpenHelper(InterfaceC3595e delegate, AutoCloser autoCloser) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(autoCloser, "autoCloser");
        this.f9842a = delegate;
        this.f9843b = autoCloser;
        this.f9844c = new AutoClosingSupportSQLiteDatabase(autoCloser);
        autoCloser.m12928l(getDelegate());
    }

    /* renamed from: a */
    public final AutoCloser m12931a() {
        return this.f9843b;
    }

    @Override // p050c4.InterfaceC3595e, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f9844c.close();
    }

    @Override // p050c4.InterfaceC3595e
    public String getDatabaseName() {
        return this.f9842a.getDatabaseName();
    }

    @Override // androidx.room.InterfaceC2671e
    public InterfaceC3595e getDelegate() {
        return this.f9842a;
    }

    @Override // p050c4.InterfaceC3595e
    /* renamed from: o1 */
    public InterfaceC3594d mo12932o1() {
        this.f9844c.m12963n();
        return this.f9844c;
    }

    @Override // p050c4.InterfaceC3595e
    public void setWriteAheadLoggingEnabled(boolean z11) {
        this.f9842a.setWriteAheadLoggingEnabled(z11);
    }
}
