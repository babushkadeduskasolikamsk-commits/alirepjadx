package ke0;

import com.fusion.AbstractC8798m;
import com.fusion.identifiers.C8783b;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import p796yx.AbstractC23266b;
import py.C20302a;
import ru.aliexpress.mixer.fusion.identifiers.MoleculeUseType;

/* renamed from: ke0.a */
/* loaded from: classes3.dex */
public abstract class AbstractC17756a {

    /* renamed from: ke0.a$a */
    /* loaded from: classes6.dex */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ EnumEntries f52642a = EnumEntriesKt.enumEntries(MoleculeUseType.values());
    }

    /* renamed from: ke0.a$b */
    /* loaded from: classes6.dex */
    public /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f52643a;

        static {
            int[] iArr = new int[MoleculeUseType.values().length];
            try {
                iArr[MoleculeUseType.Standalone.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MoleculeUseType.Inline.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MoleculeUseType.Template.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f52643a = iArr;
        }
    }

    /* renamed from: a */
    public static final boolean m57783a(C20302a c20302a) {
        Intrinsics.checkNotNullParameter(c20302a, "<this>");
        return AbstractC23266b.m73634b(C8783b.f27183a.m32990a(), MoleculeUseType.TARGET_FUSION) && AbstractC8798m.m33053b(c20302a.m64991g(), MoleculeUseType.TARGET_FUSION);
    }

    /* renamed from: b */
    public static final boolean m57784b(C20302a c20302a) {
        Intrinsics.checkNotNullParameter(c20302a, "<this>");
        if (!AbstractC23266b.m73634b(C8783b.f27183a.m32990a(), MoleculeUseType.TARGET_FUSION) || AbstractC8798m.m33052a(c20302a.m64991g(), MoleculeUseType.TARGET_FUSION)) {
            return true;
        }
        int i11 = b.f52643a[m57785c(c20302a).ordinal()];
        if (i11 == 1 || i11 == 2) {
            return true;
        }
        if (i11 == 3) {
            return false;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: c */
    public static final MoleculeUseType m57785c(C20302a c20302a) {
        Object next;
        Intrinsics.checkNotNullParameter(c20302a, "<this>");
        Iterator<E> it = a.f52642a.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((MoleculeUseType) next).getType(), c20302a.m64987c().get(MoleculeUseType.HEADER))) {
                break;
            }
        }
        MoleculeUseType moleculeUseType = (MoleculeUseType) next;
        return moleculeUseType == null ? MoleculeUseType.Standalone : moleculeUseType;
    }

    /* renamed from: d */
    public static final boolean m57786d(C20302a c20302a) {
        Intrinsics.checkNotNullParameter(c20302a, "<this>");
        if (!AbstractC23266b.m73634b(C8783b.f27183a.m32990a(), MoleculeUseType.TARGET_FUSION) || AbstractC8798m.m33052a(c20302a.m64991g(), MoleculeUseType.TARGET_FUSION)) {
            return true;
        }
        int i11 = b.f52643a[m57785c(c20302a).ordinal()];
        if (i11 == 1 || i11 == 2) {
            return false;
        }
        if (i11 == 3) {
            return true;
        }
        throw new NoWhenBranchMatchedException();
    }
}
