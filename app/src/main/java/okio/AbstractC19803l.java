package okio;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: okio.l */
/* loaded from: classes6.dex */
public abstract class AbstractC19803l extends AbstractC19801k {

    /* renamed from: e */
    public final AbstractC19801k f58520e;

    public AbstractC19803l(AbstractC19801k delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f58520e = delegate;
    }

    @Override // okio.AbstractC19801k
    /* renamed from: b */
    public InterfaceC19790i0 mo63883b(C19778c0 file, boolean z11) {
        Intrinsics.checkNotNullParameter(file, "file");
        return this.f58520e.mo63883b(m63973u(file, "appendingSink", "file"), z11);
    }

    @Override // okio.AbstractC19801k
    /* renamed from: c */
    public void mo63884c(C19778c0 source, C19778c0 target) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(target, "target");
        this.f58520e.mo63884c(m63973u(source, "atomicMove", "source"), m63973u(target, "atomicMove", "target"));
    }

    @Override // okio.AbstractC19801k
    /* renamed from: g */
    public void mo63885g(C19778c0 dir, boolean z11) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        this.f58520e.mo63885g(m63973u(dir, "createDirectory", "dir"), z11);
    }

    @Override // okio.AbstractC19801k
    /* renamed from: i */
    public void mo63886i(C19778c0 path, boolean z11) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.f58520e.mo63886i(m63973u(path, "delete", "path"), z11);
    }

    @Override // okio.AbstractC19801k
    /* renamed from: k */
    public List mo63887k(C19778c0 dir) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        List listMo63887k = this.f58520e.mo63887k(m63973u(dir, "list", "dir"));
        ArrayList arrayList = new ArrayList();
        Iterator it = listMo63887k.iterator();
        while (it.hasNext()) {
            arrayList.add(m63974v((C19778c0) it.next(), "list"));
        }
        CollectionsKt.sort(arrayList);
        return arrayList;
    }

    @Override // okio.AbstractC19801k
    /* renamed from: l */
    public List mo63888l(C19778c0 dir) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        List listMo63888l = this.f58520e.mo63888l(m63973u(dir, "listOrNull", "dir"));
        if (listMo63888l == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = listMo63888l.iterator();
        while (it.hasNext()) {
            arrayList.add(m63974v((C19778c0) it.next(), "listOrNull"));
        }
        CollectionsKt.sort(arrayList);
        return arrayList;
    }

    @Override // okio.AbstractC19801k
    /* renamed from: n */
    public C19799j mo63889n(C19778c0 path) {
        Intrinsics.checkNotNullParameter(path, "path");
        C19799j c19799jMo63889n = this.f58520e.mo63889n(m63973u(path, "metadataOrNull", "path"));
        if (c19799jMo63889n == null) {
            return null;
        }
        return c19799jMo63889n.m63961e() == null ? c19799jMo63889n : C19799j.m63957b(c19799jMo63889n, false, false, m63974v(c19799jMo63889n.m63961e(), "metadataOrNull"), null, null, null, null, null, 251, null);
    }

    @Override // okio.AbstractC19801k
    /* renamed from: o */
    public AbstractC19789i mo63890o(C19778c0 file) {
        Intrinsics.checkNotNullParameter(file, "file");
        return this.f58520e.mo63890o(m63973u(file, "openReadOnly", "file"));
    }

    @Override // okio.AbstractC19801k
    /* renamed from: q */
    public AbstractC19789i mo63891q(C19778c0 file, boolean z11, boolean z12) {
        Intrinsics.checkNotNullParameter(file, "file");
        return this.f58520e.mo63891q(m63973u(file, "openReadWrite", "file"), z11, z12);
    }

    @Override // okio.AbstractC19801k
    /* renamed from: s */
    public InterfaceC19790i0 mo16233s(C19778c0 file, boolean z11) {
        Intrinsics.checkNotNullParameter(file, "file");
        return this.f58520e.mo16233s(m63973u(file, "sink", "file"), z11);
    }

    @Override // okio.AbstractC19801k
    /* renamed from: t */
    public InterfaceC19802k0 mo63892t(C19778c0 file) {
        Intrinsics.checkNotNullParameter(file, "file");
        return this.f58520e.mo63892t(m63973u(file, "source", "file"));
    }

    public String toString() {
        return Reflection.getOrCreateKotlinClass(getClass()).getSimpleName() + '(' + this.f58520e + ')';
    }

    /* renamed from: u */
    public C19778c0 m63973u(C19778c0 path, String functionName, String parameterName) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(functionName, "functionName");
        Intrinsics.checkNotNullParameter(parameterName, "parameterName");
        return path;
    }

    /* renamed from: v */
    public C19778c0 m63974v(C19778c0 path, String functionName) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(functionName, "functionName");
        return path;
    }
}
