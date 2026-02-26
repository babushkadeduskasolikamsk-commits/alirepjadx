package com.aliexpress.aer.core.analytics.aer.p069db;

import android.taobao.windvane.jsbridge.utils.WVUtils;
import androidx.room.AbstractC2673f;
import androidx.room.AbstractC2677h;
import androidx.room.RoomDatabase;
import androidx.room.util.AbstractC2744b;
import androidx.room.util.AbstractC2750h;
import androidx.room.util.AbstractC2751i;
import androidx.room.util.AbstractC2755m;
import com.aliexpress.aer.core.analytics.aer.p069db.EventEntity;
import java.util.ArrayList;
import java.util.Iterator;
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
import pe.AbstractC20164a;

/* loaded from: classes.dex */
public final class AerEventDao_Impl implements AerEventDao {

    /* renamed from: d */
    public static final C4716c f17013d = new C4716c(null);

    /* renamed from: a */
    public final RoomDatabase f17014a;

    /* renamed from: b */
    public final AbstractC2677h f17015b;

    /* renamed from: c */
    public final AbstractC2673f f17016c;

    /* renamed from: com.aliexpress.aer.core.analytics.aer.db.AerEventDao_Impl$a */
    public static final class C4714a extends AbstractC2677h {
        public C4714a() {
        }

        @Override // androidx.room.AbstractC2677h
        /* renamed from: b */
        public String mo12886b() {
            return "INSERT OR REPLACE INTO `events` (`id`,`event`,`state`) VALUES (nullif(?, 0),?,?)";
        }

        @Override // androidx.room.AbstractC2677h
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void mo12885a(InterfaceC3286e statement, EventEntity entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.mo12807d(1, entity.m19755b());
            String strM19759b = C4730l.m19759b(entity.m19754a());
            if (strM19759b == null) {
                statement.mo12809u(2);
            } else {
                statement.mo12805T(2, strM19759b);
            }
            statement.mo12805T(3, AerEventDao_Impl.this.m19749r(entity.m19756c()));
        }
    }

    /* renamed from: com.aliexpress.aer.core.analytics.aer.db.AerEventDao_Impl$b */
    public static final class C4715b extends AbstractC2673f {
        @Override // androidx.room.AbstractC2673f
        /* renamed from: b */
        public String mo12879b() {
            return "DELETE FROM `events` WHERE `id` = ?";
        }

        @Override // androidx.room.AbstractC2673f
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void mo12878a(InterfaceC3286e statement, EventEntity entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.mo12807d(1, entity.m19755b());
        }
    }

    /* renamed from: com.aliexpress.aer.core.analytics.aer.db.AerEventDao_Impl$c */
    /* loaded from: classes4.dex */
    public static final class C4716c {
        public /* synthetic */ C4716c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final List m19753a() {
            return CollectionsKt.emptyList();
        }

        public C4716c() {
        }
    }

    /* renamed from: com.aliexpress.aer.core.analytics.aer.db.AerEventDao_Impl$d */
    /* loaded from: classes4.dex */
    public /* synthetic */ class C4717d {

        /* renamed from: a */
        public static final /* synthetic */ int[] f17018a;

        static {
            int[] iArr = new int[EventEntity.State.values().length];
            try {
                iArr[EventEntity.State.NEW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EventEntity.State.PROCESSING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f17018a = iArr;
        }
    }

    public AerEventDao_Impl(RoomDatabase __db) {
        Intrinsics.checkNotNullParameter(__db, "__db");
        this.f17014a = __db;
        this.f17015b = new C4714a();
        this.f17016c = new C4715b();
    }

    /* renamed from: A */
    public static final Unit m19732A(String str, AerEventDao_Impl aerEventDao_Impl, EventEntity.State state, EventEntity.State state2, InterfaceC3283b _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        InterfaceC3286e interfaceC3286eMo12822b2 = _connection.mo12822b2(str);
        try {
            interfaceC3286eMo12822b2.mo12805T(1, aerEventDao_Impl.m19749r(state));
            interfaceC3286eMo12822b2.mo12805T(2, aerEventDao_Impl.m19749r(state2));
            interfaceC3286eMo12822b2.mo12806X1();
            interfaceC3286eMo12822b2.close();
            return Unit.INSTANCE;
        } catch (Throwable th2) {
            interfaceC3286eMo12822b2.close();
            throw th2;
        }
    }

    /* renamed from: B */
    public static final Unit m19733B(String str, AerEventDao_Impl aerEventDao_Impl, EventEntity.State state, List list, int i11, EventEntity.State state2, InterfaceC3283b _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        InterfaceC3286e interfaceC3286eMo12822b2 = _connection.mo12822b2(str);
        try {
            interfaceC3286eMo12822b2.mo12805T(1, aerEventDao_Impl.m19749r(state));
            Iterator it = list.iterator();
            int i12 = 2;
            while (it.hasNext()) {
                interfaceC3286eMo12822b2.mo12807d(i12, ((Number) it.next()).longValue());
                i12++;
            }
            interfaceC3286eMo12822b2.mo12805T(i11 + 2, aerEventDao_Impl.m19749r(state2));
            interfaceC3286eMo12822b2.mo12806X1();
            interfaceC3286eMo12822b2.close();
            return Unit.INSTANCE;
        } catch (Throwable th2) {
            interfaceC3286eMo12822b2.close();
            throw th2;
        }
    }

    /* renamed from: u */
    public static final int m19743u(String str, List list, InterfaceC3283b _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        InterfaceC3286e interfaceC3286eMo12822b2 = _connection.mo12822b2(str);
        try {
            Iterator it = list.iterator();
            int i11 = 1;
            while (it.hasNext()) {
                interfaceC3286eMo12822b2.mo12807d(i11, ((Number) it.next()).longValue());
                i11++;
            }
            int i12 = interfaceC3286eMo12822b2.mo12806X1() ? (int) interfaceC3286eMo12822b2.getLong(0) : 0;
            interfaceC3286eMo12822b2.close();
            return i12;
        } catch (Throwable th2) {
            interfaceC3286eMo12822b2.close();
            throw th2;
        }
    }

    /* renamed from: v */
    public static final int m19744v(AerEventDao_Impl aerEventDao_Impl, List list, InterfaceC3283b _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        return aerEventDao_Impl.f17016c.m12881d(_connection, list);
    }

    /* renamed from: w */
    public static final int m19745w(String str, InterfaceC3283b _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        InterfaceC3286e interfaceC3286eMo12822b2 = _connection.mo12822b2(str);
        try {
            interfaceC3286eMo12822b2.mo12806X1();
            return AbstractC2750h.m13037a(_connection);
        } finally {
            interfaceC3286eMo12822b2.close();
        }
    }

    /* renamed from: x */
    public static final List m19746x(String str, AerEventDao_Impl aerEventDao_Impl, EventEntity.State state, int i11, int i12, InterfaceC3283b _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        InterfaceC3286e interfaceC3286eMo12822b2 = _connection.mo12822b2(str);
        try {
            interfaceC3286eMo12822b2.mo12805T(1, aerEventDao_Impl.m19749r(state));
            interfaceC3286eMo12822b2.mo12805T(2, aerEventDao_Impl.m19749r(state));
            interfaceC3286eMo12822b2.mo12807d(3, i11);
            interfaceC3286eMo12822b2.mo12807d(4, i12);
            int iM13040c = AbstractC2751i.m13040c(interfaceC3286eMo12822b2, "id");
            int iM13040c2 = AbstractC2751i.m13040c(interfaceC3286eMo12822b2, "event");
            int iM13040c3 = AbstractC2751i.m13040c(interfaceC3286eMo12822b2, "state");
            ArrayList arrayList = new ArrayList();
            while (interfaceC3286eMo12822b2.mo12806X1()) {
                long j11 = interfaceC3286eMo12822b2.getLong(iM13040c);
                AbstractC20164a abstractC20164aM19761e = C4730l.m19761e(interfaceC3286eMo12822b2.isNull(iM13040c2) ? null : interfaceC3286eMo12822b2.mo12810y1(iM13040c2));
                if (abstractC20164aM19761e == null) {
                    throw new IllegalStateException("Expected NON-NULL 'com.aliexpress.aer.core.analytics.aer.event.aer.AnalyticsEvent', but it was NULL.");
                }
                arrayList.add(new EventEntity(j11, abstractC20164aM19761e, aerEventDao_Impl.m19750s(interfaceC3286eMo12822b2.mo12810y1(iM13040c3))));
            }
            interfaceC3286eMo12822b2.close();
            return arrayList;
        } catch (Throwable th2) {
            interfaceC3286eMo12822b2.close();
            throw th2;
        }
    }

    /* renamed from: y */
    public static final Unit m19747y(AerEventDao_Impl aerEventDao_Impl, EventEntity eventEntity, InterfaceC3283b _connection) throws Exception {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        aerEventDao_Impl.f17015b.m12888d(_connection, eventEntity);
        return Unit.INSTANCE;
    }

    /* renamed from: z */
    public static final Unit m19748z(AerEventDao_Impl aerEventDao_Impl, List list, InterfaceC3283b _connection) throws Exception {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        aerEventDao_Impl.f17015b.m12887c(_connection, list);
        return Unit.INSTANCE;
    }

    @Override // com.aliexpress.aer.core.analytics.aer.p069db.AerEventDao
    /* renamed from: b */
    public Object mo19721b(final List list, Continuation continuation) {
        Object objM13023f = AbstractC2744b.m13023f(this.f17014a, false, true, new Function1() { // from class: com.aliexpress.aer.core.analytics.aer.db.j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AerEventDao_Impl.m19748z(this.f17048a, list, (InterfaceC3283b) obj);
            }
        }, continuation);
        return objM13023f == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM13023f : Unit.INSTANCE;
    }

    @Override // com.aliexpress.aer.core.analytics.aer.p069db.AerEventDao
    /* renamed from: c */
    public Object mo19722c(final List list, Continuation continuation) {
        return AbstractC2744b.m13023f(this.f17014a, false, true, new Function1() { // from class: com.aliexpress.aer.core.analytics.aer.db.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(AerEventDao_Impl.m19744v(this.f17046a, list, (InterfaceC3283b) obj));
            }
        }, continuation);
    }

    @Override // com.aliexpress.aer.core.analytics.aer.p069db.AerEventDao
    /* renamed from: d */
    public Object mo19723d(int i11, int i12, Continuation continuation) {
        return AbstractC2744b.m13022e(this.f17014a, new AerEventDao_Impl$updateStateToProcessingAndGetEvents$2(this, i11, i12, null), continuation);
    }

    @Override // com.aliexpress.aer.core.analytics.aer.p069db.AerEventDao
    /* renamed from: e */
    public Object mo19724e(final List list, Continuation continuation) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("SELECT count(*) FROM events WHERE id in (");
        AbstractC2755m.m13052a(sb2, list.size());
        sb2.append(")");
        final String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return AbstractC2744b.m13023f(this.f17014a, true, false, new Function1() { // from class: com.aliexpress.aer.core.analytics.aer.db.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(AerEventDao_Impl.m19743u(string, list, (InterfaceC3283b) obj));
            }
        }, continuation);
    }

    @Override // com.aliexpress.aer.core.analytics.aer.p069db.AerEventDao
    /* renamed from: f */
    public Object mo19725f(final EventEntity.State state, final int i11, final int i12, Continuation continuation) {
        final String str = "\n            SELECT * FROM events\n            WHERE state = ? AND (SELECT count(*) FROM events WHERE state = ?) >= ?\n            LIMIT ?\n        ";
        return AbstractC2744b.m13023f(this.f17014a, true, false, new Function1() { // from class: com.aliexpress.aer.core.analytics.aer.db.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AerEventDao_Impl.m19746x(str, this, state, i12, i11, (InterfaceC3283b) obj);
            }
        }, continuation);
    }

    @Override // com.aliexpress.aer.core.analytics.aer.p069db.AerEventDao
    /* renamed from: g */
    public Object mo19726g(Continuation continuation) {
        final String str = "DELETE FROM events";
        return AbstractC2744b.m13023f(this.f17014a, false, true, new Function1() { // from class: com.aliexpress.aer.core.analytics.aer.db.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(AerEventDao_Impl.m19745w(str, (InterfaceC3283b) obj));
            }
        }, continuation);
    }

    @Override // com.aliexpress.aer.core.analytics.aer.p069db.AerEventDao
    /* renamed from: h */
    public Object mo19727h(final EventEntity.State state, final EventEntity.State state2, final List list, Continuation continuation) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("UPDATE events SET state = ");
        sb2.append(WVUtils.URL_DATA_CHAR);
        sb2.append(" WHERE id IN (");
        final int size = list.size();
        AbstractC2755m.m13052a(sb2, size);
        sb2.append(") AND state = ");
        sb2.append(WVUtils.URL_DATA_CHAR);
        final String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Object objM13023f = AbstractC2744b.m13023f(this.f17014a, false, true, new Function1() { // from class: com.aliexpress.aer.core.analytics.aer.db.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AerEventDao_Impl.m19733B(string, this, state2, list, size, state, (InterfaceC3283b) obj);
            }
        }, continuation);
        return objM13023f == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM13023f : Unit.INSTANCE;
    }

    @Override // com.aliexpress.aer.core.analytics.aer.p069db.AerEventDao
    /* renamed from: i */
    public Object mo19728i(final EventEntity eventEntity, Continuation continuation) {
        Object objM13023f = AbstractC2744b.m13023f(this.f17014a, false, true, new Function1() { // from class: com.aliexpress.aer.core.analytics.aer.db.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AerEventDao_Impl.m19747y(this.f17030a, eventEntity, (InterfaceC3283b) obj);
            }
        }, continuation);
        return objM13023f == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM13023f : Unit.INSTANCE;
    }

    @Override // com.aliexpress.aer.core.analytics.aer.p069db.AerEventDao
    /* renamed from: j */
    public Object mo19729j(final EventEntity.State state, final EventEntity.State state2, Continuation continuation) {
        final String str = "UPDATE events SET state = ? WHERE state = ?";
        Object objM13023f = AbstractC2744b.m13023f(this.f17014a, false, true, new Function1() { // from class: com.aliexpress.aer.core.analytics.aer.db.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AerEventDao_Impl.m19732A(str, this, state2, state, (InterfaceC3283b) obj);
            }
        }, continuation);
        return objM13023f == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM13023f : Unit.INSTANCE;
    }

    /* renamed from: r */
    public final String m19749r(EventEntity.State state) {
        int i11 = C4717d.f17018a[state.ordinal()];
        if (i11 == 1) {
            return "NEW";
        }
        if (i11 == 2) {
            return "PROCESSING";
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: s */
    public final EventEntity.State m19750s(String str) {
        if (Intrinsics.areEqual(str, "NEW")) {
            return EventEntity.State.NEW;
        }
        if (Intrinsics.areEqual(str, "PROCESSING")) {
            return EventEntity.State.PROCESSING;
        }
        throw new IllegalArgumentException("Can't convert value to enum, unknown value: " + str);
    }
}
