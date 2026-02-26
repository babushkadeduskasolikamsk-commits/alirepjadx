package org.jetbrains.kotlin.konan.target;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u001a\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u001a\u001a\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¨\u0006\u0006"}, m57991d2 = {"buildDistribution", "Lorg/jetbrains/kotlin/konan/target/Distribution;", "konanHome", "", "konanDataDir", "customerDistribution", "kotlin-native-utils"}, m57992k = 2, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public final class DistributionKt {
    @NotNull
    public static final Distribution buildDistribution(@NotNull String konanHome, @Nullable String str) {
        Intrinsics.checkNotNullParameter(konanHome, "konanHome");
        return new Distribution(konanHome, true, null, null, str, 8, null);
    }

    public static /* synthetic */ Distribution buildDistribution$default(String str, String str2, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str2 = null;
        }
        return buildDistribution(str, str2);
    }

    @NotNull
    public static final Distribution customerDistribution(@NotNull String konanHome, @Nullable String str) {
        Intrinsics.checkNotNullParameter(konanHome, "konanHome");
        return new Distribution(konanHome, false, null, null, str, 8, null);
    }

    public static /* synthetic */ Distribution customerDistribution$default(String str, String str2, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str2 = null;
        }
        return customerDistribution(str, str2);
    }
}
