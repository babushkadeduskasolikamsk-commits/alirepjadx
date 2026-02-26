package org.jetbrains.kotlin.konan.target;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0017\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m57991d2 = {"targetSuffix", "", "Lorg/jetbrains/kotlin/konan/target/SanitizerKind;", "getTargetSuffix", "(Lorg/jetbrains/kotlin/konan/target/SanitizerKind;)Ljava/lang/String;", "kotlin-native-utils"}, m57992k = 2, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public final class SanitizerKt {

    @Metadata(m57992k = 3, m57993mv = {1, 5, 1}, m57995xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SanitizerKind.values().length];
            try {
                iArr[SanitizerKind.THREAD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SanitizerKind.ADDRESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @NotNull
    public static final String getTargetSuffix(@Nullable SanitizerKind sanitizerKind) {
        int i11 = sanitizerKind == null ? -1 : WhenMappings.$EnumSwitchMapping$0[sanitizerKind.ordinal()];
        if (i11 == -1) {
            return "";
        }
        if (i11 == 1) {
            return "_tsan";
        }
        if (i11 == 2) {
            return "_asan";
        }
        throw new NoWhenBranchMatchedException();
    }
}
