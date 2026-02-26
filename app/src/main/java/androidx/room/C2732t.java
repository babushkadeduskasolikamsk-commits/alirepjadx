package androidx.room;

import androidx.room.AbstractC2643a;
import androidx.room.AbstractC2648c0;
import androidx.room.RoomDatabase;
import androidx.room.coroutines.AbstractC2660g;
import androidx.room.coroutines.ConnectionPool;
import androidx.room.driver.C2667a;
import androidx.room.driver.C2668b;
import androidx.room.driver.C2669c;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p032b4.InterfaceC3283b;
import p032b4.InterfaceC3284c;
import p050c4.InterfaceC3594d;
import p050c4.InterfaceC3595e;

/* renamed from: androidx.room.t */
/* loaded from: classes3.dex */
public final class C2732t extends AbstractC2643a {

    /* renamed from: d */
    public final C2663d f9883d;

    /* renamed from: e */
    public final AbstractC2648c0 f9884e;

    /* renamed from: f */
    public final List f9885f;

    /* renamed from: g */
    public final ConnectionPool f9886g;

    /* renamed from: h */
    public InterfaceC3594d f9887h;

    /* renamed from: androidx.room.t$a */
    public static final class a extends AbstractC2648c0 {
        public a() {
            super(-1, "", "");
        }

        @Override // androidx.room.AbstractC2648c0
        /* renamed from: a */
        public void mo12762a(InterfaceC3283b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }

        @Override // androidx.room.AbstractC2648c0
        /* renamed from: b */
        public void mo12763b(InterfaceC3283b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }

        @Override // androidx.room.AbstractC2648c0
        /* renamed from: f */
        public void mo12767f(InterfaceC3283b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }

        @Override // androidx.room.AbstractC2648c0
        /* renamed from: g */
        public void mo12768g(InterfaceC3283b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }

        @Override // androidx.room.AbstractC2648c0
        /* renamed from: h */
        public void mo12769h(InterfaceC3283b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }

        @Override // androidx.room.AbstractC2648c0
        /* renamed from: i */
        public void mo12770i(InterfaceC3283b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }

        @Override // androidx.room.AbstractC2648c0
        /* renamed from: j */
        public AbstractC2648c0.a mo12771j(InterfaceC3283b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }
    }

    /* renamed from: androidx.room.t$b */
    public final class b extends InterfaceC3595e.a {
        public b(int i11) {
            super(i11);
        }

        @Override // p050c4.InterfaceC3595e.a
        /* renamed from: d */
        public void mo12861d(InterfaceC3594d db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            C2732t.this.m12748x(new C2667a(db2));
        }

        @Override // p050c4.InterfaceC3595e.a
        /* renamed from: e */
        public void mo12862e(InterfaceC3594d db2, int i11, int i12) {
            Intrinsics.checkNotNullParameter(db2, "db");
            mo12864g(db2, i11, i12);
        }

        @Override // p050c4.InterfaceC3595e.a
        /* renamed from: f */
        public void mo12863f(InterfaceC3594d db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            C2732t.this.m12750z(new C2667a(db2));
            C2732t.this.f9887h = db2;
        }

        @Override // p050c4.InterfaceC3595e.a
        /* renamed from: g */
        public void mo12864g(InterfaceC3594d db2, int i11, int i12) {
            Intrinsics.checkNotNullParameter(db2, "db");
            C2732t.this.m12749y(new C2667a(db2), i11, i12);
        }
    }

    /* renamed from: androidx.room.t$c */
    public static final class c extends RoomDatabase.AbstractC2629b {

        /* renamed from: a */
        public final /* synthetic */ Function1 f9889a;

        public c(Function1 function1) {
            this.f9889a = function1;
        }

        @Override // androidx.room.RoomDatabase.AbstractC2629b
        /* renamed from: f */
        public void mo12663f(InterfaceC3594d db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            this.f9889a.invoke(db2);
        }
    }

    public C2732t(C2663d config, AbstractC2648c0 openDelegate) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(openDelegate, "openDelegate");
        this.f9883d = config;
        this.f9884e = openDelegate;
        List list = config.f9754e;
        this.f9885f = list == null ? CollectionsKt.emptyList() : list;
        InterfaceC3284c interfaceC3284c = config.f9769t;
        if (interfaceC3284c != null) {
            this.f9886g = config.f9751b == null ? AbstractC2660g.m12819b(new AbstractC2643a.b(this, interfaceC3284c), ":memory:") : AbstractC2660g.m12818a(new AbstractC2643a.b(this, interfaceC3284c), config.f9751b, m12740p(config.f9756g), m12741q(config.f9756g));
        } else {
            if (config.f9752c == null) {
                throw new IllegalArgumentException("SQLiteManager was constructed with both null driver and open helper factory!");
            }
            this.f9886g = new C2668b(new C2669c(config.f9752c.mo12983a(InterfaceC3595e.b.f12358f.m15695a(config.f9750a).m15693d(config.f9751b).m15692c(new b(openDelegate.m12766e())).m15691b())));
        }
        m12998H();
    }

    /* renamed from: D */
    public static final Unit m12994D(C2732t c2732t, InterfaceC3594d db2) {
        Intrinsics.checkNotNullParameter(db2, "db");
        c2732t.f9887h = db2;
        return Unit.INSTANCE;
    }

    @Override // androidx.room.AbstractC2643a
    /* renamed from: A */
    public String mo12728A(String fileName) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        if (Intrinsics.areEqual(fileName, ":memory:")) {
            return fileName;
        }
        String absolutePath = mo12739o().f9750a.getDatabasePath(fileName).getAbsolutePath();
        Intrinsics.checkNotNull(absolutePath);
        return absolutePath;
    }

    /* renamed from: F */
    public final void m12996F() {
        this.f9886g.close();
    }

    /* renamed from: G */
    public final InterfaceC3595e m12997G() {
        C2669c c2669cM12839b;
        ConnectionPool connectionPool = this.f9886g;
        C2668b c2668b = connectionPool instanceof C2668b ? (C2668b) connectionPool : null;
        if (c2668b == null || (c2669cM12839b = c2668b.m12839b()) == null) {
            return null;
        }
        return c2669cM12839b.m12840b();
    }

    /* renamed from: H */
    public final void m12998H() {
        boolean z11 = mo12739o().f9756g == RoomDatabase.JournalMode.WRITE_AHEAD_LOGGING;
        InterfaceC3595e interfaceC3595eM12997G = m12997G();
        if (interfaceC3595eM12997G != null) {
            interfaceC3595eM12997G.setWriteAheadLoggingEnabled(z11);
        }
    }

    /* renamed from: I */
    public final C2663d m12999I(C2663d c2663d, Function1 function1) {
        List listEmptyList = c2663d.f9754e;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        return C2663d.m12828b(c2663d, null, null, null, null, CollectionsKt.plus((Collection<? extends c>) listEmptyList, new c(function1)), false, null, null, null, null, false, false, null, null, null, null, null, null, null, false, null, null, 4194287, null);
    }

    /* renamed from: J */
    public final boolean m13000J() {
        InterfaceC3594d interfaceC3594d = this.f9887h;
        if (interfaceC3594d != null) {
            return interfaceC3594d.isOpen();
        }
        return false;
    }

    /* renamed from: K */
    public Object m13001K(boolean z11, Function2 function2, Continuation continuation) {
        return this.f9886g.mo12772L(z11, function2, continuation);
    }

    @Override // androidx.room.AbstractC2643a
    /* renamed from: n */
    public List mo12738n() {
        return this.f9885f;
    }

    @Override // androidx.room.AbstractC2643a
    /* renamed from: o */
    public C2663d mo12739o() {
        return this.f9883d;
    }

    @Override // androidx.room.AbstractC2643a
    /* renamed from: r */
    public AbstractC2648c0 mo12742r() {
        return this.f9884e;
    }

    public C2732t(C2663d config, Function1 supportOpenHelperFactory) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(supportOpenHelperFactory, "supportOpenHelperFactory");
        this.f9883d = config;
        this.f9884e = new a();
        List list = config.f9754e;
        this.f9885f = list == null ? CollectionsKt.emptyList() : list;
        this.f9886g = new C2668b(new C2669c((InterfaceC3595e) supportOpenHelperFactory.invoke(m12999I(config, new Function1() { // from class: androidx.room.s
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C2732t.m12994D(this.f9829a, (InterfaceC3594d) obj);
            }
        }))));
        m12998H();
    }
}
