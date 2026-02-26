package org.jetbrains.kotlin.konan.target;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\n\bf\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eJ\u0010\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u0003H\u0016R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0012\u0010\b\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0005R\u0012\u0010\n\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0005R\u0012\u0010\f\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0005R\u0012\u0010\u000e\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0005R\u0012\u0010\u0010\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0005R\u0012\u0010\u0012\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0005R\u0012\u0010\u0014\u001a\u00020\u0015X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0012\u0010\u0018\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0005R\u0012\u0010\u001a\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0005ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001fÀ\u0006\u0001"}, m57991d2 = {"Lorg/jetbrains/kotlin/konan/target/Xcode;", "", "additionalTools", "", "getAdditionalTools", "()Ljava/lang/String;", "appletvosSdk", "getAppletvosSdk", "appletvsimulatorSdk", "getAppletvsimulatorSdk", "iphoneosSdk", "getIphoneosSdk", "iphonesimulatorSdk", "getIphonesimulatorSdk", "macosxSdk", "getMacosxSdk", "simulatorRuntimes", "getSimulatorRuntimes", "toolchain", "getToolchain", "version", "Lorg/jetbrains/kotlin/konan/target/XcodeVersion;", "getVersion", "()Lorg/jetbrains/kotlin/konan/target/XcodeVersion;", "watchosSdk", "getWatchosSdk", "watchsimulatorSdk", "getWatchsimulatorSdk", "pathToPlatformSdk", "platformName", "Companion", "kotlin-native-utils"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public interface Xcode {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @Metadata(m57990d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\f\u001a\u00020\u0004J\u0006\u0010\r\u001a\u00020\u0004R\u001a\u0010\u0003\u001a\u00020\u00048FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u0007\"\u0004\b\n\u0010\u000b¨\u0006\u000e"}, m57991d2 = {"Lorg/jetbrains/kotlin/konan/target/Xcode$Companion;", "", "()V", "current", "Lorg/jetbrains/kotlin/konan/target/Xcode;", "getCurrent$annotations", "getCurrent", "()Lorg/jetbrains/kotlin/konan/target/Xcode;", "xcodeOverride", "getXcodeOverride", "setXcodeOverride", "(Lorg/jetbrains/kotlin/konan/target/Xcode;)V", "defaultCurrent", "findCurrent", "kotlin-native-utils"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @Nullable
        private static Xcode xcodeOverride;

        private Companion() {
        }

        @Deprecated(level = DeprecationLevel.WARNING, message = "", replaceWith = @ReplaceWith(expression = "this.findCurrent()", imports = {}))
        public static /* synthetic */ void getCurrent$annotations() {
        }

        @NotNull
        public final Xcode defaultCurrent() {
            return new CurrentXcode();
        }

        @NotNull
        public final Xcode findCurrent() {
            Xcode xcode = xcodeOverride;
            return xcode == null ? defaultCurrent() : xcode;
        }

        @NotNull
        public final Xcode getCurrent() {
            return findCurrent();
        }

        @Nullable
        public final Xcode getXcodeOverride() {
            return xcodeOverride;
        }

        public final void setXcodeOverride(@Nullable Xcode xcode) {
            xcodeOverride = xcode;
        }
    }

    @NotNull
    String getAdditionalTools();

    @NotNull
    String getAppletvosSdk();

    @NotNull
    String getAppletvsimulatorSdk();

    @NotNull
    String getIphoneosSdk();

    @NotNull
    String getIphonesimulatorSdk();

    @NotNull
    String getMacosxSdk();

    @NotNull
    String getSimulatorRuntimes();

    @NotNull
    String getToolchain();

    @NotNull
    XcodeVersion getVersion();

    @NotNull
    String getWatchosSdk();

    @NotNull
    String getWatchsimulatorSdk();

    @NotNull
    String pathToPlatformSdk(@NotNull String platformName);
}
