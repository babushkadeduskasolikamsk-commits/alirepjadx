package com.aliexpress.aer.core.network.shared.headers.data;

import androidx.room.AbstractC2648c0;
import androidx.room.InvalidationTracker;
import androidx.room.util.AbstractC2744b;
import androidx.room.util.TableInfo;
import bh.InterfaceC3396a;
import com.aliexpress.aer.core.network.shared.headers.data.NetworkHeaderDb_Impl;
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

@Metadata(m57990d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\b\u0010\tJ)\u0010\r\u001a\u001c\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b0\f0\nH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0011\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00100\u000b0\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J1\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\f2\u001a\u0010\u0013\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00100\u000b\u0012\u0004\u0012\u00020\u00100\nH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00170\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001b¨\u0006\u001d"}, m57991d2 = {"Lcom/aliexpress/aer/core/network/shared/headers/data/NetworkHeaderDb_Impl;", "Lcom/aliexpress/aer/core/network/shared/headers/data/NetworkHeaderDb;", "<init>", "()V", "Landroidx/room/c0;", "l0", "()Landroidx/room/c0;", "Landroidx/room/InvalidationTracker;", "r", "()Landroidx/room/InvalidationTracker;", "", "Lkotlin/reflect/KClass;", "", "E", "()Ljava/util/Map;", "", "La4/a;", "C", "()Ljava/util/Set;", "autoMigrationSpecs", "La4/b;", "o", "(Ljava/util/Map;)Ljava/util/List;", "Lbh/a;", "g0", "()Lbh/a;", "Lkotlin/Lazy;", "Lkotlin/Lazy;", "_networkHeaderDao", "core-network-shared_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class NetworkHeaderDb_Impl extends NetworkHeaderDb {

    /* renamed from: r, reason: from kotlin metadata */
    public final Lazy _networkHeaderDao = LazyKt.lazy(new Function0() { // from class: bh.f
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return NetworkHeaderDb_Impl.m21181j0(this.f11956a);
        }
    });

    /* renamed from: com.aliexpress.aer.core.network.shared.headers.data.NetworkHeaderDb_Impl$a */
    public static final class C5199a extends AbstractC2648c0 {
        public C5199a() {
            super(1, "cfbd4a221ef32715a59ad8666602b813", "5510fb9afee67a879eb55dbba7d1ffbe");
        }

        @Override // androidx.room.AbstractC2648c0
        /* renamed from: a */
        public void mo12762a(InterfaceC3283b connection) throws Exception {
            Intrinsics.checkNotNullParameter(connection, "connection");
            AbstractC3282a.m14926a(connection, "CREATE TABLE IF NOT EXISTS `NetworkHeader` (`name` TEXT NOT NULL, `hostType` TEXT NOT NULL, `value` TEXT NOT NULL, `enabled` INTEGER NOT NULL, PRIMARY KEY(`name`, `hostType`))");
            AbstractC3282a.m14926a(connection, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            AbstractC3282a.m14926a(connection, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'cfbd4a221ef32715a59ad8666602b813')");
        }

        @Override // androidx.room.AbstractC2648c0
        /* renamed from: b */
        public void mo12763b(InterfaceC3283b connection) throws Exception {
            Intrinsics.checkNotNullParameter(connection, "connection");
            AbstractC3282a.m14926a(connection, "DROP TABLE IF EXISTS `NetworkHeader`");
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
            NetworkHeaderDb_Impl.this.m12624Q(connection);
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
            linkedHashMap.put("name", new TableInfo.C2739a("name", "TEXT", true, 1, null, 1));
            linkedHashMap.put("hostType", new TableInfo.C2739a("hostType", "TEXT", true, 2, null, 1));
            linkedHashMap.put("value", new TableInfo.C2739a("value", "TEXT", true, 0, null, 1));
            linkedHashMap.put("enabled", new TableInfo.C2739a("enabled", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo = new TableInfo("NetworkHeader", linkedHashMap, new LinkedHashSet(), new LinkedHashSet());
            TableInfo tableInfoM13011a = TableInfo.f9891e.m13011a(connection, "NetworkHeader");
            if (tableInfo.equals(tableInfoM13011a)) {
                return new AbstractC2648c0.a(true, null);
            }
            return new AbstractC2648c0.a(false, "NetworkHeader(com.aliexpress.aer.core.network.shared.headers.NetworkHeader).\n Expected:\n" + tableInfo + "\n Found:\n" + tableInfoM13011a);
        }
    }

    /* renamed from: j0 */
    public static final C5200a m21181j0(NetworkHeaderDb_Impl networkHeaderDb_Impl) {
        return new C5200a(networkHeaderDb_Impl);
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
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(InterfaceC3396a.class), C5200a.f18048d.m21195a());
        return linkedHashMap;
    }

    @Override // com.aliexpress.aer.core.network.shared.headers.data.NetworkHeaderDb
    /* renamed from: g0 */
    public InterfaceC3396a mo21178g0() {
        return (InterfaceC3396a) this._networkHeaderDao.getValue();
    }

    @Override // androidx.room.RoomDatabase
    /* renamed from: l0, reason: merged with bridge method [inline-methods] */
    public AbstractC2648c0 mo12643s() {
        return new C5199a();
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
        return new InvalidationTracker(this, new LinkedHashMap(), new LinkedHashMap(), "NetworkHeader");
    }
}
