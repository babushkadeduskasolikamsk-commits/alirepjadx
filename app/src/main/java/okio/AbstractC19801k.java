package okio;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.C19778c0;
import okio.internal.FileSystem;
import okio.internal.ResourceFileSystem;

/* renamed from: okio.k */
/* loaded from: classes3.dex */
public abstract class AbstractC19801k {

    /* renamed from: a */
    public static final a f58516a = new a(null);

    /* renamed from: b */
    public static final AbstractC19801k f58517b;

    /* renamed from: c */
    public static final C19778c0 f58518c;

    /* renamed from: d */
    public static final AbstractC19801k f58519d;

    /* renamed from: okio.k$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    static {
        AbstractC19801k c19815u;
        try {
            Class.forName("java.nio.file.Files");
            c19815u = new C19817w();
        } catch (ClassNotFoundException unused) {
            c19815u = new C19815u();
        }
        f58517b = c19815u;
        C19778c0.a aVar = C19778c0.f58428b;
        String property = System.getProperty("java.io.tmpdir");
        Intrinsics.checkNotNullExpressionValue(property, "getProperty(\"java.io.tmpdir\")");
        f58518c = C19778c0.a.m63770e(aVar, property, false, 1, null);
        ClassLoader classLoader = ResourceFileSystem.class.getClassLoader();
        Intrinsics.checkNotNullExpressionValue(classLoader, "ResourceFileSystem::class.java.classLoader");
        f58519d = new ResourceFileSystem(classLoader, false);
    }

    /* renamed from: a */
    public final InterfaceC19790i0 m63964a(C19778c0 file) {
        Intrinsics.checkNotNullParameter(file, "file");
        return mo63883b(file, false);
    }

    /* renamed from: b */
    public abstract InterfaceC19790i0 mo63883b(C19778c0 c19778c0, boolean z11);

    /* renamed from: c */
    public abstract void mo63884c(C19778c0 c19778c0, C19778c0 c19778c02);

    /* renamed from: d */
    public final void m63965d(C19778c0 dir) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        m63966e(dir, false);
    }

    /* renamed from: e */
    public final void m63966e(C19778c0 dir, boolean z11) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        FileSystem.m63876b(this, dir, z11);
    }

    /* renamed from: f */
    public final void m63967f(C19778c0 dir) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        mo63885g(dir, false);
    }

    /* renamed from: g */
    public abstract void mo63885g(C19778c0 c19778c0, boolean z11);

    /* renamed from: h */
    public final void m63968h(C19778c0 path) {
        Intrinsics.checkNotNullParameter(path, "path");
        mo63886i(path, false);
    }

    /* renamed from: i */
    public abstract void mo63886i(C19778c0 c19778c0, boolean z11);

    /* renamed from: j */
    public final boolean m63969j(C19778c0 path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return FileSystem.m63877c(this, path);
    }

    /* renamed from: k */
    public abstract List mo63887k(C19778c0 c19778c0);

    /* renamed from: l */
    public abstract List mo63888l(C19778c0 c19778c0);

    /* renamed from: m */
    public final C19799j m63970m(C19778c0 path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return FileSystem.m63878d(this, path);
    }

    /* renamed from: n */
    public abstract C19799j mo63889n(C19778c0 c19778c0);

    /* renamed from: o */
    public abstract AbstractC19789i mo63890o(C19778c0 c19778c0);

    /* renamed from: p */
    public final AbstractC19789i m63971p(C19778c0 file) {
        Intrinsics.checkNotNullParameter(file, "file");
        return mo63891q(file, false, false);
    }

    /* renamed from: q */
    public abstract AbstractC19789i mo63891q(C19778c0 c19778c0, boolean z11, boolean z12);

    /* renamed from: r */
    public final InterfaceC19790i0 m63972r(C19778c0 file) {
        Intrinsics.checkNotNullParameter(file, "file");
        return mo16233s(file, false);
    }

    /* renamed from: s */
    public abstract InterfaceC19790i0 mo16233s(C19778c0 c19778c0, boolean z11);

    /* renamed from: t */
    public abstract InterfaceC19802k0 mo63892t(C19778c0 c19778c0);
}
