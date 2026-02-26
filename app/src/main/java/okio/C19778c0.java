package okio;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.internal.AbstractC19794c;

/* renamed from: okio.c0 */
/* loaded from: classes3.dex */
public final class C19778c0 implements Comparable {

    /* renamed from: b */
    public static final a f58428b = new a(null);

    /* renamed from: c */
    public static final String f58429c;

    /* renamed from: a */
    public final ByteString f58430a;

    /* renamed from: okio.c0$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: d */
        public static /* synthetic */ C19778c0 m63769d(a aVar, File file, boolean z11, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                z11 = false;
            }
            return aVar.m63772a(file, z11);
        }

        /* renamed from: e */
        public static /* synthetic */ C19778c0 m63770e(a aVar, String str, boolean z11, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                z11 = false;
            }
            return aVar.m63773b(str, z11);
        }

        /* renamed from: f */
        public static /* synthetic */ C19778c0 m63771f(a aVar, Path path, boolean z11, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                z11 = false;
            }
            return aVar.m63774c(path, z11);
        }

        /* renamed from: a */
        public final C19778c0 m63772a(File file, boolean z11) {
            Intrinsics.checkNotNullParameter(file, "<this>");
            String string = file.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString()");
            return m63773b(string, z11);
        }

        /* renamed from: b */
        public final C19778c0 m63773b(String str, boolean z11) {
            Intrinsics.checkNotNullParameter(str, "<this>");
            return AbstractC19794c.m63934k(str, z11);
        }

        /* renamed from: c */
        public final C19778c0 m63774c(Path path, boolean z11) {
            Intrinsics.checkNotNullParameter(path, "<this>");
            return m63773b(path.toString(), z11);
        }

        public a() {
        }
    }

    static {
        String separator = File.separator;
        Intrinsics.checkNotNullExpressionValue(separator, "separator");
        f58429c = separator;
    }

    public C19778c0(ByteString bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        this.f58430a = bytes;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C19778c0 other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return m63756b().compareTo(other.m63756b());
    }

    /* renamed from: b */
    public final ByteString m63756b() {
        return this.f58430a;
    }

    /* renamed from: c */
    public final C19778c0 m63757c() {
        int iM63938o = AbstractC19794c.m63938o(this);
        if (iM63938o == -1) {
            return null;
        }
        return new C19778c0(m63756b().substring(0, iM63938o));
    }

    /* renamed from: e */
    public final List m63758e() {
        ArrayList arrayList = new ArrayList();
        int iM63938o = AbstractC19794c.m63938o(this);
        if (iM63938o == -1) {
            iM63938o = 0;
        } else if (iM63938o < m63756b().size() && m63756b().getByte(iM63938o) == 92) {
            iM63938o++;
        }
        int size = m63756b().size();
        int i11 = iM63938o;
        while (iM63938o < size) {
            if (m63756b().getByte(iM63938o) == 47 || m63756b().getByte(iM63938o) == 92) {
                arrayList.add(m63756b().substring(i11, iM63938o));
                i11 = iM63938o + 1;
            }
            iM63938o++;
        }
        if (i11 < m63756b().size()) {
            arrayList.add(m63756b().substring(i11, m63756b().size()));
        }
        return arrayList;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C19778c0) && Intrinsics.areEqual(((C19778c0) obj).m63756b(), m63756b());
    }

    public int hashCode() {
        return m63756b().hashCode();
    }

    /* renamed from: i */
    public final String m63759i() {
        return m63760j().utf8();
    }

    public final boolean isAbsolute() {
        return AbstractC19794c.m63938o(this) != -1;
    }

    /* renamed from: j */
    public final ByteString m63760j() {
        int iM63935l = AbstractC19794c.m63935l(this);
        return iM63935l != -1 ? ByteString.substring$default(m63756b(), iM63935l + 1, 0, 2, null) : (m63768r() == null || m63756b().size() != 2) ? m63756b() : ByteString.EMPTY;
    }

    /* renamed from: k */
    public final C19778c0 m63761k() {
        return f58428b.m63773b(toString(), true);
    }

    /* renamed from: l */
    public final C19778c0 m63762l() {
        if (Intrinsics.areEqual(m63756b(), AbstractC19794c.f58489d) || Intrinsics.areEqual(m63756b(), AbstractC19794c.f58486a) || Intrinsics.areEqual(m63756b(), AbstractC19794c.f58487b) || AbstractC19794c.m63937n(this)) {
            return null;
        }
        int iM63935l = AbstractC19794c.m63935l(this);
        if (iM63935l == 2 && m63768r() != null) {
            if (m63756b().size() == 3) {
                return null;
            }
            return new C19778c0(ByteString.substring$default(m63756b(), 0, 3, 1, null));
        }
        if (iM63935l == 1 && m63756b().startsWith(AbstractC19794c.f58487b)) {
            return null;
        }
        if (iM63935l != -1 || m63768r() == null) {
            return iM63935l == -1 ? new C19778c0(AbstractC19794c.f58489d) : iM63935l == 0 ? new C19778c0(ByteString.substring$default(m63756b(), 0, 1, 1, null)) : new C19778c0(ByteString.substring$default(m63756b(), 0, iM63935l, 1, null));
        }
        if (m63756b().size() == 2) {
            return null;
        }
        return new C19778c0(ByteString.substring$default(m63756b(), 0, 2, 1, null));
    }

    /* renamed from: m */
    public final C19778c0 m63763m(C19778c0 other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (!Intrinsics.areEqual(m63757c(), other.m63757c())) {
            throw new IllegalArgumentException(("Paths of different roots cannot be relative to each other: " + this + " and " + other).toString());
        }
        List listM63758e = m63758e();
        List listM63758e2 = other.m63758e();
        int iMin = Math.min(listM63758e.size(), listM63758e2.size());
        int i11 = 0;
        while (i11 < iMin && Intrinsics.areEqual(listM63758e.get(i11), listM63758e2.get(i11))) {
            i11++;
        }
        if (i11 == iMin && m63756b().size() == other.m63756b().size()) {
            return a.m63770e(f58428b, ".", false, 1, null);
        }
        if (listM63758e2.subList(i11, listM63758e2.size()).indexOf(AbstractC19794c.f58490e) != -1) {
            throw new IllegalArgumentException(("Impossible relative path to resolve: " + this + " and " + other).toString());
        }
        C19781e c19781e = new C19781e();
        ByteString byteStringM63936m = AbstractC19794c.m63936m(other);
        if (byteStringM63936m == null && (byteStringM63936m = AbstractC19794c.m63936m(this)) == null) {
            byteStringM63936m = AbstractC19794c.m63942s(f58429c);
        }
        int size = listM63758e2.size();
        for (int i12 = i11; i12 < size; i12++) {
            c19781e.mo63792M1(AbstractC19794c.f58490e);
            c19781e.mo63792M1(byteStringM63936m);
        }
        int size2 = listM63758e.size();
        while (i11 < size2) {
            c19781e.mo63792M1((ByteString) listM63758e.get(i11));
            c19781e.mo63792M1(byteStringM63936m);
            i11++;
        }
        return AbstractC19794c.m63940q(c19781e, false);
    }

    /* renamed from: n */
    public final C19778c0 m63764n(String child) {
        Intrinsics.checkNotNullParameter(child, "child");
        return AbstractC19794c.m63933j(this, AbstractC19794c.m63940q(new C19781e().mo63816f0(child), false), false);
    }

    /* renamed from: o */
    public final C19778c0 m63765o(C19778c0 child) {
        Intrinsics.checkNotNullParameter(child, "child");
        return AbstractC19794c.m63933j(this, child, false);
    }

    /* renamed from: p */
    public final C19778c0 m63766p(C19778c0 child, boolean z11) {
        Intrinsics.checkNotNullParameter(child, "child");
        return AbstractC19794c.m63933j(this, child, z11);
    }

    /* renamed from: q */
    public final Path m63767q() {
        Path path = Paths.get(toString(), new String[0]);
        Intrinsics.checkNotNullExpressionValue(path, "get(toString())");
        return path;
    }

    /* renamed from: r */
    public final Character m63768r() {
        if (ByteString.indexOf$default(m63756b(), AbstractC19794c.f58486a, 0, 2, (Object) null) != -1 || m63756b().size() < 2 || m63756b().getByte(1) != 58) {
            return null;
        }
        char c11 = (char) m63756b().getByte(0);
        if (('a' > c11 || c11 >= '{') && ('A' > c11 || c11 >= '[')) {
            return null;
        }
        return Character.valueOf(c11);
    }

    public final File toFile() {
        return new File(toString());
    }

    public String toString() {
        return m63756b().utf8();
    }
}
