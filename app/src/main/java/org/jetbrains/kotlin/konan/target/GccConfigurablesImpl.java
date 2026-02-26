package org.jetbrains.kotlin.konan.target;

import java.util.Collection;
import java.util.List;
import java.util.Properties;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.kotlin.konan.properties.KonanPropertiesLoader;

@Metadata(m57990d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003Bt\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\u0010\u0006\u001a\u00060\u0007j\u0002`\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012O\u0010\u000b\u001aK\u0012\u0013\u0012\u00110\n¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u00130\fj\u0002`\u0014¢\u0006\u0002\u0010\u0015R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\n0\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m57991d2 = {"Lorg/jetbrains/kotlin/konan/target/GccConfigurablesImpl;", "Lorg/jetbrains/kotlin/konan/target/GccConfigurables;", "Lorg/jetbrains/kotlin/konan/properties/KonanPropertiesLoader;", "Lorg/jetbrains/kotlin/konan/target/ConfigurablesWithEmulator;", "target", "Lorg/jetbrains/kotlin/konan/target/KonanTarget;", "properties", "Ljava/util/Properties;", "Lorg/jetbrains/kotlin/konan/properties/Properties;", "dependenciesRoot", "", "progressCallback", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "url", "", "currentBytes", "totalBytes", "", "Lorg/jetbrains/kotlin/konan/util/ProgressCallback;", "(Lorg/jetbrains/kotlin/konan/target/KonanTarget;Ljava/util/Properties;Ljava/lang/String;Lkotlin/jvm/functions/Function3;)V", "dependencies", "", "getDependencies", "()Ljava/util/List;", "kotlin-native-utils"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public final class GccConfigurablesImpl extends KonanPropertiesLoader implements GccConfigurables, ConfigurablesWithEmulator {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GccConfigurablesImpl(@NotNull KonanTarget target, @NotNull Properties properties, @Nullable String str, @NotNull Function3<? super String, ? super Long, ? super Long, Unit> progressCallback) {
        super(target, properties, str, null, progressCallback, 8, null);
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(properties, "properties");
        Intrinsics.checkNotNullParameter(progressCallback, "progressCallback");
    }

    @Override // org.jetbrains.kotlin.konan.target.GccConfigurables
    public /* synthetic */ List getAbiSpecificLibraries() {
        return AbstractC19936e.m64162a(this);
    }

    @Override // org.jetbrains.kotlin.konan.target.ConfigurablesWithEmulator
    public /* synthetic */ String getAbsoluteEmulatorExecutable() {
        return AbstractC19935d.m64159a(this);
    }

    @Override // org.jetbrains.kotlin.konan.target.GccConfigurables
    public /* synthetic */ String getAbsoluteGccToolchain() {
        return AbstractC19936e.m64163b(this);
    }

    @Override // org.jetbrains.kotlin.konan.target.GccConfigurables
    public /* synthetic */ String getAbsoluteLinker() {
        return AbstractC19936e.m64164c(this);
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

    @Override // org.jetbrains.kotlin.konan.target.GccConfigurables
    public /* synthetic */ String getCrtFilesLocation() {
        return AbstractC19936e.m64165d(this);
    }

    @Override // org.jetbrains.kotlin.konan.properties.KonanPropertiesLoader
    @NotNull
    public List<String> getDependencies() {
        return CollectionsKt.plus((Collection) super.getDependencies(), (Iterable) CollectionsKt.listOfNotNull(getEmulatorDependency()));
    }

    @Override // org.jetbrains.kotlin.konan.target.GccConfigurables
    public /* synthetic */ String getDynamicLinker() {
        return AbstractC19936e.m64166e(this);
    }

    @Override // org.jetbrains.kotlin.konan.target.ConfigurablesWithEmulator
    public /* synthetic */ String getEmulatorDependency() {
        return AbstractC19935d.m64160b(this);
    }

    @Override // org.jetbrains.kotlin.konan.target.ConfigurablesWithEmulator
    public /* synthetic */ String getEmulatorExecutable() {
        return AbstractC19935d.m64161c(this);
    }

    @Override // org.jetbrains.kotlin.konan.target.GccConfigurables
    public /* synthetic */ String getGccToolchain() {
        return AbstractC19936e.m64167f(this);
    }

    @Override // org.jetbrains.kotlin.konan.target.GccConfigurables
    public /* synthetic */ String getLibGcc() {
        return AbstractC19936e.m64168g(this);
    }

    @Override // org.jetbrains.kotlin.konan.target.GccConfigurables
    public /* synthetic */ String getLinker() {
        return AbstractC19936e.m64169h(this);
    }

    @Override // org.jetbrains.kotlin.konan.target.GccConfigurables
    public /* synthetic */ List getLinkerGccFlags() {
        return AbstractC19936e.m64170i(this);
    }

    @Override // org.jetbrains.kotlin.konan.target.GccConfigurables
    public /* synthetic */ List getLinkerHostSpecificFlags() {
        return AbstractC19936e.m64171j(this);
    }
}
