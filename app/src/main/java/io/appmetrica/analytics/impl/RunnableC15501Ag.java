package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
import io.appmetrica.analytics.coreutils.internal.time.TimePassedChecker;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.KotlinVersion;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;

/* renamed from: io.appmetrica.analytics.impl.Ag */
/* loaded from: classes6.dex */
public final class RunnableC15501Ag implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        TimePassedChecker timePassedChecker = new TimePassedChecker();
        SystemTimeProvider systemTimeProvider = new SystemTimeProvider();
        C16657ve c16657veM54878w = C16278ga.f47728C.m54878w();
        if (timePassedChecker.didTimePassMillis(c16657veM54878w.m55521f(), TimeUnit.DAYS.toMillis(1L), "[ReportKotlinVersionTask]")) {
            KotlinVersion kotlinVersion = KotlinVersion.CURRENT;
            Pair pairM57998to = TuplesKt.m57998to("major", Integer.valueOf(kotlinVersion.getMajor()));
            Pair pairM57998to2 = TuplesKt.m57998to("minor", Integer.valueOf(kotlinVersion.getMinor()));
            Pair pairM57998to3 = TuplesKt.m57998to("patch", Integer.valueOf(kotlinVersion.getPatch()));
            StringBuilder sb2 = new StringBuilder();
            sb2.append(kotlinVersion.getMajor());
            sb2.append('.');
            sb2.append(kotlinVersion.getMinor());
            sb2.append('.');
            sb2.append(kotlinVersion.getPatch());
            Map mapMapOf = MapsKt.mapOf(pairM57998to, pairM57998to2, pairM57998to3, TuplesKt.m57998to("version", sb2.toString()));
            C16437mj c16437mj = AbstractC15824Ni.f46606a;
            c16437mj.getClass();
            c16437mj.m55109a(new C16387kj("kotlin_version", mapMapOf));
            c16657veM54878w.m55515c(systemTimeProvider.currentTimeMillis()).m55441b();
        }
    }
}
