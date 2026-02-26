package org.jetbrains.kotlin.konan.target;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, m57991d2 = {"platformName", "", "Lorg/jetbrains/kotlin/konan/target/AppleConfigurables;", "kotlin-native-utils"}, m57992k = 2, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public final class AppleKt {

    @Metadata(m57992k = 3, m57993mv = {1, 5, 1}, m57995xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Family.values().length];
            try {
                iArr[Family.OSX.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Family.IOS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Family.TVOS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Family.WATCHOS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @NotNull
    public static final String platformName(@NotNull AppleConfigurables appleConfigurables) {
        Intrinsics.checkNotNullParameter(appleConfigurables, "<this>");
        int i11 = WhenMappings.$EnumSwitchMapping$0[appleConfigurables.getTarget().getFamily().ordinal()];
        if (i11 == 1) {
            return "MacOSX";
        }
        if (i11 == 2) {
            return TargetTripleKt.isSimulator(appleConfigurables.getTargetTriple()) ? "iPhoneSimulator" : "iPhoneOS";
        }
        if (i11 == 3) {
            return TargetTripleKt.isSimulator(appleConfigurables.getTargetTriple()) ? "AppleTVSimulator" : "AppleTVOS";
        }
        if (i11 == 4) {
            return TargetTripleKt.isSimulator(appleConfigurables.getTargetTriple()) ? "WatchSimulator" : "WatchOS";
        }
        throw new IllegalStateException(("Not an Apple target: " + appleConfigurables.getTarget()).toString());
    }
}
