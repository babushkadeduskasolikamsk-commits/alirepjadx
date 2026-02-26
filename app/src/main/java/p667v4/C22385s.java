package p667v4;

import androidx.room.AbstractC2678h0;
import androidx.room.AbstractC2679i;
import androidx.room.RoomDatabase;
import androidx.work.C2926e;
import java.util.Collections;
import java.util.List;
import p050c4.InterfaceC3598h;

/* renamed from: v4.s */
/* loaded from: classes.dex */
public final class C22385s implements InterfaceC22384r {

    /* renamed from: a */
    public final RoomDatabase f66468a;

    /* renamed from: b */
    public final AbstractC2679i f66469b;

    /* renamed from: c */
    public final AbstractC2678h0 f66470c;

    /* renamed from: d */
    public final AbstractC2678h0 f66471d;

    /* renamed from: v4.s$a */
    public class a extends AbstractC2679i {
        public a(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.AbstractC2678h0
        /* renamed from: e */
        public String mo12894e() {
            return "INSERT OR REPLACE INTO `WorkProgress` (`work_spec_id`,`progress`) VALUES (?,?)";
        }

        @Override // androidx.room.AbstractC2679i
        /* renamed from: l, reason: merged with bridge method [inline-methods] */
        public void mo12898j(InterfaceC3598h interfaceC3598h, C22383q c22383q) throws Throwable {
            if (c22383q.m71332b() == null) {
                interfaceC3598h.mo12689u(1);
            } else {
                interfaceC3598h.mo12681S0(1, c22383q.m71332b());
            }
            byte[] bArrM13779m = C2926e.m13779m(c22383q.m71331a());
            if (bArrM13779m == null) {
                interfaceC3598h.mo12689u(2);
            } else {
                interfaceC3598h.mo12688l1(2, bArrM13779m);
            }
        }
    }

    /* renamed from: v4.s$b */
    public class b extends AbstractC2678h0 {
        public b(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.AbstractC2678h0
        /* renamed from: e */
        public String mo12894e() {
            return "DELETE from WorkProgress where work_spec_id=?";
        }
    }

    /* renamed from: v4.s$c */
    public class c extends AbstractC2678h0 {
        public c(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.AbstractC2678h0
        /* renamed from: e */
        public String mo12894e() {
            return "DELETE FROM WorkProgress";
        }
    }

    public C22385s(RoomDatabase roomDatabase) {
        this.f66468a = roomDatabase;
        this.f66469b = new a(roomDatabase);
        this.f66470c = new b(roomDatabase);
        this.f66471d = new c(roomDatabase);
    }

    /* renamed from: d */
    public static List m71336d() {
        return Collections.EMPTY_LIST;
    }

    @Override // p667v4.InterfaceC22384r
    /* renamed from: a */
    public void mo71333a(String str) {
        this.f66468a.m12637k();
        InterfaceC3598h interfaceC3598hM12891b = this.f66470c.m12891b();
        if (str == null) {
            interfaceC3598hM12891b.mo12689u(1);
        } else {
            interfaceC3598hM12891b.mo12681S0(1, str);
        }
        this.f66468a.m12638l();
        try {
            interfaceC3598hM12891b.mo12978F();
            this.f66468a.m12633c0();
        } finally {
            this.f66468a.m12645u();
            this.f66470c.m12897h(interfaceC3598hM12891b);
        }
    }

    @Override // p667v4.InterfaceC22384r
    /* renamed from: b */
    public void mo71334b() {
        this.f66468a.m12637k();
        InterfaceC3598h interfaceC3598hM12891b = this.f66471d.m12891b();
        this.f66468a.m12638l();
        try {
            interfaceC3598hM12891b.mo12978F();
            this.f66468a.m12633c0();
        } finally {
            this.f66468a.m12645u();
            this.f66471d.m12897h(interfaceC3598hM12891b);
        }
    }

    @Override // p667v4.InterfaceC22384r
    /* renamed from: c */
    public void mo71335c(C22383q c22383q) {
        this.f66468a.m12637k();
        this.f66468a.m12638l();
        try {
            this.f66469b.m12899k(c22383q);
            this.f66468a.m12633c0();
        } finally {
            this.f66468a.m12645u();
        }
    }
}
