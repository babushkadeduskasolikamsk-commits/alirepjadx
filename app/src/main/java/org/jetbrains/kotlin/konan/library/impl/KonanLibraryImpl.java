package org.jetbrains.kotlin.konan.library.impl;

import java.util.List;
import java.util.Properties;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.android.agoo.common.AgooConstants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.kotlin.konan.file.File;
import org.jetbrains.kotlin.konan.library.BitcodeLibrary;
import org.jetbrains.kotlin.konan.library.KonanLibrary;
import org.jetbrains.kotlin.konan.library.KonanLibraryKt;
import org.jetbrains.kotlin.konan.properties.PropertiesKt;
import org.jetbrains.kotlin.library.BaseKotlinLibrary;
import org.jetbrains.kotlin.library.IrLibrary;
import org.jetbrains.kotlin.library.KotlinLibraryVersioning;
import org.jetbrains.kotlin.library.MetadataLibrary;
import org.jetbrains.kotlin.library.impl.IrLibraryImpl;
import org.jetbrains.kotlin.library.impl.MetadataLibraryImpl;

@Metadata(m57990d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\"\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B%\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eJ\u0011\u00105\u001a\u00020,2\u0006\u00106\u001a\u000207H\u0096\u0001J\u0019\u00108\u001a\u00020,2\u0006\u00109\u001a\u0002072\u0006\u00106\u001a\u000207H\u0096\u0001J\u001b\u0010:\u001a\u0004\u0018\u00010,2\u0006\u00109\u001a\u0002072\u0006\u00106\u001a\u000207H\u0096\u0001J\u0011\u0010;\u001a\u00020,2\u0006\u00106\u001a\u000207H\u0096\u0001J\u0011\u0010<\u001a\u00020,2\u0006\u00109\u001a\u000207H\u0096\u0001J\t\u0010=\u001a\u000207H\u0096\u0001J\u0019\u0010>\u001a\u00020,2\u0006\u00109\u001a\u0002072\u0006\u00106\u001a\u000207H\u0096\u0001J\u0019\u0010?\u001a\u00020,2\u0006\u0010@\u001a\u00020\u00112\u0006\u0010A\u001a\u00020\u0011H\u0096\u0001J\u0017\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00110C2\u0006\u0010@\u001a\u00020\u0011H\u0096\u0001J\u0019\u0010D\u001a\u00020,2\u0006\u00109\u001a\u0002072\u0006\u00106\u001a\u000207H\u0096\u0001J\u0011\u0010E\u001a\u00020,2\u0006\u00106\u001a\u000207H\u0096\u0001J\u0019\u0010F\u001a\u00020,2\u0006\u00109\u001a\u0002072\u0006\u00106\u001a\u000207H\u0096\u0001J\u0011\u0010G\u001a\u00020,2\u0006\u00106\u001a\u000207H\u0096\u0001J\u0019\u0010H\u001a\u00020,2\u0006\u00109\u001a\u0002072\u0006\u00106\u001a\u000207H\u0096\u0001J\u0011\u0010I\u001a\u00020,2\u0006\u00106\u001a\u000207H\u0096\u0001R\u0018\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0013R\u0012\u0010\u0016\u001a\u00020\u0017X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0013R\u0012\u0010\u001c\u001a\u00020\u0017X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0019R\u0012\u0010\u001d\u001a\u00020\u001eX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0012\u0010!\u001a\u00020\u0011X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010\u0013R\u0016\u0010&\u001a\u00060'j\u0002`(X\u0096\u0005¢\u0006\u0006\u001a\u0004\b)\u0010*R\u0012\u0010+\u001a\u00020,X\u0096\u0005¢\u0006\u0006\u001a\u0004\b-\u0010.R\u0018\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0096\u0005¢\u0006\u0006\u001a\u0004\b0\u0010\u0013R\u0012\u00101\u001a\u000202X\u0096\u0005¢\u0006\u0006\u001a\u0004\b3\u00104¨\u0006J"}, m57991d2 = {"Lorg/jetbrains/kotlin/konan/library/impl/KonanLibraryImpl;", "Lorg/jetbrains/kotlin/konan/library/KonanLibrary;", "Lorg/jetbrains/kotlin/library/BaseKotlinLibrary;", "Lorg/jetbrains/kotlin/library/MetadataLibrary;", "Lorg/jetbrains/kotlin/library/IrLibrary;", "Lorg/jetbrains/kotlin/konan/library/BitcodeLibrary;", "targeted", "Lorg/jetbrains/kotlin/konan/library/impl/TargetedLibraryImpl;", "metadata", "Lorg/jetbrains/kotlin/library/impl/MetadataLibraryImpl;", "ir", "Lorg/jetbrains/kotlin/library/impl/IrLibraryImpl;", "bitcode", "Lorg/jetbrains/kotlin/konan/library/impl/BitcodeLibraryImpl;", "(Lorg/jetbrains/kotlin/konan/library/impl/TargetedLibraryImpl;Lorg/jetbrains/kotlin/library/impl/MetadataLibraryImpl;Lorg/jetbrains/kotlin/library/impl/IrLibraryImpl;Lorg/jetbrains/kotlin/konan/library/impl/BitcodeLibraryImpl;)V", "bitcodePaths", "", "", "getBitcodePaths", "()Ljava/util/List;", "componentList", "getComponentList", "hasIr", "", "getHasIr", "()Z", "includedPaths", "getIncludedPaths", "isDefault", "libraryFile", "Lorg/jetbrains/kotlin/konan/file/File;", "getLibraryFile", "()Lorg/jetbrains/kotlin/konan/file/File;", "libraryName", "getLibraryName", "()Ljava/lang/String;", KonanLibraryKt.KLIB_PROPERTY_LINKED_OPTS, "getLinkerOpts", "manifestProperties", "Ljava/util/Properties;", "Lorg/jetbrains/kotlin/konan/properties/Properties;", "getManifestProperties", "()Ljava/util/Properties;", "moduleHeaderData", "", "getModuleHeaderData", "()[B", "targetList", "getTargetList", "versions", "Lorg/jetbrains/kotlin/library/KotlinLibraryVersioning;", "getVersions", "()Lorg/jetbrains/kotlin/library/KotlinLibraryVersioning;", "bodies", "fileIndex", "", AgooConstants.MESSAGE_BODY, "index", "debugInfo", "declarations", "file", "fileCount", "irDeclaration", "packageMetadata", "fqName", "partName", "packageMetadataParts", "", "signature", "signatures", "string", "strings", "type", "types", "kotlin-native-utils"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public final class KonanLibraryImpl implements KonanLibrary, BaseKotlinLibrary, MetadataLibrary, IrLibrary, BitcodeLibrary {
    private final /* synthetic */ TargetedLibraryImpl $$delegate_0;
    private final /* synthetic */ MetadataLibraryImpl $$delegate_1;
    private final /* synthetic */ IrLibraryImpl $$delegate_2;
    private final /* synthetic */ BitcodeLibraryImpl $$delegate_3;

    public KonanLibraryImpl(@NotNull TargetedLibraryImpl targeted, @NotNull MetadataLibraryImpl metadata, @NotNull IrLibraryImpl ir2, @NotNull BitcodeLibraryImpl bitcode) {
        Intrinsics.checkNotNullParameter(targeted, "targeted");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        Intrinsics.checkNotNullParameter(ir2, "ir");
        Intrinsics.checkNotNullParameter(bitcode, "bitcode");
        this.$$delegate_0 = targeted;
        this.$$delegate_1 = metadata;
        this.$$delegate_2 = ir2;
        this.$$delegate_3 = bitcode;
    }

    @NotNull
    public byte[] bodies(int fileIndex) {
        return this.$$delegate_2.bodies(fileIndex);
    }

    @NotNull
    public byte[] body(int index, int fileIndex) {
        return this.$$delegate_2.body(index, fileIndex);
    }

    @Nullable
    public byte[] debugInfo(int index, int fileIndex) {
        return this.$$delegate_2.debugInfo(index, fileIndex);
    }

    @NotNull
    public byte[] declarations(int fileIndex) {
        return this.$$delegate_2.declarations(fileIndex);
    }

    @NotNull
    public byte[] file(int index) {
        return this.$$delegate_2.file(index);
    }

    public int fileCount() {
        return this.$$delegate_2.fileCount();
    }

    @Override // org.jetbrains.kotlin.konan.library.BitcodeLibrary
    @NotNull
    public List<String> getBitcodePaths() {
        return this.$$delegate_3.getBitcodePaths();
    }

    @NotNull
    public List<String> getComponentList() {
        return this.$$delegate_0.getComponentList();
    }

    public boolean getHasIr() {
        return this.$$delegate_2.getHasIr();
    }

    @Override // org.jetbrains.kotlin.konan.library.TargetedLibrary
    @NotNull
    public List<String> getIncludedPaths() {
        return this.$$delegate_3.getIncludedPaths();
    }

    @NotNull
    public File getLibraryFile() {
        return this.$$delegate_0.getLibraryFile();
    }

    @NotNull
    public String getLibraryName() {
        return this.$$delegate_0.getLibraryName();
    }

    @Override // org.jetbrains.kotlin.konan.library.KonanLibrary
    @NotNull
    public List<String> getLinkerOpts() {
        return PropertiesKt.propertyList$default(getManifestProperties(), KonanLibraryKt.KLIB_PROPERTY_LINKED_OPTS, null, true, 2, null);
    }

    @NotNull
    public Properties getManifestProperties() {
        return this.$$delegate_0.getManifestProperties();
    }

    @NotNull
    public byte[] getModuleHeaderData() {
        return this.$$delegate_1.getModuleHeaderData();
    }

    @Override // org.jetbrains.kotlin.konan.library.TargetedLibrary
    @NotNull
    public List<String> getTargetList() {
        return this.$$delegate_3.getTargetList();
    }

    @NotNull
    public KotlinLibraryVersioning getVersions() {
        return this.$$delegate_0.getVersions();
    }

    @NotNull
    public byte[] irDeclaration(int index, int fileIndex) {
        return this.$$delegate_2.irDeclaration(index, fileIndex);
    }

    public boolean isDefault() {
        return this.$$delegate_0.isDefault();
    }

    @NotNull
    public byte[] packageMetadata(@NotNull String fqName, @NotNull String partName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(partName, "partName");
        return this.$$delegate_1.packageMetadata(fqName, partName);
    }

    @NotNull
    public Set<String> packageMetadataParts(@NotNull String fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        return this.$$delegate_1.packageMetadataParts(fqName);
    }

    @NotNull
    public byte[] signature(int index, int fileIndex) {
        return this.$$delegate_2.signature(index, fileIndex);
    }

    @NotNull
    public byte[] signatures(int fileIndex) {
        return this.$$delegate_2.signatures(fileIndex);
    }

    @NotNull
    public byte[] string(int index, int fileIndex) {
        return this.$$delegate_2.string(index, fileIndex);
    }

    @NotNull
    public byte[] strings(int fileIndex) {
        return this.$$delegate_2.strings(fileIndex);
    }

    @NotNull
    public byte[] type(int index, int fileIndex) {
        return this.$$delegate_2.type(index, fileIndex);
    }

    @NotNull
    public byte[] types(int fileIndex) {
        return this.$$delegate_2.types(fileIndex);
    }
}
