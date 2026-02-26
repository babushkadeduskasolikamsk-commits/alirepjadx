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

/* renamed from: v4.p */
/* loaded from: classes.dex */
public final class C22382p implements InterfaceC22381o {

    /* renamed from: a */
    public final RoomDatabase f66463a;

    /* renamed from: b */
    public final AbstractC2679i f66464b;

    /* renamed from: v4.p$a */
    public class a extends AbstractC2679i {
        public a(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.AbstractC2678h0
        /* renamed from: e */
        public String mo12894e() {
            return "INSERT OR IGNORE INTO `WorkName` (`name`,`work_spec_id`) VALUES (?,?)";
        }

        @Override // androidx.room.AbstractC2679i
        /* renamed from: l, reason: merged with bridge method [inline-methods] */
        public void mo12898j(InterfaceC3598h interfaceC3598h, C22380n c22380n) {
            if (c22380n.m71325a() == null) {
                interfaceC3598h.mo12689u(1);
            } else {
                interfaceC3598h.mo12681S0(1, c22380n.m71325a());
            }
            if (c22380n.m71326b() == null) {
                interfaceC3598h.mo12689u(2);
            } else {
                interfaceC3598h.mo12681S0(2, c22380n.m71326b());
            }
        }
    }

    public C22382p(RoomDatabase roomDatabase) {
        this.f66463a = roomDatabase;
        this.f66464b = new a(roomDatabase);
    }

    /* renamed from: c */
    public static List m71329c() {
        return Collections.EMPTY_LIST;
    }

    @Override // p667v4.InterfaceC22381o
    /* renamed from: a */
    public void mo71327a(C22380n c22380n) {
        this.f66463a.m12637k();
        this.f66463a.m12638l();
        try {
            this.f66464b.m12899k(c22380n);
            this.f66463a.m12633c0();
        } finally {
            this.f66463a.m12645u();
        }
    }

    @Override // p667v4.InterfaceC22381o
    /* renamed from: b */
    public List mo71328b(String str) {
        RoomSQLiteQuery roomSQLiteQueryM12679c = RoomSQLiteQuery.m12679c("SELECT name FROM workname WHERE work_spec_id=?", 1);
        if (str == null) {
            roomSQLiteQueryM12679c.mo12689u(1);
        } else {
            roomSQLiteQueryM12679c.mo12681S0(1, str);
        }
        this.f66463a.m12637k();
        Cursor cursorM13024g = AbstractC2744b.m13024g(this.f66463a, roomSQLiteQueryM12679c, false, null);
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
}
