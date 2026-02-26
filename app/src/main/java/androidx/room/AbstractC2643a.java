package androidx.room;

import androidx.room.AbstractC2643a;
import androidx.room.AbstractC2648c0;
import androidx.room.RoomDatabase;
import androidx.room.util.AbstractC2749g;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.kotlin.konan.util.DependencyDownloader;
import p008a4.AbstractC0109b;
import p032b4.AbstractC3282a;
import p032b4.InterfaceC3283b;
import p032b4.InterfaceC3284c;
import p032b4.InterfaceC3286e;
import p803z3.C23316b;

/* renamed from: androidx.room.a */
/* loaded from: classes3.dex */
public abstract class AbstractC2643a {

    /* renamed from: c */
    public static final a f9686c = new a(null);

    /* renamed from: a */
    public boolean f9687a;

    /* renamed from: b */
    public boolean f9688b;

    /* renamed from: androidx.room.a$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: androidx.room.a$b */
    public final class b implements InterfaceC3284c {

        /* renamed from: a */
        public final InterfaceC3284c f9689a;

        /* renamed from: b */
        public final /* synthetic */ AbstractC2643a f9690b;

        /* renamed from: androidx.room.a$b$a */
        public static final class a implements Function1 {

            /* renamed from: a */
            public final /* synthetic */ String f9691a;

            public a(String str) {
                this.f9691a = str;
            }

            @Override // kotlin.jvm.functions.Function1
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Void invoke(Throwable error) {
                Intrinsics.checkNotNullParameter(error, "error");
                throw new IllegalStateException("Unable to open database '" + this.f9691a + "'. Was a proper path / name used in Room's database builder?", error);
            }
        }

        public b(AbstractC2643a abstractC2643a, InterfaceC3284c actual) {
            Intrinsics.checkNotNullParameter(actual, "actual");
            this.f9690b = abstractC2643a;
            this.f9689a = actual;
        }

        /* renamed from: d */
        public static final InterfaceC3283b m12752d(AbstractC2643a abstractC2643a, b bVar, String str) throws Exception {
            if (abstractC2643a.f9688b) {
                throw new IllegalStateException("Recursive database initialization detected. Did you try to use the database instance during initialization? Maybe in one of the callbacks?");
            }
            InterfaceC3283b interfaceC3283bMo12753a = bVar.f9689a.mo12753a(str);
            if (abstractC2643a.f9687a) {
                abstractC2643a.m12731g(interfaceC3283bMo12753a);
                return interfaceC3283bMo12753a;
            }
            try {
                abstractC2643a.f9688b = true;
                abstractC2643a.m12733i(interfaceC3283bMo12753a);
                return interfaceC3283bMo12753a;
            } finally {
                abstractC2643a.f9688b = false;
            }
        }

        @Override // p032b4.InterfaceC3284c
        /* renamed from: a */
        public InterfaceC3283b mo12753a(String fileName) {
            Intrinsics.checkNotNullParameter(fileName, "fileName");
            return m12754c(this.f9690b.mo12728A(fileName));
        }

        /* renamed from: c */
        public final InterfaceC3283b m12754c(final String str) {
            C23316b c23316b = new C23316b(str, (this.f9690b.f9687a || this.f9690b.f9688b || Intrinsics.areEqual(str, ":memory:")) ? false : true);
            final AbstractC2643a abstractC2643a = this.f9690b;
            return (InterfaceC3283b) c23316b.m73769b(new Function0() { // from class: androidx.room.b
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AbstractC2643a.b.m12752d(abstractC2643a, this, str);
                }
            }, new a(str));
        }
    }

    /* renamed from: androidx.room.a$c */
    public /* synthetic */ class c {

        /* renamed from: a */
        public static final /* synthetic */ int[] f9692a;

        static {
            int[] iArr = new int[RoomDatabase.JournalMode.values().length];
            try {
                iArr[RoomDatabase.JournalMode.TRUNCATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RoomDatabase.JournalMode.WRITE_AHEAD_LOGGING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f9692a = iArr;
        }
    }

    /* renamed from: A */
    public abstract String mo12728A(String str);

    /* renamed from: B */
    public final void m12729B(InterfaceC3283b interfaceC3283b) throws Exception {
        m12736l(interfaceC3283b);
        AbstractC3282a.m14926a(interfaceC3283b, C2646b0.m12761a(mo12742r().m12764c()));
    }

    /* renamed from: f */
    public final void m12730f(InterfaceC3283b interfaceC3283b) throws Exception {
        Object objM74317constructorimpl;
        AbstractC2648c0.a aVarMo12771j;
        if (m12744t(interfaceC3283b)) {
            InterfaceC3286e interfaceC3286eMo12822b2 = interfaceC3283b.mo12822b2("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1");
            try {
                String strMo12810y1 = interfaceC3286eMo12822b2.mo12806X1() ? interfaceC3286eMo12822b2.mo12810y1(0) : null;
                AutoCloseableKt.closeFinally(interfaceC3286eMo12822b2, null);
                if (Intrinsics.areEqual(mo12742r().m12764c(), strMo12810y1) || Intrinsics.areEqual(mo12742r().m12765d(), strMo12810y1)) {
                    return;
                }
                throw new IllegalStateException(("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: " + mo12742r().m12764c() + ", found: " + strMo12810y1).toString());
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    AutoCloseableKt.closeFinally(interfaceC3286eMo12822b2, th2);
                    throw th3;
                }
            }
        }
        AbstractC3282a.m14926a(interfaceC3283b, "BEGIN EXCLUSIVE TRANSACTION");
        try {
            Result.Companion companion = Result.INSTANCE;
            aVarMo12771j = mo12742r().mo12771j(interfaceC3283b);
        } catch (Throwable th4) {
            Result.Companion companion2 = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th4));
        }
        if (!aVarMo12771j.f9700a) {
            throw new IllegalStateException(("Pre-packaged database has an invalid schema: " + aVarMo12771j.f9701b).toString());
        }
        mo12742r().mo12769h(interfaceC3283b);
        m12729B(interfaceC3283b);
        objM74317constructorimpl = Result.m74317constructorimpl(Unit.INSTANCE);
        if (Result.m74324isSuccessimpl(objM74317constructorimpl)) {
            AbstractC3282a.m14926a(interfaceC3283b, "END TRANSACTION");
        }
        Throwable thM74320exceptionOrNullimpl = Result.m74320exceptionOrNullimpl(objM74317constructorimpl);
        if (thM74320exceptionOrNullimpl == null) {
            Result.m74316boximpl(objM74317constructorimpl);
        } else {
            AbstractC3282a.m14926a(interfaceC3283b, "ROLLBACK TRANSACTION");
            throw thM74320exceptionOrNullimpl;
        }
    }

    /* renamed from: g */
    public final void m12731g(InterfaceC3283b interfaceC3283b) throws Exception {
        m12735k(interfaceC3283b);
        m12732h(interfaceC3283b);
        mo12742r().mo12768g(interfaceC3283b);
    }

    /* renamed from: h */
    public final void m12732h(InterfaceC3283b interfaceC3283b) throws Exception {
        InterfaceC3286e interfaceC3286eMo12822b2 = interfaceC3283b.mo12822b2("PRAGMA busy_timeout");
        try {
            interfaceC3286eMo12822b2.mo12806X1();
            long j11 = interfaceC3286eMo12822b2.getLong(0);
            AutoCloseableKt.closeFinally(interfaceC3286eMo12822b2, null);
            if (j11 < DependencyDownloader.DEFAULT_ATTEMPT_INTERVAL_MS) {
                AbstractC3282a.m14926a(interfaceC3283b, "PRAGMA busy_timeout = 3000");
            }
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AutoCloseableKt.closeFinally(interfaceC3286eMo12822b2, th2);
                throw th3;
            }
        }
    }

    /* renamed from: i */
    public final void m12733i(InterfaceC3283b interfaceC3283b) throws Exception {
        Object objM74317constructorimpl;
        m12734j(interfaceC3283b);
        m12735k(interfaceC3283b);
        m12732h(interfaceC3283b);
        InterfaceC3286e interfaceC3286eMo12822b2 = interfaceC3283b.mo12822b2("PRAGMA user_version");
        try {
            interfaceC3286eMo12822b2.mo12806X1();
            int i11 = (int) interfaceC3286eMo12822b2.getLong(0);
            AutoCloseableKt.closeFinally(interfaceC3286eMo12822b2, null);
            if (i11 != mo12742r().m12766e()) {
                AbstractC3282a.m14926a(interfaceC3283b, "BEGIN EXCLUSIVE TRANSACTION");
                try {
                    Result.Companion companion = Result.INSTANCE;
                    if (i11 == 0) {
                        m12748x(interfaceC3283b);
                    } else {
                        m12749y(interfaceC3283b, i11, mo12742r().m12766e());
                    }
                    AbstractC3282a.m14926a(interfaceC3283b, "PRAGMA user_version = " + mo12742r().m12766e());
                    objM74317constructorimpl = Result.m74317constructorimpl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
                }
                if (Result.m74324isSuccessimpl(objM74317constructorimpl)) {
                    AbstractC3282a.m14926a(interfaceC3283b, "END TRANSACTION");
                }
                Throwable thM74320exceptionOrNullimpl = Result.m74320exceptionOrNullimpl(objM74317constructorimpl);
                if (thM74320exceptionOrNullimpl != null) {
                    AbstractC3282a.m14926a(interfaceC3283b, "ROLLBACK TRANSACTION");
                    throw thM74320exceptionOrNullimpl;
                }
            }
            m12750z(interfaceC3283b);
        } finally {
        }
    }

    /* renamed from: j */
    public final void m12734j(InterfaceC3283b interfaceC3283b) throws Exception {
        if (mo12739o().f9756g == RoomDatabase.JournalMode.WRITE_AHEAD_LOGGING) {
            AbstractC3282a.m14926a(interfaceC3283b, "PRAGMA journal_mode = WAL");
        } else {
            AbstractC3282a.m14926a(interfaceC3283b, "PRAGMA journal_mode = TRUNCATE");
        }
    }

    /* renamed from: k */
    public final void m12735k(InterfaceC3283b interfaceC3283b) throws Exception {
        if (mo12739o().f9756g == RoomDatabase.JournalMode.WRITE_AHEAD_LOGGING) {
            AbstractC3282a.m14926a(interfaceC3283b, "PRAGMA synchronous = NORMAL");
        } else {
            AbstractC3282a.m14926a(interfaceC3283b, "PRAGMA synchronous = FULL");
        }
    }

    /* renamed from: l */
    public final void m12736l(InterfaceC3283b interfaceC3283b) throws Exception {
        AbstractC3282a.m14926a(interfaceC3283b, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
    }

    /* renamed from: m */
    public final void m12737m(InterfaceC3283b interfaceC3283b) throws Exception {
        if (!mo12739o().f9768s) {
            mo12742r().mo12763b(interfaceC3283b);
            return;
        }
        InterfaceC3286e interfaceC3286eMo12822b2 = interfaceC3283b.mo12822b2("SELECT name, type FROM sqlite_master WHERE type = 'table' OR type = 'view'");
        try {
            List listCreateListBuilder = CollectionsKt.createListBuilder();
            while (interfaceC3286eMo12822b2.mo12806X1()) {
                String strMo12810y1 = interfaceC3286eMo12822b2.mo12810y1(0);
                if (!StringsKt.startsWith$default(strMo12810y1, "sqlite_", false, 2, (Object) null) && !Intrinsics.areEqual(strMo12810y1, "android_metadata")) {
                    listCreateListBuilder.add(TuplesKt.m57998to(strMo12810y1, Boolean.valueOf(Intrinsics.areEqual(interfaceC3286eMo12822b2.mo12810y1(1), "view"))));
                }
            }
            List<Pair> listBuild = CollectionsKt.build(listCreateListBuilder);
            AutoCloseableKt.closeFinally(interfaceC3286eMo12822b2, null);
            for (Pair pair : listBuild) {
                String str = (String) pair.component1();
                if (((Boolean) pair.component2()).booleanValue()) {
                    AbstractC3282a.m14926a(interfaceC3283b, "DROP VIEW IF EXISTS " + str);
                } else {
                    AbstractC3282a.m14926a(interfaceC3283b, "DROP TABLE IF EXISTS " + str);
                }
            }
        } finally {
        }
    }

    /* renamed from: n */
    public abstract List mo12738n();

    /* renamed from: o */
    public abstract C2663d mo12739o();

    /* renamed from: p */
    public final int m12740p(RoomDatabase.JournalMode journalMode) {
        Intrinsics.checkNotNullParameter(journalMode, "<this>");
        int i11 = c.f9692a[journalMode.ordinal()];
        if (i11 == 1) {
            return 1;
        }
        if (i11 == 2) {
            return 4;
        }
        throw new IllegalStateException(("Can't get max number of reader for journal mode '" + journalMode + '\'').toString());
    }

    /* renamed from: q */
    public final int m12741q(RoomDatabase.JournalMode journalMode) {
        Intrinsics.checkNotNullParameter(journalMode, "<this>");
        int i11 = c.f9692a[journalMode.ordinal()];
        if (i11 == 1 || i11 == 2) {
            return 1;
        }
        throw new IllegalStateException(("Can't get max number of writers for journal mode '" + journalMode + '\'').toString());
    }

    /* renamed from: r */
    public abstract AbstractC2648c0 mo12742r();

    /* renamed from: s */
    public final boolean m12743s(InterfaceC3283b interfaceC3283b) throws Exception {
        InterfaceC3286e interfaceC3286eMo12822b2 = interfaceC3283b.mo12822b2("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
        try {
            boolean z11 = false;
            if (interfaceC3286eMo12822b2.mo12806X1()) {
                if (interfaceC3286eMo12822b2.getLong(0) == 0) {
                    z11 = true;
                }
            }
            AutoCloseableKt.closeFinally(interfaceC3286eMo12822b2, null);
            return z11;
        } finally {
        }
    }

    /* renamed from: t */
    public final boolean m12744t(InterfaceC3283b interfaceC3283b) throws Exception {
        InterfaceC3286e interfaceC3286eMo12822b2 = interfaceC3283b.mo12822b2("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name = 'room_master_table'");
        try {
            boolean z11 = false;
            if (interfaceC3286eMo12822b2.mo12806X1()) {
                if (interfaceC3286eMo12822b2.getLong(0) != 0) {
                    z11 = true;
                }
            }
            AutoCloseableKt.closeFinally(interfaceC3286eMo12822b2, null);
            return z11;
        } finally {
        }
    }

    /* renamed from: u */
    public final void m12745u(InterfaceC3283b interfaceC3283b) {
        Iterator it = mo12738n().iterator();
        while (it.hasNext()) {
            ((RoomDatabase.AbstractC2629b) it.next()).m12658a(interfaceC3283b);
        }
    }

    /* renamed from: v */
    public final void m12746v(InterfaceC3283b interfaceC3283b) {
        Iterator it = mo12738n().iterator();
        while (it.hasNext()) {
            ((RoomDatabase.AbstractC2629b) it.next()).m12660c(interfaceC3283b);
        }
    }

    /* renamed from: w */
    public final void m12747w(InterfaceC3283b interfaceC3283b) {
        Iterator it = mo12738n().iterator();
        while (it.hasNext()) {
            ((RoomDatabase.AbstractC2629b) it.next()).m12662e(interfaceC3283b);
        }
    }

    /* renamed from: x */
    public final void m12748x(InterfaceC3283b connection) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        boolean zM12743s = m12743s(connection);
        mo12742r().mo12762a(connection);
        if (!zM12743s) {
            AbstractC2648c0.a aVarMo12771j = mo12742r().mo12771j(connection);
            if (!aVarMo12771j.f9700a) {
                throw new IllegalStateException(("Pre-packaged database has an invalid schema: " + aVarMo12771j.f9701b).toString());
            }
        }
        m12729B(connection);
        mo12742r().mo12767f(connection);
        m12745u(connection);
    }

    /* renamed from: y */
    public final void m12749y(InterfaceC3283b connection, int i11, int i12) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        List listM13034b = AbstractC2749g.m13034b(mo12739o().f9753d, i11, i12);
        if (listM13034b == null) {
            if (!AbstractC2749g.m13036d(mo12739o(), i11, i12)) {
                m12737m(connection);
                m12746v(connection);
                mo12742r().mo12762a(connection);
                return;
            } else {
                throw new IllegalStateException(("A migration from " + i11 + " to " + i12 + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* functions.").toString());
            }
        }
        mo12742r().mo12770i(connection);
        Iterator it = listM13034b.iterator();
        while (it.hasNext()) {
            ((AbstractC0109b) it.next()).m381a(connection);
        }
        AbstractC2648c0.a aVarMo12771j = mo12742r().mo12771j(connection);
        if (aVarMo12771j.f9700a) {
            mo12742r().mo12769h(connection);
            m12729B(connection);
        } else {
            throw new IllegalStateException(("Migration didn't properly handle: " + aVarMo12771j.f9701b).toString());
        }
    }

    /* renamed from: z */
    public final void m12750z(InterfaceC3283b connection) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        m12730f(connection);
        mo12742r().mo12768g(connection);
        m12747w(connection);
        this.f9687a = true;
    }
}
