package com.aliexpress.aer.core.analytics.aer.p069db;

import androidx.room.AbstractC2648c0;
import androidx.room.InvalidationTracker;
import androidx.room.util.AbstractC2744b;
import androidx.room.util.TableInfo;
import com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.C4763f;
import com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.InterfaceC4759b;
import com.taobao.wireless.security.sdk.indiekit.IndieKitDefine;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import p032b4.AbstractC3282a;
import p032b4.InterfaceC3283b;

@Metadata(m57990d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\b\u0010\tJ)\u0010\r\u001a\u001c\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b0\f0\nH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0011\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00100\u000b0\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J1\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\f2\u001a\u0010\u0013\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00100\u000b\u0012\u0004\u0012\u00020\u00100\nH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00170\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001eR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001e¨\u0006\""}, m57991d2 = {"Lcom/aliexpress/aer/core/analytics/aer/db/AerAnalyticsDatabase_Impl;", "Lcom/aliexpress/aer/core/analytics/aer/db/AerAnalyticsDatabase;", "<init>", "()V", "Landroidx/room/c0;", "m0", "()Landroidx/room/c0;", "Landroidx/room/InvalidationTracker;", "r", "()Landroidx/room/InvalidationTracker;", "", "Lkotlin/reflect/KClass;", "", "E", "()Ljava/util/Map;", "", "La4/a;", "C", "()Ljava/util/Set;", "autoMigrationSpecs", "La4/b;", "o", "(Ljava/util/Map;)Ljava/util/List;", "Lcom/aliexpress/aer/core/analytics/aer/db/AerEventDao;", "f0", "()Lcom/aliexpress/aer/core/analytics/aer/db/AerEventDao;", "Lcom/aliexpress/aer/core/analytics/aer/trackedEventsStorage/b;", "g0", "()Lcom/aliexpress/aer/core/analytics/aer/trackedEventsStorage/b;", "Lkotlin/Lazy;", "Lkotlin/Lazy;", "_aerEventDao", "s", "_trackedEventDao", "core-analytics_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public final class AerAnalyticsDatabase_Impl extends AerAnalyticsDatabase {

    /* renamed from: r, reason: from kotlin metadata */
    public final Lazy _aerEventDao = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.core.analytics.aer.db.a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AerAnalyticsDatabase_Impl.m19717j0(this.f17024a);
        }
    });

    /* renamed from: s, reason: from kotlin metadata */
    public final Lazy _trackedEventDao = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.core.analytics.aer.db.b
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AerAnalyticsDatabase_Impl.m19718k0(this.f17025a);
        }
    });

    /* renamed from: com.aliexpress.aer.core.analytics.aer.db.AerAnalyticsDatabase_Impl$a */
    /* loaded from: classes4.dex */
    public static final class C4713a extends AbstractC2648c0 {
        public C4713a() {
            super(3, "0a4bf8f49106b588a96e56963631566d", "b85119b1b866cde9a9c9a66eb5486573");
        }

        @Override // androidx.room.AbstractC2648c0
        /* renamed from: a */
        public void mo12762a(InterfaceC3283b connection) throws Exception {
            Intrinsics.checkNotNullParameter(connection, "connection");
            AbstractC3282a.m14926a(connection, "CREATE TABLE IF NOT EXISTS `events` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `event` TEXT NOT NULL, `state` TEXT NOT NULL)");
            AbstractC3282a.m14926a(connection, "CREATE TABLE IF NOT EXISTS `tracked_events` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `timestamp` INTEGER NOT NULL, `event` TEXT NOT NULL)");
            AbstractC3282a.m14926a(connection, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            AbstractC3282a.m14926a(connection, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '0a4bf8f49106b588a96e56963631566d')");
        }

        @Override // androidx.room.AbstractC2648c0
        /* renamed from: b */
        public void mo12763b(InterfaceC3283b connection) throws Exception {
            Intrinsics.checkNotNullParameter(connection, "connection");
            AbstractC3282a.m14926a(connection, "DROP TABLE IF EXISTS `events`");
            AbstractC3282a.m14926a(connection, "DROP TABLE IF EXISTS `tracked_events`");
        }

        @Override // androidx.room.AbstractC2648c0
        /* renamed from: f */
        public void mo12767f(InterfaceC3283b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
        }

        @Override // androidx.room.AbstractC2648c0
        /* renamed from: g */
        public void mo12768g(InterfaceC3283b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            AerAnalyticsDatabase_Impl.this.m12624Q(connection);
        }

        @Override // androidx.room.AbstractC2648c0
        /* renamed from: h */
        public void mo12769h(InterfaceC3283b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
        }

        @Override // androidx.room.AbstractC2648c0
        /* renamed from: i */
        public void mo12770i(InterfaceC3283b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            AbstractC2744b.m13018a(connection);
        }

        @Override // androidx.room.AbstractC2648c0
        /* renamed from: j */
        public AbstractC2648c0.a mo12771j(InterfaceC3283b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("id", new TableInfo.C2739a("id", "INTEGER", true, 1, null, 1));
            linkedHashMap.put("event", new TableInfo.C2739a("event", "TEXT", true, 0, null, 1));
            linkedHashMap.put("state", new TableInfo.C2739a("state", "TEXT", true, 0, null, 1));
            TableInfo tableInfo = new TableInfo("events", linkedHashMap, new LinkedHashSet(), new LinkedHashSet());
            TableInfo.C2740b c2740b = TableInfo.f9891e;
            TableInfo tableInfoM13011a = c2740b.m13011a(connection, "events");
            if (!tableInfo.equals(tableInfoM13011a)) {
                return new AbstractC2648c0.a(false, "events(com.aliexpress.aer.core.analytics.aer.db.EventEntity).\n Expected:\n" + tableInfo + "\n Found:\n" + tableInfoM13011a);
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("id", new TableInfo.C2739a("id", "INTEGER", true, 1, null, 1));
            linkedHashMap2.put(IndieKitDefine.SG_KEY_INDIE_KIT_TIMESTAMP, new TableInfo.C2739a(IndieKitDefine.SG_KEY_INDIE_KIT_TIMESTAMP, "INTEGER", true, 0, null, 1));
            linkedHashMap2.put("event", new TableInfo.C2739a("event", "TEXT", true, 0, null, 1));
            TableInfo tableInfo2 = new TableInfo("tracked_events", linkedHashMap2, new LinkedHashSet(), new LinkedHashSet());
            TableInfo tableInfoM13011a2 = c2740b.m13011a(connection, "tracked_events");
            if (tableInfo2.equals(tableInfoM13011a2)) {
                return new AbstractC2648c0.a(true, null);
            }
            return new AbstractC2648c0.a(false, "tracked_events(com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.TrackedEventEntity).\n Expected:\n" + tableInfo2 + "\n Found:\n" + tableInfoM13011a2);
        }
    }

    /* renamed from: j0 */
    public static final AerEventDao_Impl m19717j0(AerAnalyticsDatabase_Impl aerAnalyticsDatabase_Impl) {
        return new AerEventDao_Impl(aerAnalyticsDatabase_Impl);
    }

    /* renamed from: k0 */
    public static final C4763f m19718k0(AerAnalyticsDatabase_Impl aerAnalyticsDatabase_Impl) {
        return new C4763f(aerAnalyticsDatabase_Impl);
    }

    @Override // androidx.room.RoomDatabase
    /* renamed from: C */
    public Set mo12610C() {
        return new LinkedHashSet();
    }

    @Override // androidx.room.RoomDatabase
    /* renamed from: E */
    public Map mo12612E() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(AerEventDao.class), AerEventDao_Impl.f17013d.m19753a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(InterfaceC4759b.class), C4763f.f17147c.m19918a());
        return linkedHashMap;
    }

    @Override // com.aliexpress.aer.core.analytics.aer.p069db.AerAnalyticsDatabase
    /* renamed from: f0 */
    public AerEventDao mo19711f0() {
        return (AerEventDao) this._aerEventDao.getValue();
    }

    @Override // com.aliexpress.aer.core.analytics.aer.p069db.AerAnalyticsDatabase
    /* renamed from: g0 */
    public InterfaceC4759b mo19712g0() {
        return (InterfaceC4759b) this._trackedEventDao.getValue();
    }

    @Override // androidx.room.RoomDatabase
    /* renamed from: m0, reason: merged with bridge method [inline-methods] */
    public AbstractC2648c0 mo12643s() {
        return new C4713a();
    }

    @Override // androidx.room.RoomDatabase
    /* renamed from: o */
    public List mo12640o(Map autoMigrationSpecs) {
        Intrinsics.checkNotNullParameter(autoMigrationSpecs, "autoMigrationSpecs");
        return new ArrayList();
    }

    @Override // androidx.room.RoomDatabase
    /* renamed from: r */
    public InvalidationTracker mo12642r() {
        return new InvalidationTracker(this, new LinkedHashMap(), new LinkedHashMap(), "events", "tracked_events");
    }
}
