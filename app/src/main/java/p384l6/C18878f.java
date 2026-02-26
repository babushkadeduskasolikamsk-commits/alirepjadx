package p384l6;

import android.graphics.Bitmap;
import coil.memory.MemoryCache;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: l6.f */
/* loaded from: classes3.dex */
public final class C18878f implements InterfaceC18880h {

    /* renamed from: c */
    public static final a f55062c = new a(null);

    /* renamed from: a */
    public final LinkedHashMap f55063a = new LinkedHashMap();

    /* renamed from: b */
    public int f55064b;

    /* renamed from: l6.f$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: l6.f$b */
    public static final class b {

        /* renamed from: a */
        public final int f55065a;

        /* renamed from: b */
        public final WeakReference f55066b;

        /* renamed from: c */
        public final Map f55067c;

        /* renamed from: d */
        public final int f55068d;

        public b(int i11, WeakReference weakReference, Map map, int i12) {
            this.f55065a = i11;
            this.f55066b = weakReference;
            this.f55067c = map;
            this.f55068d = i12;
        }

        /* renamed from: a */
        public final WeakReference m60705a() {
            return this.f55066b;
        }

        /* renamed from: b */
        public final Map m60706b() {
            return this.f55067c;
        }

        /* renamed from: c */
        public final int m60707c() {
            return this.f55065a;
        }

        /* renamed from: d */
        public final int m60708d() {
            return this.f55068d;
        }
    }

    @Override // p384l6.InterfaceC18880h
    /* renamed from: a */
    public synchronized void mo60683a(int i11) {
        if (i11 >= 10 && i11 != 20) {
            m60703d();
        }
    }

    @Override // p384l6.InterfaceC18880h
    /* renamed from: b */
    public synchronized MemoryCache.C3783b mo60684b(MemoryCache.Key key) {
        try {
            ArrayList arrayList = (ArrayList) this.f55063a.get(key);
            MemoryCache.C3783b c3783b = null;
            if (arrayList == null) {
                return null;
            }
            int size = arrayList.size();
            int i11 = 0;
            while (true) {
                if (i11 >= size) {
                    break;
                }
                b bVar = (b) arrayList.get(i11);
                Bitmap bitmap = (Bitmap) bVar.m60705a().get();
                MemoryCache.C3783b c3783b2 = bitmap != null ? new MemoryCache.C3783b(bitmap, bVar.m60706b()) : null;
                if (c3783b2 != null) {
                    c3783b = c3783b2;
                    break;
                }
                i11++;
            }
            m60704e();
            return c3783b;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // p384l6.InterfaceC18880h
    /* renamed from: c */
    public synchronized void mo60685c(MemoryCache.Key key, Bitmap bitmap, Map map, int i11) {
        try {
            LinkedHashMap linkedHashMap = this.f55063a;
            Object arrayList = linkedHashMap.get(key);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(key, arrayList);
            }
            ArrayList arrayList2 = (ArrayList) arrayList;
            int iIdentityHashCode = System.identityHashCode(bitmap);
            b bVar = new b(iIdentityHashCode, new WeakReference(bitmap), map, i11);
            int size = arrayList2.size();
            int i12 = 0;
            while (true) {
                if (i12 >= size) {
                    arrayList2.add(bVar);
                    break;
                }
                b bVar2 = (b) arrayList2.get(i12);
                if (i11 < bVar2.m60708d()) {
                    i12++;
                } else if (bVar2.m60707c() == iIdentityHashCode && bVar2.m60705a().get() == bitmap) {
                    arrayList2.set(i12, bVar);
                } else {
                    arrayList2.add(i12, bVar);
                }
            }
            m60704e();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: d */
    public final void m60703d() {
        WeakReference weakReferenceM60705a;
        this.f55064b = 0;
        Iterator it = this.f55063a.values().iterator();
        while (it.hasNext()) {
            ArrayList arrayList = (ArrayList) it.next();
            if (arrayList.size() <= 1) {
                b bVar = (b) CollectionsKt.firstOrNull((List) arrayList);
                if (((bVar == null || (weakReferenceM60705a = bVar.m60705a()) == null) ? null : (Bitmap) weakReferenceM60705a.get()) == null) {
                    it.remove();
                }
            } else {
                int size = arrayList.size();
                int i11 = 0;
                for (int i12 = 0; i12 < size; i12++) {
                    int i13 = i12 - i11;
                    if (((b) arrayList.get(i13)).m60705a().get() == null) {
                        arrayList.remove(i13);
                        i11++;
                    }
                }
                if (arrayList.isEmpty()) {
                    it.remove();
                }
            }
        }
    }

    /* renamed from: e */
    public final void m60704e() {
        int i11 = this.f55064b;
        this.f55064b = i11 + 1;
        if (i11 >= 10) {
            m60703d();
        }
    }
}
