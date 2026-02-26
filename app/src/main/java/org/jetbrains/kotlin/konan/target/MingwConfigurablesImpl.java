package org.jetbrains.kotlin.konan.target;

import java.nio.file.Path;
import java.nio.file.Paths;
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
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.kotlin.konan.properties.KonanPropertiesLoader;
import org.jetbrains.kotlin.konan.target.Msvc;
import org.jetbrains.kotlin.konan.target.WindowsKit;
import org.jetbrains.kotlin.konan.target.WindowsSdkPartsProvider;
import org.jetbrains.kotlin.konan.util.InternalServer;

@Metadata(m57990d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002Bt\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\u0010\u0005\u001a\u00060\u0006j\u0002`\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012O\u0010\n\u001aK\u0012\u0013\u0012\u00110\t¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00120\u000bj\u0002`\u0013¢\u0006\u0002\u0010\u0014R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u0019\u001a\u00020\u001a8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u001cR!\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\t0\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u001e\u001a\u0004\b \u0010\u0018R\u001b\u0010\"\u001a\u00020#8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\u001e\u001a\u0004\b$\u0010%R\u001b\u0010'\u001a\u00020(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010\u001e\u001a\u0004\b)\u0010*¨\u0006,"}, m57991d2 = {"Lorg/jetbrains/kotlin/konan/target/MingwConfigurablesImpl;", "Lorg/jetbrains/kotlin/konan/target/MingwConfigurables;", "Lorg/jetbrains/kotlin/konan/properties/KonanPropertiesLoader;", "target", "Lorg/jetbrains/kotlin/konan/target/KonanTarget;", "properties", "Ljava/util/Properties;", "Lorg/jetbrains/kotlin/konan/properties/Properties;", "dependenciesRoot", "", "progressCallback", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "url", "", "currentBytes", "totalBytes", "", "Lorg/jetbrains/kotlin/konan/util/ProgressCallback;", "(Lorg/jetbrains/kotlin/konan/target/KonanTarget;Ljava/util/Properties;Ljava/lang/String;Lkotlin/jvm/functions/Function3;)V", "dependencies", "", "getDependencies", "()Ljava/util/List;", "msvc", "Lorg/jetbrains/kotlin/konan/target/Msvc;", "getMsvc", "()Lorg/jetbrains/kotlin/konan/target/Msvc;", "msvc$delegate", "Lkotlin/Lazy;", "windowsHostDependencies", "getWindowsHostDependencies", "windowsHostDependencies$delegate", "windowsKit", "Lorg/jetbrains/kotlin/konan/target/WindowsKit;", "getWindowsKit", "()Lorg/jetbrains/kotlin/konan/target/WindowsKit;", "windowsKit$delegate", "windowsSdkPartsProvider", "Lorg/jetbrains/kotlin/konan/target/WindowsSdkPartsProvider;", "getWindowsSdkPartsProvider", "()Lorg/jetbrains/kotlin/konan/target/WindowsSdkPartsProvider;", "windowsSdkPartsProvider$delegate", "kotlin-native-utils"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public final class MingwConfigurablesImpl extends KonanPropertiesLoader implements MingwConfigurables {

    /* renamed from: msvc$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy msvc;

    /* renamed from: windowsHostDependencies$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy windowsHostDependencies;

    /* renamed from: windowsKit$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy windowsKit;

    /* renamed from: windowsSdkPartsProvider$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy windowsSdkPartsProvider;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MingwConfigurablesImpl(@NotNull KonanTarget target, @NotNull Properties properties, @Nullable String str, @NotNull Function3<? super String, ? super Long, ? super Long, Unit> progressCallback) {
        super(target, properties, str, null, progressCallback, 8, null);
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(properties, "properties");
        Intrinsics.checkNotNullParameter(progressCallback, "progressCallback");
        this.windowsKit = LazyKt.lazy(new Function0<WindowsKit>() { // from class: org.jetbrains.kotlin.konan.target.MingwConfigurablesImpl$windowsKit$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final WindowsKit invoke() {
                WindowsSdkPartsProvider windowsSdkPartsProvider = this.this$0.getWindowsSdkPartsProvider();
                if (!Intrinsics.areEqual(windowsSdkPartsProvider, WindowsSdkPartsProvider.InternalServer.INSTANCE)) {
                    if (Intrinsics.areEqual(windowsSdkPartsProvider, WindowsSdkPartsProvider.Local.INSTANCE)) {
                        return WindowsKit.DefaultPath.INSTANCE;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                MingwConfigurablesImpl mingwConfigurablesImpl = this.this$0;
                Path path = Paths.get(mingwConfigurablesImpl.absolute(mingwConfigurablesImpl.getWindowsKitParts()), new String[0]);
                Intrinsics.checkNotNullExpressionValue(path, "get(absolute(windowsKitParts))");
                return WindowsKt.createCustomWindowsKitPath(path);
            }
        });
        this.msvc = LazyKt.lazy(new Function0<Msvc>() { // from class: org.jetbrains.kotlin.konan.target.MingwConfigurablesImpl$msvc$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Msvc invoke() {
                WindowsSdkPartsProvider windowsSdkPartsProvider = this.this$0.getWindowsSdkPartsProvider();
                if (!Intrinsics.areEqual(windowsSdkPartsProvider, WindowsSdkPartsProvider.InternalServer.INSTANCE)) {
                    if (Intrinsics.areEqual(windowsSdkPartsProvider, WindowsSdkPartsProvider.Local.INSTANCE)) {
                        return Msvc.DefaultPath.INSTANCE;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                MingwConfigurablesImpl mingwConfigurablesImpl = this.this$0;
                Path path = Paths.get(mingwConfigurablesImpl.absolute(mingwConfigurablesImpl.getMsvcParts()), new String[0]);
                Intrinsics.checkNotNullExpressionValue(path, "get(absolute(msvcParts))");
                return WindowsKt.createCustomMsvcPath(path);
            }
        });
        this.windowsSdkPartsProvider = LazyKt.lazy(new Function0<WindowsSdkPartsProvider>() { // from class: org.jetbrains.kotlin.konan.target.MingwConfigurablesImpl$windowsSdkPartsProvider$2
            @Override // kotlin.jvm.functions.Function0
            public final WindowsSdkPartsProvider invoke() {
                return InternalServer.INSTANCE.isAvailable() ? WindowsSdkPartsProvider.InternalServer.INSTANCE : WindowsSdkPartsProvider.Local.INSTANCE;
            }
        });
        this.windowsHostDependencies = LazyKt.lazy(new Function0<List<? extends String>>() { // from class: org.jetbrains.kotlin.konan.target.MingwConfigurablesImpl$windowsHostDependencies$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final List<? extends String> invoke() {
                WindowsSdkPartsProvider windowsSdkPartsProvider = this.this$0.getWindowsSdkPartsProvider();
                if (Intrinsics.areEqual(windowsSdkPartsProvider, WindowsSdkPartsProvider.InternalServer.INSTANCE)) {
                    return CollectionsKt.listOf((Object[]) new String[]{this.this$0.getWindowsKitParts(), this.this$0.getMsvcParts()});
                }
                if (Intrinsics.areEqual(windowsSdkPartsProvider, WindowsSdkPartsProvider.Local.INSTANCE)) {
                    return CollectionsKt.emptyList();
                }
                throw new NoWhenBranchMatchedException();
            }
        });
    }

    private final List<String> getWindowsHostDependencies() {
        return (List) this.windowsHostDependencies.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final WindowsSdkPartsProvider getWindowsSdkPartsProvider() {
        return (WindowsSdkPartsProvider) this.windowsSdkPartsProvider.getValue();
    }

    @Override // org.jetbrains.kotlin.konan.target.MingwConfigurables
    public /* synthetic */ String getAbsoluteLinker() {
        return AbstractC19938g.m64173a(this);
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
        return CollectionsKt.plus((Collection) super.getDependencies(), (Iterable) (HostManager.INSTANCE.getHostIsMingw() ? getWindowsHostDependencies() : CollectionsKt.emptyList()));
    }

    @Override // org.jetbrains.kotlin.konan.target.MingwConfigurables
    public /* synthetic */ String getLinker() {
        return AbstractC19938g.m64174b(this);
    }

    @Override // org.jetbrains.kotlin.konan.target.MingwConfigurables
    @NotNull
    public Msvc getMsvc() {
        return (Msvc) this.msvc.getValue();
    }

    @Override // org.jetbrains.kotlin.konan.target.MingwConfigurables
    public /* synthetic */ String getMsvcParts() {
        return AbstractC19938g.m64175c(this);
    }

    @Override // org.jetbrains.kotlin.konan.target.MingwConfigurables
    @NotNull
    public WindowsKit getWindowsKit() {
        return (WindowsKit) this.windowsKit.getValue();
    }

    @Override // org.jetbrains.kotlin.konan.target.MingwConfigurables
    public /* synthetic */ String getWindowsKitParts() {
        return AbstractC19938g.m64176d(this);
    }
}
