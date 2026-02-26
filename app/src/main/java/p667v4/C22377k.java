package p667v4;

import android.database.Cursor;
import androidx.room.AbstractC2678h0;
import androidx.room.AbstractC2679i;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.AbstractC2743a;
import androidx.room.util.AbstractC2744b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p050c4.InterfaceC3598h;
import p667v4.InterfaceC22376j;

/* renamed from: v4.k */
/* loaded from: classes.dex */
public final class C22377k implements InterfaceC22376j {

    /* renamed from: a */
    public final RoomDatabase f66452a;

    /* renamed from: b */
    public final AbstractC2679i f66453b;

    /* renamed from: c */
    public final AbstractC2678h0 f66454c;

    /* renamed from: d */
    public final AbstractC2678h0 f66455d;

    /* renamed from: v4.k$a */
    public class a extends AbstractC2679i {
        public a(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.AbstractC2678h0
        /* renamed from: e */
        public String mo12894e() {
            return "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`generation`,`system_id`) VALUES (?,?,?)";
        }

        @Override // androidx.room.AbstractC2679i
        /* renamed from: l, reason: merged with bridge method [inline-methods] */
        public void mo12898j(InterfaceC3598h interfaceC3598h, C22375i c22375i) {
            String str = c22375i.f66449a;
            if (str == null) {
                interfaceC3598h.mo12689u(1);
            } else {
                interfaceC3598h.mo12681S0(1, str);
            }
            interfaceC3598h.mo12684d(2, c22375i.m71310a());
            interfaceC3598h.mo12684d(3, c22375i.f66451c);
        }
    }

    /* renamed from: v4.k$b */
    public class b extends AbstractC2678h0 {
        public b(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.AbstractC2678h0
        /* renamed from: e */
        public String mo12894e() {
            return "DELETE FROM SystemIdInfo where work_spec_id=? AND generation=?";
        }
    }

    /* renamed from: v4.k$c */
    public class c extends AbstractC2678h0 {
        public c(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.AbstractC2678h0
        /* renamed from: e */
        public String mo12894e() {
            return "DELETE FROM SystemIdInfo where work_spec_id=?";
        }
    }

    public C22377k(RoomDatabase roomDatabase) {
        this.f66452a = roomDatabase;
        this.f66453b = new a(roomDatabase);
        this.f66454c = new b(roomDatabase);
        this.f66455d = new c(roomDatabase);
    }

    /* renamed from: h */
    public static List m71320h() {
        return Collections.EMPTY_LIST;
    }

    @Override // p667v4.InterfaceC22376j
    /* renamed from: a */
    public void mo71311a(C22379m c22379m) {
        InterfaceC22376j.a.m71319b(this, c22379m);
    }

    @Override // p667v4.InterfaceC22376j
    /* renamed from: b */
    public C22375i mo71312b(String str, int i11) {
        RoomSQLiteQuery roomSQLiteQueryM12679c = RoomSQLiteQuery.m12679c("SELECT * FROM SystemIdInfo WHERE work_spec_id=? AND generation=?", 2);
        if (str == null) {
            roomSQLiteQueryM12679c.mo12689u(1);
        } else {
            roomSQLiteQueryM12679c.mo12681S0(1, str);
        }
        roomSQLiteQueryM12679c.mo12684d(2, i11);
        this.f66452a.m12637k();
        C22375i c22375i = null;
        String string = null;
        Cursor cursorM13024g = AbstractC2744b.m13024g(this.f66452a, roomSQLiteQueryM12679c, false, null);
        try {
            int iM13017e = AbstractC2743a.m13017e(cursorM13024g, "work_spec_id");
            int iM13017e2 = AbstractC2743a.m13017e(cursorM13024g, "generation");
            int iM13017e3 = AbstractC2743a.m13017e(cursorM13024g, "system_id");
            if (cursorM13024g.moveToFirst()) {
                if (!cursorM13024g.isNull(iM13017e)) {
                    string = cursorM13024g.getString(iM13017e);
                }
                c22375i = new C22375i(string, cursorM13024g.getInt(iM13017e2), cursorM13024g.getInt(iM13017e3));
            }
            return c22375i;
        } finally {
            cursorM13024g.close();
            roomSQLiteQueryM12679c.m12687h();
        }
    }

    @Override // p667v4.InterfaceC22376j
    /* renamed from: c */
    public void mo71313c(C22375i c22375i) {
        this.f66452a.m12637k();
        this.f66452a.m12638l();
        try {
            this.f66453b.m12899k(c22375i);
            this.f66452a.m12633c0();
        } finally {
            this.f66452a.m12645u();
        }
    }

    @Override // p667v4.InterfaceC22376j
    /* renamed from: d */
    public List mo71314d() {
        RoomSQLiteQuery roomSQLiteQueryM12679c = RoomSQLiteQuery.m12679c("SELECT DISTINCT work_spec_id FROM SystemIdInfo", 0);
        this.f66452a.m12637k();
        Cursor cursorM13024g = AbstractC2744b.m13024g(this.f66452a, roomSQLiteQueryM12679c, false, null);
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

    @Override // p667v4.InterfaceC22376j
    /* renamed from: e */
    public C22375i mo71315e(C22379m c22379m) {
        return InterfaceC22376j.a.m71318a(this, c22379m);
    }

    @Override // p667v4.InterfaceC22376j
    /* renamed from: f */
    public void mo71316f(String str, int i11) {
        this.f66452a.m12637k();
        InterfaceC3598h interfaceC3598hM12891b = this.f66454c.m12891b();
        if (str == null) {
            interfaceC3598hM12891b.mo12689u(1);
        } else {
            interfaceC3598hM12891b.mo12681S0(1, str);
        }
        interfaceC3598hM12891b.mo12684d(2, i11);
        this.f66452a.m12638l();
        try {
            interfaceC3598hM12891b.mo12978F();
            this.f66452a.m12633c0();
        } finally {
            this.f66452a.m12645u();
            this.f66454c.m12897h(interfaceC3598hM12891b);
        }
    }

    @Override // p667v4.InterfaceC22376j
    /* renamed from: g */
    public void mo71317g(String str) {
        this.f66452a.m12637k();
        InterfaceC3598h interfaceC3598hM12891b = this.f66455d.m12891b();
        if (str == null) {
            interfaceC3598hM12891b.mo12689u(1);
        } else {
            interfaceC3598hM12891b.mo12681S0(1, str);
        }
        this.f66452a.m12638l();
        try {
            interfaceC3598hM12891b.mo12978F();
            this.f66452a.m12633c0();
        } finally {
            this.f66452a.m12645u();
            this.f66455d.m12897h(interfaceC3598hM12891b);
        }
    }
}
