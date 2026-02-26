package org.jetbrains.kotlin.konan.target;

import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.kotlin.konan.target.KonanTarget;

@Metadata(m57990d1 = {"\u0000(\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\u001a\n\u0010\u0007\u001a\u00020\b*\u00020\u0002\u001a\n\u0010\t\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\n\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u000b\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\f\u001a\u00020\r*\u00020\u0002\u001a\u0010\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f*\u00020\u0002\u001a\n\u0010\u0011\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0012\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0013\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0014\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0015\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0016\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0017\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0018\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0019\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u001a\u001a\u00020\u0001*\u00020\u0002\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u0015\u0010\u0005\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004¨\u0006\u001b"}, m57991d2 = {"supportsGrandCentralDispatch", "", "Lorg/jetbrains/kotlin/konan/target/KonanTarget;", "getSupportsGrandCentralDispatch", "(Lorg/jetbrains/kotlin/konan/target/KonanTarget;)Z", "supportsSignposts", "getSupportsSignposts", "binaryFormat", "Lorg/jetbrains/kotlin/konan/target/BinaryFormat;", "hasFoundationFramework", "hasUIKitFramework", "needSmallBinary", "pointerBits", "", "supportedSanitizers", "", "Lorg/jetbrains/kotlin/konan/target/SanitizerKind;", "supports64BitAtomics", "supports64BitMulOverflow", "supportsCoreSymbolication", "supportsGccUnwind", "supportsIosCrashLog", "supportsLibBacktrace", "supportsMimallocAllocator", "supportsObjcInterop", "supportsUnalignedAccess", "supportsWinAPIUnwind", "kotlin-native-utils"}, m57992k = 2, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public final class KonanTargetExtenstionsKt {

    @Metadata(m57992k = 3, m57993mv = {1, 5, 1}, m57995xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[Family.values().length];
            try {
                iArr[Family.WATCHOS.ordinal()] = 1;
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
                iArr[Family.OSX.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Family.ANDROID.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Family.LINUX.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[Family.MINGW.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[Architecture.values().length];
            try {
                iArr2[Architecture.X64.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[Architecture.X86.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[Architecture.ARM64.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[Architecture.ARM32.ordinal()] = 4;
            } catch (NoSuchFieldError unused11) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    @NotNull
    public static final BinaryFormat binaryFormat(@NotNull KonanTarget konanTarget) {
        Intrinsics.checkNotNullParameter(konanTarget, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$0[konanTarget.getFamily().ordinal()]) {
            case 1:
                return BinaryFormat.MACH_O;
            case 2:
                return BinaryFormat.MACH_O;
            case 3:
                return BinaryFormat.MACH_O;
            case 4:
                return BinaryFormat.MACH_O;
            case 5:
                return BinaryFormat.ELF;
            case 6:
                return BinaryFormat.ELF;
            case 7:
                return BinaryFormat.PE_COFF;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static final boolean getSupportsGrandCentralDispatch(@NotNull KonanTarget konanTarget) {
        Intrinsics.checkNotNullParameter(konanTarget, "<this>");
        return konanTarget.getFamily().isAppleFamily();
    }

    public static final boolean getSupportsSignposts(@NotNull KonanTarget konanTarget) {
        Intrinsics.checkNotNullParameter(konanTarget, "<this>");
        return konanTarget.getFamily().isAppleFamily();
    }

    public static final boolean hasFoundationFramework(@NotNull KonanTarget konanTarget) {
        Intrinsics.checkNotNullParameter(konanTarget, "<this>");
        return konanTarget.getFamily().isAppleFamily();
    }

    public static final boolean hasUIKitFramework(@NotNull KonanTarget konanTarget) {
        Intrinsics.checkNotNullParameter(konanTarget, "<this>");
        return konanTarget.getFamily() == Family.IOS || konanTarget.getFamily() == Family.TVOS;
    }

    public static final boolean needSmallBinary(@NotNull KonanTarget konanTarget) {
        Intrinsics.checkNotNullParameter(konanTarget, "<this>");
        if (konanTarget.getFamily() == Family.WATCHOS) {
            return true;
        }
        return konanTarget.getFamily().isAppleFamily() && konanTarget.getArchitecture() == Architecture.ARM32;
    }

    public static final int pointerBits(@NotNull KonanTarget konanTarget) {
        Intrinsics.checkNotNullParameter(konanTarget, "<this>");
        int i11 = WhenMappings.$EnumSwitchMapping$1[konanTarget.getArchitecture().ordinal()];
        if (i11 == 1) {
            return 64;
        }
        if (i11 == 2) {
            return 32;
        }
        if (i11 == 3) {
            return Intrinsics.areEqual(konanTarget, KonanTarget.WATCHOS_ARM64.INSTANCE) ? 32 : 64;
        }
        if (i11 == 4) {
            return 32;
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public static final List<SanitizerKind> supportedSanitizers(@NotNull KonanTarget konanTarget) {
        Intrinsics.checkNotNullParameter(konanTarget, "<this>");
        return konanTarget instanceof KonanTarget.LINUX_X64 ? CollectionsKt.listOf((Object[]) new SanitizerKind[]{SanitizerKind.ADDRESS, SanitizerKind.THREAD}) : konanTarget instanceof KonanTarget.MACOS_X64 ? CollectionsKt.listOf(SanitizerKind.THREAD) : konanTarget instanceof KonanTarget.MACOS_ARM64 ? CollectionsKt.listOf(SanitizerKind.THREAD) : CollectionsKt.emptyList();
    }

    public static final boolean supports64BitAtomics(@NotNull KonanTarget konanTarget) {
        Intrinsics.checkNotNullParameter(konanTarget, "<this>");
        int i11 = WhenMappings.$EnumSwitchMapping$1[konanTarget.getArchitecture().ordinal()];
        if (i11 == 1 || i11 == 2 || i11 == 3) {
            return !Intrinsics.areEqual(konanTarget, KonanTarget.WATCHOS_ARM64.INSTANCE);
        }
        if (i11 == 4) {
            return false;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final boolean supports64BitMulOverflow(@NotNull KonanTarget konanTarget) {
        Intrinsics.checkNotNullParameter(konanTarget, "<this>");
        return ((konanTarget instanceof KonanTarget.LINUX_ARM32_HFP) || (konanTarget instanceof KonanTarget.ANDROID_ARM32) || (konanTarget instanceof KonanTarget.ANDROID_X86)) ? false : true;
    }

    public static final boolean supportsCoreSymbolication(@NotNull KonanTarget konanTarget) {
        Intrinsics.checkNotNullParameter(konanTarget, "<this>");
        return CollectionsKt.listOf((Object[]) new KonanTarget[]{KonanTarget.MACOS_X64.INSTANCE, KonanTarget.MACOS_ARM64.INSTANCE, KonanTarget.IOS_X64.INSTANCE, KonanTarget.IOS_SIMULATOR_ARM64.INSTANCE, KonanTarget.TVOS_X64.INSTANCE, KonanTarget.TVOS_SIMULATOR_ARM64.INSTANCE, KonanTarget.WATCHOS_X64.INSTANCE, KonanTarget.WATCHOS_SIMULATOR_ARM64.INSTANCE}).contains(konanTarget);
    }

    public static final boolean supportsGccUnwind(@NotNull KonanTarget konanTarget) {
        Intrinsics.checkNotNullParameter(konanTarget, "<this>");
        return konanTarget.getFamily() == Family.ANDROID || konanTarget.getFamily() == Family.LINUX;
    }

    public static final boolean supportsIosCrashLog(@NotNull KonanTarget konanTarget) {
        Intrinsics.checkNotNullParameter(konanTarget, "<this>");
        return Intrinsics.areEqual(konanTarget, KonanTarget.IOS_ARM64.INSTANCE) || Intrinsics.areEqual(konanTarget, KonanTarget.WATCHOS_ARM32.INSTANCE) || Intrinsics.areEqual(konanTarget, KonanTarget.WATCHOS_ARM64.INSTANCE) || Intrinsics.areEqual(konanTarget, KonanTarget.TVOS_ARM64.INSTANCE);
    }

    public static final boolean supportsLibBacktrace(@NotNull KonanTarget konanTarget) {
        Intrinsics.checkNotNullParameter(konanTarget, "<this>");
        return konanTarget.getFamily().isAppleFamily() || konanTarget.getFamily() == Family.LINUX || konanTarget.getFamily() == Family.ANDROID;
    }

    public static final boolean supportsMimallocAllocator(@NotNull KonanTarget konanTarget) {
        Intrinsics.checkNotNullParameter(konanTarget, "<this>");
        return (konanTarget instanceof KonanTarget.LINUX_X64) || (konanTarget instanceof KonanTarget.MINGW_X64) || (konanTarget instanceof KonanTarget.MACOS_X64) || (konanTarget instanceof KonanTarget.MACOS_ARM64) || (konanTarget instanceof KonanTarget.LINUX_ARM64) || (konanTarget instanceof KonanTarget.LINUX_ARM32_HFP) || (konanTarget instanceof KonanTarget.ANDROID_X64) || (konanTarget instanceof KonanTarget.ANDROID_ARM64) || (konanTarget instanceof KonanTarget.IOS_ARM64) || (konanTarget instanceof KonanTarget.IOS_X64) || (konanTarget instanceof KonanTarget.IOS_SIMULATOR_ARM64);
    }

    public static final boolean supportsObjcInterop(@NotNull KonanTarget konanTarget) {
        Intrinsics.checkNotNullParameter(konanTarget, "<this>");
        return konanTarget.getFamily().isAppleFamily();
    }

    public static final boolean supportsUnalignedAccess(@NotNull KonanTarget konanTarget) {
        Intrinsics.checkNotNullParameter(konanTarget, "<this>");
        int i11 = WhenMappings.$EnumSwitchMapping$1[konanTarget.getArchitecture().ordinal()];
        if (i11 == 1 || i11 == 2 || i11 == 3) {
            return !Intrinsics.areEqual(konanTarget, KonanTarget.WATCHOS_ARM64.INSTANCE);
        }
        if (i11 == 4) {
            return false;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final boolean supportsWinAPIUnwind(@NotNull KonanTarget konanTarget) {
        Intrinsics.checkNotNullParameter(konanTarget, "<this>");
        return konanTarget instanceof KonanTarget.MINGW_X64;
    }
}
