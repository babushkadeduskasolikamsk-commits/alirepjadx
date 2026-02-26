package androidx.room.driver;

import android.database.Cursor;
import java.io.IOException;
import java.util.Arrays;
import java.util.Locale;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p032b4.AbstractC3282a;
import p032b4.AbstractC3285d;
import p032b4.InterfaceC3286e;
import p050c4.InterfaceC3594d;
import p050c4.InterfaceC3596f;
import p050c4.InterfaceC3597g;
import p050c4.InterfaceC3598h;

/* renamed from: androidx.room.driver.d */
/* loaded from: classes3.dex */
public abstract class AbstractC2670d implements InterfaceC3286e {

    /* renamed from: d */
    public static final a f9780d = new a(null);

    /* renamed from: a */
    public final InterfaceC3594d f9781a;

    /* renamed from: b */
    public final String f9782b;

    /* renamed from: c */
    public boolean f9783c;

    /* renamed from: androidx.room.driver.d$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final AbstractC2670d m12846a(InterfaceC3594d db2, String sql) {
            Intrinsics.checkNotNullParameter(db2, "db");
            Intrinsics.checkNotNullParameter(sql, "sql");
            String upperCase = StringsKt.trim((CharSequence) sql).toString().toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            String strM12847b = m12847b(upperCase);
            return strM12847b == null ? new c(db2, sql) : m12849d(strM12847b) ? new b(db2, sql) : new c(db2, sql);
        }

        /* renamed from: b */
        public final String m12847b(String sql) {
            Intrinsics.checkNotNullParameter(sql, "sql");
            int iM12848c = m12848c(sql);
            if (iM12848c < 0 || iM12848c > sql.length()) {
                return null;
            }
            String strSubstring = sql.substring(iM12848c, Math.min(iM12848c + 3, sql.length()));
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }

        /* renamed from: c */
        public final int m12848c(String str) {
            String str2;
            int i11;
            int length = str.length() - 2;
            if (length < 0) {
                return -1;
            }
            int i12 = 0;
            while (i12 < length) {
                char cCharAt = str.charAt(i12);
                if (Intrinsics.compare((int) cCharAt, 32) <= 0) {
                    i12++;
                } else {
                    if (cCharAt != '-') {
                        str2 = str;
                        if (cCharAt == '/') {
                            int iIndexOf$default = i12 + 1;
                            if (str2.charAt(iIndexOf$default) == '*') {
                                do {
                                    String str3 = str2;
                                    iIndexOf$default = StringsKt.indexOf$default((CharSequence) str3, '*', iIndexOf$default + 1, false, 4, (Object) null);
                                    str2 = str3;
                                    if (iIndexOf$default >= 0) {
                                        i11 = iIndexOf$default + 1;
                                        if (i11 >= length) {
                                            break;
                                        }
                                    } else {
                                        return -1;
                                    }
                                } while (str2.charAt(i11) != '/');
                                i12 = iIndexOf$default + 2;
                                str = str2;
                            }
                        }
                        return i12;
                    }
                    if (str.charAt(i12 + 1) != '-') {
                        return i12;
                    }
                    str2 = str;
                    int iIndexOf$default2 = StringsKt.indexOf$default((CharSequence) str2, '\n', i12 + 2, false, 4, (Object) null);
                    if (iIndexOf$default2 < 0) {
                        return -1;
                    }
                    i12 = iIndexOf$default2 + 1;
                    str = str2;
                }
            }
            return -1;
        }

        /* renamed from: d */
        public final boolean m12849d(String str) {
            int iHashCode = str.hashCode();
            return iHashCode != 79487 ? iHashCode != 81978 ? iHashCode == 85954 && str.equals("WIT") : str.equals("SEL") : str.equals("PRA");
        }

        public a() {
        }
    }

    /* renamed from: androidx.room.driver.d$b */
    public static final class b extends AbstractC2670d {

        /* renamed from: k */
        public static final a f9784k = new a(null);

        /* renamed from: e */
        public int[] f9785e;

        /* renamed from: f */
        public long[] f9786f;

        /* renamed from: g */
        public double[] f9787g;

        /* renamed from: h */
        public String[] f9788h;

        /* renamed from: i */
        public byte[][] f9789i;

        /* renamed from: j */
        public Cursor f9790j;

        /* renamed from: androidx.room.driver.d$b$a */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public a() {
            }
        }

        /* renamed from: androidx.room.driver.d$b$b, reason: collision with other inner class name */
        public static final class C23510b implements InterfaceC3597g {
            public C23510b() {
            }

            @Override // p050c4.InterfaceC3597g
            /* renamed from: a */
            public void mo12682a(InterfaceC3596f statement) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                int length = b.this.f9785e.length;
                for (int i11 = 1; i11 < length; i11++) {
                    int i12 = b.this.f9785e[i11];
                    if (i12 == 1) {
                        statement.mo12684d(i11, b.this.f9786f[i11]);
                    } else if (i12 == 2) {
                        statement.mo12680H(i11, b.this.f9787g[i11]);
                    } else if (i12 == 3) {
                        String str = b.this.f9788h[i11];
                        Intrinsics.checkNotNull(str);
                        statement.mo12681S0(i11, str);
                    } else if (i12 == 4) {
                        byte[] bArr = b.this.f9789i[i11];
                        Intrinsics.checkNotNull(bArr);
                        statement.mo12688l1(i11, bArr);
                    } else if (i12 == 5) {
                        statement.mo12689u(i11);
                    }
                }
            }

            @Override // p050c4.InterfaceC3597g
            /* renamed from: b */
            public String mo12683b() {
                return b.this.m12843b();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC3594d db2, String sql) {
            super(db2, sql, null);
            Intrinsics.checkNotNullParameter(db2, "db");
            Intrinsics.checkNotNullParameter(sql, "sql");
            this.f9785e = new int[0];
            this.f9786f = new long[0];
            this.f9787g = new double[0];
            this.f9788h = new String[0];
            this.f9789i = new byte[0][];
        }

        /* renamed from: E */
        public final Cursor m12855E() {
            Cursor cursor = this.f9790j;
            if (cursor != null) {
                return cursor;
            }
            AbstractC3282a.m14927b(21, "no row");
            throw new KotlinNothingValueException();
        }

        @Override // p032b4.InterfaceC3286e
        /* renamed from: T */
        public void mo12805T(int i11, String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            m12845e();
            m12857n(3, i11);
            this.f9785e[i11] = 3;
            this.f9788h[i11] = value;
        }

        @Override // p032b4.InterfaceC3286e
        /* renamed from: X1 */
        public boolean mo12806X1() {
            m12845e();
            m12858s();
            Cursor cursor = this.f9790j;
            if (cursor != null) {
                return cursor.moveToNext();
            }
            throw new IllegalStateException("Required value was null.");
        }

        @Override // p032b4.InterfaceC3286e, java.lang.AutoCloseable
        public void close() {
            if (!isClosed()) {
                m12856m();
                reset();
            }
            m12844c(true);
        }

        @Override // p032b4.InterfaceC3286e
        /* renamed from: d */
        public void mo12807d(int i11, long j11) {
            m12845e();
            m12857n(1, i11);
            this.f9785e[i11] = 1;
            this.f9786f[i11] = j11;
        }

        @Override // p032b4.InterfaceC3286e
        public int getColumnCount() {
            m12845e();
            m12858s();
            Cursor cursor = this.f9790j;
            if (cursor != null) {
                return cursor.getColumnCount();
            }
            return 0;
        }

        @Override // p032b4.InterfaceC3286e
        public String getColumnName(int i11) {
            m12845e();
            m12858s();
            Cursor cursor = this.f9790j;
            if (cursor == null) {
                throw new IllegalStateException("Required value was null.");
            }
            m12859t(cursor, i11);
            String columnName = cursor.getColumnName(i11);
            Intrinsics.checkNotNullExpressionValue(columnName, "getColumnName(...)");
            return columnName;
        }

        @Override // p032b4.InterfaceC3286e
        public long getLong(int i11) {
            m12845e();
            Cursor cursorM12855E = m12855E();
            m12859t(cursorM12855E, i11);
            return cursorM12855E.getLong(i11);
        }

        @Override // p032b4.InterfaceC3286e
        public boolean isNull(int i11) {
            m12845e();
            Cursor cursorM12855E = m12855E();
            m12859t(cursorM12855E, i11);
            return cursorM12855E.isNull(i11);
        }

        /* renamed from: m */
        public void m12856m() {
            m12845e();
            this.f9785e = new int[0];
            this.f9786f = new long[0];
            this.f9787g = new double[0];
            this.f9788h = new String[0];
            this.f9789i = new byte[0][];
        }

        /* renamed from: n */
        public final void m12857n(int i11, int i12) {
            int i13 = i12 + 1;
            int[] iArr = this.f9785e;
            if (iArr.length < i13) {
                int[] iArrCopyOf = Arrays.copyOf(iArr, i13);
                Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
                this.f9785e = iArrCopyOf;
            }
            if (i11 == 1) {
                long[] jArr = this.f9786f;
                if (jArr.length < i13) {
                    long[] jArrCopyOf = Arrays.copyOf(jArr, i13);
                    Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "copyOf(...)");
                    this.f9786f = jArrCopyOf;
                    return;
                }
                return;
            }
            if (i11 == 2) {
                double[] dArr = this.f9787g;
                if (dArr.length < i13) {
                    double[] dArrCopyOf = Arrays.copyOf(dArr, i13);
                    Intrinsics.checkNotNullExpressionValue(dArrCopyOf, "copyOf(...)");
                    this.f9787g = dArrCopyOf;
                    return;
                }
                return;
            }
            if (i11 == 3) {
                String[] strArr = this.f9788h;
                if (strArr.length < i13) {
                    Object[] objArrCopyOf = Arrays.copyOf(strArr, i13);
                    Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
                    this.f9788h = (String[]) objArrCopyOf;
                    return;
                }
                return;
            }
            if (i11 != 4) {
                return;
            }
            byte[][] bArr = this.f9789i;
            if (bArr.length < i13) {
                Object[] objArrCopyOf2 = Arrays.copyOf(bArr, i13);
                Intrinsics.checkNotNullExpressionValue(objArrCopyOf2, "copyOf(...)");
                this.f9789i = (byte[][]) objArrCopyOf2;
            }
        }

        @Override // p032b4.InterfaceC3286e
        public void reset() {
            m12845e();
            Cursor cursor = this.f9790j;
            if (cursor != null) {
                cursor.close();
            }
            this.f9790j = null;
        }

        /* renamed from: s */
        public final void m12858s() {
            if (this.f9790j == null) {
                this.f9790j = m12842a().mo12946C1(new C23510b());
            }
        }

        /* renamed from: t */
        public final void m12859t(Cursor cursor, int i11) {
            if (i11 < 0 || i11 >= cursor.getColumnCount()) {
                AbstractC3282a.m14927b(25, "column index out of range");
                throw new KotlinNothingValueException();
            }
        }

        @Override // p032b4.InterfaceC3286e
        /* renamed from: u */
        public void mo12809u(int i11) {
            m12845e();
            m12857n(5, i11);
            this.f9785e[i11] = 5;
        }

        @Override // p032b4.InterfaceC3286e
        /* renamed from: y1 */
        public String mo12810y1(int i11) {
            m12845e();
            Cursor cursorM12855E = m12855E();
            m12859t(cursorM12855E, i11);
            String string = cursorM12855E.getString(i11);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
    }

    /* renamed from: androidx.room.driver.d$c */
    public static final class c extends AbstractC2670d {

        /* renamed from: e */
        public final InterfaceC3598h f9792e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC3594d db2, String sql) {
            super(db2, sql, null);
            Intrinsics.checkNotNullParameter(db2, "db");
            Intrinsics.checkNotNullParameter(sql, "sql");
            this.f9792e = db2.mo12953X0(sql);
        }

        @Override // p032b4.InterfaceC3286e
        /* renamed from: T */
        public void mo12805T(int i11, String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            m12845e();
            this.f9792e.mo12681S0(i11, value);
        }

        @Override // p032b4.InterfaceC3286e
        /* renamed from: X1 */
        public boolean mo12806X1() {
            m12845e();
            this.f9792e.execute();
            return false;
        }

        @Override // p032b4.InterfaceC3286e, java.lang.AutoCloseable
        public void close() throws IOException {
            this.f9792e.close();
            m12844c(true);
        }

        @Override // p032b4.InterfaceC3286e
        /* renamed from: d */
        public void mo12807d(int i11, long j11) {
            m12845e();
            this.f9792e.mo12684d(i11, j11);
        }

        @Override // p032b4.InterfaceC3286e
        public int getColumnCount() {
            m12845e();
            return 0;
        }

        @Override // p032b4.InterfaceC3286e
        public String getColumnName(int i11) {
            m12845e();
            AbstractC3282a.m14927b(21, "no row");
            throw new KotlinNothingValueException();
        }

        @Override // p032b4.InterfaceC3286e
        public long getLong(int i11) {
            m12845e();
            AbstractC3282a.m14927b(21, "no row");
            throw new KotlinNothingValueException();
        }

        @Override // p032b4.InterfaceC3286e
        public boolean isNull(int i11) {
            m12845e();
            AbstractC3282a.m14927b(21, "no row");
            throw new KotlinNothingValueException();
        }

        @Override // p032b4.InterfaceC3286e
        public void reset() {
        }

        @Override // p032b4.InterfaceC3286e
        /* renamed from: u */
        public void mo12809u(int i11) {
            m12845e();
            this.f9792e.mo12689u(i11);
        }

        @Override // p032b4.InterfaceC3286e
        /* renamed from: y1 */
        public String mo12810y1(int i11) {
            m12845e();
            AbstractC3282a.m14927b(21, "no row");
            throw new KotlinNothingValueException();
        }
    }

    public /* synthetic */ AbstractC2670d(InterfaceC3594d interfaceC3594d, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC3594d, str);
    }

    /* renamed from: a */
    public final InterfaceC3594d m12842a() {
        return this.f9781a;
    }

    /* renamed from: b */
    public final String m12843b() {
        return this.f9782b;
    }

    /* renamed from: c */
    public final void m12844c(boolean z11) {
        this.f9783c = z11;
    }

    /* renamed from: e */
    public final void m12845e() {
        if (this.f9783c) {
            AbstractC3282a.m14927b(21, "statement is closed");
            throw new KotlinNothingValueException();
        }
    }

    @Override // p032b4.InterfaceC3286e
    /* renamed from: e1 */
    public /* synthetic */ boolean mo12808e1(int i11) {
        return AbstractC3285d.m14928a(this, i11);
    }

    public final boolean isClosed() {
        return this.f9783c;
    }

    public AbstractC2670d(InterfaceC3594d interfaceC3594d, String str) {
        this.f9781a = interfaceC3594d;
        this.f9782b = str;
    }
}
