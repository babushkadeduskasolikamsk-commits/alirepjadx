package androidx.work.impl;

import androidx.room.C2663d;
import androidx.room.C2672e0;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.util.AbstractC2744b;
import androidx.room.util.TableInfo;
import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentGroupDO;
import com.p125uc.webview.export.extension.UCCore;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p050c4.InterfaceC3594d;
import p050c4.InterfaceC3595e;
import p667v4.AbstractC22374h;
import p667v4.C22366a0;
import p667v4.C22369c;
import p667v4.C22372f;
import p667v4.C22377k;
import p667v4.C22382p;
import p667v4.C22385s;
import p667v4.C22389w;
import p667v4.InterfaceC22367b;
import p667v4.InterfaceC22371e;
import p667v4.InterfaceC22373g;
import p667v4.InterfaceC22376j;
import p667v4.InterfaceC22381o;
import p667v4.InterfaceC22384r;
import p667v4.InterfaceC22388v;
import p667v4.InterfaceC22392z;

/* loaded from: classes.dex */
public final class WorkDatabase_Impl extends WorkDatabase {

    /* renamed from: q */
    public volatile InterfaceC22388v f10622q;

    /* renamed from: r */
    public volatile InterfaceC22367b f10623r;

    /* renamed from: s */
    public volatile InterfaceC22392z f10624s;

    /* renamed from: t */
    public volatile InterfaceC22376j f10625t;

    /* renamed from: u */
    public volatile InterfaceC22381o f10626u;

    /* renamed from: v */
    public volatile InterfaceC22384r f10627v;

    /* renamed from: w */
    public volatile InterfaceC22371e f10628w;

    @Override // androidx.room.RoomDatabase
    /* renamed from: D */
    public Set mo12611D() {
        return new HashSet();
    }

    @Override // androidx.room.RoomDatabase
    /* renamed from: G */
    public Map mo12614G() {
        HashMap map = new HashMap();
        map.put(InterfaceC22388v.class, C22389w.m71372w());
        map.put(InterfaceC22367b.class, C22369c.m71301e());
        map.put(InterfaceC22392z.class, C22366a0.m71281e());
        map.put(InterfaceC22376j.class, C22377k.m71320h());
        map.put(InterfaceC22381o.class, C22382p.m71329c());
        map.put(InterfaceC22384r.class, C22385s.m71336d());
        map.put(InterfaceC22371e.class, C22372f.m71307c());
        map.put(InterfaceC22373g.class, AbstractC22374h.m71309a());
        return map;
    }

    @Override // androidx.work.impl.WorkDatabase
    /* renamed from: f0 */
    public InterfaceC22367b mo13798f0() {
        InterfaceC22367b interfaceC22367b;
        if (this.f10623r != null) {
            return this.f10623r;
        }
        synchronized (this) {
            try {
                if (this.f10623r == null) {
                    this.f10623r = new C22369c(this);
                }
                interfaceC22367b = this.f10623r;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceC22367b;
    }

    @Override // androidx.work.impl.WorkDatabase
    /* renamed from: g0 */
    public InterfaceC22371e mo13799g0() {
        InterfaceC22371e interfaceC22371e;
        if (this.f10628w != null) {
            return this.f10628w;
        }
        synchronized (this) {
            try {
                if (this.f10628w == null) {
                    this.f10628w = new C22372f(this);
                }
                interfaceC22371e = this.f10628w;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceC22371e;
    }

    @Override // androidx.work.impl.WorkDatabase
    /* renamed from: h0 */
    public InterfaceC22376j mo13800h0() {
        InterfaceC22376j interfaceC22376j;
        if (this.f10625t != null) {
            return this.f10625t;
        }
        synchronized (this) {
            try {
                if (this.f10625t == null) {
                    this.f10625t = new C22377k(this);
                }
                interfaceC22376j = this.f10625t;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceC22376j;
    }

    @Override // androidx.work.impl.WorkDatabase
    /* renamed from: i0 */
    public InterfaceC22381o mo13801i0() {
        InterfaceC22381o interfaceC22381o;
        if (this.f10626u != null) {
            return this.f10626u;
        }
        synchronized (this) {
            try {
                if (this.f10626u == null) {
                    this.f10626u = new C22382p(this);
                }
                interfaceC22381o = this.f10626u;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceC22381o;
    }

    @Override // androidx.work.impl.WorkDatabase
    /* renamed from: j0 */
    public InterfaceC22384r mo13802j0() {
        InterfaceC22384r interfaceC22384r;
        if (this.f10627v != null) {
            return this.f10627v;
        }
        synchronized (this) {
            try {
                if (this.f10627v == null) {
                    this.f10627v = new C22385s(this);
                }
                interfaceC22384r = this.f10627v;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceC22384r;
    }

    @Override // androidx.work.impl.WorkDatabase
    /* renamed from: k0 */
    public InterfaceC22388v mo13803k0() {
        InterfaceC22388v interfaceC22388v;
        if (this.f10622q != null) {
            return this.f10622q;
        }
        synchronized (this) {
            try {
                if (this.f10622q == null) {
                    this.f10622q = new C22389w(this);
                }
                interfaceC22388v = this.f10622q;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceC22388v;
    }

    @Override // androidx.work.impl.WorkDatabase
    /* renamed from: l0 */
    public InterfaceC22392z mo13804l0() {
        InterfaceC22392z interfaceC22392z;
        if (this.f10624s != null) {
            return this.f10624s;
        }
        synchronized (this) {
            try {
                if (this.f10624s == null) {
                    this.f10624s = new C22366a0(this);
                }
                interfaceC22392z = this.f10624s;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceC22392z;
    }

    @Override // androidx.room.RoomDatabase
    /* renamed from: r */
    public InvalidationTracker mo12642r() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "Dependency", "WorkSpec", "WorkTag", "SystemIdInfo", "WorkName", "WorkProgress", "Preference");
    }

    @Override // androidx.room.RoomDatabase
    /* renamed from: t */
    public InterfaceC3595e mo12644t(C2663d c2663d) {
        return c2663d.f9752c.mo12983a(InterfaceC3595e.b.m15689a(c2663d.f9750a).m15693d(c2663d.f9751b).m15692c(new C2672e0(c2663d, new C2932a(16), "5181942b9ebc31ce68dacb56c16fd79f", "ae2044fb577e65ee8bb576ca48a2f06e")).m15691b());
    }

    @Override // androidx.room.RoomDatabase
    /* renamed from: w */
    public List mo12646w(Map map) {
        return Arrays.asList(new C2945c0(), new C2947d0());
    }

    /* renamed from: androidx.work.impl.WorkDatabase_Impl$a */
    public class C2932a extends C2672e0.b {
        public C2932a(int i11) {
            super(i11);
        }

        @Override // androidx.room.C2672e0.b
        /* renamed from: a */
        public void mo12871a(InterfaceC3594d interfaceC3594d) {
            interfaceC3594d.mo12945B("CREATE TABLE IF NOT EXISTS `Dependency` (`work_spec_id` TEXT NOT NULL, `prerequisite_id` TEXT NOT NULL, PRIMARY KEY(`work_spec_id`, `prerequisite_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE , FOREIGN KEY(`prerequisite_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            interfaceC3594d.mo12945B("CREATE INDEX IF NOT EXISTS `index_Dependency_work_spec_id` ON `Dependency` (`work_spec_id`)");
            interfaceC3594d.mo12945B("CREATE INDEX IF NOT EXISTS `index_Dependency_prerequisite_id` ON `Dependency` (`prerequisite_id`)");
            interfaceC3594d.mo12945B("CREATE TABLE IF NOT EXISTS `WorkSpec` (`id` TEXT NOT NULL, `state` INTEGER NOT NULL, `worker_class_name` TEXT NOT NULL, `input_merger_class_name` TEXT, `input` BLOB NOT NULL, `output` BLOB NOT NULL, `initial_delay` INTEGER NOT NULL, `interval_duration` INTEGER NOT NULL, `flex_duration` INTEGER NOT NULL, `run_attempt_count` INTEGER NOT NULL, `backoff_policy` INTEGER NOT NULL, `backoff_delay_duration` INTEGER NOT NULL, `last_enqueue_time` INTEGER NOT NULL, `minimum_retention_duration` INTEGER NOT NULL, `schedule_requested_at` INTEGER NOT NULL, `run_in_foreground` INTEGER NOT NULL, `out_of_quota_policy` INTEGER NOT NULL, `period_count` INTEGER NOT NULL DEFAULT 0, `generation` INTEGER NOT NULL DEFAULT 0, `required_network_type` INTEGER NOT NULL, `requires_charging` INTEGER NOT NULL, `requires_device_idle` INTEGER NOT NULL, `requires_battery_not_low` INTEGER NOT NULL, `requires_storage_not_low` INTEGER NOT NULL, `trigger_content_update_delay` INTEGER NOT NULL, `trigger_max_content_delay` INTEGER NOT NULL, `content_uri_triggers` BLOB NOT NULL, PRIMARY KEY(`id`))");
            interfaceC3594d.mo12945B("CREATE INDEX IF NOT EXISTS `index_WorkSpec_schedule_requested_at` ON `WorkSpec` (`schedule_requested_at`)");
            interfaceC3594d.mo12945B("CREATE INDEX IF NOT EXISTS `index_WorkSpec_last_enqueue_time` ON `WorkSpec` (`last_enqueue_time`)");
            interfaceC3594d.mo12945B("CREATE TABLE IF NOT EXISTS `WorkTag` (`tag` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`tag`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            interfaceC3594d.mo12945B("CREATE INDEX IF NOT EXISTS `index_WorkTag_work_spec_id` ON `WorkTag` (`work_spec_id`)");
            interfaceC3594d.mo12945B("CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `generation` INTEGER NOT NULL DEFAULT 0, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`, `generation`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            interfaceC3594d.mo12945B("CREATE TABLE IF NOT EXISTS `WorkName` (`name` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`name`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            interfaceC3594d.mo12945B("CREATE INDEX IF NOT EXISTS `index_WorkName_work_spec_id` ON `WorkName` (`work_spec_id`)");
            interfaceC3594d.mo12945B("CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            interfaceC3594d.mo12945B("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
            interfaceC3594d.mo12945B("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            interfaceC3594d.mo12945B("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '5181942b9ebc31ce68dacb56c16fd79f')");
        }

        @Override // androidx.room.C2672e0.b
        /* renamed from: b */
        public void mo12872b(InterfaceC3594d interfaceC3594d) {
            interfaceC3594d.mo12945B("DROP TABLE IF EXISTS `Dependency`");
            interfaceC3594d.mo12945B("DROP TABLE IF EXISTS `WorkSpec`");
            interfaceC3594d.mo12945B("DROP TABLE IF EXISTS `WorkTag`");
            interfaceC3594d.mo12945B("DROP TABLE IF EXISTS `SystemIdInfo`");
            interfaceC3594d.mo12945B("DROP TABLE IF EXISTS `WorkName`");
            interfaceC3594d.mo12945B("DROP TABLE IF EXISTS `WorkProgress`");
            interfaceC3594d.mo12945B("DROP TABLE IF EXISTS `Preference`");
            if (WorkDatabase_Impl.this.f9620j != null) {
                int size = WorkDatabase_Impl.this.f9620j.size();
                for (int i11 = 0; i11 < size; i11++) {
                    ((RoomDatabase.AbstractC2629b) WorkDatabase_Impl.this.f9620j.get(i11)).m12661d(interfaceC3594d);
                }
            }
        }

        @Override // androidx.room.C2672e0.b
        /* renamed from: c */
        public void mo12873c(InterfaceC3594d interfaceC3594d) {
            if (WorkDatabase_Impl.this.f9620j != null) {
                int size = WorkDatabase_Impl.this.f9620j.size();
                for (int i11 = 0; i11 < size; i11++) {
                    ((RoomDatabase.AbstractC2629b) WorkDatabase_Impl.this.f9620j.get(i11)).m12659b(interfaceC3594d);
                }
            }
        }

        @Override // androidx.room.C2672e0.b
        /* renamed from: d */
        public void mo12874d(InterfaceC3594d interfaceC3594d) {
            WorkDatabase_Impl.this.f9611a = interfaceC3594d;
            interfaceC3594d.mo12945B("PRAGMA foreign_keys = ON");
            WorkDatabase_Impl.this.m12625R(interfaceC3594d);
            if (WorkDatabase_Impl.this.f9620j != null) {
                int size = WorkDatabase_Impl.this.f9620j.size();
                for (int i11 = 0; i11 < size; i11++) {
                    ((RoomDatabase.AbstractC2629b) WorkDatabase_Impl.this.f9620j.get(i11)).mo12663f(interfaceC3594d);
                }
            }
        }

        @Override // androidx.room.C2672e0.b
        /* renamed from: f */
        public void mo12876f(InterfaceC3594d interfaceC3594d) {
            AbstractC2744b.m13019b(interfaceC3594d);
        }

        @Override // androidx.room.C2672e0.b
        /* renamed from: g */
        public C2672e0.c mo12877g(InterfaceC3594d interfaceC3594d) {
            HashMap map = new HashMap(2);
            map.put("work_spec_id", new TableInfo.C2739a("work_spec_id", "TEXT", true, 1, null, 1));
            map.put("prerequisite_id", new TableInfo.C2739a("prerequisite_id", "TEXT", true, 2, null, 1));
            HashSet hashSet = new HashSet(2);
            hashSet.add(new TableInfo.C2741c("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            hashSet.add(new TableInfo.C2741c("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("prerequisite_id"), Arrays.asList("id")));
            HashSet hashSet2 = new HashSet(2);
            hashSet2.add(new TableInfo.C2742d("index_Dependency_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
            hashSet2.add(new TableInfo.C2742d("index_Dependency_prerequisite_id", false, Arrays.asList("prerequisite_id"), Arrays.asList("ASC")));
            TableInfo tableInfo = new TableInfo("Dependency", map, hashSet, hashSet2);
            TableInfo tableInfoM13009a = TableInfo.m13009a(interfaceC3594d, "Dependency");
            if (!tableInfo.equals(tableInfoM13009a)) {
                return new C2672e0.c(false, "Dependency(androidx.work.impl.model.Dependency).\n Expected:\n" + tableInfo + "\n Found:\n" + tableInfoM13009a);
            }
            HashMap map2 = new HashMap(27);
            map2.put("id", new TableInfo.C2739a("id", "TEXT", true, 1, null, 1));
            map2.put("state", new TableInfo.C2739a("state", "INTEGER", true, 0, null, 1));
            map2.put("worker_class_name", new TableInfo.C2739a("worker_class_name", "TEXT", true, 0, null, 1));
            map2.put("input_merger_class_name", new TableInfo.C2739a("input_merger_class_name", "TEXT", false, 0, null, 1));
            map2.put("input", new TableInfo.C2739a("input", "BLOB", true, 0, null, 1));
            map2.put("output", new TableInfo.C2739a("output", "BLOB", true, 0, null, 1));
            map2.put("initial_delay", new TableInfo.C2739a("initial_delay", "INTEGER", true, 0, null, 1));
            map2.put("interval_duration", new TableInfo.C2739a("interval_duration", "INTEGER", true, 0, null, 1));
            map2.put("flex_duration", new TableInfo.C2739a("flex_duration", "INTEGER", true, 0, null, 1));
            map2.put("run_attempt_count", new TableInfo.C2739a("run_attempt_count", "INTEGER", true, 0, null, 1));
            map2.put("backoff_policy", new TableInfo.C2739a("backoff_policy", "INTEGER", true, 0, null, 1));
            map2.put("backoff_delay_duration", new TableInfo.C2739a("backoff_delay_duration", "INTEGER", true, 0, null, 1));
            map2.put("last_enqueue_time", new TableInfo.C2739a("last_enqueue_time", "INTEGER", true, 0, null, 1));
            map2.put("minimum_retention_duration", new TableInfo.C2739a("minimum_retention_duration", "INTEGER", true, 0, null, 1));
            map2.put("schedule_requested_at", new TableInfo.C2739a("schedule_requested_at", "INTEGER", true, 0, null, 1));
            map2.put("run_in_foreground", new TableInfo.C2739a("run_in_foreground", "INTEGER", true, 0, null, 1));
            map2.put("out_of_quota_policy", new TableInfo.C2739a("out_of_quota_policy", "INTEGER", true, 0, null, 1));
            map2.put("period_count", new TableInfo.C2739a("period_count", "INTEGER", true, 0, "0", 1));
            map2.put("generation", new TableInfo.C2739a("generation", "INTEGER", true, 0, "0", 1));
            map2.put("required_network_type", new TableInfo.C2739a("required_network_type", "INTEGER", true, 0, null, 1));
            map2.put("requires_charging", new TableInfo.C2739a("requires_charging", "INTEGER", true, 0, null, 1));
            map2.put("requires_device_idle", new TableInfo.C2739a("requires_device_idle", "INTEGER", true, 0, null, 1));
            map2.put("requires_battery_not_low", new TableInfo.C2739a("requires_battery_not_low", "INTEGER", true, 0, null, 1));
            map2.put("requires_storage_not_low", new TableInfo.C2739a("requires_storage_not_low", "INTEGER", true, 0, null, 1));
            map2.put("trigger_content_update_delay", new TableInfo.C2739a("trigger_content_update_delay", "INTEGER", true, 0, null, 1));
            map2.put("trigger_max_content_delay", new TableInfo.C2739a("trigger_max_content_delay", "INTEGER", true, 0, null, 1));
            map2.put("content_uri_triggers", new TableInfo.C2739a("content_uri_triggers", "BLOB", true, 0, null, 1));
            HashSet hashSet3 = new HashSet(0);
            HashSet hashSet4 = new HashSet(2);
            hashSet4.add(new TableInfo.C2742d("index_WorkSpec_schedule_requested_at", false, Arrays.asList("schedule_requested_at"), Arrays.asList("ASC")));
            hashSet4.add(new TableInfo.C2742d("index_WorkSpec_last_enqueue_time", false, Arrays.asList("last_enqueue_time"), Arrays.asList("ASC")));
            TableInfo tableInfo2 = new TableInfo("WorkSpec", map2, hashSet3, hashSet4);
            TableInfo tableInfoM13009a2 = TableInfo.m13009a(interfaceC3594d, "WorkSpec");
            if (!tableInfo2.equals(tableInfoM13009a2)) {
                return new C2672e0.c(false, "WorkSpec(androidx.work.impl.model.WorkSpec).\n Expected:\n" + tableInfo2 + "\n Found:\n" + tableInfoM13009a2);
            }
            HashMap map3 = new HashMap(2);
            map3.put("tag", new TableInfo.C2739a("tag", "TEXT", true, 1, null, 1));
            map3.put("work_spec_id", new TableInfo.C2739a("work_spec_id", "TEXT", true, 2, null, 1));
            HashSet hashSet5 = new HashSet(1);
            hashSet5.add(new TableInfo.C2741c("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            HashSet hashSet6 = new HashSet(1);
            hashSet6.add(new TableInfo.C2742d("index_WorkTag_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
            TableInfo tableInfo3 = new TableInfo("WorkTag", map3, hashSet5, hashSet6);
            TableInfo tableInfoM13009a3 = TableInfo.m13009a(interfaceC3594d, "WorkTag");
            if (!tableInfo3.equals(tableInfoM13009a3)) {
                return new C2672e0.c(false, "WorkTag(androidx.work.impl.model.WorkTag).\n Expected:\n" + tableInfo3 + "\n Found:\n" + tableInfoM13009a3);
            }
            HashMap map4 = new HashMap(3);
            map4.put("work_spec_id", new TableInfo.C2739a("work_spec_id", "TEXT", true, 1, null, 1));
            map4.put("generation", new TableInfo.C2739a("generation", "INTEGER", true, 2, "0", 1));
            map4.put("system_id", new TableInfo.C2739a("system_id", "INTEGER", true, 0, null, 1));
            HashSet hashSet7 = new HashSet(1);
            hashSet7.add(new TableInfo.C2741c("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            TableInfo tableInfo4 = new TableInfo("SystemIdInfo", map4, hashSet7, new HashSet(0));
            TableInfo tableInfoM13009a4 = TableInfo.m13009a(interfaceC3594d, "SystemIdInfo");
            if (!tableInfo4.equals(tableInfoM13009a4)) {
                return new C2672e0.c(false, "SystemIdInfo(androidx.work.impl.model.SystemIdInfo).\n Expected:\n" + tableInfo4 + "\n Found:\n" + tableInfoM13009a4);
            }
            HashMap map5 = new HashMap(2);
            map5.put("name", new TableInfo.C2739a("name", "TEXT", true, 1, null, 1));
            map5.put("work_spec_id", new TableInfo.C2739a("work_spec_id", "TEXT", true, 2, null, 1));
            HashSet hashSet8 = new HashSet(1);
            hashSet8.add(new TableInfo.C2741c("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            HashSet hashSet9 = new HashSet(1);
            hashSet9.add(new TableInfo.C2742d("index_WorkName_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
            TableInfo tableInfo5 = new TableInfo("WorkName", map5, hashSet8, hashSet9);
            TableInfo tableInfoM13009a5 = TableInfo.m13009a(interfaceC3594d, "WorkName");
            if (!tableInfo5.equals(tableInfoM13009a5)) {
                return new C2672e0.c(false, "WorkName(androidx.work.impl.model.WorkName).\n Expected:\n" + tableInfo5 + "\n Found:\n" + tableInfoM13009a5);
            }
            HashMap map6 = new HashMap(2);
            map6.put("work_spec_id", new TableInfo.C2739a("work_spec_id", "TEXT", true, 1, null, 1));
            map6.put(UCCore.EVENT_PROGRESS, new TableInfo.C2739a(UCCore.EVENT_PROGRESS, "BLOB", true, 0, null, 1));
            HashSet hashSet10 = new HashSet(1);
            hashSet10.add(new TableInfo.C2741c("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            TableInfo tableInfo6 = new TableInfo("WorkProgress", map6, hashSet10, new HashSet(0));
            TableInfo tableInfoM13009a6 = TableInfo.m13009a(interfaceC3594d, "WorkProgress");
            if (!tableInfo6.equals(tableInfoM13009a6)) {
                return new C2672e0.c(false, "WorkProgress(androidx.work.impl.model.WorkProgress).\n Expected:\n" + tableInfo6 + "\n Found:\n" + tableInfoM13009a6);
            }
            HashMap map7 = new HashMap(2);
            map7.put(ExperimentGroupDO.COLUMN_KEY, new TableInfo.C2739a(ExperimentGroupDO.COLUMN_KEY, "TEXT", true, 1, null, 1));
            map7.put("long_value", new TableInfo.C2739a("long_value", "INTEGER", false, 0, null, 1));
            TableInfo tableInfo7 = new TableInfo("Preference", map7, new HashSet(0), new HashSet(0));
            TableInfo tableInfoM13009a7 = TableInfo.m13009a(interfaceC3594d, "Preference");
            if (tableInfo7.equals(tableInfoM13009a7)) {
                return new C2672e0.c(true, null);
            }
            return new C2672e0.c(false, "Preference(androidx.work.impl.model.Preference).\n Expected:\n" + tableInfo7 + "\n Found:\n" + tableInfoM13009a7);
        }

        @Override // androidx.room.C2672e0.b
        /* renamed from: e */
        public void mo12875e(InterfaceC3594d interfaceC3594d) {
        }
    }
}
