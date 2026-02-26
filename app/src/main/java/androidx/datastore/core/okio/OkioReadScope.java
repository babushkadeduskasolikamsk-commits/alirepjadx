package androidx.datastore.core.okio;

import androidx.datastore.core.InterfaceC1778t;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import okio.AbstractC19801k;
import okio.C19778c0;

/* loaded from: classes.dex */
public class OkioReadScope implements InterfaceC1778t {

    /* renamed from: a */
    public final AbstractC19801k f6576a;

    /* renamed from: b */
    public final C19778c0 f6577b;

    /* renamed from: c */
    public final InterfaceC1771b f6578c;

    /* renamed from: d */
    public final C1770a f6579d;

    public OkioReadScope(AbstractC19801k fileSystem, C19778c0 path, InterfaceC1771b serializer) {
        Intrinsics.checkNotNullParameter(fileSystem, "fileSystem");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        this.f6576a = fileSystem;
        this.f6577b = path;
        this.f6578c = serializer;
        this.f6579d = new C1770a(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0091 A[Catch: FileNotFoundException -> 0x008a, TryCatch #9 {FileNotFoundException -> 0x008a, blocks: (B:46:0x0091, B:47:0x0095, B:42:0x0086, B:39:0x0081), top: B:78:0x0081, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0095 A[Catch: FileNotFoundException -> 0x008a, TRY_LEAVE, TryCatch #9 {FileNotFoundException -> 0x008a, blocks: (B:46:0x0091, B:47:0x0095, B:42:0x0086, B:39:0x0081), top: B:78:0x0081, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00cd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0081 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00c1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0072 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ java.lang.Object m8009j(androidx.datastore.core.okio.OkioReadScope r7, kotlin.coroutines.Continuation r8) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 231
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.okio.OkioReadScope.m8009j(androidx.datastore.core.okio.OkioReadScope, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // androidx.datastore.core.InterfaceC1778t
    /* renamed from: c */
    public Object mo8010c(Continuation continuation) {
        return m8009j(this, continuation);
    }

    @Override // androidx.datastore.core.InterfaceC1753b
    public void close() {
        this.f6579d.m8027b(true);
    }

    /* renamed from: f */
    public final void m8011f() {
        if (this.f6579d.m8026a()) {
            throw new IllegalStateException("This scope has already been closed.");
        }
    }

    /* renamed from: g */
    public final AbstractC19801k m8012g() {
        return this.f6576a;
    }

    /* renamed from: h */
    public final C19778c0 m8013h() {
        return this.f6577b;
    }

    /* renamed from: i */
    public final InterfaceC1771b m8014i() {
        return this.f6578c;
    }
}
