package p348jz;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.Arrays;
import java.util.List;

/* renamed from: jz.v0 */
/* loaded from: classes.dex */
public final class C17611v0 extends SQLiteOpenHelper {

    /* renamed from: c */
    public static final String f50787c = "INSERT INTO global_log_event_state VALUES (" + System.currentTimeMillis() + ")";

    /* renamed from: d */
    public static int f50788d = 7;

    /* renamed from: e */
    public static final a f50789e;

    /* renamed from: f */
    public static final a f50790f;

    /* renamed from: g */
    public static final a f50791g;

    /* renamed from: h */
    public static final a f50792h;

    /* renamed from: i */
    public static final a f50793i;

    /* renamed from: j */
    public static final a f50794j;

    /* renamed from: k */
    public static final a f50795k;

    /* renamed from: l */
    public static final List f50796l;

    /* renamed from: a */
    public final int f50797a;

    /* renamed from: b */
    public boolean f50798b;

    /* renamed from: jz.v0$a */
    public interface a {
        /* renamed from: a */
        void mo57459a(SQLiteDatabase sQLiteDatabase);
    }

    static {
        a aVar = new a() { // from class: jz.o0
            @Override // p348jz.C17611v0.a
            /* renamed from: a */
            public final void mo57459a(SQLiteDatabase sQLiteDatabase) throws SQLException {
                C17611v0.m57460a(sQLiteDatabase);
            }
        };
        f50789e = aVar;
        a aVar2 = new a() { // from class: jz.p0
            @Override // p348jz.C17611v0.a
            /* renamed from: a */
            public final void mo57459a(SQLiteDatabase sQLiteDatabase) throws SQLException {
                C17611v0.m57465h(sQLiteDatabase);
            }
        };
        f50790f = aVar2;
        a aVar3 = new a() { // from class: jz.q0
            @Override // p348jz.C17611v0.a
            /* renamed from: a */
            public final void mo57459a(SQLiteDatabase sQLiteDatabase) throws SQLException {
                sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN payload_encoding TEXT");
            }
        };
        f50791g = aVar3;
        a aVar4 = new a() { // from class: jz.r0
            @Override // p348jz.C17611v0.a
            /* renamed from: a */
            public final void mo57459a(SQLiteDatabase sQLiteDatabase) throws SQLException {
                C17611v0.m57466i(sQLiteDatabase);
            }
        };
        f50792h = aVar4;
        a aVar5 = new a() { // from class: jz.s0
            @Override // p348jz.C17611v0.a
            /* renamed from: a */
            public final void mo57459a(SQLiteDatabase sQLiteDatabase) throws SQLException {
                C17611v0.m57463e(sQLiteDatabase);
            }
        };
        f50793i = aVar5;
        a aVar6 = new a() { // from class: jz.t0
            @Override // p348jz.C17611v0.a
            /* renamed from: a */
            public final void mo57459a(SQLiteDatabase sQLiteDatabase) throws SQLException {
                sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN product_id INTEGER");
            }
        };
        f50794j = aVar6;
        a aVar7 = new a() { // from class: jz.u0
            @Override // p348jz.C17611v0.a
            /* renamed from: a */
            public final void mo57459a(SQLiteDatabase sQLiteDatabase) throws SQLException {
                C17611v0.m57461b(sQLiteDatabase);
            }
        };
        f50795k = aVar7;
        f50796l = Arrays.asList(aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7);
    }

    public C17611v0(Context context, String str, int i11) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, i11);
        this.f50798b = false;
        this.f50797a = i11;
    }

    /* renamed from: a */
    public static /* synthetic */ void m57460a(SQLiteDatabase sQLiteDatabase) throws SQLException {
        sQLiteDatabase.execSQL("CREATE TABLE events (_id INTEGER PRIMARY KEY, context_id INTEGER NOT NULL, transport_name TEXT NOT NULL, timestamp_ms INTEGER NOT NULL, uptime_ms INTEGER NOT NULL, payload BLOB NOT NULL, code INTEGER, num_attempts INTEGER NOT NULL,FOREIGN KEY (context_id) REFERENCES transport_contexts(_id) ON DELETE CASCADE)");
        sQLiteDatabase.execSQL("CREATE TABLE event_metadata (_id INTEGER PRIMARY KEY, event_id INTEGER NOT NULL, name TEXT NOT NULL, value TEXT NOT NULL,FOREIGN KEY (event_id) REFERENCES events(_id) ON DELETE CASCADE)");
        sQLiteDatabase.execSQL("CREATE TABLE transport_contexts (_id INTEGER PRIMARY KEY, backend_name TEXT NOT NULL, priority INTEGER NOT NULL, next_request_ms INTEGER NOT NULL)");
        sQLiteDatabase.execSQL("CREATE INDEX events_backend_id on events(context_id)");
        sQLiteDatabase.execSQL("CREATE UNIQUE INDEX contexts_backend_priority on transport_contexts(backend_name, priority)");
    }

    /* renamed from: b */
    public static /* synthetic */ void m57461b(SQLiteDatabase sQLiteDatabase) throws SQLException {
        sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN pseudonymous_id TEXT");
        sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN experiment_ids_clear_blob BLOB");
        sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN experiment_ids_encrypted_blob BLOB");
    }

    /* renamed from: e */
    public static /* synthetic */ void m57463e(SQLiteDatabase sQLiteDatabase) throws SQLException {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS log_event_dropped");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS global_log_event_state");
        sQLiteDatabase.execSQL("CREATE TABLE log_event_dropped (log_source VARCHAR(45) NOT NULL,reason INTEGER NOT NULL,events_dropped_count BIGINT NOT NULL,PRIMARY KEY(log_source, reason))");
        sQLiteDatabase.execSQL("CREATE TABLE global_log_event_state (last_metrics_upload_ms BIGINT PRIMARY KEY)");
        sQLiteDatabase.execSQL(f50787c);
    }

    /* renamed from: h */
    public static /* synthetic */ void m57465h(SQLiteDatabase sQLiteDatabase) throws SQLException {
        sQLiteDatabase.execSQL("ALTER TABLE transport_contexts ADD COLUMN extras BLOB");
        sQLiteDatabase.execSQL("CREATE UNIQUE INDEX contexts_backend_priority_extras on transport_contexts(backend_name, priority, extras)");
        sQLiteDatabase.execSQL("DROP INDEX contexts_backend_priority");
    }

    /* renamed from: i */
    public static /* synthetic */ void m57466i(SQLiteDatabase sQLiteDatabase) throws SQLException {
        sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN inline BOOLEAN NOT NULL DEFAULT 1");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS event_payloads");
        sQLiteDatabase.execSQL("CREATE TABLE event_payloads (sequence_num INTEGER NOT NULL, event_id INTEGER NOT NULL, bytes BLOB NOT NULL,FOREIGN KEY (event_id) REFERENCES events(_id) ON DELETE CASCADE,PRIMARY KEY (sequence_num, event_id))");
    }

    /* renamed from: j */
    public final void m57467j(SQLiteDatabase sQLiteDatabase) {
        if (this.f50798b) {
            return;
        }
        onConfigure(sQLiteDatabase);
    }

    /* renamed from: k */
    public final void m57468k(SQLiteDatabase sQLiteDatabase, int i11) {
        m57467j(sQLiteDatabase);
        m57469m(sQLiteDatabase, 0, i11);
    }

    /* renamed from: m */
    public final void m57469m(SQLiteDatabase sQLiteDatabase, int i11, int i12) {
        List list = f50796l;
        if (i12 <= list.size()) {
            while (i11 < i12) {
                ((a) f50796l.get(i11)).mo57459a(sQLiteDatabase);
                i11++;
            }
            return;
        }
        throw new IllegalArgumentException("Migration from " + i11 + " to " + i12 + " was requested, but cannot be performed. Only " + list.size() + " migrations are provided");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onConfigure(SQLiteDatabase sQLiteDatabase) {
        this.f50798b = true;
        sQLiteDatabase.rawQuery("PRAGMA busy_timeout=0;", new String[0]).close();
        sQLiteDatabase.setForeignKeyConstraintsEnabled(true);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        m57468k(sQLiteDatabase, this.f50797a);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i11, int i12) throws SQLException {
        sQLiteDatabase.execSQL("DROP TABLE events");
        sQLiteDatabase.execSQL("DROP TABLE event_metadata");
        sQLiteDatabase.execSQL("DROP TABLE transport_contexts");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS event_payloads");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS log_event_dropped");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS global_log_event_state");
        m57468k(sQLiteDatabase, i12);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onOpen(SQLiteDatabase sQLiteDatabase) {
        m57467j(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i11, int i12) {
        m57467j(sQLiteDatabase);
        m57469m(sQLiteDatabase, i11, i12);
    }
}
