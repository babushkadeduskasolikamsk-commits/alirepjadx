package com.aliexpress.aer.debug.mixerAbTests.data;

import android.content.Context;
import androidx.room.C2696r;
import androidx.room.Database;
import androidx.room.RoomDatabase;
import com.aliexpress.aer.debug.mixerAbTests.data.MixerAbTestDb;
import com.aliexpress.service.app.AbstractC8160a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import si.InterfaceC21547a;

@Database
@Metadata(m57990d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b!\u0018\u0000 \u00072\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H ¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\t"}, m57991d2 = {"Lcom/aliexpress/aer/debug/mixerAbTests/data/MixerAbTestDb;", "Landroidx/room/RoomDatabase;", "<init>", "()V", "Lsi/a;", "g0", "()Lsi/a;", "p", "a", "module-aer-debug_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public abstract class MixerAbTestDb extends RoomDatabase {

    /* renamed from: p, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: q */
    public static final Lazy f18417q = LazyKt.lazy(new Function0() { // from class: si.h
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MixerAbTestDb.m21693h0();
        }
    });

    /* renamed from: com.aliexpress.aer.debug.mixerAbTests.data.MixerAbTestDb$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final MixerAbTestDb m21695a() {
            return (MixerAbTestDb) MixerAbTestDb.f18417q.getValue();
        }

        public Companion() {
        }
    }

    /* renamed from: h0 */
    public static final MixerAbTestDb m21693h0() {
        Context contextM30717b = AbstractC8160a.m30717b();
        Intrinsics.checkNotNullExpressionValue(contextM30717b, "getContext(...)");
        return (MixerAbTestDb) C2696r.m12915a(contextM30717b, MixerAbTestDb.class, "mixer_ab_tests").m12655f(1).m12653d();
    }

    /* renamed from: g0 */
    public abstract InterfaceC21547a mo21694g0();
}
