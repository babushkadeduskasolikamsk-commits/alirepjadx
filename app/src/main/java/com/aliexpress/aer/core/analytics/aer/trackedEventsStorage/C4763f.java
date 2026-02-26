package com.aliexpress.aer.core.analytics.aer.trackedEventsStorage;

import androidx.room.AbstractC2677h;
import androidx.room.RoomDatabase;
import androidx.room.util.AbstractC2744b;
import androidx.room.util.AbstractC2751i;
import com.aliexpress.aer.core.analytics.aer.p069db.C4730l;
import com.taobao.wireless.security.sdk.indiekit.IndieKitDefine;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p032b4.InterfaceC3283b;
import p032b4.InterfaceC3286e;

/* renamed from: com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.f */
/* loaded from: classes.dex */
public final class C4763f implements InterfaceC4759b {

    /* renamed from: c */
    public static final b f17147c = new b(null);

    /* renamed from: a */
    public final RoomDatabase f17148a;

    /* renamed from: b */
    public final AbstractC2677h f17149b;

    /* renamed from: com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.f$a */
    public static final class a extends AbstractC2677h {
        @Override // androidx.room.AbstractC2677h
        /* renamed from: b */
        public String mo12886b() {
            return "INSERT OR REPLACE INTO `tracked_events` (`id`,`timestamp`,`event`) VALUES (nullif(?, 0),?,?)";
        }

        @Override // androidx.room.AbstractC2677h
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void mo12885a(InterfaceC3286e statement, C4764g entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.mo12807d(1, entity.m19920b());
            statement.mo12807d(2, entity.m19921c());
            String strM19763g = C4730l.m19763g(entity.m19919a());
            if (strM19763g == null) {
                statement.mo12809u(3);
            } else {
                statement.mo12805T(3, strM19763g);
            }
        }
    }

    /* renamed from: com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.f$b */
    /* loaded from: classes4.dex */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final List m19918a() {
            return CollectionsKt.emptyList();
        }

        public b() {
        }
    }

    public C4763f(RoomDatabase __db) {
        Intrinsics.checkNotNullParameter(__db, "__db");
        this.f17148a = __db;
        this.f17149b = new a();
    }

    /* renamed from: g */
    public static final List m19914g(String str, int i11, InterfaceC3283b _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        InterfaceC3286e interfaceC3286eMo12822b2 = _connection.mo12822b2(str);
        try {
            interfaceC3286eMo12822b2.mo12807d(1, i11);
            int iM13040c = AbstractC2751i.m13040c(interfaceC3286eMo12822b2, "id");
            int iM13040c2 = AbstractC2751i.m13040c(interfaceC3286eMo12822b2, IndieKitDefine.SG_KEY_INDIE_KIT_TIMESTAMP);
            int iM13040c3 = AbstractC2751i.m13040c(interfaceC3286eMo12822b2, "event");
            ArrayList arrayList = new ArrayList();
            while (interfaceC3286eMo12822b2.mo12806X1()) {
                long j11 = interfaceC3286eMo12822b2.getLong(iM13040c);
                long j12 = interfaceC3286eMo12822b2.getLong(iM13040c2);
                C4758a c4758aM19762f = C4730l.m19762f(interfaceC3286eMo12822b2.isNull(iM13040c3) ? null : interfaceC3286eMo12822b2.mo12810y1(iM13040c3));
                if (c4758aM19762f == null) {
                    throw new IllegalStateException("Expected NON-NULL 'com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.TrackedEvent', but it was NULL.");
                }
                arrayList.add(new C4764g(j11, j12, c4758aM19762f));
            }
            interfaceC3286eMo12822b2.close();
            return arrayList;
        } catch (Throwable th2) {
            interfaceC3286eMo12822b2.close();
            throw th2;
        }
    }

    /* renamed from: h */
    public static final Unit m19915h(C4763f c4763f, List list, InterfaceC3283b _connection) throws Exception {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        c4763f.f17149b.m12887c(_connection, list);
        return Unit.INSTANCE;
    }

    /* renamed from: i */
    public static final Unit m19916i(String str, int i11, InterfaceC3283b _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        InterfaceC3286e interfaceC3286eMo12822b2 = _connection.mo12822b2(str);
        try {
            interfaceC3286eMo12822b2.mo12807d(1, i11);
            interfaceC3286eMo12822b2.mo12806X1();
            interfaceC3286eMo12822b2.close();
            return Unit.INSTANCE;
        } catch (Throwable th2) {
            interfaceC3286eMo12822b2.close();
            throw th2;
        }
    }

    @Override // com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.InterfaceC4759b
    /* renamed from: a */
    public Object mo19904a(final int i11, Continuation continuation) {
        final String str = "SELECT * FROM tracked_events ORDER BY timestamp DESC LIMIT ?";
        return AbstractC2744b.m13023f(this.f17148a, true, false, new Function1() { // from class: com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C4763f.m19914g(str, i11, (InterfaceC3283b) obj);
            }
        }, continuation);
    }

    @Override // com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.InterfaceC4759b
    /* renamed from: b */
    public Object mo19905b(final List list, Continuation continuation) {
        Object objM13023f = AbstractC2744b.m13023f(this.f17148a, false, true, new Function1() { // from class: com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C4763f.m19915h(this.f17141a, list, (InterfaceC3283b) obj);
            }
        }, continuation);
        return objM13023f == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM13023f : Unit.INSTANCE;
    }

    @Override // com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.InterfaceC4759b
    /* renamed from: c */
    public Object mo19906c(final int i11, Continuation continuation) {
        final String str = "DELETE FROM tracked_events\n           WHERE timestamp NOT IN\n           (SELECT timestamp FROM tracked_events ORDER BY timestamp DESC LIMIT ?)\n             ";
        Object objM13023f = AbstractC2744b.m13023f(this.f17148a, false, true, new Function1() { // from class: com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C4763f.m19916i(str, i11, (InterfaceC3283b) obj);
            }
        }, continuation);
        return objM13023f == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM13023f : Unit.INSTANCE;
    }
}
