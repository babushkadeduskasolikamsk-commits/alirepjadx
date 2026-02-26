package org.jetbrains.kotlin.konan.properties;

import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentGroupDO;
import com.taobao.accs.common.Constants;
import java.io.File;
import java.util.Collection;
import java.util.List;
import java.util.Properties;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference0Impl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.kotlin.konan.target.AbstractC19934c;
import org.jetbrains.kotlin.konan.target.AbstractC19939h;
import org.jetbrains.kotlin.konan.target.Configurables;
import org.jetbrains.kotlin.konan.target.HostManager;
import org.jetbrains.kotlin.konan.target.KonanTarget;
import org.jetbrains.kotlin.konan.target.RelocationModeFlags;
import org.jetbrains.kotlin.konan.target.TargetTriple;
import org.jetbrains.kotlin.konan.util.ArchiveExtractor;
import org.jetbrains.kotlin.konan.util.DependencyProcessor;

@Metadata(m57990d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b&\u0018\u00002\u00020\u0001B~\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012O\u0010\n\u001aK\u0012\u0013\u0012\u00110\b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00120\u000bj\u0002`\u0013¢\u0006\u0002\u0010\u0014J\u0012\u0010&\u001a\u00020\b2\b\u0010'\u001a\u0004\u0018\u00010\bH\u0016J\u000e\u0010(\u001a\b\u0012\u0004\u0012\u00020\b0\u0016H\u0002J\b\u0010)\u001a\u00020\u0012H\u0016J\u000e\u0010)\u001a\u00020\u00122\u0006\u0010*\u001a\u00020+J0\u0010,\u001a\u0004\u0018\u00010\b2\u0006\u0010-\u001a\u00020\b2\u000e\u0010.\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0/2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\b0 H\u0002J\u0016\u00101\u001a\b\u0012\u0004\u0012\u00020\b0\u00162\u0006\u00102\u001a\u00020\bH\u0016J\u0012\u00103\u001a\u0004\u0018\u00010\b2\u0006\u00102\u001a\u00020\bH\u0016J\u0016\u00104\u001a\b\u0012\u0004\u0012\u00020\b0\u00162\u0006\u00102\u001a\u00020\bH\u0016J\u0012\u00105\u001a\u0004\u0018\u00010\b2\u0006\u00102\u001a\u00020\bH\u0016J\u0016\u00106\u001a\b\u0012\u0004\u0012\u00020\b0\u00162\u0006\u00102\u001a\u00020\bH\u0016J\u0012\u00107\u001a\u0004\u0018\u00010\b2\u0006\u00102\u001a\u00020\bH\u0016R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0019\u001a\u0004\u0018\u00010\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u001cR\u000e\u0010\t\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\b0 X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010!\u001a\b\u0012\u0004\u0012\u00020\b0 X\u0082\u0004¢\u0006\u0002\n\u0000RW\u0010\n\u001aK\u0012\u0013\u0012\u00110\b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00120\u000bj\u0002`\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0015\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%¨\u00068"}, m57991d2 = {"Lorg/jetbrains/kotlin/konan/properties/KonanPropertiesLoader;", "Lorg/jetbrains/kotlin/konan/target/Configurables;", "target", "Lorg/jetbrains/kotlin/konan/target/KonanTarget;", "properties", "Ljava/util/Properties;", "Lorg/jetbrains/kotlin/konan/properties/Properties;", "dependenciesRoot", "", Constants.KEY_HOST, "progressCallback", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "url", "", "currentBytes", "totalBytes", "", "Lorg/jetbrains/kotlin/konan/util/ProgressCallback;", "(Lorg/jetbrains/kotlin/konan/target/KonanTarget;Ljava/util/Properties;Ljava/lang/String;Lorg/jetbrains/kotlin/konan/target/KonanTarget;Lkotlin/jvm/functions/Function3;)V", "dependencies", "", "getDependencies", "()Ljava/util/List;", "dependencyProcessor", "Lorg/jetbrains/kotlin/konan/util/DependencyProcessor;", "getDependencyProcessor", "()Lorg/jetbrains/kotlin/konan/util/DependencyProcessor;", "dependencyProcessor$delegate", "Lkotlin/Lazy;", "predefinedLibffiVersions", "", "predefinedLlvmDistributions", "getProperties", "()Ljava/util/Properties;", "getTarget", "()Lorg/jetbrains/kotlin/konan/target/KonanTarget;", "absolute", "value", "compilerDependencies", "downloadDependencies", "archiveExtractor", "Lorg/jetbrains/kotlin/konan/util/ArchiveExtractor;", "getPredefinedDependencyOrNull", "dependencyName", "dependencyAccessor", "Lkotlin/Function0;", "predefinedDependencies", "hostList", ExperimentGroupDO.COLUMN_KEY, "hostString", "hostTargetList", "hostTargetString", "targetList", "targetString", "kotlin-native-utils"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public abstract class KonanPropertiesLoader implements Configurables {

    @Nullable
    private final String dependenciesRoot;

    /* renamed from: dependencyProcessor$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy dependencyProcessor;

    @NotNull
    private final KonanTarget host;

    @NotNull
    private final Set<String> predefinedLibffiVersions;

    @NotNull
    private final Set<String> predefinedLlvmDistributions;

    @NotNull
    private final Function3<String, Long, Long, Unit> progressCallback;

    @NotNull
    private final Properties properties;

    @NotNull
    private final KonanTarget target;

    /* JADX WARN: Multi-variable type inference failed */
    public KonanPropertiesLoader(@NotNull KonanTarget target, @NotNull Properties properties, @Nullable String str, @NotNull KonanTarget host, @NotNull Function3<? super String, ? super Long, ? super Long, Unit> progressCallback) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(properties, "properties");
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(progressCallback, "progressCallback");
        this.target = target;
        this.properties = properties;
        this.dependenciesRoot = str;
        this.host = host;
        this.progressCallback = progressCallback;
        this.predefinedLlvmDistributions = CollectionsKt.toSet(PropertiesKt.propertyList$default(properties, "predefinedLlvmDistributions", null, false, 6, null));
        this.predefinedLibffiVersions = CollectionsKt.toSet(PropertiesKt.propertyList$default(properties, "predefinedLibffiVersions", null, false, 6, null));
        this.dependencyProcessor = LazyKt.lazy(new Function0<DependencyProcessor>() { // from class: org.jetbrains.kotlin.konan.properties.KonanPropertiesLoader$dependencyProcessor$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final DependencyProcessor invoke() {
                if (this.this$0.dependenciesRoot == null) {
                    return null;
                }
                KonanPropertiesLoader konanPropertiesLoader = this.this$0;
                return new DependencyProcessor(new File(konanPropertiesLoader.dependenciesRoot), konanPropertiesLoader, null, false, KonanPropertiesKt.defaultArchiveTypeByHost(konanPropertiesLoader.host), konanPropertiesLoader.progressCallback, 12, null);
            }
        });
    }

    private final List<String> compilerDependencies() {
        return CollectionsKt.listOfNotNull((Object[]) new String[]{getPredefinedDependencyOrNull("LLVM home", new PropertyReference0Impl(this) { // from class: org.jetbrains.kotlin.konan.properties.KonanPropertiesLoader.compilerDependencies.1
            @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((KonanPropertiesLoader) this.receiver).getLlvmHome();
            }
        }, this.predefinedLlvmDistributions), getPredefinedDependencyOrNull("libffi version", new PropertyReference0Impl(this) { // from class: org.jetbrains.kotlin.konan.properties.KonanPropertiesLoader.compilerDependencies.2
            @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((KonanPropertiesLoader) this.receiver).getLibffiDir();
            }
        }, this.predefinedLibffiVersions)});
    }

    private final DependencyProcessor getDependencyProcessor() {
        return (DependencyProcessor) this.dependencyProcessor.getValue();
    }

    private final String getPredefinedDependencyOrNull(String dependencyName, Function0<String> dependencyAccessor, Set<String> predefinedDependencies) {
        String strInvoke = dependencyAccessor.invoke();
        if (strInvoke != null) {
            if (predefinedDependencies.contains(strInvoke)) {
                return strInvoke;
            }
            return null;
        }
        throw new IllegalStateException(("Undefined " + dependencyName + '!').toString());
    }

    @Override // org.jetbrains.kotlin.konan.properties.TargetableExternalStorage
    @NotNull
    public String absolute(@Nullable String value) {
        DependencyProcessor dependencyProcessor = getDependencyProcessor();
        Intrinsics.checkNotNull(dependencyProcessor);
        Intrinsics.checkNotNull(value);
        String absolutePath = dependencyProcessor.resolve(value).getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "dependencyProcessor!!.re…lve(value!!).absolutePath");
        return absolutePath;
    }

    @Override // org.jetbrains.kotlin.konan.properties.TargetableExternalStorage
    public void downloadDependencies() {
        DependencyProcessor dependencyProcessor = getDependencyProcessor();
        Intrinsics.checkNotNull(dependencyProcessor);
        DependencyProcessor.run$default(dependencyProcessor, null, 1, null);
    }

    @Override // org.jetbrains.kotlin.konan.target.Configurables
    public /* synthetic */ String getAbsoluteLlvmHome() {
        return AbstractC19934c.m64140a(this);
    }

    @Override // org.jetbrains.kotlin.konan.target.Configurables
    public /* synthetic */ String getAbsoluteTargetSysRoot() {
        return AbstractC19934c.m64141b(this);
    }

    @Override // org.jetbrains.kotlin.konan.target.Configurables
    public /* synthetic */ String getAbsoluteTargetToolchain() {
        return AbstractC19934c.m64142c(this);
    }

    @Override // org.jetbrains.kotlin.konan.target.Configurables
    public /* synthetic */ List getAdditionalCacheFlags() {
        return AbstractC19934c.m64143d(this);
    }

    @Override // org.jetbrains.kotlin.konan.target.Configurables
    public /* synthetic */ List getCacheableTargets() {
        return AbstractC19934c.m64144e(this);
    }

    @NotNull
    public List<String> getDependencies() {
        return CollectionsKt.plus((Collection) hostTargetList("dependencies"), (Iterable) compilerDependencies());
    }

    @Override // org.jetbrains.kotlin.konan.target.RelocationModeFlags
    public /* synthetic */ RelocationModeFlags.Mode getDynamicLibraryRelocationMode() {
        return AbstractC19939h.m64177a(this);
    }

    @Override // org.jetbrains.kotlin.konan.target.RelocationModeFlags
    public /* synthetic */ RelocationModeFlags.Mode getExecutableRelocationMode() {
        return AbstractC19939h.m64178b(this);
    }

    @Override // org.jetbrains.kotlin.konan.target.Configurables
    public /* synthetic */ String getLibffiDir() {
        return AbstractC19934c.m64145f(this);
    }

    @Override // org.jetbrains.kotlin.konan.target.Configurables
    public /* synthetic */ List getLinkerDynamicFlags() {
        return AbstractC19934c.m64146g(this);
    }

    @Override // org.jetbrains.kotlin.konan.target.Configurables
    public /* synthetic */ List getLinkerKonanFlags() {
        return AbstractC19934c.m64147h(this);
    }

    @Override // org.jetbrains.kotlin.konan.target.Configurables
    public /* synthetic */ List getLinkerNoDebugFlags() {
        return AbstractC19934c.m64148i(this);
    }

    @Override // org.jetbrains.kotlin.konan.target.Configurables
    public /* synthetic */ List getLinkerOptimizationFlags() {
        return AbstractC19934c.m64149j(this);
    }

    @Override // org.jetbrains.kotlin.konan.target.Configurables
    public /* synthetic */ String getLlvmHome() {
        return AbstractC19934c.m64150k(this);
    }

    @Override // org.jetbrains.kotlin.konan.target.Configurables
    public /* synthetic */ String getLlvmInlineThreshold() {
        return AbstractC19934c.m64151l(this);
    }

    @Override // org.jetbrains.kotlin.konan.target.Configurables
    public /* synthetic */ String getLlvmVersion() {
        return AbstractC19934c.m64152m(this);
    }

    @NotNull
    public final Properties getProperties() {
        return this.properties;
    }

    @Override // org.jetbrains.kotlin.konan.target.Configurables
    public /* synthetic */ List getRuntimeDefinitions() {
        return AbstractC19934c.m64153n(this);
    }

    @Override // org.jetbrains.kotlin.konan.target.RelocationModeFlags
    public /* synthetic */ RelocationModeFlags.Mode getStaticLibraryRelocationMode() {
        return AbstractC19939h.m64179c(this);
    }

    @Override // org.jetbrains.kotlin.konan.target.Configurables
    @NotNull
    public KonanTarget getTarget() {
        return this.target;
    }

    @Override // org.jetbrains.kotlin.konan.target.Configurables
    public /* synthetic */ String getTargetCpu() {
        return AbstractC19934c.m64154o(this);
    }

    @Override // org.jetbrains.kotlin.konan.target.Configurables
    public /* synthetic */ String getTargetCpuFeatures() {
        return AbstractC19934c.m64155p(this);
    }

    @Override // org.jetbrains.kotlin.konan.target.Configurables
    public /* synthetic */ String getTargetSysRoot() {
        return AbstractC19934c.m64156q(this);
    }

    @Override // org.jetbrains.kotlin.konan.target.Configurables
    public /* synthetic */ String getTargetToolchain() {
        return AbstractC19934c.m64157r(this);
    }

    @Override // org.jetbrains.kotlin.konan.target.Configurables
    public /* synthetic */ TargetTriple getTargetTriple() {
        return AbstractC19934c.m64158s(this);
    }

    @Override // org.jetbrains.kotlin.konan.properties.TargetableExternalStorage
    @NotNull
    public List<String> hostList(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return TargetPropertiesKt.hostList(this.properties, key, this.host);
    }

    @Override // org.jetbrains.kotlin.konan.properties.TargetableExternalStorage
    @Nullable
    public String hostString(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return TargetPropertiesKt.hostString(this.properties, key, this.host);
    }

    @Override // org.jetbrains.kotlin.konan.properties.TargetableExternalStorage
    @NotNull
    public List<String> hostTargetList(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return TargetPropertiesKt.hostTargetList(this.properties, key, getTarget(), this.host);
    }

    @Override // org.jetbrains.kotlin.konan.properties.TargetableExternalStorage
    @Nullable
    public String hostTargetString(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return TargetPropertiesKt.hostTargetString(this.properties, key, getTarget(), this.host);
    }

    @Override // org.jetbrains.kotlin.konan.properties.TargetableExternalStorage
    @NotNull
    public List<String> targetList(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return TargetPropertiesKt.targetList(this.properties, key, getTarget());
    }

    @Override // org.jetbrains.kotlin.konan.properties.TargetableExternalStorage
    @Nullable
    public String targetString(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return TargetPropertiesKt.targetString(this.properties, key, getTarget());
    }

    public final void downloadDependencies(@NotNull ArchiveExtractor archiveExtractor) {
        Intrinsics.checkNotNullParameter(archiveExtractor, "archiveExtractor");
        DependencyProcessor dependencyProcessor = getDependencyProcessor();
        Intrinsics.checkNotNull(dependencyProcessor);
        dependencyProcessor.run(archiveExtractor);
    }

    public /* synthetic */ KonanPropertiesLoader(KonanTarget konanTarget, Properties properties, String str, KonanTarget konanTarget2, Function3 function3, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(konanTarget, properties, str, (i11 & 8) != 0 ? HostManager.INSTANCE.getHost() : konanTarget2, function3);
    }
}
