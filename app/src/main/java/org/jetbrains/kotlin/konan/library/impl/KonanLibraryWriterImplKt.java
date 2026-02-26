package org.jetbrains.kotlin.konan.library.impl;

import com.p125uc.webview.export.extension.UCCore;
import java.util.Iterator;
import java.util.List;
import java.util.Properties;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.kotlin.konan.file.File;
import org.jetbrains.kotlin.konan.file.FileKt;
import org.jetbrains.kotlin.konan.library.KonanLibraryLayout;
import org.jetbrains.kotlin.konan.library.NativeLibraryConstantsKt;
import org.jetbrains.kotlin.konan.target.KonanTarget;
import org.jetbrains.kotlin.library.KotlinLibrary;
import org.jetbrains.kotlin.library.KotlinLibraryVersioning;
import org.jetbrains.kotlin.library.SerializedIrModule;
import org.jetbrains.kotlin.library.SerializedMetadata;
import org.jetbrains.kotlin.library.impl.BuiltInsPlatform;

@Metadata(m57990d1 = {"\u0000H\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0094\u0001\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u00032\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00042\u000e\u0010\u0015\u001a\n\u0018\u00010\u0016j\u0004\u0018\u0001`\u00172\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¨\u0006\u0019"}, m57991d2 = {"buildLibrary", "Lorg/jetbrains/kotlin/konan/library/KonanLibraryLayout;", "natives", "", "", "included", "linkDependencies", "Lorg/jetbrains/kotlin/library/KotlinLibrary;", "metadata", "Lorg/jetbrains/kotlin/library/SerializedMetadata;", "ir", "Lorg/jetbrains/kotlin/library/SerializedIrModule;", "versions", "Lorg/jetbrains/kotlin/library/KotlinLibraryVersioning;", "target", "Lorg/jetbrains/kotlin/konan/target/KonanTarget;", "output", "moduleName", "nopack", "", "shortName", "manifestProperties", "Ljava/util/Properties;", "Lorg/jetbrains/kotlin/konan/properties/Properties;", "nativeTargetsForManifest", "kotlin-native-utils"}, m57992k = 2, m57993mv = {1, 5, 1}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nKonanLibraryWriterImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KonanLibraryWriterImpl.kt\norg/jetbrains/kotlin/konan/library/impl/KonanLibraryWriterImplKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,90:1\n1869#2,2:91\n1869#2,2:93\n1#3:95\n*S KotlinDebug\n*F\n+ 1 KonanLibraryWriterImpl.kt\norg/jetbrains/kotlin/konan/library/impl/KonanLibraryWriterImplKt\n*L\n78#1:91,2\n81#1:93,2\n*E\n"})
/* loaded from: classes6.dex */
public final class KonanLibraryWriterImplKt {
    @NotNull
    public static final KonanLibraryLayout buildLibrary(@NotNull List<String> natives, @NotNull List<String> included, @NotNull List<? extends KotlinLibrary> linkDependencies, @NotNull SerializedMetadata metadata, @Nullable SerializedIrModule serializedIrModule, @NotNull KotlinLibraryVersioning versions, @NotNull KonanTarget target, @NotNull String output, @NotNull String moduleName, boolean z11, @Nullable String str, @Nullable Properties properties, @NotNull List<String> nativeTargetsForManifest) {
        Intrinsics.checkNotNullParameter(natives, "natives");
        Intrinsics.checkNotNullParameter(included, "included");
        Intrinsics.checkNotNullParameter(linkDependencies, "linkDependencies");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        Intrinsics.checkNotNullParameter(versions, "versions");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(nativeTargetsForManifest, "nativeTargetsForManifest");
        File file = new File(output);
        KonanLibraryWriterImpl konanLibraryWriterImpl = new KonanLibraryWriterImpl(moduleName, versions, nativeTargetsForManifest, BuiltInsPlatform.NATIVE, z11, str, new KonanLibraryLayoutForWriter(file, z11 ? file : FileKt.createTempDir(NativeLibraryConstantsKt.KONAN_DISTRIBUTION_KLIB_DIR), target), null, null, null, null, UCCore.SPEEDUP_DEXOPT_POLICY_ART, null);
        konanLibraryWriterImpl.addMetadata(metadata);
        if (serializedIrModule != null) {
            konanLibraryWriterImpl.addIr(serializedIrModule);
        }
        Iterator<T> it = natives.iterator();
        while (it.hasNext()) {
            konanLibraryWriterImpl.addNativeBitcode((String) it.next());
        }
        Iterator<T> it2 = included.iterator();
        while (it2.hasNext()) {
            konanLibraryWriterImpl.addIncludedBinary((String) it2.next());
        }
        if (properties != null) {
            konanLibraryWriterImpl.addManifestAddend(properties);
        }
        konanLibraryWriterImpl.addLinkDependencies(linkDependencies);
        konanLibraryWriterImpl.commit();
        return konanLibraryWriterImpl.getLayout();
    }
}
