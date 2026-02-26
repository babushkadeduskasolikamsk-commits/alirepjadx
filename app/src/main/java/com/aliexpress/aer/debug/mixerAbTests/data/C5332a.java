package com.aliexpress.aer.debug.mixerAbTests.data;

import androidx.room.AbstractC2673f;
import androidx.room.AbstractC2677h;
import androidx.room.RoomDatabase;
import androidx.room.coroutines.FlowUtil;
import androidx.room.util.AbstractC2744b;
import androidx.room.util.AbstractC2751i;
import com.aliexpress.aer.debug.mixerAbTests.MixerAbTest;
import com.aliexpress.aer.debug.mixerAbTests.data.C5332a;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.InterfaceC18294d;
import p032b4.InterfaceC3283b;
import p032b4.InterfaceC3286e;
import si.InterfaceC21547a;

/* renamed from: com.aliexpress.aer.debug.mixerAbTests.data.a */
/* loaded from: classes4.dex */
public final class C5332a implements InterfaceC21547a {

    /* renamed from: d */
    public static final c f18420d = new c(null);

    /* renamed from: a */
    public final RoomDatabase f18421a;

    /* renamed from: b */
    public final AbstractC2677h f18422b;

    /* renamed from: c */
    public final AbstractC2673f f18423c;

    /* renamed from: com.aliexpress.aer.debug.mixerAbTests.data.a$a */
    public static final class a extends AbstractC2677h {
        @Override // androidx.room.AbstractC2677h
        /* renamed from: b */
        public String mo12886b() {
            return "INSERT OR REPLACE INTO `MixerAbTest` (`alias`,`name`,`variant`,`enabled`) VALUES (?,?,?,?)";
        }

        @Override // androidx.room.AbstractC2677h
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void mo12885a(InterfaceC3286e statement, MixerAbTest entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.mo12805T(1, entity.getAlias());
            statement.mo12805T(2, entity.getName());
            statement.mo12807d(3, entity.getVariant());
            statement.mo12807d(4, entity.getEnabled() ? 1L : 0L);
        }
    }

    /* renamed from: com.aliexpress.aer.debug.mixerAbTests.data.a$b */
    public static final class b extends AbstractC2673f {
        @Override // androidx.room.AbstractC2673f
        /* renamed from: b */
        public String mo12879b() {
            return "DELETE FROM `MixerAbTest` WHERE `alias` = ?";
        }

        @Override // androidx.room.AbstractC2673f
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void mo12878a(InterfaceC3286e statement, MixerAbTest entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.mo12805T(1, entity.getAlias());
        }
    }

    /* renamed from: com.aliexpress.aer.debug.mixerAbTests.data.a$c */
    public static final class c {
        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final List m21719a() {
            return CollectionsKt.emptyList();
        }

        public c() {
        }
    }

    public C5332a(RoomDatabase __db) {
        Intrinsics.checkNotNullParameter(__db, "__db");
        this.f18421a = __db;
        this.f18422b = new a();
        this.f18423c = new b();
    }

    /* renamed from: l */
    public static final Unit m21706l(String str, InterfaceC3283b _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        InterfaceC3286e interfaceC3286eMo12822b2 = _connection.mo12822b2(str);
        try {
            interfaceC3286eMo12822b2.mo12806X1();
            interfaceC3286eMo12822b2.close();
            return Unit.INSTANCE;
        } catch (Throwable th2) {
            interfaceC3286eMo12822b2.close();
            throw th2;
        }
    }

    /* renamed from: m */
    public static final Unit m21707m(C5332a c5332a, MixerAbTest mixerAbTest, InterfaceC3283b _connection) throws Exception {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        c5332a.f18423c.m12880c(_connection, mixerAbTest);
        return Unit.INSTANCE;
    }

    /* renamed from: n */
    public static final List m21708n(String str, InterfaceC3283b _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        InterfaceC3286e interfaceC3286eMo12822b2 = _connection.mo12822b2(str);
        try {
            int iM13040c = AbstractC2751i.m13040c(interfaceC3286eMo12822b2, "alias");
            int iM13040c2 = AbstractC2751i.m13040c(interfaceC3286eMo12822b2, "name");
            int iM13040c3 = AbstractC2751i.m13040c(interfaceC3286eMo12822b2, "variant");
            int iM13040c4 = AbstractC2751i.m13040c(interfaceC3286eMo12822b2, "enabled");
            ArrayList arrayList = new ArrayList();
            while (interfaceC3286eMo12822b2.mo12806X1()) {
                arrayList.add(new MixerAbTest(interfaceC3286eMo12822b2.mo12810y1(iM13040c), interfaceC3286eMo12822b2.mo12810y1(iM13040c2), (int) interfaceC3286eMo12822b2.getLong(iM13040c3), ((int) interfaceC3286eMo12822b2.getLong(iM13040c4)) != 0));
            }
            return arrayList;
        } finally {
            interfaceC3286eMo12822b2.close();
        }
    }

    /* renamed from: o */
    public static final List m21709o(String str, InterfaceC3283b _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        InterfaceC3286e interfaceC3286eMo12822b2 = _connection.mo12822b2(str);
        try {
            int iM13040c = AbstractC2751i.m13040c(interfaceC3286eMo12822b2, "alias");
            int iM13040c2 = AbstractC2751i.m13040c(interfaceC3286eMo12822b2, "name");
            int iM13040c3 = AbstractC2751i.m13040c(interfaceC3286eMo12822b2, "variant");
            int iM13040c4 = AbstractC2751i.m13040c(interfaceC3286eMo12822b2, "enabled");
            ArrayList arrayList = new ArrayList();
            while (interfaceC3286eMo12822b2.mo12806X1()) {
                arrayList.add(new MixerAbTest(interfaceC3286eMo12822b2.mo12810y1(iM13040c), interfaceC3286eMo12822b2.mo12810y1(iM13040c2), (int) interfaceC3286eMo12822b2.getLong(iM13040c3), ((int) interfaceC3286eMo12822b2.getLong(iM13040c4)) != 0));
            }
            return arrayList;
        } finally {
            interfaceC3286eMo12822b2.close();
        }
    }

    /* renamed from: p */
    public static final Unit m21710p(C5332a c5332a, MixerAbTest mixerAbTest, InterfaceC3283b _connection) throws Exception {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        c5332a.f18422b.m12888d(_connection, mixerAbTest);
        return Unit.INSTANCE;
    }

    /* renamed from: q */
    public static final Unit m21711q(C5332a c5332a, List list, InterfaceC3283b _connection) throws Exception {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        c5332a.f18422b.m12887c(_connection, list);
        return Unit.INSTANCE;
    }

    @Override // si.InterfaceC21547a
    /* renamed from: a */
    public Object mo21712a(Continuation continuation) {
        final String str = "select * from MixerAbTest ORDER BY alias ASC";
        return AbstractC2744b.m13023f(this.f18421a, true, false, new Function1() { // from class: si.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C5332a.m21708n(str, (InterfaceC3283b) obj);
            }
        }, continuation);
    }

    @Override // si.InterfaceC21547a
    /* renamed from: b */
    public Object mo21713b(Continuation continuation) {
        final String str = "delete from MixerAbTest";
        Object objM13023f = AbstractC2744b.m13023f(this.f18421a, false, true, new Function1() { // from class: si.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C5332a.m21706l(str, (InterfaceC3283b) obj);
            }
        }, continuation);
        return objM13023f == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM13023f : Unit.INSTANCE;
    }

    @Override // si.InterfaceC21547a
    /* renamed from: c */
    public Object mo21714c(final List list, Continuation continuation) {
        Object objM13023f = AbstractC2744b.m13023f(this.f18421a, false, true, new Function1() { // from class: si.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C5332a.m21711q(this.f63856a, list, (InterfaceC3283b) obj);
            }
        }, continuation);
        return objM13023f == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM13023f : Unit.INSTANCE;
    }

    @Override // si.InterfaceC21547a
    /* renamed from: d */
    public Object mo21715d(final MixerAbTest mixerAbTest, Continuation continuation) {
        Object objM13023f = AbstractC2744b.m13023f(this.f18421a, false, true, new Function1() { // from class: si.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C5332a.m21707m(this.f63858a, mixerAbTest, (InterfaceC3283b) obj);
            }
        }, continuation);
        return objM13023f == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM13023f : Unit.INSTANCE;
    }

    @Override // si.InterfaceC21547a
    /* renamed from: e */
    public Object mo21716e(final MixerAbTest mixerAbTest, Continuation continuation) {
        Object objM13023f = AbstractC2744b.m13023f(this.f18421a, false, true, new Function1() { // from class: si.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C5332a.m21710p(this.f63853a, mixerAbTest, (InterfaceC3283b) obj);
            }
        }, continuation);
        return objM13023f == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM13023f : Unit.INSTANCE;
    }

    @Override // si.InterfaceC21547a
    public InterfaceC18294d getAll() {
        final String str = "select * from MixerAbTest ORDER BY alias ASC";
        return FlowUtil.m12783a(this.f18421a, false, new String[]{"MixerAbTest"}, new Function1() { // from class: si.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C5332a.m21709o(str, (InterfaceC3283b) obj);
            }
        });
    }
}
