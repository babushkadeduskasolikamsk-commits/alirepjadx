package androidx.room;

import android.database.Cursor;
import androidx.room.RoomDatabase;
import androidx.room.driver.C2667a;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p369io.CloseableKt;
import kotlin.text.StringsKt;
import p008a4.AbstractC0109b;
import p050c4.C3591a;
import p050c4.InterfaceC3594d;
import p050c4.InterfaceC3595e;

/* renamed from: androidx.room.e0 */
/* loaded from: classes.dex */
public class C2672e0 extends InterfaceC3595e.a {

    /* renamed from: h */
    public static final a f9793h = new a(null);

    /* renamed from: c */
    public C2663d f9794c;

    /* renamed from: d */
    public final List f9795d;

    /* renamed from: e */
    public final b f9796e;

    /* renamed from: f */
    public final String f9797f;

    /* renamed from: g */
    public final String f9798g;

    /* renamed from: androidx.room.e0$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final void m12868a(InterfaceC3594d db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            Cursor cursorMo12965s1 = db2.mo12965s1("SELECT name, type FROM sqlite_master WHERE type = 'table' OR type = 'view'");
            try {
                List listCreateListBuilder = CollectionsKt.createListBuilder();
                while (cursorMo12965s1.moveToNext()) {
                    String string = cursorMo12965s1.getString(0);
                    Intrinsics.checkNotNull(string);
                    if (!StringsKt.startsWith$default(string, "sqlite_", false, 2, (Object) null) && !Intrinsics.areEqual(string, "android_metadata")) {
                        listCreateListBuilder.add(TuplesKt.m57998to(string, Boolean.valueOf(Intrinsics.areEqual(cursorMo12965s1.getString(1), "view"))));
                    }
                }
                List<Pair> listBuild = CollectionsKt.build(listCreateListBuilder);
                CloseableKt.closeFinally(cursorMo12965s1, null);
                for (Pair pair : listBuild) {
                    String str = (String) pair.component1();
                    if (((Boolean) pair.component2()).booleanValue()) {
                        db2.mo12945B("DROP VIEW IF EXISTS " + str);
                    } else {
                        db2.mo12945B("DROP TABLE IF EXISTS " + str);
                    }
                }
            } finally {
            }
        }

        /* renamed from: b */
        public final boolean m12869b(InterfaceC3594d db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            Cursor cursorMo12965s1 = db2.mo12965s1("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
            try {
                boolean z11 = false;
                if (cursorMo12965s1.moveToFirst()) {
                    if (cursorMo12965s1.getInt(0) == 0) {
                        z11 = true;
                    }
                }
                CloseableKt.closeFinally(cursorMo12965s1, null);
                return z11;
            } finally {
            }
        }

        /* renamed from: c */
        public final boolean m12870c(InterfaceC3594d db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            Cursor cursorMo12965s1 = db2.mo12965s1("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'");
            try {
                boolean z11 = false;
                if (cursorMo12965s1.moveToFirst()) {
                    if (cursorMo12965s1.getInt(0) != 0) {
                        z11 = true;
                    }
                }
                CloseableKt.closeFinally(cursorMo12965s1, null);
                return z11;
            } finally {
            }
        }

        public a() {
        }
    }

    /* renamed from: androidx.room.e0$b */
    public static abstract class b {

        /* renamed from: a */
        public final int f9799a;

        public b(int i11) {
            this.f9799a = i11;
        }

        /* renamed from: a */
        public abstract void mo12871a(InterfaceC3594d interfaceC3594d);

        /* renamed from: b */
        public abstract void mo12872b(InterfaceC3594d interfaceC3594d);

        /* renamed from: c */
        public abstract void mo12873c(InterfaceC3594d interfaceC3594d);

        /* renamed from: d */
        public abstract void mo12874d(InterfaceC3594d interfaceC3594d);

        /* renamed from: e */
        public abstract void mo12875e(InterfaceC3594d interfaceC3594d);

        /* renamed from: f */
        public abstract void mo12876f(InterfaceC3594d interfaceC3594d);

        /* renamed from: g */
        public abstract c mo12877g(InterfaceC3594d interfaceC3594d);
    }

    /* renamed from: androidx.room.e0$c */
    /* loaded from: classes3.dex */
    public static class c {

        /* renamed from: a */
        public final boolean f9800a;

        /* renamed from: b */
        public final String f9801b;

        public c(boolean z11, String str) {
            this.f9800a = z11;
            this.f9801b = str;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2672e0(C2663d configuration, b delegate, String identityHash, String legacyHash) {
        super(delegate.f9799a);
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(identityHash, "identityHash");
        Intrinsics.checkNotNullParameter(legacyHash, "legacyHash");
        this.f9795d = configuration.f9754e;
        this.f9794c = configuration;
        this.f9796e = delegate;
        this.f9797f = identityHash;
        this.f9798g = legacyHash;
    }

    @Override // p050c4.InterfaceC3595e.a
    /* renamed from: b */
    public void mo12860b(InterfaceC3594d db2) {
        Intrinsics.checkNotNullParameter(db2, "db");
        super.mo12860b(db2);
    }

    @Override // p050c4.InterfaceC3595e.a
    /* renamed from: d */
    public void mo12861d(InterfaceC3594d db2) {
        Intrinsics.checkNotNullParameter(db2, "db");
        boolean zM12869b = f9793h.m12869b(db2);
        this.f9796e.mo12871a(db2);
        if (!zM12869b) {
            c cVarMo12877g = this.f9796e.mo12877g(db2);
            if (!cVarMo12877g.f9800a) {
                throw new IllegalStateException("Pre-packaged database has an invalid schema: " + cVarMo12877g.f9801b);
            }
        }
        m12867j(db2);
        this.f9796e.mo12873c(db2);
        List list = this.f9795d;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((RoomDatabase.AbstractC2629b) it.next()).m12659b(db2);
            }
        }
    }

    @Override // p050c4.InterfaceC3595e.a
    /* renamed from: e */
    public void mo12862e(InterfaceC3594d db2, int i11, int i12) {
        Intrinsics.checkNotNullParameter(db2, "db");
        mo12864g(db2, i11, i12);
    }

    @Override // p050c4.InterfaceC3595e.a
    /* renamed from: f */
    public void mo12863f(InterfaceC3594d db2) {
        Intrinsics.checkNotNullParameter(db2, "db");
        super.mo12863f(db2);
        m12865h(db2);
        this.f9796e.mo12874d(db2);
        List list = this.f9795d;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((RoomDatabase.AbstractC2629b) it.next()).mo12663f(db2);
            }
        }
        this.f9794c = null;
    }

    @Override // p050c4.InterfaceC3595e.a
    /* renamed from: g */
    public void mo12864g(InterfaceC3594d db2, int i11, int i12) {
        List listM12667d;
        Intrinsics.checkNotNullParameter(db2, "db");
        C2663d c2663d = this.f9794c;
        if (c2663d != null && (listM12667d = c2663d.f9753d.m12667d(i11, i12)) != null) {
            this.f9796e.mo12876f(db2);
            Iterator it = listM12667d.iterator();
            while (it.hasNext()) {
                ((AbstractC0109b) it.next()).m381a(new C2667a(db2));
            }
            c cVarMo12877g = this.f9796e.mo12877g(db2);
            if (cVarMo12877g.f9800a) {
                this.f9796e.mo12875e(db2);
                m12867j(db2);
                return;
            } else {
                throw new IllegalStateException("Migration didn't properly handle: " + cVarMo12877g.f9801b);
            }
        }
        C2663d c2663d2 = this.f9794c;
        if (c2663d2 == null || c2663d2.m12832e(i11, i12)) {
            throw new IllegalStateException("A migration from " + i11 + " to " + i12 + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(Migration ...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* methods.");
        }
        if (c2663d2.f9768s) {
            f9793h.m12868a(db2);
        } else {
            this.f9796e.mo12872b(db2);
        }
        List list = this.f9795d;
        if (list != null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                ((RoomDatabase.AbstractC2629b) it2.next()).m12661d(db2);
            }
        }
        this.f9796e.mo12871a(db2);
    }

    /* renamed from: h */
    public final void m12865h(InterfaceC3594d interfaceC3594d) {
        if (!f9793h.m12870c(interfaceC3594d)) {
            c cVarMo12877g = this.f9796e.mo12877g(interfaceC3594d);
            if (cVarMo12877g.f9800a) {
                this.f9796e.mo12875e(interfaceC3594d);
                m12867j(interfaceC3594d);
                return;
            } else {
                throw new IllegalStateException("Pre-packaged database has an invalid schema: " + cVarMo12877g.f9801b);
            }
        }
        Cursor cursorMo12946C1 = interfaceC3594d.mo12946C1(new C3591a("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1"));
        try {
            String string = cursorMo12946C1.moveToFirst() ? cursorMo12946C1.getString(0) : null;
            CloseableKt.closeFinally(cursorMo12946C1, null);
            if (Intrinsics.areEqual(this.f9797f, string) || Intrinsics.areEqual(this.f9798g, string)) {
                return;
            }
            throw new IllegalStateException("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: " + this.f9797f + ", found: " + string);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                CloseableKt.closeFinally(cursorMo12946C1, th2);
                throw th3;
            }
        }
    }

    /* renamed from: i */
    public final void m12866i(InterfaceC3594d interfaceC3594d) {
        interfaceC3594d.mo12945B("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
    }

    /* renamed from: j */
    public final void m12867j(InterfaceC3594d interfaceC3594d) {
        m12866i(interfaceC3594d);
        interfaceC3594d.mo12945B(C2646b0.m12761a(this.f9797f));
    }
}
