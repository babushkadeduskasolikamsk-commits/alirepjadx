package com.aliexpress.aer.core.network.shared.headers.data;

import androidx.room.AbstractC2673f;
import androidx.room.AbstractC2677h;
import androidx.room.RoomDatabase;
import androidx.room.util.AbstractC2744b;
import androidx.room.util.AbstractC2751i;
import bh.InterfaceC3396a;
import com.aliexpress.aer.core.network.shared.headers.HostType;
import com.aliexpress.aer.core.network.shared.headers.NetworkHeader;
import com.aliexpress.aer.core.network.shared.headers.data.C5200a;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p032b4.InterfaceC3283b;
import p032b4.InterfaceC3286e;

/* renamed from: com.aliexpress.aer.core.network.shared.headers.data.a */
/* loaded from: classes4.dex */
public final class C5200a implements InterfaceC3396a {

    /* renamed from: d */
    public static final c f18048d = new c(null);

    /* renamed from: a */
    public final RoomDatabase f18049a;

    /* renamed from: b */
    public final AbstractC2677h f18050b;

    /* renamed from: c */
    public final AbstractC2673f f18051c;

    /* renamed from: com.aliexpress.aer.core.network.shared.headers.data.a$a */
    public static final class a extends AbstractC2677h {
        public a() {
        }

        @Override // androidx.room.AbstractC2677h
        /* renamed from: b */
        public String mo12886b() {
            return "INSERT OR REPLACE INTO `NetworkHeader` (`name`,`hostType`,`value`,`enabled`) VALUES (?,?,?,?)";
        }

        @Override // androidx.room.AbstractC2677h
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void mo12885a(InterfaceC3286e statement, NetworkHeader entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.mo12805T(1, entity.getName());
            statement.mo12805T(2, C5200a.this.m21191g(entity.getHostType()));
            statement.mo12805T(3, entity.getValue());
            statement.mo12807d(4, entity.getEnabled() ? 1L : 0L);
        }
    }

    /* renamed from: com.aliexpress.aer.core.network.shared.headers.data.a$b */
    public static final class b extends AbstractC2673f {
        public b() {
        }

        @Override // androidx.room.AbstractC2673f
        /* renamed from: b */
        public String mo12879b() {
            return "DELETE FROM `NetworkHeader` WHERE `name` = ? AND `hostType` = ?";
        }

        @Override // androidx.room.AbstractC2673f
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void mo12878a(InterfaceC3286e statement, NetworkHeader entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.mo12805T(1, entity.getName());
            statement.mo12805T(2, C5200a.this.m21191g(entity.getHostType()));
        }
    }

    /* renamed from: com.aliexpress.aer.core.network.shared.headers.data.a$c */
    public static final class c {
        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final List m21195a() {
            return CollectionsKt.emptyList();
        }

        public c() {
        }
    }

    /* renamed from: com.aliexpress.aer.core.network.shared.headers.data.a$d */
    public /* synthetic */ class d {

        /* renamed from: a */
        public static final /* synthetic */ int[] f18054a;

        static {
            int[] iArr = new int[HostType.values().length];
            try {
                iArr[HostType.Mixer.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[HostType.MTOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f18054a = iArr;
        }
    }

    public C5200a(RoomDatabase __db) {
        Intrinsics.checkNotNullParameter(__db, "__db");
        this.f18049a = __db;
        this.f18050b = new a();
        this.f18051c = new b();
    }

    /* renamed from: j */
    public static final List m21188j(String str, C5200a c5200a, InterfaceC3283b _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        InterfaceC3286e interfaceC3286eMo12822b2 = _connection.mo12822b2(str);
        try {
            int iM13040c = AbstractC2751i.m13040c(interfaceC3286eMo12822b2, "name");
            int iM13040c2 = AbstractC2751i.m13040c(interfaceC3286eMo12822b2, "hostType");
            int iM13040c3 = AbstractC2751i.m13040c(interfaceC3286eMo12822b2, "value");
            int iM13040c4 = AbstractC2751i.m13040c(interfaceC3286eMo12822b2, "enabled");
            ArrayList arrayList = new ArrayList();
            while (interfaceC3286eMo12822b2.mo12806X1()) {
                arrayList.add(new NetworkHeader(interfaceC3286eMo12822b2.mo12810y1(iM13040c), c5200a.m21192h(interfaceC3286eMo12822b2.mo12810y1(iM13040c2)), interfaceC3286eMo12822b2.mo12810y1(iM13040c3), ((int) interfaceC3286eMo12822b2.getLong(iM13040c4)) != 0));
            }
            return arrayList;
        } finally {
            interfaceC3286eMo12822b2.close();
        }
    }

    /* renamed from: k */
    public static final NetworkHeader m21189k(String str, String str2, C5200a c5200a, HostType hostType, InterfaceC3283b _connection) {
        NetworkHeader networkHeader;
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        InterfaceC3286e interfaceC3286eMo12822b2 = _connection.mo12822b2(str);
        boolean z11 = true;
        try {
            interfaceC3286eMo12822b2.mo12805T(1, str2);
            interfaceC3286eMo12822b2.mo12805T(2, c5200a.m21191g(hostType));
            int iM13040c = AbstractC2751i.m13040c(interfaceC3286eMo12822b2, "name");
            int iM13040c2 = AbstractC2751i.m13040c(interfaceC3286eMo12822b2, "hostType");
            int iM13040c3 = AbstractC2751i.m13040c(interfaceC3286eMo12822b2, "value");
            int iM13040c4 = AbstractC2751i.m13040c(interfaceC3286eMo12822b2, "enabled");
            if (interfaceC3286eMo12822b2.mo12806X1()) {
                String strMo12810y1 = interfaceC3286eMo12822b2.mo12810y1(iM13040c);
                HostType hostTypeM21192h = c5200a.m21192h(interfaceC3286eMo12822b2.mo12810y1(iM13040c2));
                String strMo12810y12 = interfaceC3286eMo12822b2.mo12810y1(iM13040c3);
                if (((int) interfaceC3286eMo12822b2.getLong(iM13040c4)) == 0) {
                    z11 = false;
                }
                networkHeader = new NetworkHeader(strMo12810y1, hostTypeM21192h, strMo12810y12, z11);
            } else {
                networkHeader = null;
            }
            return networkHeader;
        } finally {
            interfaceC3286eMo12822b2.close();
        }
    }

    /* renamed from: l */
    public static final Unit m21190l(C5200a c5200a, NetworkHeader networkHeader, InterfaceC3283b _connection) throws Exception {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        c5200a.f18050b.m12888d(_connection, networkHeader);
        return Unit.INSTANCE;
    }

    @Override // bh.InterfaceC3396a
    /* renamed from: a */
    public Object mo15230a(Continuation continuation) {
        final String str = "select * from NetworkHeader";
        return AbstractC2744b.m13023f(this.f18049a, true, false, new Function1() { // from class: bh.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C5200a.m21188j(str, this, (InterfaceC3283b) obj);
            }
        }, continuation);
    }

    @Override // bh.InterfaceC3396a
    /* renamed from: b */
    public Object mo15231b(final NetworkHeader networkHeader, Continuation continuation) {
        Object objM13023f = AbstractC2744b.m13023f(this.f18049a, false, true, new Function1() { // from class: bh.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C5200a.m21190l(this.f11954a, networkHeader, (InterfaceC3283b) obj);
            }
        }, continuation);
        return objM13023f == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM13023f : Unit.INSTANCE;
    }

    @Override // bh.InterfaceC3396a
    /* renamed from: c */
    public Object mo15232c(final String str, final HostType hostType, Continuation continuation) {
        final String str2 = "select * from NetworkHeader where name = ? and hostType = ?";
        return AbstractC2744b.m13023f(this.f18049a, true, false, new Function1() { // from class: bh.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C5200a.m21189k(str2, str, this, hostType, (InterfaceC3283b) obj);
            }
        }, continuation);
    }

    /* renamed from: g */
    public final String m21191g(HostType hostType) {
        int i11 = d.f18054a[hostType.ordinal()];
        if (i11 == 1) {
            return "Mixer";
        }
        if (i11 == 2) {
            return "MTOP";
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: h */
    public final HostType m21192h(String str) {
        if (Intrinsics.areEqual(str, "Mixer")) {
            return HostType.Mixer;
        }
        if (Intrinsics.areEqual(str, "MTOP")) {
            return HostType.MTOP;
        }
        throw new IllegalArgumentException("Can't convert value to enum, unknown value: " + str);
    }
}
