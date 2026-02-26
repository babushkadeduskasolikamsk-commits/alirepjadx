package vc0;

import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.kotlin.buildtools.api.SourcesChanges;
import org.jetbrains.kotlin.buildtools.api.jvm.IncrementalCompilationApproachParameters;
import org.jetbrains.kotlin.buildtools.api.jvm.IncrementalJvmCompilationConfiguration;
import org.jetbrains.kotlin.buildtools.api.jvm.JvmCompilationConfiguration;

/* renamed from: vc0.c */
/* loaded from: classes6.dex */
public abstract /* synthetic */ class AbstractC22487c {
    /* renamed from: a */
    public static void m71771a(JvmCompilationConfiguration jvmCompilationConfiguration, File workingDirectory, SourcesChanges sourcesChanges, IncrementalCompilationApproachParameters approachParameters, IncrementalJvmCompilationConfiguration options) {
        Intrinsics.checkNotNullParameter(workingDirectory, "workingDirectory");
        Intrinsics.checkNotNullParameter(sourcesChanges, "sourcesChanges");
        Intrinsics.checkNotNullParameter(approachParameters, "approachParameters");
        Intrinsics.checkNotNullParameter(options, "options");
        throw new IllegalStateException("This version of the Build Tools API does not support incremental compilation");
    }
}
