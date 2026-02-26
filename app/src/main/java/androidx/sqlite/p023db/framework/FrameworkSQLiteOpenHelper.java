package androidx.sqlite.p023db.framework;

import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Build;
import androidx.sqlite.p023db.framework.FrameworkSQLiteOpenHelper;
import java.io.File;
import java.io.IOException;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p050c4.C3592b;
import p050c4.InterfaceC3594d;
import p050c4.InterfaceC3595e;
import p146d4.C13966a;

/* loaded from: classes.dex */
public final class FrameworkSQLiteOpenHelper implements InterfaceC3595e {

    /* renamed from: h */
    public static final C2791a f10007h = new C2791a(null);

    /* renamed from: a */
    public final Context f10008a;

    /* renamed from: b */
    public final String f10009b;

    /* renamed from: c */
    public final InterfaceC3595e.a f10010c;

    /* renamed from: d */
    public final boolean f10011d;

    /* renamed from: e */
    public final boolean f10012e;

    /* renamed from: f */
    public final Lazy f10013f;

    /* renamed from: g */
    public boolean f10014g;

    public static final class OpenHelper extends SQLiteOpenHelper {

        /* renamed from: h */
        public static final C2789a f10015h = new C2789a(null);

        /* renamed from: a */
        public final Context f10016a;

        /* renamed from: b */
        public final C2792b f10017b;

        /* renamed from: c */
        public final InterfaceC3595e.a f10018c;

        /* renamed from: d */
        public final boolean f10019d;

        /* renamed from: e */
        public boolean f10020e;

        /* renamed from: f */
        public final C13966a f10021f;

        /* renamed from: g */
        public boolean f10022g;

        @Metadata(m57990d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0007\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, m57991d2 = {"Landroidx/sqlite/db/framework/FrameworkSQLiteOpenHelper$OpenHelper$CallbackException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "callbackName", "Landroidx/sqlite/db/framework/FrameworkSQLiteOpenHelper$OpenHelper$CallbackName;", "cause", "", "<init>", "(Landroidx/sqlite/db/framework/FrameworkSQLiteOpenHelper$OpenHelper$CallbackName;Ljava/lang/Throwable;)V", "getCallbackName", "()Landroidx/sqlite/db/framework/FrameworkSQLiteOpenHelper$OpenHelper$CallbackName;", "getCause", "()Ljava/lang/Throwable;", "sqlite-framework_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
        public static final class CallbackException extends RuntimeException {

            @NotNull
            private final CallbackName callbackName;

            @NotNull
            private final Throwable cause;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public CallbackException(@NotNull CallbackName callbackName, @NotNull Throwable cause) {
                super(cause);
                Intrinsics.checkNotNullParameter(callbackName, "callbackName");
                Intrinsics.checkNotNullParameter(cause, "cause");
                this.callbackName = callbackName;
                this.cause = cause;
            }

            @NotNull
            public final CallbackName getCallbackName() {
                return this.callbackName;
            }

            @Override // java.lang.Throwable
            @NotNull
            public Throwable getCause() {
                return this.cause;
            }
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m57991d2 = {"Landroidx/sqlite/db/framework/FrameworkSQLiteOpenHelper$OpenHelper$CallbackName;", "", "<init>", "(Ljava/lang/String;I)V", "ON_CONFIGURE", "ON_CREATE", "ON_UPGRADE", "ON_DOWNGRADE", "ON_OPEN", "sqlite-framework_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
        /* loaded from: classes3.dex */
        public static final class CallbackName {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ CallbackName[] $VALUES;
            public static final CallbackName ON_CONFIGURE = new CallbackName("ON_CONFIGURE", 0);
            public static final CallbackName ON_CREATE = new CallbackName("ON_CREATE", 1);
            public static final CallbackName ON_UPGRADE = new CallbackName("ON_UPGRADE", 2);
            public static final CallbackName ON_DOWNGRADE = new CallbackName("ON_DOWNGRADE", 3);
            public static final CallbackName ON_OPEN = new CallbackName("ON_OPEN", 4);

            private static final /* synthetic */ CallbackName[] $values() {
                return new CallbackName[]{ON_CONFIGURE, ON_CREATE, ON_UPGRADE, ON_DOWNGRADE, ON_OPEN};
            }

            static {
                CallbackName[] callbackNameArr$values = $values();
                $VALUES = callbackNameArr$values;
                $ENTRIES = EnumEntriesKt.enumEntries(callbackNameArr$values);
            }

            private CallbackName(String str, int i11) {
            }

            @NotNull
            public static EnumEntries<CallbackName> getEntries() {
                return $ENTRIES;
            }

            public static CallbackName valueOf(String str) {
                return (CallbackName) Enum.valueOf(CallbackName.class, str);
            }

            public static CallbackName[] values() {
                return (CallbackName[]) $VALUES.clone();
            }
        }

        /* renamed from: androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper$a */
        public static final class C2789a {
            public /* synthetic */ C2789a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* renamed from: a */
            public final C2798f m13158a(C2792b refHolder, SQLiteDatabase sqLiteDatabase) {
                Intrinsics.checkNotNullParameter(refHolder, "refHolder");
                Intrinsics.checkNotNullParameter(sqLiteDatabase, "sqLiteDatabase");
                C2798f c2798fM13159a = refHolder.m13159a();
                if (c2798fM13159a != null && c2798fM13159a.m13175s(sqLiteDatabase)) {
                    return c2798fM13159a;
                }
                C2798f c2798f = new C2798f(sqLiteDatabase);
                refHolder.m13160b(c2798f);
                return c2798f;
            }

            public C2789a() {
            }
        }

        /* renamed from: androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper$b */
        /* loaded from: classes3.dex */
        public /* synthetic */ class C2790b {

            /* renamed from: a */
            public static final /* synthetic */ int[] f10023a;

            static {
                int[] iArr = new int[CallbackName.values().length];
                try {
                    iArr[CallbackName.ON_CONFIGURE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[CallbackName.ON_CREATE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[CallbackName.ON_UPGRADE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[CallbackName.ON_DOWNGRADE.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[CallbackName.ON_OPEN.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                f10023a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OpenHelper(Context context, String str, final C2792b dbRef, final InterfaceC3595e.a callback, boolean z11) {
            String string;
            super(context, str, null, callback.f12357a, new DatabaseErrorHandler() { // from class: androidx.sqlite.db.framework.h
                @Override // android.database.DatabaseErrorHandler
                public final void onCorruption(SQLiteDatabase sQLiteDatabase) {
                    FrameworkSQLiteOpenHelper.OpenHelper.m13153b(callback, dbRef, sQLiteDatabase);
                }
            });
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(dbRef, "dbRef");
            Intrinsics.checkNotNullParameter(callback, "callback");
            this.f10016a = context;
            this.f10017b = dbRef;
            this.f10018c = callback;
            this.f10019d = z11;
            if (str == null) {
                string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            } else {
                string = str;
            }
            this.f10021f = new C13966a(string, context.getCacheDir(), false);
        }

        /* renamed from: b */
        public static final void m13153b(InterfaceC3595e.a aVar, C2792b c2792b, SQLiteDatabase sQLiteDatabase) {
            C2789a c2789a = f10015h;
            Intrinsics.checkNotNull(sQLiteDatabase);
            aVar.m15688c(c2789a.m13158a(c2792b, sQLiteDatabase));
        }

        /* renamed from: c */
        public final InterfaceC3594d m13154c(boolean z11) throws IOException {
            InterfaceC3594d interfaceC3594dM13155e;
            try {
                this.f10021f.m49465b((this.f10022g || getDatabaseName() == null) ? false : true);
                this.f10020e = false;
                SQLiteDatabase sQLiteDatabaseM13157h = m13157h(z11);
                if (this.f10020e) {
                    close();
                    interfaceC3594dM13155e = m13154c(z11);
                } else {
                    interfaceC3594dM13155e = m13155e(sQLiteDatabaseM13157h);
                }
                this.f10021f.m49466d();
                return interfaceC3594dM13155e;
            } catch (Throwable th2) {
                this.f10021f.m49466d();
                throw th2;
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
        public void close() throws IOException {
            try {
                C13966a.m49464c(this.f10021f, false, 1, null);
                super.close();
                this.f10017b.m13160b(null);
                this.f10022g = false;
            } finally {
                this.f10021f.m49466d();
            }
        }

        /* renamed from: e */
        public final C2798f m13155e(SQLiteDatabase sqLiteDatabase) {
            Intrinsics.checkNotNullParameter(sqLiteDatabase, "sqLiteDatabase");
            return f10015h.m13158a(this.f10017b, sqLiteDatabase);
        }

        /* renamed from: g */
        public final SQLiteDatabase m13156g(boolean z11) {
            if (z11) {
                SQLiteDatabase writableDatabase = super.getWritableDatabase();
                Intrinsics.checkNotNull(writableDatabase);
                return writableDatabase;
            }
            SQLiteDatabase readableDatabase = super.getReadableDatabase();
            Intrinsics.checkNotNull(readableDatabase);
            return readableDatabase;
        }

        /* renamed from: h */
        public final SQLiteDatabase m13157h(boolean z11) throws Throwable {
            File parentFile;
            String databaseName = getDatabaseName();
            boolean z12 = this.f10022g;
            if (databaseName != null && !z12 && (parentFile = this.f10016a.getDatabasePath(databaseName).getParentFile()) != null) {
                parentFile.mkdirs();
                if (!parentFile.isDirectory()) {
                    parentFile.toString();
                }
            }
            try {
                return m13156g(z11);
            } catch (Throwable unused) {
                try {
                    Thread.sleep(500L);
                } catch (InterruptedException unused2) {
                }
                try {
                    return m13156g(z11);
                } catch (Throwable th2) {
                    th = th2;
                    if (th instanceof CallbackException) {
                        CallbackException callbackException = (CallbackException) th;
                        Throwable cause = callbackException.getCause();
                        int i11 = C2790b.f10023a[callbackException.getCallbackName().ordinal()];
                        if (i11 == 1 || i11 == 2 || i11 == 3 || i11 == 4) {
                            throw cause;
                        }
                        if (i11 != 5) {
                            throw new NoWhenBranchMatchedException();
                        }
                        if (!(cause instanceof SQLiteException)) {
                            throw cause;
                        }
                        th = cause;
                    }
                    if (!(th instanceof SQLiteException) || databaseName == null || !this.f10019d) {
                        throw th;
                    }
                    this.f10016a.deleteDatabase(databaseName);
                    try {
                        return m13156g(z11);
                    } catch (CallbackException e11) {
                        throw e11.getCause();
                    }
                }
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onConfigure(SQLiteDatabase db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            if (!this.f10020e && this.f10018c.f12357a != db2.getVersion()) {
                db2.setMaxSqlCacheSize(1);
            }
            try {
                this.f10018c.mo12860b(m13155e(db2));
            } catch (Throwable th2) {
                throw new CallbackException(CallbackName.ON_CONFIGURE, th2);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sqLiteDatabase) {
            Intrinsics.checkNotNullParameter(sqLiteDatabase, "sqLiteDatabase");
            try {
                this.f10018c.mo12861d(m13155e(sqLiteDatabase));
            } catch (Throwable th2) {
                throw new CallbackException(CallbackName.ON_CREATE, th2);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onDowngrade(SQLiteDatabase db2, int i11, int i12) {
            Intrinsics.checkNotNullParameter(db2, "db");
            this.f10020e = true;
            try {
                this.f10018c.mo12862e(m13155e(db2), i11, i12);
            } catch (Throwable th2) {
                throw new CallbackException(CallbackName.ON_DOWNGRADE, th2);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onOpen(SQLiteDatabase db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            if (!this.f10020e) {
                try {
                    this.f10018c.mo12863f(m13155e(db2));
                } catch (Throwable th2) {
                    throw new CallbackException(CallbackName.ON_OPEN, th2);
                }
            }
            this.f10022g = true;
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i11, int i12) {
            Intrinsics.checkNotNullParameter(sqLiteDatabase, "sqLiteDatabase");
            this.f10020e = true;
            try {
                this.f10018c.mo12864g(m13155e(sqLiteDatabase), i11, i12);
            } catch (Throwable th2) {
                throw new CallbackException(CallbackName.ON_UPGRADE, th2);
            }
        }
    }

    /* renamed from: androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$a */
    public static final class C2791a {
        public /* synthetic */ C2791a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C2791a() {
        }
    }

    /* renamed from: androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$b */
    public static final class C2792b {

        /* renamed from: a */
        public C2798f f10024a;

        public C2792b(C2798f c2798f) {
            this.f10024a = c2798f;
        }

        /* renamed from: a */
        public final C2798f m13159a() {
            return this.f10024a;
        }

        /* renamed from: b */
        public final void m13160b(C2798f c2798f) {
            this.f10024a = c2798f;
        }
    }

    public FrameworkSQLiteOpenHelper(Context context, String str, InterfaceC3595e.a callback, boolean z11, boolean z12) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.f10008a = context;
        this.f10009b = str;
        this.f10010c = callback;
        this.f10011d = z11;
        this.f10012e = z12;
        this.f10013f = LazyKt.lazy(new Function0() { // from class: androidx.sqlite.db.framework.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FrameworkSQLiteOpenHelper.m13150c(this.f10034a);
            }
        });
    }

    /* renamed from: c */
    public static final OpenHelper m13150c(FrameworkSQLiteOpenHelper frameworkSQLiteOpenHelper) {
        OpenHelper openHelper;
        if (Build.VERSION.SDK_INT < 23 || frameworkSQLiteOpenHelper.f10009b == null || !frameworkSQLiteOpenHelper.f10011d) {
            openHelper = new OpenHelper(frameworkSQLiteOpenHelper.f10008a, frameworkSQLiteOpenHelper.f10009b, new C2792b(null), frameworkSQLiteOpenHelper.f10010c, frameworkSQLiteOpenHelper.f10012e);
        } else {
            openHelper = new OpenHelper(frameworkSQLiteOpenHelper.f10008a, new File(C3592b.m15685a(frameworkSQLiteOpenHelper.f10008a), frameworkSQLiteOpenHelper.f10009b).getAbsolutePath(), new C2792b(null), frameworkSQLiteOpenHelper.f10010c, frameworkSQLiteOpenHelper.f10012e);
        }
        openHelper.setWriteAheadLoggingEnabled(frameworkSQLiteOpenHelper.f10014g);
        return openHelper;
    }

    /* renamed from: b */
    public final OpenHelper m13151b() {
        return (OpenHelper) this.f10013f.getValue();
    }

    @Override // p050c4.InterfaceC3595e, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f10013f.isInitialized()) {
            m13151b().close();
        }
    }

    @Override // p050c4.InterfaceC3595e
    public String getDatabaseName() {
        return this.f10009b;
    }

    @Override // p050c4.InterfaceC3595e
    /* renamed from: o1 */
    public InterfaceC3594d mo12932o1() {
        return m13151b().m13154c(true);
    }

    @Override // p050c4.InterfaceC3595e
    public void setWriteAheadLoggingEnabled(boolean z11) {
        if (this.f10013f.isInitialized()) {
            m13151b().setWriteAheadLoggingEnabled(z11);
        }
        this.f10014g = z11;
    }
}
