package com.aliexpress.aer.core.analytics.aer.p069db;

import android.content.Context;
import androidx.room.C2696r;
import androidx.room.Database;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;
import com.aliexpress.aer.core.analytics.aer.AbstractC4733g;
import com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.InterfaceC4759b;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@TypeConverters
@Database
@Metadata(m57990d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b!\u0018\u0000 \n2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\t¨\u0006\f"}, m57991d2 = {"Lcom/aliexpress/aer/core/analytics/aer/db/AerAnalyticsDatabase;", "Landroidx/room/RoomDatabase;", "<init>", "()V", "Lcom/aliexpress/aer/core/analytics/aer/db/AerEventDao;", "f0", "()Lcom/aliexpress/aer/core/analytics/aer/db/AerEventDao;", "Lcom/aliexpress/aer/core/analytics/aer/trackedEventsStorage/b;", "g0", "()Lcom/aliexpress/aer/core/analytics/aer/trackedEventsStorage/b;", "p", "a", "core-analytics_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public abstract class AerAnalyticsDatabase extends RoomDatabase {

    /* renamed from: p, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: q */
    public static final Map f17009q = new LinkedHashMap();

    /* renamed from: com.aliexpress.aer.core.analytics.aer.db.AerAnalyticsDatabase$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final AerAnalyticsDatabase m19713a(Context context, AbstractC4733g abstractC4733g) {
            return (AerAnalyticsDatabase) C2696r.m12915a(context, AerAnalyticsDatabase.class, abstractC4733g.m19775a() + ".db").m12654e().m12653d();
        }

        /* renamed from: b */
        public final AerAnalyticsDatabase m19714b(Context applicationContext, AbstractC4733g key) {
            Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
            Intrinsics.checkNotNullParameter(key, "key");
            AerAnalyticsDatabase aerAnalyticsDatabase = (AerAnalyticsDatabase) AerAnalyticsDatabase.f17009q.get(key);
            if (aerAnalyticsDatabase != null) {
                return aerAnalyticsDatabase;
            }
            AerAnalyticsDatabase aerAnalyticsDatabaseM19713a = m19713a(applicationContext, key);
            AerAnalyticsDatabase.f17009q.put(key, aerAnalyticsDatabaseM19713a);
            return aerAnalyticsDatabaseM19713a;
        }

        public Companion() {
        }
    }

    /* renamed from: f0 */
    public abstract AerEventDao mo19711f0();

    /* renamed from: g0 */
    public abstract InterfaceC4759b mo19712g0();
}
