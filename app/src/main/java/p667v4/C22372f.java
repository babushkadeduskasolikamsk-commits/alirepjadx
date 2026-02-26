package p667v4;

import android.database.Cursor;
import androidx.room.AbstractC2679i;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.AbstractC2744b;
import java.util.Collections;
import java.util.List;
import p050c4.InterfaceC3598h;

/* renamed from: v4.f */
/* loaded from: classes.dex */
public final class C22372f implements InterfaceC22371e {

    /* renamed from: a */
    public final RoomDatabase f66446a;

    /* renamed from: b */
    public final AbstractC2679i f66447b;

    /* renamed from: v4.f$a */
    public class a extends AbstractC2679i {
        public a(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.AbstractC2678h0
        /* renamed from: e */
        public String mo12894e() {
            return "INSERT OR REPLACE INTO `Preference` (`key`,`long_value`) VALUES (?,?)";
        }

        @Override // androidx.room.AbstractC2679i
        /* renamed from: l, reason: merged with bridge method [inline-methods] */
        public void mo12898j(InterfaceC3598h interfaceC3598h, C22370d c22370d) {
            if (c22370d.m71303a() == null) {
                interfaceC3598h.mo12689u(1);
            } else {
                interfaceC3598h.mo12681S0(1, c22370d.m71303a());
            }
            if (c22370d.m71304b() == null) {
                interfaceC3598h.mo12689u(2);
            } else {
                interfaceC3598h.mo12684d(2, c22370d.m71304b().longValue());
            }
        }
    }

    public C22372f(RoomDatabase roomDatabase) {
        this.f66446a = roomDatabase;
        this.f66447b = new a(roomDatabase);
    }

    /* renamed from: c */
    public static List m71307c() {
        return Collections.EMPTY_LIST;
    }

    @Override // p667v4.InterfaceC22371e
    /* renamed from: a */
    public void mo71305a(C22370d c22370d) {
        this.f66446a.m12637k();
        this.f66446a.m12638l();
        try {
            this.f66447b.m12899k(c22370d);
            this.f66446a.m12633c0();
        } finally {
            this.f66446a.m12645u();
        }
    }

    @Override // p667v4.InterfaceC22371e
    /* renamed from: b */
    public Long mo71306b(String str) {
        RoomSQLiteQuery roomSQLiteQueryM12679c = RoomSQLiteQuery.m12679c("SELECT long_value FROM Preference where `key`=?", 1);
        if (str == null) {
            roomSQLiteQueryM12679c.mo12689u(1);
        } else {
            roomSQLiteQueryM12679c.mo12681S0(1, str);
        }
        this.f66446a.m12637k();
        Long lValueOf = null;
        Cursor cursorM13024g = AbstractC2744b.m13024g(this.f66446a, roomSQLiteQueryM12679c, false, null);
        try {
            if (cursorM13024g.moveToFirst() && !cursorM13024g.isNull(0)) {
                lValueOf = Long.valueOf(cursorM13024g.getLong(0));
            }
            return lValueOf;
        } finally {
            cursorM13024g.close();
            roomSQLiteQueryM12679c.m12687h();
        }
    }
}
