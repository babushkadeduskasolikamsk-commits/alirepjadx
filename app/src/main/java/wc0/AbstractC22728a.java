package wc0;

import org.jetbrains.kotlin.konan.file.File;
import org.jetbrains.kotlin.konan.library.BitcodeKotlinLibraryLayout;

/* renamed from: wc0.a */
/* loaded from: classes6.dex */
public abstract /* synthetic */ class AbstractC22728a {
    /* renamed from: a */
    public static File m72344a(BitcodeKotlinLibraryLayout bitcodeKotlinLibraryLayout) {
        return new File(bitcodeKotlinLibraryLayout.getTargetDir(), "kotlin");
    }

    /* renamed from: b */
    public static File m72345b(BitcodeKotlinLibraryLayout bitcodeKotlinLibraryLayout) {
        return new File(bitcodeKotlinLibraryLayout.getKotlinDir(), "program.kt.bc");
    }

    /* renamed from: c */
    public static String m72346c(BitcodeKotlinLibraryLayout bitcodeKotlinLibraryLayout) {
        return bitcodeKotlinLibraryLayout.getMainBitcodeFile().getPath();
    }

    /* renamed from: d */
    public static File m72347d(BitcodeKotlinLibraryLayout bitcodeKotlinLibraryLayout) {
        return new File(bitcodeKotlinLibraryLayout.getTargetDir(), "native");
    }
}
