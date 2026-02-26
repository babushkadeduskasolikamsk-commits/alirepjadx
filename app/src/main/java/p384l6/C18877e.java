package p384l6;

import android.graphics.Bitmap;
import androidx.collection.C1401o;
import coil.memory.MemoryCache;
import coil.util.AbstractC3817a;
import java.util.Map;

/* renamed from: l6.e */
/* loaded from: classes3.dex */
public final class C18877e implements InterfaceC18879g {

    /* renamed from: a */
    public final InterfaceC18880h f55056a;

    /* renamed from: b */
    public final b f55057b;

    /* renamed from: l6.e$a */
    public static final class a {

        /* renamed from: a */
        public final Bitmap f55058a;

        /* renamed from: b */
        public final Map f55059b;

        /* renamed from: c */
        public final int f55060c;

        public a(Bitmap bitmap, Map map, int i11) {
            this.f55058a = bitmap;
            this.f55059b = map;
            this.f55060c = i11;
        }

        /* renamed from: a */
        public final Bitmap m60698a() {
            return this.f55058a;
        }

        /* renamed from: b */
        public final Map m60699b() {
            return this.f55059b;
        }

        /* renamed from: c */
        public final int m60700c() {
            return this.f55060c;
        }
    }

    /* renamed from: l6.e$b */
    public static final class b extends C1401o {

        /* renamed from: a */
        public final /* synthetic */ C18877e f55061a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i11, C18877e c18877e) {
            super(i11);
            this.f55061a = c18877e;
        }

        @Override // androidx.collection.C1401o
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void entryRemoved(boolean z11, MemoryCache.Key key, a aVar, a aVar2) {
            this.f55061a.f55056a.mo60685c(key, aVar.m60698a(), aVar.m60699b(), aVar.m60700c());
        }

        @Override // androidx.collection.C1401o
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public int sizeOf(MemoryCache.Key key, a aVar) {
            return aVar.m60700c();
        }
    }

    public C18877e(int i11, InterfaceC18880h interfaceC18880h) {
        this.f55056a = interfaceC18880h;
        this.f55057b = new b(i11, this);
    }

    @Override // p384l6.InterfaceC18879g
    /* renamed from: a */
    public void mo60680a(int i11) {
        if (i11 >= 40) {
            m60695e();
        } else {
            if (10 > i11 || i11 >= 20) {
                return;
            }
            this.f55057b.trimToSize(m60697g() / 2);
        }
    }

    @Override // p384l6.InterfaceC18879g
    /* renamed from: b */
    public MemoryCache.C3783b mo60681b(MemoryCache.Key key) {
        a aVar = (a) this.f55057b.get(key);
        if (aVar != null) {
            return new MemoryCache.C3783b(aVar.m60698a(), aVar.m60699b());
        }
        return null;
    }

    @Override // p384l6.InterfaceC18879g
    /* renamed from: c */
    public void mo60682c(MemoryCache.Key key, Bitmap bitmap, Map map) {
        int iM16506a = AbstractC3817a.m16506a(bitmap);
        if (iM16506a <= m60696f()) {
            this.f55057b.put(key, new a(bitmap, map, iM16506a));
        } else {
            this.f55057b.remove(key);
            this.f55056a.mo60685c(key, bitmap, map, iM16506a);
        }
    }

    /* renamed from: e */
    public void m60695e() {
        this.f55057b.evictAll();
    }

    /* renamed from: f */
    public int m60696f() {
        return this.f55057b.maxSize();
    }

    /* renamed from: g */
    public int m60697g() {
        return this.f55057b.size();
    }
}
