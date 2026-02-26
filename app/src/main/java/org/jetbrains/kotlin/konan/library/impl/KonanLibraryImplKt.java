package org.jetbrains.kotlin.konan.library.impl;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.kotlin.konan.file.File;
import org.jetbrains.kotlin.konan.file.FileKt;
import org.jetbrains.kotlin.konan.file.ZipFileSystemAccessor;
import org.jetbrains.kotlin.konan.library.KonanLibrary;
import org.jetbrains.kotlin.konan.target.KonanTarget;
import org.jetbrains.kotlin.library.impl.BaseKotlinLibraryImpl;
import org.jetbrains.kotlin.library.impl.BaseLibraryAccess;
import org.jetbrains.kotlin.library.impl.IrLibraryAccess;
import org.jetbrains.kotlin.library.impl.IrMonoliticLibraryImpl;
import org.jetbrains.kotlin.library.impl.MetadataLibraryAccess;
import org.jetbrains.kotlin.library.impl.MetadataLibraryImpl;

@Metadata(m57990d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u001a,\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t\u001a*\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u000b2\u0006\u0010\f\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t¨\u0006\r"}, m57991d2 = {"createKonanLibrary", "Lorg/jetbrains/kotlin/konan/library/KonanLibrary;", "libraryFilePossiblyDenormalized", "Lorg/jetbrains/kotlin/konan/file/File;", "component", "", "target", "Lorg/jetbrains/kotlin/konan/target/KonanTarget;", "isDefault", "", "createKonanLibraryComponents", "", "libraryFile", "kotlin-native-utils"}, m57992k = 2, m57993mv = {1, 5, 1}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nKonanLibraryImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KonanLibraryImpl.kt\norg/jetbrains/kotlin/konan/library/impl/KonanLibraryImplKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,117:1\n1563#2:118\n1634#2,3:119\n*S KotlinDebug\n*F\n+ 1 KonanLibraryImpl.kt\norg/jetbrains/kotlin/konan/library/impl/KonanLibraryImplKt\n*L\n113#1:118\n113#1:119,3\n*E\n"})
/* loaded from: classes6.dex */
public final class KonanLibraryImplKt {
    @NotNull
    public static final KonanLibrary createKonanLibrary(@NotNull File libraryFilePossiblyDenormalized, @NotNull String component, @Nullable KonanTarget konanTarget, boolean z11) {
        Intrinsics.checkNotNullParameter(libraryFilePossiblyDenormalized, "libraryFilePossiblyDenormalized");
        Intrinsics.checkNotNullParameter(component, "component");
        Path pathNormalize = Paths.get(libraryFilePossiblyDenormalized.getAbsolutePath(), new String[0]).normalize();
        Intrinsics.checkNotNullExpressionValue(pathNormalize, "get(libraryFilePossiblyD…absolutePath).normalize()");
        File File = FileKt.File(pathNormalize);
        BaseLibraryAccess baseLibraryAccess = new BaseLibraryAccess(File, component, (ZipFileSystemAccessor) null, 4, (DefaultConstructorMarker) null);
        TargetedLibraryAccess targetedLibraryAccess = new TargetedLibraryAccess(File, component, konanTarget);
        MetadataLibraryAccess metadataLibraryAccess = new MetadataLibraryAccess(File, component, (ZipFileSystemAccessor) null, 4, (DefaultConstructorMarker) null);
        IrLibraryAccess irLibraryAccess = new IrLibraryAccess(File, component, (ZipFileSystemAccessor) null, 4, (DefaultConstructorMarker) null);
        BitcodeLibraryAccess bitcodeLibraryAccess = new BitcodeLibraryAccess(File, component, konanTarget);
        TargetedLibraryImpl targetedLibraryImpl = new TargetedLibraryImpl(targetedLibraryAccess, new BaseKotlinLibraryImpl(baseLibraryAccess, z11));
        return new KonanLibraryImpl(targetedLibraryImpl, new MetadataLibraryImpl(metadataLibraryAccess), new IrMonoliticLibraryImpl(irLibraryAccess), new BitcodeLibraryImpl(bitcodeLibraryAccess, targetedLibraryImpl));
    }

    public static /* synthetic */ KonanLibrary createKonanLibrary$default(File file, String str, KonanTarget konanTarget, boolean z11, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            konanTarget = null;
        }
        if ((i11 & 8) != 0) {
            z11 = false;
        }
        return createKonanLibrary(file, str, konanTarget, z11);
    }

    @NotNull
    public static final List<KonanLibrary> createKonanLibraryComponents(@NotNull File libraryFile, @Nullable KonanTarget konanTarget, boolean z11) {
        Intrinsics.checkNotNullParameter(libraryFile, "libraryFile");
        List componentList = new BaseKotlinLibraryImpl(new BaseLibraryAccess(libraryFile, (String) null, (ZipFileSystemAccessor) null, 4, (DefaultConstructorMarker) null), z11).getComponentList();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(componentList, 10));
        Iterator it = componentList.iterator();
        while (it.hasNext()) {
            arrayList.add(createKonanLibrary(libraryFile, (String) it.next(), konanTarget, z11));
        }
        return arrayList;
    }

    public static /* synthetic */ List createKonanLibraryComponents$default(File file, KonanTarget konanTarget, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            konanTarget = null;
        }
        if ((i11 & 4) != 0) {
            z11 = true;
        }
        return createKonanLibraryComponents(file, konanTarget, z11);
    }
}
