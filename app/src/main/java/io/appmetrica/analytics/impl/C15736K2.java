package io.appmetrica.analytics.impl;

import android.annotation.TargetApi;
import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.annotations.DoNotInline;
import io.appmetrica.analytics.coreutils.internal.system.SystemServiceUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

@DoNotInline
@Metadata(m57990d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¨\u0006\n"}, m57991d2 = {"Lio/appmetrica/analytics/impl/K2;", "", "Landroid/content/Context;", "context", "Lio/appmetrica/analytics/impl/i2;", "converter", "Lio/appmetrica/analytics/impl/N2;", "a", "<init>", "()V", "analytics_binaryProdRelease"}, m57992k = 1, m57993mv = {1, 6, 0})
@TargetApi(28)
/* renamed from: io.appmetrica.analytics.impl.K2 */
/* loaded from: classes6.dex */
public final class C15736K2 {

    /* renamed from: a */
    @NotNull
    public static final C15736K2 f46375a = new C15736K2();

    private C15736K2() {
    }

    @JvmStatic
    @NotNull
    /* renamed from: a */
    public static final C15808N2 m53938a(@NotNull Context context, @NotNull C16320i2 converter) {
        return new C15808N2((EnumC15784M2) SystemServiceUtils.accessSystemServiceByNameSafely(context, "usagestats", "getting app standby bucket", "usageStatsManager", new C15687I2(converter)), (Boolean) SystemServiceUtils.accessSystemServiceByNameSafely(context, "activity", "getting is background restricted", "activityManager", C15712J2.f46305a));
    }
}
