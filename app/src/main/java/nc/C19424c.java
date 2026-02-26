package nc;

import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentGroupDO;
import com.alibaba.p065ut.abtest.internal.database.ABDataObject;
import p491pc.AbstractC20130a;

/* renamed from: nc.c */
/* loaded from: classes4.dex */
public class C19424c extends AbstractC20130a {
    /* renamed from: k */
    public static void m62291k(SQLiteDatabase sQLiteDatabase, boolean z11) throws SQLException {
        sQLiteDatabase.execSQL("CREATE TABLE " + (z11 ? "IF NOT EXISTS " : "") + "\"experiment_groups\" (id INTEGER PRIMARY KEY, " + ExperimentGroupDO.COLUMN_KEY + " VARCHAR(2048) NOT NULL, type INTEGER NOT NULL, " + ExperimentGroupDO.COLUMN_BEGIN_TIME + " INTEGER NOT NULL, " + ExperimentGroupDO.COLUMN_END_TIME + " INTEGER NOT NULL, data TEXT, " + ExperimentGroupDO.COLUMN_HIT_COUNT + " INTEGER NOT NULL DEFAULT 0, " + ABDataObject.COLUMN_CREATE_TIME + " INTEGER, " + ABDataObject.COLUMN_MODIFIED_TIME + " INTEGER, " + ABDataObject.COLUMN_OWNER_ID + " VARCHAR(64) )");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS experiment_groups_key_owner_id_idx ON experiment_groups(key,owner_id)");
    }

    /* renamed from: l */
    public static void m62292l(SQLiteDatabase sQLiteDatabase, boolean z11) throws SQLException {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("DROP TABLE ");
        sb2.append(z11 ? "IF EXISTS " : "");
        sb2.append("\"");
        sb2.append("experiment_groups");
        sb2.append("\"");
        sQLiteDatabase.execSQL(sb2.toString());
    }

    @Override // p491pc.AbstractC20133d
    /* renamed from: c */
    public String mo62293c() {
        return "experiment_groups";
    }

    @Override // p491pc.AbstractC20133d
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public ExperimentGroupDO mo62294g(Cursor cursor) {
        return new ExperimentGroupDO(cursor);
    }
}
