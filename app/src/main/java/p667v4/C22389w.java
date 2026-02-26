package p667v4;

import android.database.Cursor;
import androidx.room.AbstractC2675g;
import androidx.room.AbstractC2678h0;
import androidx.room.AbstractC2679i;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.AbstractC2743a;
import androidx.room.util.AbstractC2744b;
import androidx.work.BackoffPolicy;
import androidx.work.C2924c;
import androidx.work.C2926e;
import androidx.work.NetworkType;
import androidx.work.OutOfQuotaPolicy;
import androidx.work.WorkInfo$State;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p050c4.InterfaceC3598h;
import p667v4.C22387u;

/* renamed from: v4.w */
/* loaded from: classes.dex */
public final class C22389w implements InterfaceC22388v {

    /* renamed from: a */
    public final RoomDatabase f66500a;

    /* renamed from: b */
    public final AbstractC2679i f66501b;

    /* renamed from: c */
    public final AbstractC2675g f66502c;

    /* renamed from: d */
    public final AbstractC2678h0 f66503d;

    /* renamed from: e */
    public final AbstractC2678h0 f66504e;

    /* renamed from: f */
    public final AbstractC2678h0 f66505f;

    /* renamed from: g */
    public final AbstractC2678h0 f66506g;

    /* renamed from: h */
    public final AbstractC2678h0 f66507h;

    /* renamed from: i */
    public final AbstractC2678h0 f66508i;

    /* renamed from: j */
    public final AbstractC2678h0 f66509j;

    /* renamed from: k */
    public final AbstractC2678h0 f66510k;

    /* renamed from: l */
    public final AbstractC2678h0 f66511l;

    /* renamed from: m */
    public final AbstractC2678h0 f66512m;

    /* renamed from: n */
    public final AbstractC2678h0 f66513n;

    /* renamed from: v4.w$a */
    public class a extends AbstractC2678h0 {
        public a(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.AbstractC2678h0
        /* renamed from: e */
        public String mo12894e() {
            return "UPDATE workspec SET schedule_requested_at=? WHERE id=?";
        }
    }

    /* renamed from: v4.w$b */
    public class b extends AbstractC2678h0 {
        public b(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.AbstractC2678h0
        /* renamed from: e */
        public String mo12894e() {
            return "UPDATE workspec SET schedule_requested_at=-1 WHERE state NOT IN (2, 3, 5)";
        }
    }

    /* renamed from: v4.w$c */
    public class c extends AbstractC2678h0 {
        public c(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.AbstractC2678h0
        /* renamed from: e */
        public String mo12894e() {
            return "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))";
        }
    }

    /* renamed from: v4.w$d */
    public class d extends AbstractC2678h0 {
        public d(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.AbstractC2678h0
        /* renamed from: e */
        public String mo12894e() {
            return "UPDATE workspec SET generation=generation+1 WHERE id=?";
        }
    }

    /* renamed from: v4.w$e */
    public class e extends AbstractC2679i {
        public e(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.AbstractC2678h0
        /* renamed from: e */
        public String mo12894e() {
            return "INSERT OR IGNORE INTO `WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`last_enqueue_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`period_count`,`generation`,`required_network_type`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        @Override // androidx.room.AbstractC2679i
        /* renamed from: l, reason: merged with bridge method [inline-methods] */
        public void mo12898j(InterfaceC3598h interfaceC3598h, C22387u c22387u) throws Throwable {
            String str = c22387u.f66478a;
            if (str == null) {
                interfaceC3598h.mo12689u(1);
            } else {
                interfaceC3598h.mo12681S0(1, str);
            }
            C22368b0 c22368b0 = C22368b0.f66436a;
            interfaceC3598h.mo12684d(2, C22368b0.m71300j(c22387u.f66479b));
            String str2 = c22387u.f66480c;
            if (str2 == null) {
                interfaceC3598h.mo12689u(3);
            } else {
                interfaceC3598h.mo12681S0(3, str2);
            }
            String str3 = c22387u.f66481d;
            if (str3 == null) {
                interfaceC3598h.mo12689u(4);
            } else {
                interfaceC3598h.mo12681S0(4, str3);
            }
            byte[] bArrM13779m = C2926e.m13779m(c22387u.f66482e);
            if (bArrM13779m == null) {
                interfaceC3598h.mo12689u(5);
            } else {
                interfaceC3598h.mo12688l1(5, bArrM13779m);
            }
            byte[] bArrM13779m2 = C2926e.m13779m(c22387u.f66483f);
            if (bArrM13779m2 == null) {
                interfaceC3598h.mo12689u(6);
            } else {
                interfaceC3598h.mo12688l1(6, bArrM13779m2);
            }
            interfaceC3598h.mo12684d(7, c22387u.f66484g);
            interfaceC3598h.mo12684d(8, c22387u.f66485h);
            interfaceC3598h.mo12684d(9, c22387u.f66486i);
            interfaceC3598h.mo12684d(10, c22387u.f66488k);
            interfaceC3598h.mo12684d(11, C22368b0.m71291a(c22387u.f66489l));
            interfaceC3598h.mo12684d(12, c22387u.f66490m);
            interfaceC3598h.mo12684d(13, c22387u.f66491n);
            interfaceC3598h.mo12684d(14, c22387u.f66492o);
            interfaceC3598h.mo12684d(15, c22387u.f66493p);
            interfaceC3598h.mo12684d(16, c22387u.f66494q ? 1L : 0L);
            interfaceC3598h.mo12684d(17, C22368b0.m71298h(c22387u.f66495r));
            interfaceC3598h.mo12684d(18, c22387u.m71344g());
            interfaceC3598h.mo12684d(19, c22387u.m71343f());
            C2924c c2924c = c22387u.f66487j;
            if (c2924c == null) {
                interfaceC3598h.mo12689u(20);
                interfaceC3598h.mo12689u(21);
                interfaceC3598h.mo12689u(22);
                interfaceC3598h.mo12689u(23);
                interfaceC3598h.mo12689u(24);
                interfaceC3598h.mo12689u(25);
                interfaceC3598h.mo12689u(26);
                interfaceC3598h.mo12689u(27);
                return;
            }
            interfaceC3598h.mo12684d(20, C22368b0.m71297g(c2924c.m13758d()));
            interfaceC3598h.mo12684d(21, c2924c.m13761g() ? 1L : 0L);
            interfaceC3598h.mo12684d(22, c2924c.m13762h() ? 1L : 0L);
            interfaceC3598h.mo12684d(23, c2924c.m13760f() ? 1L : 0L);
            interfaceC3598h.mo12684d(24, c2924c.m13763i() ? 1L : 0L);
            interfaceC3598h.mo12684d(25, c2924c.m13756b());
            interfaceC3598h.mo12684d(26, c2924c.m13755a());
            byte[] bArrM71299i = C22368b0.m71299i(c2924c.m13757c());
            if (bArrM71299i == null) {
                interfaceC3598h.mo12689u(27);
            } else {
                interfaceC3598h.mo12688l1(27, bArrM71299i);
            }
        }
    }

    /* renamed from: v4.w$f */
    public class f extends AbstractC2675g {
        public f(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.AbstractC2678h0
        /* renamed from: e */
        public String mo12894e() {
            return "UPDATE OR ABORT `WorkSpec` SET `id` = ?,`state` = ?,`worker_class_name` = ?,`input_merger_class_name` = ?,`input` = ?,`output` = ?,`initial_delay` = ?,`interval_duration` = ?,`flex_duration` = ?,`run_attempt_count` = ?,`backoff_policy` = ?,`backoff_delay_duration` = ?,`last_enqueue_time` = ?,`minimum_retention_duration` = ?,`schedule_requested_at` = ?,`run_in_foreground` = ?,`out_of_quota_policy` = ?,`period_count` = ?,`generation` = ?,`required_network_type` = ?,`requires_charging` = ?,`requires_device_idle` = ?,`requires_battery_not_low` = ?,`requires_storage_not_low` = ?,`trigger_content_update_delay` = ?,`trigger_max_content_delay` = ?,`content_uri_triggers` = ? WHERE `id` = ?";
        }

        @Override // androidx.room.AbstractC2675g
        /* renamed from: l, reason: merged with bridge method [inline-methods] */
        public void mo12883j(InterfaceC3598h interfaceC3598h, C22387u c22387u) throws Throwable {
            String str = c22387u.f66478a;
            if (str == null) {
                interfaceC3598h.mo12689u(1);
            } else {
                interfaceC3598h.mo12681S0(1, str);
            }
            C22368b0 c22368b0 = C22368b0.f66436a;
            interfaceC3598h.mo12684d(2, C22368b0.m71300j(c22387u.f66479b));
            String str2 = c22387u.f66480c;
            if (str2 == null) {
                interfaceC3598h.mo12689u(3);
            } else {
                interfaceC3598h.mo12681S0(3, str2);
            }
            String str3 = c22387u.f66481d;
            if (str3 == null) {
                interfaceC3598h.mo12689u(4);
            } else {
                interfaceC3598h.mo12681S0(4, str3);
            }
            byte[] bArrM13779m = C2926e.m13779m(c22387u.f66482e);
            if (bArrM13779m == null) {
                interfaceC3598h.mo12689u(5);
            } else {
                interfaceC3598h.mo12688l1(5, bArrM13779m);
            }
            byte[] bArrM13779m2 = C2926e.m13779m(c22387u.f66483f);
            if (bArrM13779m2 == null) {
                interfaceC3598h.mo12689u(6);
            } else {
                interfaceC3598h.mo12688l1(6, bArrM13779m2);
            }
            interfaceC3598h.mo12684d(7, c22387u.f66484g);
            interfaceC3598h.mo12684d(8, c22387u.f66485h);
            interfaceC3598h.mo12684d(9, c22387u.f66486i);
            interfaceC3598h.mo12684d(10, c22387u.f66488k);
            interfaceC3598h.mo12684d(11, C22368b0.m71291a(c22387u.f66489l));
            interfaceC3598h.mo12684d(12, c22387u.f66490m);
            interfaceC3598h.mo12684d(13, c22387u.f66491n);
            interfaceC3598h.mo12684d(14, c22387u.f66492o);
            interfaceC3598h.mo12684d(15, c22387u.f66493p);
            interfaceC3598h.mo12684d(16, c22387u.f66494q ? 1L : 0L);
            interfaceC3598h.mo12684d(17, C22368b0.m71298h(c22387u.f66495r));
            interfaceC3598h.mo12684d(18, c22387u.m71344g());
            interfaceC3598h.mo12684d(19, c22387u.m71343f());
            C2924c c2924c = c22387u.f66487j;
            if (c2924c != null) {
                interfaceC3598h.mo12684d(20, C22368b0.m71297g(c2924c.m13758d()));
                interfaceC3598h.mo12684d(21, c2924c.m13761g() ? 1L : 0L);
                interfaceC3598h.mo12684d(22, c2924c.m13762h() ? 1L : 0L);
                interfaceC3598h.mo12684d(23, c2924c.m13760f() ? 1L : 0L);
                interfaceC3598h.mo12684d(24, c2924c.m13763i() ? 1L : 0L);
                interfaceC3598h.mo12684d(25, c2924c.m13756b());
                interfaceC3598h.mo12684d(26, c2924c.m13755a());
                byte[] bArrM71299i = C22368b0.m71299i(c2924c.m13757c());
                if (bArrM71299i == null) {
                    interfaceC3598h.mo12689u(27);
                } else {
                    interfaceC3598h.mo12688l1(27, bArrM71299i);
                }
            } else {
                interfaceC3598h.mo12689u(20);
                interfaceC3598h.mo12689u(21);
                interfaceC3598h.mo12689u(22);
                interfaceC3598h.mo12689u(23);
                interfaceC3598h.mo12689u(24);
                interfaceC3598h.mo12689u(25);
                interfaceC3598h.mo12689u(26);
                interfaceC3598h.mo12689u(27);
            }
            String str4 = c22387u.f66478a;
            if (str4 == null) {
                interfaceC3598h.mo12689u(28);
            } else {
                interfaceC3598h.mo12681S0(28, str4);
            }
        }
    }

    /* renamed from: v4.w$g */
    public class g extends AbstractC2678h0 {
        public g(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.AbstractC2678h0
        /* renamed from: e */
        public String mo12894e() {
            return "DELETE FROM workspec WHERE id=?";
        }
    }

    /* renamed from: v4.w$h */
    public class h extends AbstractC2678h0 {
        public h(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.AbstractC2678h0
        /* renamed from: e */
        public String mo12894e() {
            return "UPDATE workspec SET state=? WHERE id=?";
        }
    }

    /* renamed from: v4.w$i */
    public class i extends AbstractC2678h0 {
        public i(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.AbstractC2678h0
        /* renamed from: e */
        public String mo12894e() {
            return "UPDATE workspec SET period_count=period_count+1 WHERE id=?";
        }
    }

    /* renamed from: v4.w$j */
    public class j extends AbstractC2678h0 {
        public j(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.AbstractC2678h0
        /* renamed from: e */
        public String mo12894e() {
            return "UPDATE workspec SET output=? WHERE id=?";
        }
    }

    /* renamed from: v4.w$k */
    public class k extends AbstractC2678h0 {
        public k(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.AbstractC2678h0
        /* renamed from: e */
        public String mo12894e() {
            return "UPDATE workspec SET last_enqueue_time=? WHERE id=?";
        }
    }

    /* renamed from: v4.w$l */
    public class l extends AbstractC2678h0 {
        public l(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.AbstractC2678h0
        /* renamed from: e */
        public String mo12894e() {
            return "UPDATE workspec SET run_attempt_count=run_attempt_count+1 WHERE id=?";
        }
    }

    /* renamed from: v4.w$m */
    public class m extends AbstractC2678h0 {
        public m(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.AbstractC2678h0
        /* renamed from: e */
        public String mo12894e() {
            return "UPDATE workspec SET run_attempt_count=0 WHERE id=?";
        }
    }

    public C22389w(RoomDatabase roomDatabase) {
        this.f66500a = roomDatabase;
        this.f66501b = new e(roomDatabase);
        this.f66502c = new f(roomDatabase);
        this.f66503d = new g(roomDatabase);
        this.f66504e = new h(roomDatabase);
        this.f66505f = new i(roomDatabase);
        this.f66506g = new j(roomDatabase);
        this.f66507h = new k(roomDatabase);
        this.f66508i = new l(roomDatabase);
        this.f66509j = new m(roomDatabase);
        this.f66510k = new a(roomDatabase);
        this.f66511l = new b(roomDatabase);
        this.f66512m = new c(roomDatabase);
        this.f66513n = new d(roomDatabase);
    }

    /* renamed from: w */
    public static List m71372w() {
        return Collections.EMPTY_LIST;
    }

    @Override // p667v4.InterfaceC22388v
    /* renamed from: a */
    public void mo71350a(String str) {
        this.f66500a.m12637k();
        InterfaceC3598h interfaceC3598hM12891b = this.f66503d.m12891b();
        if (str == null) {
            interfaceC3598hM12891b.mo12689u(1);
        } else {
            interfaceC3598hM12891b.mo12681S0(1, str);
        }
        this.f66500a.m12638l();
        try {
            interfaceC3598hM12891b.mo12978F();
            this.f66500a.m12633c0();
        } finally {
            this.f66500a.m12645u();
            this.f66503d.m12897h(interfaceC3598hM12891b);
        }
    }

    @Override // p667v4.InterfaceC22388v
    /* renamed from: b */
    public void mo71351b(String str) {
        this.f66500a.m12637k();
        InterfaceC3598h interfaceC3598hM12891b = this.f66505f.m12891b();
        if (str == null) {
            interfaceC3598hM12891b.mo12689u(1);
        } else {
            interfaceC3598hM12891b.mo12681S0(1, str);
        }
        this.f66500a.m12638l();
        try {
            interfaceC3598hM12891b.mo12978F();
            this.f66500a.m12633c0();
        } finally {
            this.f66500a.m12645u();
            this.f66505f.m12897h(interfaceC3598hM12891b);
        }
    }

    @Override // p667v4.InterfaceC22388v
    /* renamed from: c */
    public List mo71352c(long j11) throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        int iM13017e;
        int iM13017e2;
        int iM13017e3;
        int iM13017e4;
        int iM13017e5;
        int iM13017e6;
        int iM13017e7;
        int iM13017e8;
        int iM13017e9;
        int iM13017e10;
        int iM13017e11;
        int iM13017e12;
        int iM13017e13;
        int iM13017e14;
        RoomSQLiteQuery roomSQLiteQueryM12679c = RoomSQLiteQuery.m12679c("SELECT * FROM workspec WHERE last_enqueue_time >= ? AND state IN (2, 3, 5) ORDER BY last_enqueue_time DESC", 1);
        roomSQLiteQueryM12679c.mo12684d(1, j11);
        this.f66500a.m12637k();
        Cursor cursorM13024g = AbstractC2744b.m13024g(this.f66500a, roomSQLiteQueryM12679c, false, null);
        try {
            iM13017e = AbstractC2743a.m13017e(cursorM13024g, "id");
            iM13017e2 = AbstractC2743a.m13017e(cursorM13024g, "state");
            iM13017e3 = AbstractC2743a.m13017e(cursorM13024g, "worker_class_name");
            iM13017e4 = AbstractC2743a.m13017e(cursorM13024g, "input_merger_class_name");
            iM13017e5 = AbstractC2743a.m13017e(cursorM13024g, "input");
            iM13017e6 = AbstractC2743a.m13017e(cursorM13024g, "output");
            iM13017e7 = AbstractC2743a.m13017e(cursorM13024g, "initial_delay");
            iM13017e8 = AbstractC2743a.m13017e(cursorM13024g, "interval_duration");
            iM13017e9 = AbstractC2743a.m13017e(cursorM13024g, "flex_duration");
            iM13017e10 = AbstractC2743a.m13017e(cursorM13024g, "run_attempt_count");
            iM13017e11 = AbstractC2743a.m13017e(cursorM13024g, "backoff_policy");
            iM13017e12 = AbstractC2743a.m13017e(cursorM13024g, "backoff_delay_duration");
            iM13017e13 = AbstractC2743a.m13017e(cursorM13024g, "last_enqueue_time");
            iM13017e14 = AbstractC2743a.m13017e(cursorM13024g, "minimum_retention_duration");
            roomSQLiteQuery = roomSQLiteQueryM12679c;
        } catch (Throwable th2) {
            th = th2;
            roomSQLiteQuery = roomSQLiteQueryM12679c;
        }
        try {
            int iM13017e15 = AbstractC2743a.m13017e(cursorM13024g, "schedule_requested_at");
            int iM13017e16 = AbstractC2743a.m13017e(cursorM13024g, "run_in_foreground");
            int iM13017e17 = AbstractC2743a.m13017e(cursorM13024g, "out_of_quota_policy");
            int iM13017e18 = AbstractC2743a.m13017e(cursorM13024g, "period_count");
            int iM13017e19 = AbstractC2743a.m13017e(cursorM13024g, "generation");
            int iM13017e20 = AbstractC2743a.m13017e(cursorM13024g, "required_network_type");
            int iM13017e21 = AbstractC2743a.m13017e(cursorM13024g, "requires_charging");
            int iM13017e22 = AbstractC2743a.m13017e(cursorM13024g, "requires_device_idle");
            int iM13017e23 = AbstractC2743a.m13017e(cursorM13024g, "requires_battery_not_low");
            int iM13017e24 = AbstractC2743a.m13017e(cursorM13024g, "requires_storage_not_low");
            int iM13017e25 = AbstractC2743a.m13017e(cursorM13024g, "trigger_content_update_delay");
            int iM13017e26 = AbstractC2743a.m13017e(cursorM13024g, "trigger_max_content_delay");
            int iM13017e27 = AbstractC2743a.m13017e(cursorM13024g, "content_uri_triggers");
            int i11 = iM13017e14;
            ArrayList arrayList = new ArrayList(cursorM13024g.getCount());
            while (cursorM13024g.moveToNext()) {
                String string = cursorM13024g.isNull(iM13017e) ? null : cursorM13024g.getString(iM13017e);
                WorkInfo$State workInfo$StateM71296f = C22368b0.m71296f(cursorM13024g.getInt(iM13017e2));
                String string2 = cursorM13024g.isNull(iM13017e3) ? null : cursorM13024g.getString(iM13017e3);
                String string3 = cursorM13024g.isNull(iM13017e4) ? null : cursorM13024g.getString(iM13017e4);
                C2926e c2926eM13778g = C2926e.m13778g(cursorM13024g.isNull(iM13017e5) ? null : cursorM13024g.getBlob(iM13017e5));
                C2926e c2926eM13778g2 = C2926e.m13778g(cursorM13024g.isNull(iM13017e6) ? null : cursorM13024g.getBlob(iM13017e6));
                long j12 = cursorM13024g.getLong(iM13017e7);
                long j13 = cursorM13024g.getLong(iM13017e8);
                long j14 = cursorM13024g.getLong(iM13017e9);
                int i12 = cursorM13024g.getInt(iM13017e10);
                BackoffPolicy backoffPolicyM71293c = C22368b0.m71293c(cursorM13024g.getInt(iM13017e11));
                long j15 = cursorM13024g.getLong(iM13017e12);
                long j16 = cursorM13024g.getLong(iM13017e13);
                int i13 = i11;
                long j17 = cursorM13024g.getLong(i13);
                int i14 = iM13017e;
                int i15 = iM13017e15;
                long j18 = cursorM13024g.getLong(i15);
                iM13017e15 = i15;
                int i16 = iM13017e16;
                boolean z11 = cursorM13024g.getInt(i16) != 0;
                iM13017e16 = i16;
                int i17 = iM13017e17;
                OutOfQuotaPolicy outOfQuotaPolicyM71295e = C22368b0.m71295e(cursorM13024g.getInt(i17));
                iM13017e17 = i17;
                int i18 = iM13017e18;
                int i19 = cursorM13024g.getInt(i18);
                iM13017e18 = i18;
                int i21 = iM13017e19;
                int i22 = cursorM13024g.getInt(i21);
                iM13017e19 = i21;
                int i23 = iM13017e20;
                NetworkType networkTypeM71294d = C22368b0.m71294d(cursorM13024g.getInt(i23));
                iM13017e20 = i23;
                int i24 = iM13017e21;
                boolean z12 = cursorM13024g.getInt(i24) != 0;
                iM13017e21 = i24;
                int i25 = iM13017e22;
                boolean z13 = cursorM13024g.getInt(i25) != 0;
                iM13017e22 = i25;
                int i26 = iM13017e23;
                boolean z14 = cursorM13024g.getInt(i26) != 0;
                iM13017e23 = i26;
                int i27 = iM13017e24;
                boolean z15 = cursorM13024g.getInt(i27) != 0;
                iM13017e24 = i27;
                int i28 = iM13017e25;
                long j19 = cursorM13024g.getLong(i28);
                iM13017e25 = i28;
                int i29 = iM13017e26;
                long j21 = cursorM13024g.getLong(i29);
                iM13017e26 = i29;
                int i31 = iM13017e27;
                iM13017e27 = i31;
                arrayList.add(new C22387u(string, workInfo$StateM71296f, string2, string3, c2926eM13778g, c2926eM13778g2, j12, j13, j14, new C2924c(networkTypeM71294d, z12, z13, z14, z15, j19, j21, C22368b0.m71292b(cursorM13024g.isNull(i31) ? null : cursorM13024g.getBlob(i31))), i12, backoffPolicyM71293c, j15, j16, j17, j18, z11, outOfQuotaPolicyM71295e, i19, i22));
                iM13017e = i14;
                i11 = i13;
            }
            cursorM13024g.close();
            roomSQLiteQuery.m12687h();
            return arrayList;
        } catch (Throwable th3) {
            th = th3;
            cursorM13024g.close();
            roomSQLiteQuery.m12687h();
            throw th;
        }
    }

    @Override // p667v4.InterfaceC22388v
    /* renamed from: d */
    public List mo71353d() throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        RoomSQLiteQuery roomSQLiteQueryM12679c = RoomSQLiteQuery.m12679c("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at<>-1", 0);
        this.f66500a.m12637k();
        Cursor cursorM13024g = AbstractC2744b.m13024g(this.f66500a, roomSQLiteQueryM12679c, false, null);
        try {
            int iM13017e = AbstractC2743a.m13017e(cursorM13024g, "id");
            int iM13017e2 = AbstractC2743a.m13017e(cursorM13024g, "state");
            int iM13017e3 = AbstractC2743a.m13017e(cursorM13024g, "worker_class_name");
            int iM13017e4 = AbstractC2743a.m13017e(cursorM13024g, "input_merger_class_name");
            int iM13017e5 = AbstractC2743a.m13017e(cursorM13024g, "input");
            int iM13017e6 = AbstractC2743a.m13017e(cursorM13024g, "output");
            int iM13017e7 = AbstractC2743a.m13017e(cursorM13024g, "initial_delay");
            int iM13017e8 = AbstractC2743a.m13017e(cursorM13024g, "interval_duration");
            int iM13017e9 = AbstractC2743a.m13017e(cursorM13024g, "flex_duration");
            int iM13017e10 = AbstractC2743a.m13017e(cursorM13024g, "run_attempt_count");
            int iM13017e11 = AbstractC2743a.m13017e(cursorM13024g, "backoff_policy");
            int iM13017e12 = AbstractC2743a.m13017e(cursorM13024g, "backoff_delay_duration");
            int iM13017e13 = AbstractC2743a.m13017e(cursorM13024g, "last_enqueue_time");
            int iM13017e14 = AbstractC2743a.m13017e(cursorM13024g, "minimum_retention_duration");
            roomSQLiteQuery = roomSQLiteQueryM12679c;
            try {
                int iM13017e15 = AbstractC2743a.m13017e(cursorM13024g, "schedule_requested_at");
                int iM13017e16 = AbstractC2743a.m13017e(cursorM13024g, "run_in_foreground");
                int iM13017e17 = AbstractC2743a.m13017e(cursorM13024g, "out_of_quota_policy");
                int iM13017e18 = AbstractC2743a.m13017e(cursorM13024g, "period_count");
                int iM13017e19 = AbstractC2743a.m13017e(cursorM13024g, "generation");
                int iM13017e20 = AbstractC2743a.m13017e(cursorM13024g, "required_network_type");
                int iM13017e21 = AbstractC2743a.m13017e(cursorM13024g, "requires_charging");
                int iM13017e22 = AbstractC2743a.m13017e(cursorM13024g, "requires_device_idle");
                int iM13017e23 = AbstractC2743a.m13017e(cursorM13024g, "requires_battery_not_low");
                int iM13017e24 = AbstractC2743a.m13017e(cursorM13024g, "requires_storage_not_low");
                int iM13017e25 = AbstractC2743a.m13017e(cursorM13024g, "trigger_content_update_delay");
                int iM13017e26 = AbstractC2743a.m13017e(cursorM13024g, "trigger_max_content_delay");
                int iM13017e27 = AbstractC2743a.m13017e(cursorM13024g, "content_uri_triggers");
                int i11 = iM13017e14;
                ArrayList arrayList = new ArrayList(cursorM13024g.getCount());
                while (cursorM13024g.moveToNext()) {
                    String string = cursorM13024g.isNull(iM13017e) ? null : cursorM13024g.getString(iM13017e);
                    WorkInfo$State workInfo$StateM71296f = C22368b0.m71296f(cursorM13024g.getInt(iM13017e2));
                    String string2 = cursorM13024g.isNull(iM13017e3) ? null : cursorM13024g.getString(iM13017e3);
                    String string3 = cursorM13024g.isNull(iM13017e4) ? null : cursorM13024g.getString(iM13017e4);
                    C2926e c2926eM13778g = C2926e.m13778g(cursorM13024g.isNull(iM13017e5) ? null : cursorM13024g.getBlob(iM13017e5));
                    C2926e c2926eM13778g2 = C2926e.m13778g(cursorM13024g.isNull(iM13017e6) ? null : cursorM13024g.getBlob(iM13017e6));
                    long j11 = cursorM13024g.getLong(iM13017e7);
                    long j12 = cursorM13024g.getLong(iM13017e8);
                    long j13 = cursorM13024g.getLong(iM13017e9);
                    int i12 = cursorM13024g.getInt(iM13017e10);
                    BackoffPolicy backoffPolicyM71293c = C22368b0.m71293c(cursorM13024g.getInt(iM13017e11));
                    long j14 = cursorM13024g.getLong(iM13017e12);
                    long j15 = cursorM13024g.getLong(iM13017e13);
                    int i13 = i11;
                    long j16 = cursorM13024g.getLong(i13);
                    int i14 = iM13017e;
                    int i15 = iM13017e15;
                    long j17 = cursorM13024g.getLong(i15);
                    iM13017e15 = i15;
                    int i16 = iM13017e16;
                    boolean z11 = cursorM13024g.getInt(i16) != 0;
                    iM13017e16 = i16;
                    int i17 = iM13017e17;
                    OutOfQuotaPolicy outOfQuotaPolicyM71295e = C22368b0.m71295e(cursorM13024g.getInt(i17));
                    iM13017e17 = i17;
                    int i18 = iM13017e18;
                    int i19 = cursorM13024g.getInt(i18);
                    iM13017e18 = i18;
                    int i21 = iM13017e19;
                    int i22 = cursorM13024g.getInt(i21);
                    iM13017e19 = i21;
                    int i23 = iM13017e20;
                    NetworkType networkTypeM71294d = C22368b0.m71294d(cursorM13024g.getInt(i23));
                    iM13017e20 = i23;
                    int i24 = iM13017e21;
                    boolean z12 = cursorM13024g.getInt(i24) != 0;
                    iM13017e21 = i24;
                    int i25 = iM13017e22;
                    boolean z13 = cursorM13024g.getInt(i25) != 0;
                    iM13017e22 = i25;
                    int i26 = iM13017e23;
                    boolean z14 = cursorM13024g.getInt(i26) != 0;
                    iM13017e23 = i26;
                    int i27 = iM13017e24;
                    boolean z15 = cursorM13024g.getInt(i27) != 0;
                    iM13017e24 = i27;
                    int i28 = iM13017e25;
                    long j18 = cursorM13024g.getLong(i28);
                    iM13017e25 = i28;
                    int i29 = iM13017e26;
                    long j19 = cursorM13024g.getLong(i29);
                    iM13017e26 = i29;
                    int i31 = iM13017e27;
                    iM13017e27 = i31;
                    arrayList.add(new C22387u(string, workInfo$StateM71296f, string2, string3, c2926eM13778g, c2926eM13778g2, j11, j12, j13, new C2924c(networkTypeM71294d, z12, z13, z14, z15, j18, j19, C22368b0.m71292b(cursorM13024g.isNull(i31) ? null : cursorM13024g.getBlob(i31))), i12, backoffPolicyM71293c, j14, j15, j16, j17, z11, outOfQuotaPolicyM71295e, i19, i22));
                    iM13017e = i14;
                    i11 = i13;
                }
                cursorM13024g.close();
                roomSQLiteQuery.m12687h();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                cursorM13024g.close();
                roomSQLiteQuery.m12687h();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            roomSQLiteQuery = roomSQLiteQueryM12679c;
        }
    }

    @Override // p667v4.InterfaceC22388v
    /* renamed from: e */
    public void mo71354e(C22387u c22387u) {
        this.f66500a.m12637k();
        this.f66500a.m12638l();
        try {
            this.f66501b.m12899k(c22387u);
            this.f66500a.m12633c0();
        } finally {
            this.f66500a.m12645u();
        }
    }

    @Override // p667v4.InterfaceC22388v
    /* renamed from: f */
    public List mo71355f(String str) {
        RoomSQLiteQuery roomSQLiteQueryM12679c = RoomSQLiteQuery.m12679c("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        if (str == null) {
            roomSQLiteQueryM12679c.mo12689u(1);
        } else {
            roomSQLiteQueryM12679c.mo12681S0(1, str);
        }
        this.f66500a.m12637k();
        Cursor cursorM13024g = AbstractC2744b.m13024g(this.f66500a, roomSQLiteQueryM12679c, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorM13024g.getCount());
            while (cursorM13024g.moveToNext()) {
                arrayList.add(cursorM13024g.isNull(0) ? null : cursorM13024g.getString(0));
            }
            return arrayList;
        } finally {
            cursorM13024g.close();
            roomSQLiteQueryM12679c.m12687h();
        }
    }

    @Override // p667v4.InterfaceC22388v
    /* renamed from: g */
    public WorkInfo$State mo71356g(String str) {
        RoomSQLiteQuery roomSQLiteQueryM12679c = RoomSQLiteQuery.m12679c("SELECT state FROM workspec WHERE id=?", 1);
        if (str == null) {
            roomSQLiteQueryM12679c.mo12689u(1);
        } else {
            roomSQLiteQueryM12679c.mo12681S0(1, str);
        }
        this.f66500a.m12637k();
        WorkInfo$State workInfo$StateM71296f = null;
        Cursor cursorM13024g = AbstractC2744b.m13024g(this.f66500a, roomSQLiteQueryM12679c, false, null);
        try {
            if (cursorM13024g.moveToFirst()) {
                Integer numValueOf = cursorM13024g.isNull(0) ? null : Integer.valueOf(cursorM13024g.getInt(0));
                if (numValueOf != null) {
                    C22368b0 c22368b0 = C22368b0.f66436a;
                    workInfo$StateM71296f = C22368b0.m71296f(numValueOf.intValue());
                }
            }
            return workInfo$StateM71296f;
        } finally {
            cursorM13024g.close();
            roomSQLiteQueryM12679c.m12687h();
        }
    }

    @Override // p667v4.InterfaceC22388v
    /* renamed from: h */
    public C22387u mo71357h(String str) throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        int iM13017e;
        int iM13017e2;
        int iM13017e3;
        int iM13017e4;
        int iM13017e5;
        int iM13017e6;
        int iM13017e7;
        int iM13017e8;
        int iM13017e9;
        int iM13017e10;
        int iM13017e11;
        int iM13017e12;
        int iM13017e13;
        int iM13017e14;
        C22387u c22387u;
        RoomSQLiteQuery roomSQLiteQueryM12679c = RoomSQLiteQuery.m12679c("SELECT * FROM workspec WHERE id=?", 1);
        if (str == null) {
            roomSQLiteQueryM12679c.mo12689u(1);
        } else {
            roomSQLiteQueryM12679c.mo12681S0(1, str);
        }
        this.f66500a.m12637k();
        Cursor cursorM13024g = AbstractC2744b.m13024g(this.f66500a, roomSQLiteQueryM12679c, false, null);
        try {
            iM13017e = AbstractC2743a.m13017e(cursorM13024g, "id");
            iM13017e2 = AbstractC2743a.m13017e(cursorM13024g, "state");
            iM13017e3 = AbstractC2743a.m13017e(cursorM13024g, "worker_class_name");
            iM13017e4 = AbstractC2743a.m13017e(cursorM13024g, "input_merger_class_name");
            iM13017e5 = AbstractC2743a.m13017e(cursorM13024g, "input");
            iM13017e6 = AbstractC2743a.m13017e(cursorM13024g, "output");
            iM13017e7 = AbstractC2743a.m13017e(cursorM13024g, "initial_delay");
            iM13017e8 = AbstractC2743a.m13017e(cursorM13024g, "interval_duration");
            iM13017e9 = AbstractC2743a.m13017e(cursorM13024g, "flex_duration");
            iM13017e10 = AbstractC2743a.m13017e(cursorM13024g, "run_attempt_count");
            iM13017e11 = AbstractC2743a.m13017e(cursorM13024g, "backoff_policy");
            iM13017e12 = AbstractC2743a.m13017e(cursorM13024g, "backoff_delay_duration");
            iM13017e13 = AbstractC2743a.m13017e(cursorM13024g, "last_enqueue_time");
            iM13017e14 = AbstractC2743a.m13017e(cursorM13024g, "minimum_retention_duration");
            roomSQLiteQuery = roomSQLiteQueryM12679c;
        } catch (Throwable th2) {
            th = th2;
            roomSQLiteQuery = roomSQLiteQueryM12679c;
        }
        try {
            int iM13017e15 = AbstractC2743a.m13017e(cursorM13024g, "schedule_requested_at");
            int iM13017e16 = AbstractC2743a.m13017e(cursorM13024g, "run_in_foreground");
            int iM13017e17 = AbstractC2743a.m13017e(cursorM13024g, "out_of_quota_policy");
            int iM13017e18 = AbstractC2743a.m13017e(cursorM13024g, "period_count");
            int iM13017e19 = AbstractC2743a.m13017e(cursorM13024g, "generation");
            int iM13017e20 = AbstractC2743a.m13017e(cursorM13024g, "required_network_type");
            int iM13017e21 = AbstractC2743a.m13017e(cursorM13024g, "requires_charging");
            int iM13017e22 = AbstractC2743a.m13017e(cursorM13024g, "requires_device_idle");
            int iM13017e23 = AbstractC2743a.m13017e(cursorM13024g, "requires_battery_not_low");
            int iM13017e24 = AbstractC2743a.m13017e(cursorM13024g, "requires_storage_not_low");
            int iM13017e25 = AbstractC2743a.m13017e(cursorM13024g, "trigger_content_update_delay");
            int iM13017e26 = AbstractC2743a.m13017e(cursorM13024g, "trigger_max_content_delay");
            int iM13017e27 = AbstractC2743a.m13017e(cursorM13024g, "content_uri_triggers");
            if (cursorM13024g.moveToFirst()) {
                c22387u = new C22387u(cursorM13024g.isNull(iM13017e) ? null : cursorM13024g.getString(iM13017e), C22368b0.m71296f(cursorM13024g.getInt(iM13017e2)), cursorM13024g.isNull(iM13017e3) ? null : cursorM13024g.getString(iM13017e3), cursorM13024g.isNull(iM13017e4) ? null : cursorM13024g.getString(iM13017e4), C2926e.m13778g(cursorM13024g.isNull(iM13017e5) ? null : cursorM13024g.getBlob(iM13017e5)), C2926e.m13778g(cursorM13024g.isNull(iM13017e6) ? null : cursorM13024g.getBlob(iM13017e6)), cursorM13024g.getLong(iM13017e7), cursorM13024g.getLong(iM13017e8), cursorM13024g.getLong(iM13017e9), new C2924c(C22368b0.m71294d(cursorM13024g.getInt(iM13017e20)), cursorM13024g.getInt(iM13017e21) != 0, cursorM13024g.getInt(iM13017e22) != 0, cursorM13024g.getInt(iM13017e23) != 0, cursorM13024g.getInt(iM13017e24) != 0, cursorM13024g.getLong(iM13017e25), cursorM13024g.getLong(iM13017e26), C22368b0.m71292b(cursorM13024g.isNull(iM13017e27) ? null : cursorM13024g.getBlob(iM13017e27))), cursorM13024g.getInt(iM13017e10), C22368b0.m71293c(cursorM13024g.getInt(iM13017e11)), cursorM13024g.getLong(iM13017e12), cursorM13024g.getLong(iM13017e13), cursorM13024g.getLong(iM13017e14), cursorM13024g.getLong(iM13017e15), cursorM13024g.getInt(iM13017e16) != 0, C22368b0.m71295e(cursorM13024g.getInt(iM13017e17)), cursorM13024g.getInt(iM13017e18), cursorM13024g.getInt(iM13017e19));
            } else {
                c22387u = null;
            }
            cursorM13024g.close();
            roomSQLiteQuery.m12687h();
            return c22387u;
        } catch (Throwable th3) {
            th = th3;
            cursorM13024g.close();
            roomSQLiteQuery.m12687h();
            throw th;
        }
    }

    @Override // p667v4.InterfaceC22388v
    /* renamed from: i */
    public void mo71358i(String str, long j11) {
        this.f66500a.m12637k();
        InterfaceC3598h interfaceC3598hM12891b = this.f66507h.m12891b();
        interfaceC3598hM12891b.mo12684d(1, j11);
        if (str == null) {
            interfaceC3598hM12891b.mo12689u(2);
        } else {
            interfaceC3598hM12891b.mo12681S0(2, str);
        }
        this.f66500a.m12638l();
        try {
            interfaceC3598hM12891b.mo12978F();
            this.f66500a.m12633c0();
        } finally {
            this.f66500a.m12645u();
            this.f66507h.m12897h(interfaceC3598hM12891b);
        }
    }

    @Override // p667v4.InterfaceC22388v
    /* renamed from: j */
    public void mo71359j(C22387u c22387u) {
        this.f66500a.m12637k();
        this.f66500a.m12638l();
        try {
            this.f66502c.m12884k(c22387u);
            this.f66500a.m12633c0();
        } finally {
            this.f66500a.m12645u();
        }
    }

    @Override // p667v4.InterfaceC22388v
    /* renamed from: k */
    public List mo71360k(String str) {
        RoomSQLiteQuery roomSQLiteQueryM12679c = RoomSQLiteQuery.m12679c("SELECT output FROM workspec WHERE id IN\n             (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)", 1);
        if (str == null) {
            roomSQLiteQueryM12679c.mo12689u(1);
        } else {
            roomSQLiteQueryM12679c.mo12681S0(1, str);
        }
        this.f66500a.m12637k();
        Cursor cursorM13024g = AbstractC2744b.m13024g(this.f66500a, roomSQLiteQueryM12679c, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorM13024g.getCount());
            while (cursorM13024g.moveToNext()) {
                arrayList.add(C2926e.m13778g(cursorM13024g.isNull(0) ? null : cursorM13024g.getBlob(0)));
            }
            return arrayList;
        } finally {
            cursorM13024g.close();
            roomSQLiteQueryM12679c.m12687h();
        }
    }

    @Override // p667v4.InterfaceC22388v
    /* renamed from: l */
    public List mo71361l(int i11) throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        int iM13017e;
        int iM13017e2;
        int iM13017e3;
        int iM13017e4;
        int iM13017e5;
        int iM13017e6;
        int iM13017e7;
        int iM13017e8;
        int iM13017e9;
        int iM13017e10;
        int iM13017e11;
        int iM13017e12;
        int iM13017e13;
        int iM13017e14;
        RoomSQLiteQuery roomSQLiteQueryM12679c = RoomSQLiteQuery.m12679c("SELECT * FROM workspec WHERE state=0 ORDER BY last_enqueue_time LIMIT ?", 1);
        roomSQLiteQueryM12679c.mo12684d(1, i11);
        this.f66500a.m12637k();
        Cursor cursorM13024g = AbstractC2744b.m13024g(this.f66500a, roomSQLiteQueryM12679c, false, null);
        try {
            iM13017e = AbstractC2743a.m13017e(cursorM13024g, "id");
            iM13017e2 = AbstractC2743a.m13017e(cursorM13024g, "state");
            iM13017e3 = AbstractC2743a.m13017e(cursorM13024g, "worker_class_name");
            iM13017e4 = AbstractC2743a.m13017e(cursorM13024g, "input_merger_class_name");
            iM13017e5 = AbstractC2743a.m13017e(cursorM13024g, "input");
            iM13017e6 = AbstractC2743a.m13017e(cursorM13024g, "output");
            iM13017e7 = AbstractC2743a.m13017e(cursorM13024g, "initial_delay");
            iM13017e8 = AbstractC2743a.m13017e(cursorM13024g, "interval_duration");
            iM13017e9 = AbstractC2743a.m13017e(cursorM13024g, "flex_duration");
            iM13017e10 = AbstractC2743a.m13017e(cursorM13024g, "run_attempt_count");
            iM13017e11 = AbstractC2743a.m13017e(cursorM13024g, "backoff_policy");
            iM13017e12 = AbstractC2743a.m13017e(cursorM13024g, "backoff_delay_duration");
            iM13017e13 = AbstractC2743a.m13017e(cursorM13024g, "last_enqueue_time");
            iM13017e14 = AbstractC2743a.m13017e(cursorM13024g, "minimum_retention_duration");
            roomSQLiteQuery = roomSQLiteQueryM12679c;
        } catch (Throwable th2) {
            th = th2;
            roomSQLiteQuery = roomSQLiteQueryM12679c;
        }
        try {
            int iM13017e15 = AbstractC2743a.m13017e(cursorM13024g, "schedule_requested_at");
            int iM13017e16 = AbstractC2743a.m13017e(cursorM13024g, "run_in_foreground");
            int iM13017e17 = AbstractC2743a.m13017e(cursorM13024g, "out_of_quota_policy");
            int iM13017e18 = AbstractC2743a.m13017e(cursorM13024g, "period_count");
            int iM13017e19 = AbstractC2743a.m13017e(cursorM13024g, "generation");
            int iM13017e20 = AbstractC2743a.m13017e(cursorM13024g, "required_network_type");
            int iM13017e21 = AbstractC2743a.m13017e(cursorM13024g, "requires_charging");
            int iM13017e22 = AbstractC2743a.m13017e(cursorM13024g, "requires_device_idle");
            int iM13017e23 = AbstractC2743a.m13017e(cursorM13024g, "requires_battery_not_low");
            int iM13017e24 = AbstractC2743a.m13017e(cursorM13024g, "requires_storage_not_low");
            int iM13017e25 = AbstractC2743a.m13017e(cursorM13024g, "trigger_content_update_delay");
            int iM13017e26 = AbstractC2743a.m13017e(cursorM13024g, "trigger_max_content_delay");
            int iM13017e27 = AbstractC2743a.m13017e(cursorM13024g, "content_uri_triggers");
            int i12 = iM13017e14;
            ArrayList arrayList = new ArrayList(cursorM13024g.getCount());
            while (cursorM13024g.moveToNext()) {
                String string = cursorM13024g.isNull(iM13017e) ? null : cursorM13024g.getString(iM13017e);
                WorkInfo$State workInfo$StateM71296f = C22368b0.m71296f(cursorM13024g.getInt(iM13017e2));
                String string2 = cursorM13024g.isNull(iM13017e3) ? null : cursorM13024g.getString(iM13017e3);
                String string3 = cursorM13024g.isNull(iM13017e4) ? null : cursorM13024g.getString(iM13017e4);
                C2926e c2926eM13778g = C2926e.m13778g(cursorM13024g.isNull(iM13017e5) ? null : cursorM13024g.getBlob(iM13017e5));
                C2926e c2926eM13778g2 = C2926e.m13778g(cursorM13024g.isNull(iM13017e6) ? null : cursorM13024g.getBlob(iM13017e6));
                long j11 = cursorM13024g.getLong(iM13017e7);
                long j12 = cursorM13024g.getLong(iM13017e8);
                long j13 = cursorM13024g.getLong(iM13017e9);
                int i13 = cursorM13024g.getInt(iM13017e10);
                BackoffPolicy backoffPolicyM71293c = C22368b0.m71293c(cursorM13024g.getInt(iM13017e11));
                long j14 = cursorM13024g.getLong(iM13017e12);
                long j15 = cursorM13024g.getLong(iM13017e13);
                int i14 = i12;
                long j16 = cursorM13024g.getLong(i14);
                int i15 = iM13017e;
                int i16 = iM13017e15;
                long j17 = cursorM13024g.getLong(i16);
                iM13017e15 = i16;
                int i17 = iM13017e16;
                boolean z11 = cursorM13024g.getInt(i17) != 0;
                iM13017e16 = i17;
                int i18 = iM13017e17;
                OutOfQuotaPolicy outOfQuotaPolicyM71295e = C22368b0.m71295e(cursorM13024g.getInt(i18));
                iM13017e17 = i18;
                int i19 = iM13017e18;
                int i21 = cursorM13024g.getInt(i19);
                iM13017e18 = i19;
                int i22 = iM13017e19;
                int i23 = cursorM13024g.getInt(i22);
                iM13017e19 = i22;
                int i24 = iM13017e20;
                NetworkType networkTypeM71294d = C22368b0.m71294d(cursorM13024g.getInt(i24));
                iM13017e20 = i24;
                int i25 = iM13017e21;
                boolean z12 = cursorM13024g.getInt(i25) != 0;
                iM13017e21 = i25;
                int i26 = iM13017e22;
                boolean z13 = cursorM13024g.getInt(i26) != 0;
                iM13017e22 = i26;
                int i27 = iM13017e23;
                boolean z14 = cursorM13024g.getInt(i27) != 0;
                iM13017e23 = i27;
                int i28 = iM13017e24;
                boolean z15 = cursorM13024g.getInt(i28) != 0;
                iM13017e24 = i28;
                int i29 = iM13017e25;
                long j18 = cursorM13024g.getLong(i29);
                iM13017e25 = i29;
                int i31 = iM13017e26;
                long j19 = cursorM13024g.getLong(i31);
                iM13017e26 = i31;
                int i32 = iM13017e27;
                iM13017e27 = i32;
                arrayList.add(new C22387u(string, workInfo$StateM71296f, string2, string3, c2926eM13778g, c2926eM13778g2, j11, j12, j13, new C2924c(networkTypeM71294d, z12, z13, z14, z15, j18, j19, C22368b0.m71292b(cursorM13024g.isNull(i32) ? null : cursorM13024g.getBlob(i32))), i13, backoffPolicyM71293c, j14, j15, j16, j17, z11, outOfQuotaPolicyM71295e, i21, i23));
                iM13017e = i15;
                i12 = i14;
            }
            cursorM13024g.close();
            roomSQLiteQuery.m12687h();
            return arrayList;
        } catch (Throwable th3) {
            th = th3;
            cursorM13024g.close();
            roomSQLiteQuery.m12687h();
            throw th;
        }
    }

    @Override // p667v4.InterfaceC22388v
    /* renamed from: m */
    public int mo71362m() {
        this.f66500a.m12637k();
        InterfaceC3598h interfaceC3598hM12891b = this.f66511l.m12891b();
        this.f66500a.m12638l();
        try {
            int iMo12978F = interfaceC3598hM12891b.mo12978F();
            this.f66500a.m12633c0();
            return iMo12978F;
        } finally {
            this.f66500a.m12645u();
            this.f66511l.m12897h(interfaceC3598hM12891b);
        }
    }

    @Override // p667v4.InterfaceC22388v
    /* renamed from: n */
    public int mo71363n(String str, long j11) {
        this.f66500a.m12637k();
        InterfaceC3598h interfaceC3598hM12891b = this.f66510k.m12891b();
        interfaceC3598hM12891b.mo12684d(1, j11);
        if (str == null) {
            interfaceC3598hM12891b.mo12689u(2);
        } else {
            interfaceC3598hM12891b.mo12681S0(2, str);
        }
        this.f66500a.m12638l();
        try {
            int iMo12978F = interfaceC3598hM12891b.mo12978F();
            this.f66500a.m12633c0();
            return iMo12978F;
        } finally {
            this.f66500a.m12645u();
            this.f66510k.m12897h(interfaceC3598hM12891b);
        }
    }

    @Override // p667v4.InterfaceC22388v
    /* renamed from: o */
    public List mo71364o(String str) {
        RoomSQLiteQuery roomSQLiteQueryM12679c = RoomSQLiteQuery.m12679c("SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        if (str == null) {
            roomSQLiteQueryM12679c.mo12689u(1);
        } else {
            roomSQLiteQueryM12679c.mo12681S0(1, str);
        }
        this.f66500a.m12637k();
        Cursor cursorM13024g = AbstractC2744b.m13024g(this.f66500a, roomSQLiteQueryM12679c, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorM13024g.getCount());
            while (cursorM13024g.moveToNext()) {
                arrayList.add(new C22387u.b(cursorM13024g.isNull(0) ? null : cursorM13024g.getString(0), C22368b0.m71296f(cursorM13024g.getInt(1))));
            }
            return arrayList;
        } finally {
            cursorM13024g.close();
            roomSQLiteQueryM12679c.m12687h();
        }
    }

    @Override // p667v4.InterfaceC22388v
    /* renamed from: p */
    public List mo71365p(int i11) throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        int iM13017e;
        int iM13017e2;
        int iM13017e3;
        int iM13017e4;
        int iM13017e5;
        int iM13017e6;
        int iM13017e7;
        int iM13017e8;
        int iM13017e9;
        int iM13017e10;
        int iM13017e11;
        int iM13017e12;
        int iM13017e13;
        int iM13017e14;
        RoomSQLiteQuery roomSQLiteQueryM12679c = RoomSQLiteQuery.m12679c("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY last_enqueue_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND state NOT IN (2, 3, 5))", 1);
        roomSQLiteQueryM12679c.mo12684d(1, i11);
        this.f66500a.m12637k();
        Cursor cursorM13024g = AbstractC2744b.m13024g(this.f66500a, roomSQLiteQueryM12679c, false, null);
        try {
            iM13017e = AbstractC2743a.m13017e(cursorM13024g, "id");
            iM13017e2 = AbstractC2743a.m13017e(cursorM13024g, "state");
            iM13017e3 = AbstractC2743a.m13017e(cursorM13024g, "worker_class_name");
            iM13017e4 = AbstractC2743a.m13017e(cursorM13024g, "input_merger_class_name");
            iM13017e5 = AbstractC2743a.m13017e(cursorM13024g, "input");
            iM13017e6 = AbstractC2743a.m13017e(cursorM13024g, "output");
            iM13017e7 = AbstractC2743a.m13017e(cursorM13024g, "initial_delay");
            iM13017e8 = AbstractC2743a.m13017e(cursorM13024g, "interval_duration");
            iM13017e9 = AbstractC2743a.m13017e(cursorM13024g, "flex_duration");
            iM13017e10 = AbstractC2743a.m13017e(cursorM13024g, "run_attempt_count");
            iM13017e11 = AbstractC2743a.m13017e(cursorM13024g, "backoff_policy");
            iM13017e12 = AbstractC2743a.m13017e(cursorM13024g, "backoff_delay_duration");
            iM13017e13 = AbstractC2743a.m13017e(cursorM13024g, "last_enqueue_time");
            iM13017e14 = AbstractC2743a.m13017e(cursorM13024g, "minimum_retention_duration");
            roomSQLiteQuery = roomSQLiteQueryM12679c;
        } catch (Throwable th2) {
            th = th2;
            roomSQLiteQuery = roomSQLiteQueryM12679c;
        }
        try {
            int iM13017e15 = AbstractC2743a.m13017e(cursorM13024g, "schedule_requested_at");
            int iM13017e16 = AbstractC2743a.m13017e(cursorM13024g, "run_in_foreground");
            int iM13017e17 = AbstractC2743a.m13017e(cursorM13024g, "out_of_quota_policy");
            int iM13017e18 = AbstractC2743a.m13017e(cursorM13024g, "period_count");
            int iM13017e19 = AbstractC2743a.m13017e(cursorM13024g, "generation");
            int iM13017e20 = AbstractC2743a.m13017e(cursorM13024g, "required_network_type");
            int iM13017e21 = AbstractC2743a.m13017e(cursorM13024g, "requires_charging");
            int iM13017e22 = AbstractC2743a.m13017e(cursorM13024g, "requires_device_idle");
            int iM13017e23 = AbstractC2743a.m13017e(cursorM13024g, "requires_battery_not_low");
            int iM13017e24 = AbstractC2743a.m13017e(cursorM13024g, "requires_storage_not_low");
            int iM13017e25 = AbstractC2743a.m13017e(cursorM13024g, "trigger_content_update_delay");
            int iM13017e26 = AbstractC2743a.m13017e(cursorM13024g, "trigger_max_content_delay");
            int iM13017e27 = AbstractC2743a.m13017e(cursorM13024g, "content_uri_triggers");
            int i12 = iM13017e14;
            ArrayList arrayList = new ArrayList(cursorM13024g.getCount());
            while (cursorM13024g.moveToNext()) {
                String string = cursorM13024g.isNull(iM13017e) ? null : cursorM13024g.getString(iM13017e);
                WorkInfo$State workInfo$StateM71296f = C22368b0.m71296f(cursorM13024g.getInt(iM13017e2));
                String string2 = cursorM13024g.isNull(iM13017e3) ? null : cursorM13024g.getString(iM13017e3);
                String string3 = cursorM13024g.isNull(iM13017e4) ? null : cursorM13024g.getString(iM13017e4);
                C2926e c2926eM13778g = C2926e.m13778g(cursorM13024g.isNull(iM13017e5) ? null : cursorM13024g.getBlob(iM13017e5));
                C2926e c2926eM13778g2 = C2926e.m13778g(cursorM13024g.isNull(iM13017e6) ? null : cursorM13024g.getBlob(iM13017e6));
                long j11 = cursorM13024g.getLong(iM13017e7);
                long j12 = cursorM13024g.getLong(iM13017e8);
                long j13 = cursorM13024g.getLong(iM13017e9);
                int i13 = cursorM13024g.getInt(iM13017e10);
                BackoffPolicy backoffPolicyM71293c = C22368b0.m71293c(cursorM13024g.getInt(iM13017e11));
                long j14 = cursorM13024g.getLong(iM13017e12);
                long j15 = cursorM13024g.getLong(iM13017e13);
                int i14 = i12;
                long j16 = cursorM13024g.getLong(i14);
                int i15 = iM13017e;
                int i16 = iM13017e15;
                long j17 = cursorM13024g.getLong(i16);
                iM13017e15 = i16;
                int i17 = iM13017e16;
                boolean z11 = cursorM13024g.getInt(i17) != 0;
                iM13017e16 = i17;
                int i18 = iM13017e17;
                OutOfQuotaPolicy outOfQuotaPolicyM71295e = C22368b0.m71295e(cursorM13024g.getInt(i18));
                iM13017e17 = i18;
                int i19 = iM13017e18;
                int i21 = cursorM13024g.getInt(i19);
                iM13017e18 = i19;
                int i22 = iM13017e19;
                int i23 = cursorM13024g.getInt(i22);
                iM13017e19 = i22;
                int i24 = iM13017e20;
                NetworkType networkTypeM71294d = C22368b0.m71294d(cursorM13024g.getInt(i24));
                iM13017e20 = i24;
                int i25 = iM13017e21;
                boolean z12 = cursorM13024g.getInt(i25) != 0;
                iM13017e21 = i25;
                int i26 = iM13017e22;
                boolean z13 = cursorM13024g.getInt(i26) != 0;
                iM13017e22 = i26;
                int i27 = iM13017e23;
                boolean z14 = cursorM13024g.getInt(i27) != 0;
                iM13017e23 = i27;
                int i28 = iM13017e24;
                boolean z15 = cursorM13024g.getInt(i28) != 0;
                iM13017e24 = i28;
                int i29 = iM13017e25;
                long j18 = cursorM13024g.getLong(i29);
                iM13017e25 = i29;
                int i31 = iM13017e26;
                long j19 = cursorM13024g.getLong(i31);
                iM13017e26 = i31;
                int i32 = iM13017e27;
                iM13017e27 = i32;
                arrayList.add(new C22387u(string, workInfo$StateM71296f, string2, string3, c2926eM13778g, c2926eM13778g2, j11, j12, j13, new C2924c(networkTypeM71294d, z12, z13, z14, z15, j18, j19, C22368b0.m71292b(cursorM13024g.isNull(i32) ? null : cursorM13024g.getBlob(i32))), i13, backoffPolicyM71293c, j14, j15, j16, j17, z11, outOfQuotaPolicyM71295e, i21, i23));
                iM13017e = i15;
                i12 = i14;
            }
            cursorM13024g.close();
            roomSQLiteQuery.m12687h();
            return arrayList;
        } catch (Throwable th3) {
            th = th3;
            cursorM13024g.close();
            roomSQLiteQuery.m12687h();
            throw th;
        }
    }

    @Override // p667v4.InterfaceC22388v
    /* renamed from: q */
    public int mo71366q(WorkInfo$State workInfo$State, String str) {
        this.f66500a.m12637k();
        InterfaceC3598h interfaceC3598hM12891b = this.f66504e.m12891b();
        interfaceC3598hM12891b.mo12684d(1, C22368b0.m71300j(workInfo$State));
        if (str == null) {
            interfaceC3598hM12891b.mo12689u(2);
        } else {
            interfaceC3598hM12891b.mo12681S0(2, str);
        }
        this.f66500a.m12638l();
        try {
            int iMo12978F = interfaceC3598hM12891b.mo12978F();
            this.f66500a.m12633c0();
            return iMo12978F;
        } finally {
            this.f66500a.m12645u();
            this.f66504e.m12897h(interfaceC3598hM12891b);
        }
    }

    @Override // p667v4.InterfaceC22388v
    /* renamed from: r */
    public void mo71367r(String str, C2926e c2926e) throws Throwable {
        this.f66500a.m12637k();
        InterfaceC3598h interfaceC3598hM12891b = this.f66506g.m12891b();
        byte[] bArrM13779m = C2926e.m13779m(c2926e);
        if (bArrM13779m == null) {
            interfaceC3598hM12891b.mo12689u(1);
        } else {
            interfaceC3598hM12891b.mo12688l1(1, bArrM13779m);
        }
        if (str == null) {
            interfaceC3598hM12891b.mo12689u(2);
        } else {
            interfaceC3598hM12891b.mo12681S0(2, str);
        }
        this.f66500a.m12638l();
        try {
            interfaceC3598hM12891b.mo12978F();
            this.f66500a.m12633c0();
        } finally {
            this.f66500a.m12645u();
            this.f66506g.m12897h(interfaceC3598hM12891b);
        }
    }

    @Override // p667v4.InterfaceC22388v
    /* renamed from: s */
    public List mo71368s() throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        RoomSQLiteQuery roomSQLiteQueryM12679c = RoomSQLiteQuery.m12679c("SELECT * FROM workspec WHERE state=1", 0);
        this.f66500a.m12637k();
        Cursor cursorM13024g = AbstractC2744b.m13024g(this.f66500a, roomSQLiteQueryM12679c, false, null);
        try {
            int iM13017e = AbstractC2743a.m13017e(cursorM13024g, "id");
            int iM13017e2 = AbstractC2743a.m13017e(cursorM13024g, "state");
            int iM13017e3 = AbstractC2743a.m13017e(cursorM13024g, "worker_class_name");
            int iM13017e4 = AbstractC2743a.m13017e(cursorM13024g, "input_merger_class_name");
            int iM13017e5 = AbstractC2743a.m13017e(cursorM13024g, "input");
            int iM13017e6 = AbstractC2743a.m13017e(cursorM13024g, "output");
            int iM13017e7 = AbstractC2743a.m13017e(cursorM13024g, "initial_delay");
            int iM13017e8 = AbstractC2743a.m13017e(cursorM13024g, "interval_duration");
            int iM13017e9 = AbstractC2743a.m13017e(cursorM13024g, "flex_duration");
            int iM13017e10 = AbstractC2743a.m13017e(cursorM13024g, "run_attempt_count");
            int iM13017e11 = AbstractC2743a.m13017e(cursorM13024g, "backoff_policy");
            int iM13017e12 = AbstractC2743a.m13017e(cursorM13024g, "backoff_delay_duration");
            int iM13017e13 = AbstractC2743a.m13017e(cursorM13024g, "last_enqueue_time");
            int iM13017e14 = AbstractC2743a.m13017e(cursorM13024g, "minimum_retention_duration");
            roomSQLiteQuery = roomSQLiteQueryM12679c;
            try {
                int iM13017e15 = AbstractC2743a.m13017e(cursorM13024g, "schedule_requested_at");
                int iM13017e16 = AbstractC2743a.m13017e(cursorM13024g, "run_in_foreground");
                int iM13017e17 = AbstractC2743a.m13017e(cursorM13024g, "out_of_quota_policy");
                int iM13017e18 = AbstractC2743a.m13017e(cursorM13024g, "period_count");
                int iM13017e19 = AbstractC2743a.m13017e(cursorM13024g, "generation");
                int iM13017e20 = AbstractC2743a.m13017e(cursorM13024g, "required_network_type");
                int iM13017e21 = AbstractC2743a.m13017e(cursorM13024g, "requires_charging");
                int iM13017e22 = AbstractC2743a.m13017e(cursorM13024g, "requires_device_idle");
                int iM13017e23 = AbstractC2743a.m13017e(cursorM13024g, "requires_battery_not_low");
                int iM13017e24 = AbstractC2743a.m13017e(cursorM13024g, "requires_storage_not_low");
                int iM13017e25 = AbstractC2743a.m13017e(cursorM13024g, "trigger_content_update_delay");
                int iM13017e26 = AbstractC2743a.m13017e(cursorM13024g, "trigger_max_content_delay");
                int iM13017e27 = AbstractC2743a.m13017e(cursorM13024g, "content_uri_triggers");
                int i11 = iM13017e14;
                ArrayList arrayList = new ArrayList(cursorM13024g.getCount());
                while (cursorM13024g.moveToNext()) {
                    String string = cursorM13024g.isNull(iM13017e) ? null : cursorM13024g.getString(iM13017e);
                    WorkInfo$State workInfo$StateM71296f = C22368b0.m71296f(cursorM13024g.getInt(iM13017e2));
                    String string2 = cursorM13024g.isNull(iM13017e3) ? null : cursorM13024g.getString(iM13017e3);
                    String string3 = cursorM13024g.isNull(iM13017e4) ? null : cursorM13024g.getString(iM13017e4);
                    C2926e c2926eM13778g = C2926e.m13778g(cursorM13024g.isNull(iM13017e5) ? null : cursorM13024g.getBlob(iM13017e5));
                    C2926e c2926eM13778g2 = C2926e.m13778g(cursorM13024g.isNull(iM13017e6) ? null : cursorM13024g.getBlob(iM13017e6));
                    long j11 = cursorM13024g.getLong(iM13017e7);
                    long j12 = cursorM13024g.getLong(iM13017e8);
                    long j13 = cursorM13024g.getLong(iM13017e9);
                    int i12 = cursorM13024g.getInt(iM13017e10);
                    BackoffPolicy backoffPolicyM71293c = C22368b0.m71293c(cursorM13024g.getInt(iM13017e11));
                    long j14 = cursorM13024g.getLong(iM13017e12);
                    long j15 = cursorM13024g.getLong(iM13017e13);
                    int i13 = i11;
                    long j16 = cursorM13024g.getLong(i13);
                    int i14 = iM13017e;
                    int i15 = iM13017e15;
                    long j17 = cursorM13024g.getLong(i15);
                    iM13017e15 = i15;
                    int i16 = iM13017e16;
                    boolean z11 = cursorM13024g.getInt(i16) != 0;
                    iM13017e16 = i16;
                    int i17 = iM13017e17;
                    OutOfQuotaPolicy outOfQuotaPolicyM71295e = C22368b0.m71295e(cursorM13024g.getInt(i17));
                    iM13017e17 = i17;
                    int i18 = iM13017e18;
                    int i19 = cursorM13024g.getInt(i18);
                    iM13017e18 = i18;
                    int i21 = iM13017e19;
                    int i22 = cursorM13024g.getInt(i21);
                    iM13017e19 = i21;
                    int i23 = iM13017e20;
                    NetworkType networkTypeM71294d = C22368b0.m71294d(cursorM13024g.getInt(i23));
                    iM13017e20 = i23;
                    int i24 = iM13017e21;
                    boolean z12 = cursorM13024g.getInt(i24) != 0;
                    iM13017e21 = i24;
                    int i25 = iM13017e22;
                    boolean z13 = cursorM13024g.getInt(i25) != 0;
                    iM13017e22 = i25;
                    int i26 = iM13017e23;
                    boolean z14 = cursorM13024g.getInt(i26) != 0;
                    iM13017e23 = i26;
                    int i27 = iM13017e24;
                    boolean z15 = cursorM13024g.getInt(i27) != 0;
                    iM13017e24 = i27;
                    int i28 = iM13017e25;
                    long j18 = cursorM13024g.getLong(i28);
                    iM13017e25 = i28;
                    int i29 = iM13017e26;
                    long j19 = cursorM13024g.getLong(i29);
                    iM13017e26 = i29;
                    int i31 = iM13017e27;
                    iM13017e27 = i31;
                    arrayList.add(new C22387u(string, workInfo$StateM71296f, string2, string3, c2926eM13778g, c2926eM13778g2, j11, j12, j13, new C2924c(networkTypeM71294d, z12, z13, z14, z15, j18, j19, C22368b0.m71292b(cursorM13024g.isNull(i31) ? null : cursorM13024g.getBlob(i31))), i12, backoffPolicyM71293c, j14, j15, j16, j17, z11, outOfQuotaPolicyM71295e, i19, i22));
                    iM13017e = i14;
                    i11 = i13;
                }
                cursorM13024g.close();
                roomSQLiteQuery.m12687h();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                cursorM13024g.close();
                roomSQLiteQuery.m12687h();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            roomSQLiteQuery = roomSQLiteQueryM12679c;
        }
    }

    @Override // p667v4.InterfaceC22388v
    /* renamed from: t */
    public boolean mo71369t() {
        boolean z11 = false;
        RoomSQLiteQuery roomSQLiteQueryM12679c = RoomSQLiteQuery.m12679c("SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1", 0);
        this.f66500a.m12637k();
        Cursor cursorM13024g = AbstractC2744b.m13024g(this.f66500a, roomSQLiteQueryM12679c, false, null);
        try {
            if (cursorM13024g.moveToFirst()) {
                if (cursorM13024g.getInt(0) != 0) {
                    z11 = true;
                }
            }
            return z11;
        } finally {
            cursorM13024g.close();
            roomSQLiteQueryM12679c.m12687h();
        }
    }

    @Override // p667v4.InterfaceC22388v
    /* renamed from: u */
    public int mo71370u(String str) {
        this.f66500a.m12637k();
        InterfaceC3598h interfaceC3598hM12891b = this.f66509j.m12891b();
        if (str == null) {
            interfaceC3598hM12891b.mo12689u(1);
        } else {
            interfaceC3598hM12891b.mo12681S0(1, str);
        }
        this.f66500a.m12638l();
        try {
            int iMo12978F = interfaceC3598hM12891b.mo12978F();
            this.f66500a.m12633c0();
            return iMo12978F;
        } finally {
            this.f66500a.m12645u();
            this.f66509j.m12897h(interfaceC3598hM12891b);
        }
    }

    @Override // p667v4.InterfaceC22388v
    /* renamed from: v */
    public int mo71371v(String str) {
        this.f66500a.m12637k();
        InterfaceC3598h interfaceC3598hM12891b = this.f66508i.m12891b();
        if (str == null) {
            interfaceC3598hM12891b.mo12689u(1);
        } else {
            interfaceC3598hM12891b.mo12681S0(1, str);
        }
        this.f66500a.m12638l();
        try {
            int iMo12978F = interfaceC3598hM12891b.mo12978F();
            this.f66500a.m12633c0();
            return iMo12978F;
        } finally {
            this.f66500a.m12645u();
            this.f66508i.m12897h(interfaceC3598hM12891b);
        }
    }
}
