package p667v4;

import android.database.Cursor;
import androidx.room.AbstractC2679i;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.AbstractC2744b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p050c4.InterfaceC3598h;

/* renamed from: v4.c */
/* loaded from: classes.dex */
public final class C22369c implements InterfaceC22367b {

    /* renamed from: a */
    public final RoomDatabase f66441a;

    /* renamed from: b */
    public final AbstractC2679i f66442b;

    /* renamed from: v4.c$a */
    public class a extends AbstractC2679i {
        public a(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.AbstractC2678h0
        /* renamed from: e */
        public String mo12894e() {
            return "INSERT OR IGNORE INTO `Dependency` (`work_spec_id`,`prerequisite_id`) VALUES (?,?)";
        }

        @Override // androidx.room.AbstractC2679i
        /* renamed from: l, reason: merged with bridge method [inline-methods] */
        public void mo12898j(InterfaceC3598h interfaceC3598h, C22365a c22365a) {
            if (c22365a.m71280b() == null) {
                interfaceC3598h.mo12689u(1);
            } else {
                interfaceC3598h.mo12681S0(1, c22365a.m71280b());
            }
            if (c22365a.m71279a() == null) {
                interfaceC3598h.mo12689u(2);
            } else {
                interfaceC3598h.mo12681S0(2, c22365a.m71279a());
            }
        }
    }

    public C22369c(RoomDatabase roomDatabase) {
        this.f66441a = roomDatabase;
        this.f66442b = new a(roomDatabase);
    }

    /* renamed from: e */
    public static List m71301e() {
        return Collections.EMPTY_LIST;
    }

    @Override // p667v4.InterfaceC22367b
    /* renamed from: a */
    public List mo71287a(String str) {
        RoomSQLiteQuery roomSQLiteQueryM12679c = RoomSQLiteQuery.m12679c("SELECT work_spec_id FROM dependency WHERE prerequisite_id=?", 1);
        if (str == null) {
            roomSQLiteQueryM12679c.mo12689u(1);
        } else {
            roomSQLiteQueryM12679c.mo12681S0(1, str);
        }
        this.f66441a.m12637k();
        Cursor cursorM13024g = AbstractC2744b.m13024g(this.f66441a, roomSQLiteQueryM12679c, false, null);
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

    @Override // p667v4.InterfaceC22367b
    /* renamed from: b */
    public boolean mo71288b(String str) {
        RoomSQLiteQuery roomSQLiteQueryM12679c = RoomSQLiteQuery.m12679c("SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)", 1);
        if (str == null) {
            roomSQLiteQueryM12679c.mo12689u(1);
        } else {
            roomSQLiteQueryM12679c.mo12681S0(1, str);
        }
        this.f66441a.m12637k();
        boolean z11 = false;
        Cursor cursorM13024g = AbstractC2744b.m13024g(this.f66441a, roomSQLiteQueryM12679c, false, null);
        try {
            if (cursorM13024g.moveToFirst()) {
                z11 = cursorM13024g.getInt(0) != 0;
            }
            return z11;
        } finally {
            cursorM13024g.close();
            roomSQLiteQueryM12679c.m12687h();
        }
    }

    @Override // p667v4.InterfaceC22367b
    /* renamed from: c */
    public boolean mo71289c(String str) {
        RoomSQLiteQuery roomSQLiteQueryM12679c = RoomSQLiteQuery.m12679c("SELECT COUNT(*)>0 FROM dependency WHERE prerequisite_id=?", 1);
        if (str == null) {
            roomSQLiteQueryM12679c.mo12689u(1);
        } else {
            roomSQLiteQueryM12679c.mo12681S0(1, str);
        }
        this.f66441a.m12637k();
        boolean z11 = false;
        Cursor cursorM13024g = AbstractC2744b.m13024g(this.f66441a, roomSQLiteQueryM12679c, false, null);
        try {
            if (cursorM13024g.moveToFirst()) {
                z11 = cursorM13024g.getInt(0) != 0;
            }
            return z11;
        } finally {
            cursorM13024g.close();
            roomSQLiteQueryM12679c.m12687h();
        }
    }

    @Override // p667v4.InterfaceC22367b
    /* renamed from: d */
    public void mo71290d(C22365a c22365a) {
        this.f66441a.m12637k();
        this.f66441a.m12638l();
        try {
            this.f66442b.m12899k(c22365a);
            this.f66441a.m12633c0();
        } finally {
            this.f66441a.m12645u();
        }
    }
}
