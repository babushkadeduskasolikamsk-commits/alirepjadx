package org.jetbrains.kotlin.konan.util;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, m57991d2 = {"Lorg/jetbrains/kotlin/konan/util/PlatformLibsInfo;", "", "()V", "namePrefix", "", "kotlin-native-utils"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public final class PlatformLibsInfo {

    @NotNull
    public static final PlatformLibsInfo INSTANCE = new PlatformLibsInfo();

    @NotNull
    public static final String namePrefix = "org.jetbrains.kotlin.native.platform.";

    private PlatformLibsInfo() {
    }
}
