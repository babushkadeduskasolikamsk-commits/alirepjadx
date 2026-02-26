package org.jetbrains.kotlin.konan;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, m57991d2 = {"parseKonanAbiVersion", "Lorg/jetbrains/kotlin/konan/KonanAbiVersion;", "", "kotlin-native-utils"}, m57992k = 2, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public final class KonanAbiVersionKt {
    @NotNull
    public static final KonanAbiVersion parseKonanAbiVersion(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return new KonanAbiVersion(Integer.parseInt(str));
    }
}
