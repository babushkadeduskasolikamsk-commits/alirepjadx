package p667v4;

import android.database.Cursor;
import androidx.room.AbstractC2678h0;
import androidx.room.AbstractC2679i;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.AbstractC2744b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import p050c4.InterfaceC3598h;
import p667v4.InterfaceC22392z;

/* renamed from: v4.a0 */
/* loaded from: classes.dex */
public final class C22366a0 implements InterfaceC22392z {

    /* renamed from: a */
    public final RoomDatabase f66431a;

    /* renamed from: b */
    public final AbstractC2679i f66432b;

    /* renamed from: c */
    public final AbstractC2678h0 f66433c;

    /* renamed from: v4.a0$a */
    public class a extends AbstractC2679i {
        public a(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.AbstractC2678h0
        /* renamed from: e */
        public String mo12894e() {
            return "INSERT OR IGNORE INTO `WorkTag` (`tag`,`work_spec_id`) VALUES (?,?)";
        }

        @Override // androidx.room.AbstractC2679i
        /* renamed from: l, reason: merged with bridge method [inline-methods] */
        public void mo12898j(InterfaceC3598h interfaceC3598h, C22391y c22391y) {
            if (c22391y.m71376a() == null) {
                interfaceC3598h.mo12689u(1);
            } else {
                interfaceC3598h.mo12681S0(1, c22391y.m71376a());
            }
            if (c22391y.m71377b() == null) {
                interfaceC3598h.mo12689u(2);
            } else {
                interfaceC3598h.mo12681S0(2, c22391y.m71377b());
            }
        }
    }

    /* renamed from: v4.a0$b */
    public class b extends AbstractC2678h0 {
        public b(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.AbstractC2678h0
        /* renamed from: e */
        public String mo12894e() {
            return "DELETE FROM worktag WHERE work_spec_id=?";
        }
    }

    public C22366a0(RoomDatabase roomDatabase) {
        this.f66431a = roomDatabase;
        this.f66432b = new a(roomDatabase);
        this.f66433c = new b(roomDatabase);
    }

    /* renamed from: e */
    public static List m71281e() {
        return Collections.EMPTY_LIST;
    }

    @Override // p667v4.InterfaceC22392z
    /* renamed from: a */
    public List mo71282a(String str) {
        RoomSQLiteQuery roomSQLiteQueryM12679c = RoomSQLiteQuery.m12679c("SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?", 1);
        if (str == null) {
            roomSQLiteQueryM12679c.mo12689u(1);
        } else {
            roomSQLiteQueryM12679c.mo12681S0(1, str);
        }
        this.f66431a.m12637k();
        Cursor cursorM13024g = AbstractC2744b.m13024g(this.f66431a, roomSQLiteQueryM12679c, false, null);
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

    @Override // p667v4.InterfaceC22392z
    /* renamed from: b */
    public void mo71283b(String str) {
        this.f66431a.m12637k();
        InterfaceC3598h interfaceC3598hM12891b = this.f66433c.m12891b();
        if (str == null) {
            interfaceC3598hM12891b.mo12689u(1);
        } else {
            interfaceC3598hM12891b.mo12681S0(1, str);
        }
        this.f66431a.m12638l();
        try {
            interfaceC3598hM12891b.mo12978F();
            this.f66431a.m12633c0();
        } finally {
            this.f66431a.m12645u();
            this.f66433c.m12897h(interfaceC3598hM12891b);
        }
    }

    @Override // p667v4.InterfaceC22392z
    /* renamed from: c */
    public void mo71284c(C22391y c22391y) {
        this.f66431a.m12637k();
        this.f66431a.m12638l();
        try {
            this.f66432b.m12899k(c22391y);
            this.f66431a.m12633c0();
        } finally {
            this.f66431a.m12645u();
        }
    }

    @Override // p667v4.InterfaceC22392z
    /* renamed from: d */
    public void mo71285d(String str, Set set) {
        InterfaceC22392z.a.m71378a(this, str, set);
    }
}
