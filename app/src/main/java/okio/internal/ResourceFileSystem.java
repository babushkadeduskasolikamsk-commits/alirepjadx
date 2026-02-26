package okio.internal;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URI;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okio.AbstractC19789i;
import okio.AbstractC19801k;
import okio.C19778c0;
import okio.C19799j;
import okio.InterfaceC19790i0;
import okio.InterfaceC19802k0;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes3.dex */
public final class ResourceFileSystem extends AbstractC19801k {

    /* renamed from: f */
    public static final Companion f58481f = new Companion(null);

    /* renamed from: g */
    public static final C19778c0 f58482g = C19778c0.a.m63770e(C19778c0.f58428b, "/", false, 1, null);

    /* renamed from: e */
    public final Lazy f58483e;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: b */
        public final C19778c0 m63896b() {
            return ResourceFileSystem.f58482g;
        }

        /* renamed from: c */
        public final boolean m63897c(C19778c0 c19778c0) {
            return !StringsKt.endsWith(c19778c0.m63759i(), ".class", true);
        }

        /* renamed from: d */
        public final C19778c0 m63898d(C19778c0 c19778c0, C19778c0 base) {
            Intrinsics.checkNotNullParameter(c19778c0, "<this>");
            Intrinsics.checkNotNullParameter(base, "base");
            return m63896b().m63764n(StringsKt.replace$default(StringsKt.removePrefix(c19778c0.toString(), (CharSequence) base.toString()), '\\', '/', false, 4, (Object) null));
        }

        /* renamed from: e */
        public final List m63899e(ClassLoader classLoader) throws IOException {
            Intrinsics.checkNotNullParameter(classLoader, "<this>");
            Enumeration<URL> resources = classLoader.getResources("");
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(\"\")");
            ArrayList<URL> list = Collections.list(resources);
            Intrinsics.checkNotNullExpressionValue(list, "list(this)");
            ArrayList arrayList = new ArrayList();
            for (URL it : list) {
                Companion companion = ResourceFileSystem.f58481f;
                Intrinsics.checkNotNullExpressionValue(it, "it");
                Pair pairM63900f = companion.m63900f(it);
                if (pairM63900f != null) {
                    arrayList.add(pairM63900f);
                }
            }
            Enumeration<URL> resources2 = classLoader.getResources("META-INF/MANIFEST.MF");
            Intrinsics.checkNotNullExpressionValue(resources2, "getResources(\"META-INF/MANIFEST.MF\")");
            ArrayList<URL> list2 = Collections.list(resources2);
            Intrinsics.checkNotNullExpressionValue(list2, "list(this)");
            ArrayList arrayList2 = new ArrayList();
            for (URL it2 : list2) {
                Companion companion2 = ResourceFileSystem.f58481f;
                Intrinsics.checkNotNullExpressionValue(it2, "it");
                Pair pairM63901g = companion2.m63901g(it2);
                if (pairM63901g != null) {
                    arrayList2.add(pairM63901g);
                }
            }
            return CollectionsKt.plus((Collection) arrayList, (Iterable) arrayList2);
        }

        /* renamed from: f */
        public final Pair m63900f(URL url) {
            Intrinsics.checkNotNullParameter(url, "<this>");
            if (Intrinsics.areEqual(url.getProtocol(), "file")) {
                return TuplesKt.m57998to(AbstractC19801k.f58517b, C19778c0.a.m63769d(C19778c0.f58428b, new File(url.toURI()), false, 1, null));
            }
            return null;
        }

        /* renamed from: g */
        public final Pair m63901g(URL url) {
            int iLastIndexOf$default;
            Intrinsics.checkNotNullParameter(url, "<this>");
            String string = url.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString()");
            if (!StringsKt.startsWith$default(string, "jar:file:", false, 2, (Object) null) || (iLastIndexOf$default = StringsKt.lastIndexOf$default((CharSequence) string, "!", 0, false, 6, (Object) null)) == -1) {
                return null;
            }
            C19778c0.a aVar = C19778c0.f58428b;
            String strSubstring = string.substring(4, iLastIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            return TuplesKt.m57998to(ZipFilesKt.m63905d(C19778c0.a.m63769d(aVar, new File(URI.create(strSubstring)), false, 1, null), AbstractC19801k.f58517b, new Function1<C19798g, Boolean>() { // from class: okio.internal.ResourceFileSystem$Companion$toJarRoot$zip$1
                @Override // kotlin.jvm.functions.Function1
                @NotNull
                public final Boolean invoke(@NotNull C19798g entry) {
                    Intrinsics.checkNotNullParameter(entry, "entry");
                    return Boolean.valueOf(ResourceFileSystem.f58481f.m63897c(entry.m63949a()));
                }
            }), m63896b());
        }

        public Companion() {
        }
    }

    public ResourceFileSystem(final ClassLoader classLoader, boolean z11) {
        Intrinsics.checkNotNullParameter(classLoader, "classLoader");
        this.f58483e = LazyKt.lazy(new Function0<List<? extends Pair<? extends AbstractC19801k, ? extends C19778c0>>>() { // from class: okio.internal.ResourceFileSystem$roots$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final List<? extends Pair<? extends AbstractC19801k, ? extends C19778c0>> invoke() {
                return ResourceFileSystem.f58481f.m63899e(classLoader);
            }
        });
        if (z11) {
            m63893x().size();
        }
    }

    /* renamed from: w */
    private final C19778c0 m63882w(C19778c0 c19778c0) {
        return f58482g.m63766p(c19778c0, true);
    }

    @Override // okio.AbstractC19801k
    /* renamed from: b */
    public InterfaceC19790i0 mo63883b(C19778c0 file, boolean z11) throws IOException {
        Intrinsics.checkNotNullParameter(file, "file");
        throw new IOException(this + " is read-only");
    }

    @Override // okio.AbstractC19801k
    /* renamed from: c */
    public void mo63884c(C19778c0 source, C19778c0 target) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(target, "target");
        throw new IOException(this + " is read-only");
    }

    @Override // okio.AbstractC19801k
    /* renamed from: g */
    public void mo63885g(C19778c0 dir, boolean z11) throws IOException {
        Intrinsics.checkNotNullParameter(dir, "dir");
        throw new IOException(this + " is read-only");
    }

    @Override // okio.AbstractC19801k
    /* renamed from: i */
    public void mo63886i(C19778c0 path, boolean z11) throws IOException {
        Intrinsics.checkNotNullParameter(path, "path");
        throw new IOException(this + " is read-only");
    }

    @Override // okio.AbstractC19801k
    /* renamed from: k */
    public List mo63887k(C19778c0 dir) throws FileNotFoundException {
        Intrinsics.checkNotNullParameter(dir, "dir");
        String strM63894y = m63894y(dir);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        boolean z11 = false;
        for (Pair pair : m63893x()) {
            AbstractC19801k abstractC19801k = (AbstractC19801k) pair.component1();
            C19778c0 c19778c0 = (C19778c0) pair.component2();
            try {
                List listMo63887k = abstractC19801k.mo63887k(c19778c0.m63764n(strM63894y));
                ArrayList arrayList = new ArrayList();
                for (Object obj : listMo63887k) {
                    if (f58481f.m63897c((C19778c0) obj)) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(f58481f.m63898d((C19778c0) it.next(), c19778c0));
                }
                CollectionsKt.addAll(linkedHashSet, arrayList2);
                z11 = true;
            } catch (IOException unused) {
            }
        }
        if (z11) {
            return CollectionsKt.toList(linkedHashSet);
        }
        throw new FileNotFoundException("file not found: " + dir);
    }

    @Override // okio.AbstractC19801k
    /* renamed from: l */
    public List mo63888l(C19778c0 dir) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        String strM63894y = m63894y(dir);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = m63893x().iterator();
        boolean z11 = false;
        while (true) {
            ArrayList arrayList = null;
            if (!it.hasNext()) {
                break;
            }
            Pair pair = (Pair) it.next();
            AbstractC19801k abstractC19801k = (AbstractC19801k) pair.component1();
            C19778c0 c19778c0 = (C19778c0) pair.component2();
            List listMo63888l = abstractC19801k.mo63888l(c19778c0.m63764n(strM63894y));
            if (listMo63888l != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : listMo63888l) {
                    if (f58481f.m63897c((C19778c0) obj)) {
                        arrayList2.add(obj);
                    }
                }
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(f58481f.m63898d((C19778c0) it2.next(), c19778c0));
                }
                arrayList = arrayList3;
            }
            if (arrayList != null) {
                CollectionsKt.addAll(linkedHashSet, arrayList);
                z11 = true;
            }
        }
        if (z11) {
            return CollectionsKt.toList(linkedHashSet);
        }
        return null;
    }

    @Override // okio.AbstractC19801k
    /* renamed from: n */
    public C19799j mo63889n(C19778c0 path) {
        Intrinsics.checkNotNullParameter(path, "path");
        if (!f58481f.m63897c(path)) {
            return null;
        }
        String strM63894y = m63894y(path);
        for (Pair pair : m63893x()) {
            C19799j c19799jMo63889n = ((AbstractC19801k) pair.component1()).mo63889n(((C19778c0) pair.component2()).m63764n(strM63894y));
            if (c19799jMo63889n != null) {
                return c19799jMo63889n;
            }
        }
        return null;
    }

    @Override // okio.AbstractC19801k
    /* renamed from: o */
    public AbstractC19789i mo63890o(C19778c0 file) throws FileNotFoundException {
        Intrinsics.checkNotNullParameter(file, "file");
        if (!f58481f.m63897c(file)) {
            throw new FileNotFoundException("file not found: " + file);
        }
        String strM63894y = m63894y(file);
        for (Pair pair : m63893x()) {
            try {
                return ((AbstractC19801k) pair.component1()).mo63890o(((C19778c0) pair.component2()).m63764n(strM63894y));
            } catch (FileNotFoundException unused) {
            }
        }
        throw new FileNotFoundException("file not found: " + file);
    }

    @Override // okio.AbstractC19801k
    /* renamed from: q */
    public AbstractC19789i mo63891q(C19778c0 file, boolean z11, boolean z12) throws IOException {
        Intrinsics.checkNotNullParameter(file, "file");
        throw new IOException("resources are not writable");
    }

    @Override // okio.AbstractC19801k
    /* renamed from: s */
    public InterfaceC19790i0 mo16233s(C19778c0 file, boolean z11) throws IOException {
        Intrinsics.checkNotNullParameter(file, "file");
        throw new IOException(this + " is read-only");
    }

    @Override // okio.AbstractC19801k
    /* renamed from: t */
    public InterfaceC19802k0 mo63892t(C19778c0 file) throws FileNotFoundException {
        Intrinsics.checkNotNullParameter(file, "file");
        if (!f58481f.m63897c(file)) {
            throw new FileNotFoundException("file not found: " + file);
        }
        String strM63894y = m63894y(file);
        for (Pair pair : m63893x()) {
            try {
                return ((AbstractC19801k) pair.component1()).mo63892t(((C19778c0) pair.component2()).m63764n(strM63894y));
            } catch (FileNotFoundException unused) {
            }
        }
        throw new FileNotFoundException("file not found: " + file);
    }

    /* renamed from: x */
    public final List m63893x() {
        return (List) this.f58483e.getValue();
    }

    /* renamed from: y */
    public final String m63894y(C19778c0 c19778c0) {
        return m63882w(c19778c0).m63763m(f58482g).toString();
    }
}
