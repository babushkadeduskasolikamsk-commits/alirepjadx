package org.jetbrains.kotlin.konan.target;

import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.util.Collection;
import java.util.List;
import java.util.Properties;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.kotlin.konan.properties.KonanPropertiesLoader;
import org.jetbrains.kotlin.konan.target.AppleConfigurablesImpl;
import org.jetbrains.kotlin.konan.util.InternalServer;

@Metadata(m57990d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002:\u0001-Bt\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\u0010\u0005\u001a\u00060\u0006j\u0002`\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012O\u0010\n\u001aK\u0012\u0013\u0012\u00110\t¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00120\u000bj\u0002`\u0013¢\u0006\u0002\u0010\u0014J\u0018\u0010)\u001a\u00020\u00122\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020+H\u0002R\u0014\u0010\u0015\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0017R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\t0\u001d8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u000e\u0010 \u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010#\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b%\u0010&¨\u0006."}, m57991d2 = {"Lorg/jetbrains/kotlin/konan/target/AppleConfigurablesImpl;", "Lorg/jetbrains/kotlin/konan/target/AppleConfigurables;", "Lorg/jetbrains/kotlin/konan/properties/KonanPropertiesLoader;", "target", "Lorg/jetbrains/kotlin/konan/target/KonanTarget;", "properties", "Ljava/util/Properties;", "Lorg/jetbrains/kotlin/konan/properties/Properties;", "dependenciesDir", "", "progressCallback", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "url", "", "currentBytes", "totalBytes", "", "Lorg/jetbrains/kotlin/konan/util/ProgressCallback;", "(Lorg/jetbrains/kotlin/konan/target/KonanTarget;Ljava/util/Properties;Ljava/lang/String;Lkotlin/jvm/functions/Function3;)V", "absoluteAdditionalToolsDir", "getAbsoluteAdditionalToolsDir", "()Ljava/lang/String;", "absoluteTargetSysRoot", "getAbsoluteTargetSysRoot", "absoluteTargetToolchain", "getAbsoluteTargetToolchain", "dependencies", "", "getDependencies", "()Ljava/util/List;", "sdkDependency", "toolchainDependency", "xcodeAddonDependency", "xcodePartsProvider", "Lorg/jetbrains/kotlin/konan/target/AppleConfigurablesImpl$XcodePartsProvider;", "getXcodePartsProvider", "()Lorg/jetbrains/kotlin/konan/target/AppleConfigurablesImpl$XcodePartsProvider;", "xcodePartsProvider$delegate", "Lkotlin/Lazy;", "checkXcodeVersion", "minimalVersion", "Lorg/jetbrains/kotlin/konan/target/XcodeVersion;", "currentVersion", "XcodePartsProvider", "kotlin-native-utils"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public final class AppleConfigurablesImpl extends KonanPropertiesLoader implements AppleConfigurables {

    @NotNull
    private final String sdkDependency;

    @NotNull
    private final String toolchainDependency;

    @NotNull
    private final String xcodeAddonDependency;

    /* renamed from: xcodePartsProvider$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy xcodePartsProvider;

    @Metadata(m57990d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, m57991d2 = {"Lorg/jetbrains/kotlin/konan/target/AppleConfigurablesImpl$XcodePartsProvider;", "", "()V", "InternalServer", "Local", "Lorg/jetbrains/kotlin/konan/target/AppleConfigurablesImpl$XcodePartsProvider$InternalServer;", "Lorg/jetbrains/kotlin/konan/target/AppleConfigurablesImpl$XcodePartsProvider$Local;", "kotlin-native-utils"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
    public static abstract class XcodePartsProvider {

        @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, m57991d2 = {"Lorg/jetbrains/kotlin/konan/target/AppleConfigurablesImpl$XcodePartsProvider$InternalServer;", "Lorg/jetbrains/kotlin/konan/target/AppleConfigurablesImpl$XcodePartsProvider;", "()V", "kotlin-native-utils"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
        public static final class InternalServer extends XcodePartsProvider {

            @NotNull
            public static final InternalServer INSTANCE = new InternalServer();

            private InternalServer() {
                super(null);
            }
        }

        @Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m57991d2 = {"Lorg/jetbrains/kotlin/konan/target/AppleConfigurablesImpl$XcodePartsProvider$Local;", "Lorg/jetbrains/kotlin/konan/target/AppleConfigurablesImpl$XcodePartsProvider;", "xcode", "Lorg/jetbrains/kotlin/konan/target/Xcode;", "(Lorg/jetbrains/kotlin/konan/target/Xcode;)V", "getXcode", "()Lorg/jetbrains/kotlin/konan/target/Xcode;", "kotlin-native-utils"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
        public static final class Local extends XcodePartsProvider {

            @NotNull
            private final Xcode xcode;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Local(@NotNull Xcode xcode) {
                super(null);
                Intrinsics.checkNotNullParameter(xcode, "xcode");
                this.xcode = xcode;
            }

            @NotNull
            public final Xcode getXcode() {
                return this.xcode;
            }
        }

        public /* synthetic */ XcodePartsProvider(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private XcodePartsProvider() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppleConfigurablesImpl(@NotNull KonanTarget target, @NotNull final Properties properties, @Nullable String str, @NotNull Function3<? super String, ? super Long, ? super Long, Unit> progressCallback) {
        super(target, properties, str, null, progressCallback, 8, null);
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(properties, "properties");
        Intrinsics.checkNotNullParameter(progressCallback, "progressCallback");
        String targetSysRoot = getTargetSysRoot();
        Intrinsics.checkNotNull(targetSysRoot);
        this.sdkDependency = targetSysRoot;
        String targetToolchain = getTargetToolchain();
        Intrinsics.checkNotNull(targetToolchain);
        this.toolchainDependency = targetToolchain;
        String additionalToolsDir = getAdditionalToolsDir();
        Intrinsics.checkNotNull(additionalToolsDir);
        this.xcodeAddonDependency = additionalToolsDir;
        this.xcodePartsProvider = LazyKt.lazy(new Function0<XcodePartsProvider>() { // from class: org.jetbrains.kotlin.konan.target.AppleConfigurablesImpl$xcodePartsProvider$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final AppleConfigurablesImpl.XcodePartsProvider invoke() {
                String property;
                XcodeVersion xcodeVersion;
                if (InternalServer.INSTANCE.isAvailable()) {
                    return AppleConfigurablesImpl.XcodePartsProvider.InternalServer.INSTANCE;
                }
                Xcode xcodeFindCurrent = Xcode.INSTANCE.findCurrent();
                if (!Intrinsics.areEqual(properties.getProperty("ignoreXcodeVersionCheck"), MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES) && (property = properties.getProperty("minimalXcodeVersion")) != null && (xcodeVersion = XcodeVersion.INSTANCE.parse(property)) != null) {
                    this.checkXcodeVersion(xcodeVersion, xcodeFindCurrent.getVersion());
                }
                return new AppleConfigurablesImpl.XcodePartsProvider.Local(xcodeFindCurrent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkXcodeVersion(XcodeVersion minimalVersion, XcodeVersion currentVersion) {
        if (currentVersion.compareTo(minimalVersion) >= 0) {
            return;
        }
        throw new IllegalStateException(("Unsupported Xcode version " + currentVersion + ", minimal supported version is " + minimalVersion + '.').toString());
    }

    private final XcodePartsProvider getXcodePartsProvider() {
        return (XcodePartsProvider) this.xcodePartsProvider.getValue();
    }

    @Override // org.jetbrains.kotlin.konan.target.AppleConfigurables
    @NotNull
    public String getAbsoluteAdditionalToolsDir() {
        XcodePartsProvider xcodePartsProvider = getXcodePartsProvider();
        if (xcodePartsProvider instanceof XcodePartsProvider.Local) {
            return ((XcodePartsProvider.Local) xcodePartsProvider).getXcode().getAdditionalTools();
        }
        if (Intrinsics.areEqual(xcodePartsProvider, XcodePartsProvider.InternalServer.INSTANCE)) {
            return absolute(getAdditionalToolsDir());
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // org.jetbrains.kotlin.konan.properties.KonanPropertiesLoader, org.jetbrains.kotlin.konan.target.Configurables
    @NotNull
    public String getAbsoluteTargetSysRoot() {
        XcodePartsProvider xcodePartsProvider = getXcodePartsProvider();
        if (xcodePartsProvider instanceof XcodePartsProvider.Local) {
            return ((XcodePartsProvider.Local) xcodePartsProvider).getXcode().pathToPlatformSdk(AppleKt.platformName(this));
        }
        if (Intrinsics.areEqual(xcodePartsProvider, XcodePartsProvider.InternalServer.INSTANCE)) {
            return absolute(this.sdkDependency);
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // org.jetbrains.kotlin.konan.properties.KonanPropertiesLoader, org.jetbrains.kotlin.konan.target.Configurables
    @NotNull
    public String getAbsoluteTargetToolchain() {
        XcodePartsProvider xcodePartsProvider = getXcodePartsProvider();
        if (xcodePartsProvider instanceof XcodePartsProvider.Local) {
            return ((XcodePartsProvider.Local) xcodePartsProvider).getXcode().getToolchain();
        }
        if (!Intrinsics.areEqual(xcodePartsProvider, XcodePartsProvider.InternalServer.INSTANCE)) {
            throw new NoWhenBranchMatchedException();
        }
        return absolute(this.toolchainDependency) + "/usr";
    }

    @Override // org.jetbrains.kotlin.konan.target.AppleConfigurables
    public /* synthetic */ String getAdditionalToolsDir() {
        return AbstractC19932a.m64131b(this);
    }

    @Override // org.jetbrains.kotlin.konan.target.AppleConfigurables
    public /* synthetic */ String getArch() {
        return AbstractC19932a.m64132c(this);
    }

    @Override // org.jetbrains.kotlin.konan.target.ClangFlags
    public /* synthetic */ List getClangDebugFlags() {
        return AbstractC19933b.m64136a(this);
    }

    @Override // org.jetbrains.kotlin.konan.target.ClangFlags
    public /* synthetic */ List getClangFlags() {
        return AbstractC19933b.m64137b(this);
    }

    @Override // org.jetbrains.kotlin.konan.target.ClangFlags
    public /* synthetic */ List getClangNooptFlags() {
        return AbstractC19933b.m64138c(this);
    }

    @Override // org.jetbrains.kotlin.konan.target.ClangFlags
    public /* synthetic */ List getClangOptFlags() {
        return AbstractC19933b.m64139d(this);
    }

    @Override // org.jetbrains.kotlin.konan.properties.KonanPropertiesLoader
    @NotNull
    public List<String> getDependencies() {
        return CollectionsKt.plus((Collection) super.getDependencies(), (Iterable) (InternalServer.INSTANCE.isAvailable() ? CollectionsKt.listOf((Object[]) new String[]{this.sdkDependency, this.toolchainDependency, this.xcodeAddonDependency}) : CollectionsKt.emptyList()));
    }

    @Override // org.jetbrains.kotlin.konan.target.AppleConfigurables
    public /* synthetic */ String getOsVersionMin() {
        return AbstractC19932a.m64133d(this);
    }

    @Override // org.jetbrains.kotlin.konan.target.AppleConfigurables
    public /* synthetic */ String getSdkVersion() {
        return AbstractC19932a.m64134e(this);
    }

    @Override // org.jetbrains.kotlin.konan.target.AppleConfigurables
    public /* synthetic */ List getStripFlags() {
        return AbstractC19932a.m64135f(this);
    }
}
