package org.jetbrains.kotlin.konan.target;

/* renamed from: org.jetbrains.kotlin.konan.target.d */
/* loaded from: classes6.dex */
public abstract /* synthetic */ class AbstractC19935d {
    /* renamed from: a */
    public static String m64159a(ConfigurablesWithEmulator configurablesWithEmulator) {
        return configurablesWithEmulator.absolute(configurablesWithEmulator.getEmulatorExecutable());
    }

    /* renamed from: b */
    public static String m64160b(ConfigurablesWithEmulator configurablesWithEmulator) {
        return configurablesWithEmulator.hostTargetString("emulatorDependency");
    }

    /* renamed from: c */
    public static String m64161c(ConfigurablesWithEmulator configurablesWithEmulator) {
        return configurablesWithEmulator.hostTargetString("emulatorExecutable");
    }
}
