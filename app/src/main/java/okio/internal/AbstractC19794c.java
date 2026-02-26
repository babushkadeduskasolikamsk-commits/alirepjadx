package okio.internal;

import java.io.EOFException;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import okio.C19778c0;
import okio.C19781e;

/* renamed from: okio.internal.c */
/* loaded from: classes3.dex */
public abstract class AbstractC19794c {

    /* renamed from: a */
    public static final ByteString f58486a;

    /* renamed from: b */
    public static final ByteString f58487b;

    /* renamed from: c */
    public static final ByteString f58488c;

    /* renamed from: d */
    public static final ByteString f58489d;

    /* renamed from: e */
    public static final ByteString f58490e;

    static {
        ByteString.Companion companion = ByteString.INSTANCE;
        f58486a = companion.m63698d("/");
        f58487b = companion.m63698d("\\");
        f58488c = companion.m63698d("/\\");
        f58489d = companion.m63698d(".");
        f58490e = companion.m63698d("..");
    }

    /* renamed from: j */
    public static final C19778c0 m63933j(C19778c0 c19778c0, C19778c0 child, boolean z11) {
        Intrinsics.checkNotNullParameter(c19778c0, "<this>");
        Intrinsics.checkNotNullParameter(child, "child");
        if (child.isAbsolute() || child.m63768r() != null) {
            return child;
        }
        ByteString byteStringM63936m = m63936m(c19778c0);
        if (byteStringM63936m == null && (byteStringM63936m = m63936m(child)) == null) {
            byteStringM63936m = m63942s(C19778c0.f58429c);
        }
        C19781e c19781e = new C19781e();
        c19781e.mo63792M1(c19778c0.m63756b());
        if (c19781e.size() > 0) {
            c19781e.mo63792M1(byteStringM63936m);
        }
        c19781e.mo63792M1(child.m63756b());
        return m63940q(c19781e, z11);
    }

    /* renamed from: k */
    public static final C19778c0 m63934k(String str, boolean z11) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return m63940q(new C19781e().mo63816f0(str), z11);
    }

    /* renamed from: l */
    public static final int m63935l(C19778c0 c19778c0) {
        int iLastIndexOf$default = ByteString.lastIndexOf$default(c19778c0.m63756b(), f58486a, 0, 2, (Object) null);
        return iLastIndexOf$default != -1 ? iLastIndexOf$default : ByteString.lastIndexOf$default(c19778c0.m63756b(), f58487b, 0, 2, (Object) null);
    }

    /* renamed from: m */
    public static final ByteString m63936m(C19778c0 c19778c0) {
        ByteString byteStringM63756b = c19778c0.m63756b();
        ByteString byteString = f58486a;
        if (ByteString.indexOf$default(byteStringM63756b, byteString, 0, 2, (Object) null) != -1) {
            return byteString;
        }
        ByteString byteStringM63756b2 = c19778c0.m63756b();
        ByteString byteString2 = f58487b;
        if (ByteString.indexOf$default(byteStringM63756b2, byteString2, 0, 2, (Object) null) != -1) {
            return byteString2;
        }
        return null;
    }

    /* renamed from: n */
    public static final boolean m63937n(C19778c0 c19778c0) {
        return c19778c0.m63756b().endsWith(f58490e) && (c19778c0.m63756b().size() == 2 || c19778c0.m63756b().rangeEquals(c19778c0.m63756b().size() + (-3), f58486a, 0, 1) || c19778c0.m63756b().rangeEquals(c19778c0.m63756b().size() + (-3), f58487b, 0, 1));
    }

    /* renamed from: o */
    public static final int m63938o(C19778c0 c19778c0) {
        if (c19778c0.m63756b().size() == 0) {
            return -1;
        }
        if (c19778c0.m63756b().getByte(0) == 47) {
            return 1;
        }
        if (c19778c0.m63756b().getByte(0) == 92) {
            if (c19778c0.m63756b().size() <= 2 || c19778c0.m63756b().getByte(1) != 92) {
                return 1;
            }
            int iIndexOf = c19778c0.m63756b().indexOf(f58487b, 2);
            return iIndexOf == -1 ? c19778c0.m63756b().size() : iIndexOf;
        }
        if (c19778c0.m63756b().size() > 2 && c19778c0.m63756b().getByte(1) == 58 && c19778c0.m63756b().getByte(2) == 92) {
            char c11 = (char) c19778c0.m63756b().getByte(0);
            if ('a' <= c11 && c11 < '{') {
                return 3;
            }
            if ('A' <= c11 && c11 < '[') {
                return 3;
            }
        }
        return -1;
    }

    /* renamed from: p */
    public static final boolean m63939p(C19781e c19781e, ByteString byteString) {
        if (!Intrinsics.areEqual(byteString, f58487b) || c19781e.size() < 2 || c19781e.m63825n(1L) != 58) {
            return false;
        }
        char cM63825n = (char) c19781e.m63825n(0L);
        if ('a' > cM63825n || cM63825n >= '{') {
            return 'A' <= cM63825n && cM63825n < '[';
        }
        return true;
    }

    /* renamed from: q */
    public static final C19778c0 m63940q(C19781e c19781e, boolean z11) throws EOFException {
        ByteString byteString;
        ByteString byteStringMo63796P0;
        Intrinsics.checkNotNullParameter(c19781e, "<this>");
        C19781e c19781e2 = new C19781e();
        ByteString byteStringM63941r = null;
        int i11 = 0;
        while (true) {
            if (!c19781e.mo63820h0(0L, f58486a)) {
                byteString = f58487b;
                if (!c19781e.mo63820h0(0L, byteString)) {
                    break;
                }
            }
            byte b11 = c19781e.readByte();
            if (byteStringM63941r == null) {
                byteStringM63941r = m63941r(b11);
            }
            i11++;
        }
        boolean z12 = i11 >= 2 && Intrinsics.areEqual(byteStringM63941r, byteString);
        if (z12) {
            Intrinsics.checkNotNull(byteStringM63941r);
            c19781e2.mo63792M1(byteStringM63941r);
            c19781e2.mo63792M1(byteStringM63941r);
        } else if (i11 > 0) {
            Intrinsics.checkNotNull(byteStringM63941r);
            c19781e2.mo63792M1(byteStringM63941r);
        } else {
            long jMo63795P = c19781e.mo63795P(f58488c);
            if (byteStringM63941r == null) {
                byteStringM63941r = jMo63795P == -1 ? m63942s(C19778c0.f58429c) : m63941r(c19781e.m63825n(jMo63795P));
            }
            if (m63939p(c19781e, byteStringM63941r)) {
                if (jMo63795P == 2) {
                    c19781e2.mo16242l0(c19781e, 3L);
                } else {
                    c19781e2.mo16242l0(c19781e, 2L);
                }
            }
        }
        boolean z13 = c19781e2.size() > 0;
        ArrayList arrayList = new ArrayList();
        while (!c19781e.mo63811c1()) {
            long jMo63795P2 = c19781e.mo63795P(f58488c);
            if (jMo63795P2 == -1) {
                byteStringMo63796P0 = c19781e.m63785I();
            } else {
                byteStringMo63796P0 = c19781e.mo63796P0(jMo63795P2);
                c19781e.readByte();
            }
            ByteString byteString2 = f58490e;
            if (Intrinsics.areEqual(byteStringMo63796P0, byteString2)) {
                if (!z13 || !arrayList.isEmpty()) {
                    if (!z11 || (!z13 && (arrayList.isEmpty() || Intrinsics.areEqual(CollectionsKt.last((List) arrayList), byteString2)))) {
                        arrayList.add(byteStringMo63796P0);
                    } else if (!z12 || arrayList.size() != 1) {
                        CollectionsKt.removeLastOrNull(arrayList);
                    }
                }
            } else if (!Intrinsics.areEqual(byteStringMo63796P0, f58489d) && !Intrinsics.areEqual(byteStringMo63796P0, ByteString.EMPTY)) {
                arrayList.add(byteStringMo63796P0);
            }
        }
        int size = arrayList.size();
        for (int i12 = 0; i12 < size; i12++) {
            if (i12 > 0) {
                c19781e2.mo63792M1(byteStringM63941r);
            }
            c19781e2.mo63792M1((ByteString) arrayList.get(i12));
        }
        if (c19781e2.size() == 0) {
            c19781e2.mo63792M1(f58489d);
        }
        return new C19778c0(c19781e2.m63785I());
    }

    /* renamed from: r */
    public static final ByteString m63941r(byte b11) {
        if (b11 == 47) {
            return f58486a;
        }
        if (b11 == 92) {
            return f58487b;
        }
        throw new IllegalArgumentException("not a directory separator: " + ((int) b11));
    }

    /* renamed from: s */
    public static final ByteString m63942s(String str) {
        if (Intrinsics.areEqual(str, "/")) {
            return f58486a;
        }
        if (Intrinsics.areEqual(str, "\\")) {
            return f58487b;
        }
        throw new IllegalArgumentException("not a directory separator: " + str);
    }
}
