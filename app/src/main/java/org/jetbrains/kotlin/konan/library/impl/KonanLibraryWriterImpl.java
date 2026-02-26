package org.jetbrains.kotlin.konan.library.impl;

import java.util.List;
import java.util.Properties;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.kotlin.konan.library.BitcodeWriter;
import org.jetbrains.kotlin.konan.library.KonanLibraryWriter;
import org.jetbrains.kotlin.library.BaseWriter;
import org.jetbrains.kotlin.library.IrWriter;
import org.jetbrains.kotlin.library.KotlinLibrary;
import org.jetbrains.kotlin.library.KotlinLibraryVersioning;
import org.jetbrains.kotlin.library.MetadataWriter;
import org.jetbrains.kotlin.library.SerializedIrModule;
import org.jetbrains.kotlin.library.SerializedMetadata;
import org.jetbrains.kotlin.library.impl.BaseWriterImpl;
import org.jetbrains.kotlin.library.impl.BuiltInsPlatform;
import org.jetbrains.kotlin.library.impl.IrMonoliticWriterImpl;
import org.jetbrains.kotlin.library.impl.MetadataWriterImpl;

@Metadata(m57990d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005Bq\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0001\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0004¢\u0006\u0002\u0010\u0017J\u0011\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0007H\u0096\u0001J\u0011\u0010\u001f\u001a\u00020\u001d2\u0006\u0010\u0016\u001a\u00020 H\u0096\u0001J\u0017\u0010!\u001a\u00020\u001d2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u000bH\u0096\u0001J\u0015\u0010$\u001a\u00020\u001d2\n\u0010%\u001a\u00060&j\u0002`'H\u0096\u0001J\u0011\u0010(\u001a\u00020\u001d2\u0006\u0010\u0015\u001a\u00020)H\u0096\u0001J\u0011\u0010*\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0007H\u0096\u0001J\t\u0010+\u001a\u00020\u001dH\u0096\u0001R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0012\u0010\b\u001a\u00020\tX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006,"}, m57991d2 = {"Lorg/jetbrains/kotlin/konan/library/impl/KonanLibraryWriterImpl;", "Lorg/jetbrains/kotlin/library/BaseWriter;", "Lorg/jetbrains/kotlin/konan/library/BitcodeWriter;", "Lorg/jetbrains/kotlin/library/MetadataWriter;", "Lorg/jetbrains/kotlin/library/IrWriter;", "Lorg/jetbrains/kotlin/konan/library/KonanLibraryWriter;", "moduleName", "", "versions", "Lorg/jetbrains/kotlin/library/KotlinLibraryVersioning;", "nativeTargets", "", "builtInsPlatform", "Lorg/jetbrains/kotlin/library/impl/BuiltInsPlatform;", "nopack", "", "shortName", "layout", "Lorg/jetbrains/kotlin/konan/library/impl/KonanLibraryLayoutForWriter;", "base", "bitcode", "metadata", "ir", "(Ljava/lang/String;Lorg/jetbrains/kotlin/library/KotlinLibraryVersioning;Ljava/util/List;Lorg/jetbrains/kotlin/library/impl/BuiltInsPlatform;ZLjava/lang/String;Lorg/jetbrains/kotlin/konan/library/impl/KonanLibraryLayoutForWriter;Lorg/jetbrains/kotlin/library/BaseWriter;Lorg/jetbrains/kotlin/konan/library/BitcodeWriter;Lorg/jetbrains/kotlin/library/MetadataWriter;Lorg/jetbrains/kotlin/library/IrWriter;)V", "getLayout", "()Lorg/jetbrains/kotlin/konan/library/impl/KonanLibraryLayoutForWriter;", "getVersions", "()Lorg/jetbrains/kotlin/library/KotlinLibraryVersioning;", "addIncludedBinary", "", "library", "addIr", "Lorg/jetbrains/kotlin/library/SerializedIrModule;", "addLinkDependencies", "libraries", "Lorg/jetbrains/kotlin/library/KotlinLibrary;", "addManifestAddend", "properties", "Ljava/util/Properties;", "Lorg/jetbrains/kotlin/konan/properties/Properties;", "addMetadata", "Lorg/jetbrains/kotlin/library/SerializedMetadata;", "addNativeBitcode", "commit", "kotlin-native-utils"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public final class KonanLibraryWriterImpl implements BaseWriter, BitcodeWriter, MetadataWriter, IrWriter, KonanLibraryWriter {
    private final /* synthetic */ BaseWriter $$delegate_0;
    private final /* synthetic */ BitcodeWriter $$delegate_1;
    private final /* synthetic */ MetadataWriter $$delegate_2;
    private final /* synthetic */ IrWriter $$delegate_3;

    @NotNull
    private final KonanLibraryLayoutForWriter layout;

    public KonanLibraryWriterImpl(@NotNull String moduleName, @NotNull KotlinLibraryVersioning versions, @NotNull List<String> nativeTargets, @NotNull BuiltInsPlatform builtInsPlatform, boolean z11, @Nullable String str, @NotNull KonanLibraryLayoutForWriter layout, @NotNull BaseWriter base, @NotNull BitcodeWriter bitcode, @NotNull MetadataWriter metadata, @NotNull IrWriter ir2) {
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(versions, "versions");
        Intrinsics.checkNotNullParameter(nativeTargets, "nativeTargets");
        Intrinsics.checkNotNullParameter(builtInsPlatform, "builtInsPlatform");
        Intrinsics.checkNotNullParameter(layout, "layout");
        Intrinsics.checkNotNullParameter(base, "base");
        Intrinsics.checkNotNullParameter(bitcode, "bitcode");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        Intrinsics.checkNotNullParameter(ir2, "ir");
        this.layout = layout;
        this.$$delegate_0 = base;
        this.$$delegate_1 = bitcode;
        this.$$delegate_2 = metadata;
        this.$$delegate_3 = ir2;
    }

    @Override // org.jetbrains.kotlin.konan.library.TargetedWriter
    public void addIncludedBinary(@NotNull String library) {
        Intrinsics.checkNotNullParameter(library, "library");
        this.$$delegate_1.addIncludedBinary(library);
    }

    public void addIr(@NotNull SerializedIrModule ir2) {
        Intrinsics.checkNotNullParameter(ir2, "ir");
        this.$$delegate_3.addIr(ir2);
    }

    public void addLinkDependencies(@NotNull List<? extends KotlinLibrary> libraries) {
        Intrinsics.checkNotNullParameter(libraries, "libraries");
        this.$$delegate_0.addLinkDependencies(libraries);
    }

    public void addManifestAddend(@NotNull Properties properties) {
        Intrinsics.checkNotNullParameter(properties, "properties");
        this.$$delegate_0.addManifestAddend(properties);
    }

    public void addMetadata(@NotNull SerializedMetadata metadata) {
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        this.$$delegate_2.addMetadata(metadata);
    }

    @Override // org.jetbrains.kotlin.konan.library.BitcodeWriter
    public void addNativeBitcode(@NotNull String library) {
        Intrinsics.checkNotNullParameter(library, "library");
        this.$$delegate_1.addNativeBitcode(library);
    }

    public void commit() {
        this.$$delegate_0.commit();
    }

    @NotNull
    public final KonanLibraryLayoutForWriter getLayout() {
        return this.layout;
    }

    @NotNull
    public KotlinLibraryVersioning getVersions() {
        return this.$$delegate_0.getVersions();
    }

    public /* synthetic */ KonanLibraryWriterImpl(String str, KotlinLibraryVersioning kotlinLibraryVersioning, List list, BuiltInsPlatform builtInsPlatform, boolean z11, String str2, KonanLibraryLayoutForWriter konanLibraryLayoutForWriter, BaseWriter baseWriter, BitcodeWriter bitcodeWriter, MetadataWriter metadataWriter, IrWriter irWriter, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        BaseWriter baseWriter2;
        boolean z12 = (i11 & 16) != 0 ? false : z11;
        String str3 = (i11 & 32) != 0 ? null : str2;
        if ((i11 & 128) != 0) {
            String str4 = str3;
            boolean z13 = z12;
            BaseWriterImpl baseWriterImpl = new BaseWriterImpl(konanLibraryLayoutForWriter, str, kotlinLibraryVersioning, builtInsPlatform, list, z13, str4);
            z12 = z13;
            str3 = str4;
            baseWriter2 = (BaseWriter) baseWriterImpl;
        } else {
            baseWriter2 = baseWriter;
        }
        this(str, kotlinLibraryVersioning, list, builtInsPlatform, z12, str3, konanLibraryLayoutForWriter, baseWriter2, (i11 & 256) != 0 ? new BitcodeWriterImpl(konanLibraryLayoutForWriter) : bitcodeWriter, (i11 & 512) != 0 ? (MetadataWriter) new MetadataWriterImpl(konanLibraryLayoutForWriter) : metadataWriter, (i11 & 1024) != 0 ? (IrWriter) new IrMonoliticWriterImpl(konanLibraryLayoutForWriter) : irWriter);
    }
}
