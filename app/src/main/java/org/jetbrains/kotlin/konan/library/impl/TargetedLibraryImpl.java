package org.jetbrains.kotlin.konan.library.impl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Properties;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.kotlin.konan.file.File;
import org.jetbrains.kotlin.konan.library.TargetedKotlinLibraryLayout;
import org.jetbrains.kotlin.konan.library.TargetedLibrary;
import org.jetbrains.kotlin.konan.target.KonanTarget;
import org.jetbrains.kotlin.konan.util.SubstitutionKt;
import org.jetbrains.kotlin.library.BaseKotlinLibrary;
import org.jetbrains.kotlin.library.KotlinLibraryKt;
import org.jetbrains.kotlin.library.KotlinLibraryVersioning;

@Metadata(m57990d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0002\u0010\u0007R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0002X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\fR\u0012\u0010\u000f\u001a\u00020\u0010X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0011R\u0012\u0010\u0012\u001a\u00020\u0013X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0012\u0010\u0016\u001a\u00020\nX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u001f\u0010\u0019\u001a\u00060\u001aj\u0002`\u001b8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010 \u001a\u0004\u0018\u00010!8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\n0\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010\fR\u0012\u0010&\u001a\u00020'X\u0096\u0005¢\u0006\u0006\u001a\u0004\b(\u0010)¨\u0006*"}, m57991d2 = {"Lorg/jetbrains/kotlin/konan/library/impl/TargetedLibraryImpl;", "Lorg/jetbrains/kotlin/konan/library/TargetedLibrary;", "Lorg/jetbrains/kotlin/library/BaseKotlinLibrary;", "access", "Lorg/jetbrains/kotlin/konan/library/impl/TargetedLibraryAccess;", "Lorg/jetbrains/kotlin/konan/library/TargetedKotlinLibraryLayout;", "base", "(Lorg/jetbrains/kotlin/konan/library/impl/TargetedLibraryAccess;Lorg/jetbrains/kotlin/library/BaseKotlinLibrary;)V", "componentList", "", "", "getComponentList", "()Ljava/util/List;", "includedPaths", "getIncludedPaths", "isDefault", "", "()Z", "libraryFile", "Lorg/jetbrains/kotlin/konan/file/File;", "getLibraryFile", "()Lorg/jetbrains/kotlin/konan/file/File;", "libraryName", "getLibraryName", "()Ljava/lang/String;", "manifestProperties", "Ljava/util/Properties;", "Lorg/jetbrains/kotlin/konan/properties/Properties;", "getManifestProperties", "()Ljava/util/Properties;", "manifestProperties$delegate", "Lkotlin/Lazy;", "target", "Lorg/jetbrains/kotlin/konan/target/KonanTarget;", "getTarget", "()Lorg/jetbrains/kotlin/konan/target/KonanTarget;", "targetList", "getTargetList", "versions", "Lorg/jetbrains/kotlin/library/KotlinLibraryVersioning;", "getVersions", "()Lorg/jetbrains/kotlin/library/KotlinLibraryVersioning;", "kotlin-native-utils"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nKonanLibraryImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KonanLibraryImpl.kt\norg/jetbrains/kotlin/konan/library/impl/TargetedLibraryImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,117:1\n1#2:118\n*E\n"})
/* loaded from: classes6.dex */
public class TargetedLibraryImpl implements TargetedLibrary, BaseKotlinLibrary {

    @NotNull
    private final TargetedLibraryAccess<TargetedKotlinLibraryLayout> access;

    @NotNull
    private final BaseKotlinLibrary base;

    /* renamed from: manifestProperties$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy manifestProperties;

    public TargetedLibraryImpl(@NotNull TargetedLibraryAccess<TargetedKotlinLibraryLayout> access, @NotNull BaseKotlinLibrary base) {
        Intrinsics.checkNotNullParameter(access, "access");
        Intrinsics.checkNotNullParameter(base, "base");
        this.access = access;
        this.base = base;
        this.manifestProperties = LazyKt.lazy(new Function0<Properties>() { // from class: org.jetbrains.kotlin.konan.library.impl.TargetedLibraryImpl$manifestProperties$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Properties invoke() {
                Properties manifestProperties = this.this$0.base.getManifestProperties();
                KonanTarget target = this.this$0.getTarget();
                if (target != null) {
                    SubstitutionKt.substitute(manifestProperties, SubstitutionKt.defaultTargetSubstitutions(target));
                }
                return manifestProperties;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final KonanTarget getTarget() {
        return this.access.getTarget();
    }

    @NotNull
    public List<String> getComponentList() {
        return this.base.getComponentList();
    }

    @Override // org.jetbrains.kotlin.konan.library.TargetedLibrary
    @NotNull
    public List<String> getIncludedPaths() {
        return (List) this.access.realFiles(new Function1<TargetedKotlinLibraryLayout, List<? extends String>>() { // from class: org.jetbrains.kotlin.konan.library.impl.TargetedLibraryImpl$includedPaths$1
            @Override // kotlin.jvm.functions.Function1
            public final List<String> invoke(TargetedKotlinLibraryLayout it) {
                Intrinsics.checkNotNullParameter(it, "it");
                List<File> listFilesOrEmpty = it.getIncludedDir().getListFilesOrEmpty();
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listFilesOrEmpty, 10));
                Iterator<T> it2 = listFilesOrEmpty.iterator();
                while (it2.hasNext()) {
                    arrayList.add(((File) it2.next()).getAbsolutePath());
                }
                return arrayList;
            }
        });
    }

    @NotNull
    public File getLibraryFile() {
        return this.base.getLibraryFile();
    }

    @NotNull
    public String getLibraryName() {
        return this.base.getLibraryName();
    }

    @NotNull
    public Properties getManifestProperties() {
        return (Properties) this.manifestProperties.getValue();
    }

    @Override // org.jetbrains.kotlin.konan.library.TargetedLibrary
    @NotNull
    public List<String> getTargetList() {
        TargetedLibraryImpl targetedLibraryImpl = this;
        List<String> commonizerNativeTargets = KotlinLibraryKt.getCommonizerNativeTargets(targetedLibraryImpl);
        if (commonizerNativeTargets != null) {
            if (commonizerNativeTargets.isEmpty()) {
                commonizerNativeTargets = null;
            }
            if (commonizerNativeTargets != null) {
                return commonizerNativeTargets;
            }
        }
        List<String> nativeTargets = KotlinLibraryKt.getNativeTargets(targetedLibraryImpl);
        if (nativeTargets.isEmpty()) {
            nativeTargets = null;
        }
        if (nativeTargets != null) {
            return nativeTargets;
        }
        KonanTarget target = this.access.getTarget();
        return CollectionsKt.listOfNotNull(target != null ? target.getVisibleName() : null);
    }

    @NotNull
    public KotlinLibraryVersioning getVersions() {
        return this.base.getVersions();
    }

    public boolean isDefault() {
        return this.base.isDefault();
    }
}
