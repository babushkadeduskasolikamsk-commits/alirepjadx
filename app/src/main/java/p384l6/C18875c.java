package p384l6;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.support.v4.media.AbstractC0272a;
import coil.ImageLoader;
import coil.InterfaceC3730b;
import coil.decode.C3744h;
import coil.decode.DataSource;
import coil.intercept.EngineInterceptor;
import coil.intercept.InterfaceC3779a;
import coil.memory.MemoryCache;
import coil.request.C3795g;
import coil.request.C3799k;
import coil.request.C3801m;
import coil.request.C3802n;
import coil.size.AbstractC3808b;
import coil.size.AbstractC3809c;
import coil.size.C3813g;
import coil.size.Scale;
import coil.util.AbstractC3817a;
import coil.util.AbstractC3824h;
import coil.util.AbstractC3826j;
import coil.util.InterfaceC3834r;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* renamed from: l6.c */
/* loaded from: classes3.dex */
public final class C18875c {

    /* renamed from: c */
    public static final a f55051c = new a(null);

    /* renamed from: a */
    public final ImageLoader f55052a;

    /* renamed from: b */
    public final C3801m f55053b;

    /* renamed from: l6.c$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C18875c(ImageLoader imageLoader, C3801m c3801m, InterfaceC3834r interfaceC3834r) {
        this.f55052a = imageLoader;
        this.f55053b = c3801m;
    }

    /* renamed from: a */
    public final MemoryCache.C3783b m60686a(C3795g c3795g, MemoryCache.Key key, C3813g c3813g, Scale scale) {
        if (!c3795g.m16397C().getReadEnabled()) {
            return null;
        }
        MemoryCache memoryCacheMo16062c = this.f55052a.mo16062c();
        MemoryCache.C3783b c3783bMo16310b = memoryCacheMo16062c != null ? memoryCacheMo16062c.mo16310b(key) : null;
        if (c3783bMo16310b == null || !m60688c(c3795g, key, c3783bMo16310b, c3813g, scale)) {
            return null;
        }
        return c3783bMo16310b;
    }

    /* renamed from: b */
    public final String m60687b(MemoryCache.C3783b c3783b) {
        Object obj = c3783b.m16319b().get("coil#disk_cache_key");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    /* renamed from: c */
    public final boolean m60688c(C3795g c3795g, MemoryCache.Key key, MemoryCache.C3783b c3783b, C3813g c3813g, Scale scale) {
        if (this.f55053b.m16466c(c3795g, AbstractC3817a.m16508c(c3783b.m16318a()))) {
            return m60690e(c3795g, key, c3783b, c3813g, scale);
        }
        return false;
    }

    /* renamed from: d */
    public final boolean m60689d(MemoryCache.C3783b c3783b) {
        Object obj = c3783b.m16319b().get("coil#is_sampled");
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    /* renamed from: e */
    public final boolean m60690e(C3795g c3795g, MemoryCache.Key key, MemoryCache.C3783b c3783b, C3813g c3813g, Scale scale) {
        double d11;
        boolean z11;
        int i11;
        boolean zM60689d = m60689d(c3783b);
        if (AbstractC3808b.m16486a(c3813g)) {
            return !zM60689d;
        }
        String str = (String) key.getExtras().get("coil#transformation_size");
        if (str != null) {
            return Intrinsics.areEqual(str, c3813g.toString());
        }
        int width = c3783b.m16318a().getWidth();
        int height = c3783b.m16318a().getHeight();
        AbstractC3809c abstractC3809cM16491d = c3813g.m16491d();
        int i12 = abstractC3809cM16491d instanceof AbstractC3809c.a ? ((AbstractC3809c.a) abstractC3809cM16491d).f13091a : Integer.MAX_VALUE;
        AbstractC3809c abstractC3809cM16490c = c3813g.m16490c();
        int i13 = abstractC3809cM16490c instanceof AbstractC3809c.a ? ((AbstractC3809c.a) abstractC3809cM16490c).f13091a : Integer.MAX_VALUE;
        double dM16154c = C3744h.m16154c(width, height, i12, i13, scale);
        boolean zM16523a = AbstractC3824h.m16523a(c3795g);
        if (zM16523a) {
            double dCoerceAtMost = RangesKt.coerceAtMost(dM16154c, 1.0d);
            d11 = 1.0d;
            z11 = false;
            if (Math.abs(i12 - (width * dCoerceAtMost)) <= 1.0d || Math.abs(i13 - (dCoerceAtMost * height)) <= 1.0d) {
                return true;
            }
        } else {
            d11 = 1.0d;
            z11 = false;
            if (AbstractC3826j.m16547r(i12)) {
                i11 = 1;
            } else {
                i11 = 1;
                if (Math.abs(i12 - width) <= 1) {
                }
            }
            if (AbstractC3826j.m16547r(i13) || Math.abs(i13 - height) <= i11) {
                return true;
            }
        }
        if (dM16154c != d11 && !zM16523a) {
            return z11;
        }
        if (dM16154c <= d11 || !zM60689d) {
            return true;
        }
        return z11;
    }

    /* renamed from: f */
    public final MemoryCache.Key m60691f(C3795g c3795g, Object obj, C3799k c3799k, InterfaceC3730b interfaceC3730b) {
        MemoryCache.Key keyM16396B = c3795g.m16396B();
        if (keyM16396B != null) {
            return keyM16396B;
        }
        interfaceC3730b.mo16107o(c3795g, obj);
        String strM16081f = this.f55052a.getComponents().m16081f(obj, c3799k);
        interfaceC3730b.mo16097e(c3795g, strM16081f);
        if (strM16081f == null) {
            return null;
        }
        List listM16409O = c3795g.m16409O();
        Map mapM16460d = c3795g.m16399E().m16460d();
        if (listM16409O.isEmpty() && mapM16460d.isEmpty()) {
            return new MemoryCache.Key(strM16081f, null, 2, null);
        }
        Map mutableMap = MapsKt.toMutableMap(mapM16460d);
        if (!listM16409O.isEmpty()) {
            List listM16409O2 = c3795g.m16409O();
            if (listM16409O2.size() > 0) {
                AbstractC0272a.m854a(listM16409O2.get(0));
                StringBuilder sb2 = new StringBuilder();
                sb2.append("coil#transformation_");
                sb2.append(0);
                throw null;
            }
            mutableMap.put("coil#transformation_size", c3799k.m16457o().toString());
        }
        return new MemoryCache.Key(strM16081f, mutableMap);
    }

    /* renamed from: g */
    public final C3802n m60692g(InterfaceC3779a.a aVar, C3795g c3795g, MemoryCache.Key key, MemoryCache.C3783b c3783b) {
        return new C3802n(new BitmapDrawable(c3795g.m16417l().getResources(), c3783b.m16318a()), c3795g, DataSource.MEMORY_CACHE, key, m60687b(c3783b), m60689d(c3783b), AbstractC3826j.m16548s(aVar));
    }

    /* renamed from: h */
    public final boolean m60693h(MemoryCache.Key key, C3795g c3795g, EngineInterceptor.C3778b c3778b) {
        MemoryCache memoryCacheMo16062c;
        Bitmap bitmap;
        if (c3795g.m16397C().getWriteEnabled() && (memoryCacheMo16062c = this.f55052a.mo16062c()) != null && key != null) {
            Drawable drawableM16300e = c3778b.m16300e();
            BitmapDrawable bitmapDrawable = drawableM16300e instanceof BitmapDrawable ? (BitmapDrawable) drawableM16300e : null;
            if (bitmapDrawable != null && (bitmap = bitmapDrawable.getBitmap()) != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("coil#is_sampled", Boolean.valueOf(c3778b.m16301f()));
                String strM16299d = c3778b.m16299d();
                if (strM16299d != null) {
                    linkedHashMap.put("coil#disk_cache_key", strM16299d);
                }
                memoryCacheMo16062c.mo16311c(key, new MemoryCache.C3783b(bitmap, linkedHashMap));
                return true;
            }
        }
        return false;
    }
}
