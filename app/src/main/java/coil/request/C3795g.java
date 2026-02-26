package coil.request;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.widget.ImageView;
import androidx.paging.AbstractC2394o;
import androidx.view.Lifecycle;
import coil.decode.InterfaceC3745i;
import coil.memory.MemoryCache;
import coil.request.C3800l;
import coil.size.AbstractC3815i;
import coil.size.AbstractC3816j;
import coil.size.C3810d;
import coil.size.C3813g;
import coil.size.InterfaceC3814h;
import coil.size.Precision;
import coil.size.Scale;
import coil.size.ViewSizeResolver;
import coil.target.ImageViewTarget;
import coil.util.AbstractC3820d;
import coil.util.AbstractC3824h;
import coil.util.AbstractC3826j;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18385i0;
import okhttp3.C19729s;
import p410m6.InterfaceC19041a;
import p410m6.InterfaceC19042b;
import p425n6.InterfaceC19392b;

/* renamed from: coil.request.g */
/* loaded from: classes3.dex */
public final class C3795g {

    /* renamed from: A */
    public final Lifecycle f12971A;

    /* renamed from: B */
    public final InterfaceC3814h f12972B;

    /* renamed from: C */
    public final Scale f12973C;

    /* renamed from: D */
    public final C3800l f12974D;

    /* renamed from: E */
    public final MemoryCache.Key f12975E;

    /* renamed from: F */
    public final Integer f12976F;

    /* renamed from: G */
    public final Drawable f12977G;

    /* renamed from: H */
    public final Integer f12978H;

    /* renamed from: I */
    public final Drawable f12979I;

    /* renamed from: J */
    public final Integer f12980J;

    /* renamed from: K */
    public final Drawable f12981K;

    /* renamed from: L */
    public final C3790b f12982L;

    /* renamed from: M */
    public final C3789a f12983M;

    /* renamed from: a */
    public final Context f12984a;

    /* renamed from: b */
    public final Object f12985b;

    /* renamed from: c */
    public final InterfaceC19041a f12986c;

    /* renamed from: d */
    public final b f12987d;

    /* renamed from: e */
    public final MemoryCache.Key f12988e;

    /* renamed from: f */
    public final String f12989f;

    /* renamed from: g */
    public final Bitmap.Config f12990g;

    /* renamed from: h */
    public final ColorSpace f12991h;

    /* renamed from: i */
    public final Precision f12992i;

    /* renamed from: j */
    public final Pair f12993j;

    /* renamed from: k */
    public final InterfaceC3745i.a f12994k;

    /* renamed from: l */
    public final List f12995l;

    /* renamed from: m */
    public final InterfaceC19392b.a f12996m;

    /* renamed from: n */
    public final C19729s f12997n;

    /* renamed from: o */
    public final C3804p f12998o;

    /* renamed from: p */
    public final boolean f12999p;

    /* renamed from: q */
    public final boolean f13000q;

    /* renamed from: r */
    public final boolean f13001r;

    /* renamed from: s */
    public final boolean f13002s;

    /* renamed from: t */
    public final CachePolicy f13003t;

    /* renamed from: u */
    public final CachePolicy f13004u;

    /* renamed from: v */
    public final CachePolicy f13005v;

    /* renamed from: w */
    public final AbstractC18385i0 f13006w;

    /* renamed from: x */
    public final AbstractC18385i0 f13007x;

    /* renamed from: y */
    public final AbstractC18385i0 f13008y;

    /* renamed from: z */
    public final AbstractC18385i0 f13009z;

    /* renamed from: coil.request.g$b */
    public interface b {
        /* renamed from: a */
        void mo16093a(C3795g c3795g);

        /* renamed from: b */
        void mo16094b(C3795g c3795g);

        /* renamed from: c */
        void mo16095c(C3795g c3795g, C3792d c3792d);

        /* renamed from: d */
        void mo16096d(C3795g c3795g, C3802n c3802n);
    }

    public /* synthetic */ C3795g(Context context, Object obj, InterfaceC19041a interfaceC19041a, b bVar, MemoryCache.Key key, String str, Bitmap.Config config, ColorSpace colorSpace, Precision precision, Pair pair, InterfaceC3745i.a aVar, List list, InterfaceC19392b.a aVar2, C19729s c19729s, C3804p c3804p, boolean z11, boolean z12, boolean z13, boolean z14, CachePolicy cachePolicy, CachePolicy cachePolicy2, CachePolicy cachePolicy3, AbstractC18385i0 abstractC18385i0, AbstractC18385i0 abstractC18385i02, AbstractC18385i0 abstractC18385i03, AbstractC18385i0 abstractC18385i04, Lifecycle lifecycle, InterfaceC3814h interfaceC3814h, Scale scale, C3800l c3800l, MemoryCache.Key key2, Integer num, Drawable drawable, Integer num2, Drawable drawable2, Integer num3, Drawable drawable3, C3790b c3790b, C3789a c3789a, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, obj, interfaceC19041a, bVar, key, str, config, colorSpace, precision, pair, aVar, list, aVar2, c19729s, c3804p, z11, z12, z13, z14, cachePolicy, cachePolicy2, cachePolicy3, abstractC18385i0, abstractC18385i02, abstractC18385i03, abstractC18385i04, lifecycle, interfaceC3814h, scale, c3800l, key2, num, drawable, num2, drawable2, num3, drawable3, c3790b, c3789a);
    }

    /* renamed from: R */
    public static /* synthetic */ a m16388R(C3795g c3795g, Context context, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            context = c3795g.f12984a;
        }
        return c3795g.m16411Q(context);
    }

    /* renamed from: A */
    public final b m16395A() {
        return this.f12987d;
    }

    /* renamed from: B */
    public final MemoryCache.Key m16396B() {
        return this.f12988e;
    }

    /* renamed from: C */
    public final CachePolicy m16397C() {
        return this.f13003t;
    }

    /* renamed from: D */
    public final CachePolicy m16398D() {
        return this.f13005v;
    }

    /* renamed from: E */
    public final C3800l m16399E() {
        return this.f12974D;
    }

    /* renamed from: F */
    public final Drawable m16400F() {
        return AbstractC3824h.m16525c(this, this.f12977G, this.f12976F, this.f12983M.m16364l());
    }

    /* renamed from: G */
    public final MemoryCache.Key m16401G() {
        return this.f12975E;
    }

    /* renamed from: H */
    public final Precision m16402H() {
        return this.f12992i;
    }

    /* renamed from: I */
    public final boolean m16403I() {
        return this.f13002s;
    }

    /* renamed from: J */
    public final Scale m16404J() {
        return this.f12973C;
    }

    /* renamed from: K */
    public final InterfaceC3814h m16405K() {
        return this.f12972B;
    }

    /* renamed from: L */
    public final C3804p m16406L() {
        return this.f12998o;
    }

    /* renamed from: M */
    public final InterfaceC19041a m16407M() {
        return this.f12986c;
    }

    /* renamed from: N */
    public final AbstractC18385i0 m16408N() {
        return this.f13009z;
    }

    /* renamed from: O */
    public final List m16409O() {
        return this.f12995l;
    }

    /* renamed from: P */
    public final InterfaceC19392b.a m16410P() {
        return this.f12996m;
    }

    /* renamed from: Q */
    public final a m16411Q(Context context) {
        return new a(this, context);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3795g)) {
            return false;
        }
        C3795g c3795g = (C3795g) obj;
        if (Intrinsics.areEqual(this.f12984a, c3795g.f12984a) && Intrinsics.areEqual(this.f12985b, c3795g.f12985b) && Intrinsics.areEqual(this.f12986c, c3795g.f12986c) && Intrinsics.areEqual(this.f12987d, c3795g.f12987d) && Intrinsics.areEqual(this.f12988e, c3795g.f12988e) && Intrinsics.areEqual(this.f12989f, c3795g.f12989f) && this.f12990g == c3795g.f12990g) {
            return (Build.VERSION.SDK_INT < 26 || Intrinsics.areEqual(this.f12991h, c3795g.f12991h)) && this.f12992i == c3795g.f12992i && Intrinsics.areEqual(this.f12993j, c3795g.f12993j) && Intrinsics.areEqual(this.f12994k, c3795g.f12994k) && Intrinsics.areEqual(this.f12995l, c3795g.f12995l) && Intrinsics.areEqual(this.f12996m, c3795g.f12996m) && Intrinsics.areEqual(this.f12997n, c3795g.f12997n) && Intrinsics.areEqual(this.f12998o, c3795g.f12998o) && this.f12999p == c3795g.f12999p && this.f13000q == c3795g.f13000q && this.f13001r == c3795g.f13001r && this.f13002s == c3795g.f13002s && this.f13003t == c3795g.f13003t && this.f13004u == c3795g.f13004u && this.f13005v == c3795g.f13005v && Intrinsics.areEqual(this.f13006w, c3795g.f13006w) && Intrinsics.areEqual(this.f13007x, c3795g.f13007x) && Intrinsics.areEqual(this.f13008y, c3795g.f13008y) && Intrinsics.areEqual(this.f13009z, c3795g.f13009z) && Intrinsics.areEqual(this.f12975E, c3795g.f12975E) && Intrinsics.areEqual(this.f12976F, c3795g.f12976F) && Intrinsics.areEqual(this.f12977G, c3795g.f12977G) && Intrinsics.areEqual(this.f12978H, c3795g.f12978H) && Intrinsics.areEqual(this.f12979I, c3795g.f12979I) && Intrinsics.areEqual(this.f12980J, c3795g.f12980J) && Intrinsics.areEqual(this.f12981K, c3795g.f12981K) && Intrinsics.areEqual(this.f12971A, c3795g.f12971A) && Intrinsics.areEqual(this.f12972B, c3795g.f12972B) && this.f12973C == c3795g.f12973C && Intrinsics.areEqual(this.f12974D, c3795g.f12974D) && Intrinsics.areEqual(this.f12982L, c3795g.f12982L) && Intrinsics.areEqual(this.f12983M, c3795g.f12983M);
        }
        return false;
    }

    /* renamed from: g */
    public final boolean m16412g() {
        return this.f12999p;
    }

    /* renamed from: h */
    public final boolean m16413h() {
        return this.f13000q;
    }

    public int hashCode() {
        int iHashCode = ((this.f12984a.hashCode() * 31) + this.f12985b.hashCode()) * 31;
        InterfaceC19041a interfaceC19041a = this.f12986c;
        int iHashCode2 = (iHashCode + (interfaceC19041a != null ? interfaceC19041a.hashCode() : 0)) * 31;
        b bVar = this.f12987d;
        int iHashCode3 = (iHashCode2 + (bVar != null ? bVar.hashCode() : 0)) * 31;
        MemoryCache.Key key = this.f12988e;
        int iHashCode4 = (iHashCode3 + (key != null ? key.hashCode() : 0)) * 31;
        String str = this.f12989f;
        int iHashCode5 = (((iHashCode4 + (str != null ? str.hashCode() : 0)) * 31) + this.f12990g.hashCode()) * 31;
        ColorSpace colorSpace = this.f12991h;
        int iHashCode6 = (((iHashCode5 + (colorSpace != null ? colorSpace.hashCode() : 0)) * 31) + this.f12992i.hashCode()) * 31;
        Pair pair = this.f12993j;
        int iHashCode7 = (iHashCode6 + (pair != null ? pair.hashCode() : 0)) * 31;
        InterfaceC3745i.a aVar = this.f12994k;
        int iHashCode8 = (((((((((((((((((((((((((((((((((((((((iHashCode7 + (aVar != null ? aVar.hashCode() : 0)) * 31) + this.f12995l.hashCode()) * 31) + this.f12996m.hashCode()) * 31) + this.f12997n.hashCode()) * 31) + this.f12998o.hashCode()) * 31) + AbstractC2394o.m11299a(this.f12999p)) * 31) + AbstractC2394o.m11299a(this.f13000q)) * 31) + AbstractC2394o.m11299a(this.f13001r)) * 31) + AbstractC2394o.m11299a(this.f13002s)) * 31) + this.f13003t.hashCode()) * 31) + this.f13004u.hashCode()) * 31) + this.f13005v.hashCode()) * 31) + this.f13006w.hashCode()) * 31) + this.f13007x.hashCode()) * 31) + this.f13008y.hashCode()) * 31) + this.f13009z.hashCode()) * 31) + this.f12971A.hashCode()) * 31) + this.f12972B.hashCode()) * 31) + this.f12973C.hashCode()) * 31) + this.f12974D.hashCode()) * 31;
        MemoryCache.Key key2 = this.f12975E;
        int iHashCode9 = (iHashCode8 + (key2 != null ? key2.hashCode() : 0)) * 31;
        Integer num = this.f12976F;
        int iHashCode10 = (iHashCode9 + (num != null ? num.hashCode() : 0)) * 31;
        Drawable drawable = this.f12977G;
        int iHashCode11 = (iHashCode10 + (drawable != null ? drawable.hashCode() : 0)) * 31;
        Integer num2 = this.f12978H;
        int iHashCode12 = (iHashCode11 + (num2 != null ? num2.hashCode() : 0)) * 31;
        Drawable drawable2 = this.f12979I;
        int iHashCode13 = (iHashCode12 + (drawable2 != null ? drawable2.hashCode() : 0)) * 31;
        Integer num3 = this.f12980J;
        int iHashCode14 = (iHashCode13 + (num3 != null ? num3.hashCode() : 0)) * 31;
        Drawable drawable3 = this.f12981K;
        return ((((iHashCode14 + (drawable3 != null ? drawable3.hashCode() : 0)) * 31) + this.f12982L.hashCode()) * 31) + this.f12983M.hashCode();
    }

    /* renamed from: i */
    public final boolean m16414i() {
        return this.f13001r;
    }

    /* renamed from: j */
    public final Bitmap.Config m16415j() {
        return this.f12990g;
    }

    /* renamed from: k */
    public final ColorSpace m16416k() {
        return this.f12991h;
    }

    /* renamed from: l */
    public final Context m16417l() {
        return this.f12984a;
    }

    /* renamed from: m */
    public final Object m16418m() {
        return this.f12985b;
    }

    /* renamed from: n */
    public final AbstractC18385i0 m16419n() {
        return this.f13008y;
    }

    /* renamed from: o */
    public final InterfaceC3745i.a m16420o() {
        return this.f12994k;
    }

    /* renamed from: p */
    public final C3789a m16421p() {
        return this.f12983M;
    }

    /* renamed from: q */
    public final C3790b m16422q() {
        return this.f12982L;
    }

    /* renamed from: r */
    public final String m16423r() {
        return this.f12989f;
    }

    /* renamed from: s */
    public final CachePolicy m16424s() {
        return this.f13004u;
    }

    /* renamed from: t */
    public final Drawable m16425t() {
        return AbstractC3824h.m16525c(this, this.f12979I, this.f12978H, this.f12983M.m16358f());
    }

    /* renamed from: u */
    public final Drawable m16426u() {
        return AbstractC3824h.m16525c(this, this.f12981K, this.f12980J, this.f12983M.m16359g());
    }

    /* renamed from: v */
    public final AbstractC18385i0 m16427v() {
        return this.f13007x;
    }

    /* renamed from: w */
    public final Pair m16428w() {
        return this.f12993j;
    }

    /* renamed from: x */
    public final C19729s m16429x() {
        return this.f12997n;
    }

    /* renamed from: y */
    public final AbstractC18385i0 m16430y() {
        return this.f13006w;
    }

    /* renamed from: z */
    public final Lifecycle m16431z() {
        return this.f12971A;
    }

    public C3795g(Context context, Object obj, InterfaceC19041a interfaceC19041a, b bVar, MemoryCache.Key key, String str, Bitmap.Config config, ColorSpace colorSpace, Precision precision, Pair pair, InterfaceC3745i.a aVar, List list, InterfaceC19392b.a aVar2, C19729s c19729s, C3804p c3804p, boolean z11, boolean z12, boolean z13, boolean z14, CachePolicy cachePolicy, CachePolicy cachePolicy2, CachePolicy cachePolicy3, AbstractC18385i0 abstractC18385i0, AbstractC18385i0 abstractC18385i02, AbstractC18385i0 abstractC18385i03, AbstractC18385i0 abstractC18385i04, Lifecycle lifecycle, InterfaceC3814h interfaceC3814h, Scale scale, C3800l c3800l, MemoryCache.Key key2, Integer num, Drawable drawable, Integer num2, Drawable drawable2, Integer num3, Drawable drawable3, C3790b c3790b, C3789a c3789a) {
        this.f12984a = context;
        this.f12985b = obj;
        this.f12986c = interfaceC19041a;
        this.f12987d = bVar;
        this.f12988e = key;
        this.f12989f = str;
        this.f12990g = config;
        this.f12991h = colorSpace;
        this.f12992i = precision;
        this.f12993j = pair;
        this.f12994k = aVar;
        this.f12995l = list;
        this.f12996m = aVar2;
        this.f12997n = c19729s;
        this.f12998o = c3804p;
        this.f12999p = z11;
        this.f13000q = z12;
        this.f13001r = z13;
        this.f13002s = z14;
        this.f13003t = cachePolicy;
        this.f13004u = cachePolicy2;
        this.f13005v = cachePolicy3;
        this.f13006w = abstractC18385i0;
        this.f13007x = abstractC18385i02;
        this.f13008y = abstractC18385i03;
        this.f13009z = abstractC18385i04;
        this.f12971A = lifecycle;
        this.f12972B = interfaceC3814h;
        this.f12973C = scale;
        this.f12974D = c3800l;
        this.f12975E = key2;
        this.f12976F = num;
        this.f12977G = drawable;
        this.f12978H = num2;
        this.f12979I = drawable2;
        this.f12980J = num3;
        this.f12981K = drawable3;
        this.f12982L = c3790b;
        this.f12983M = c3789a;
    }

    /* renamed from: coil.request.g$a */
    public static final class a {

        /* renamed from: A */
        public AbstractC18385i0 f13010A;

        /* renamed from: B */
        public C3800l.a f13011B;

        /* renamed from: C */
        public MemoryCache.Key f13012C;

        /* renamed from: D */
        public Integer f13013D;

        /* renamed from: E */
        public Drawable f13014E;

        /* renamed from: F */
        public Integer f13015F;

        /* renamed from: G */
        public Drawable f13016G;

        /* renamed from: H */
        public Integer f13017H;

        /* renamed from: I */
        public Drawable f13018I;

        /* renamed from: J */
        public Lifecycle f13019J;

        /* renamed from: K */
        public InterfaceC3814h f13020K;

        /* renamed from: L */
        public Scale f13021L;

        /* renamed from: M */
        public Lifecycle f13022M;

        /* renamed from: N */
        public InterfaceC3814h f13023N;

        /* renamed from: O */
        public Scale f13024O;

        /* renamed from: a */
        public final Context f13025a;

        /* renamed from: b */
        public C3789a f13026b;

        /* renamed from: c */
        public Object f13027c;

        /* renamed from: d */
        public InterfaceC19041a f13028d;

        /* renamed from: e */
        public b f13029e;

        /* renamed from: f */
        public MemoryCache.Key f13030f;

        /* renamed from: g */
        public String f13031g;

        /* renamed from: h */
        public Bitmap.Config f13032h;

        /* renamed from: i */
        public ColorSpace f13033i;

        /* renamed from: j */
        public Precision f13034j;

        /* renamed from: k */
        public Pair f13035k;

        /* renamed from: l */
        public InterfaceC3745i.a f13036l;

        /* renamed from: m */
        public List f13037m;

        /* renamed from: n */
        public InterfaceC19392b.a f13038n;

        /* renamed from: o */
        public C19729s.a f13039o;

        /* renamed from: p */
        public Map f13040p;

        /* renamed from: q */
        public boolean f13041q;

        /* renamed from: r */
        public Boolean f13042r;

        /* renamed from: s */
        public Boolean f13043s;

        /* renamed from: t */
        public boolean f13044t;

        /* renamed from: u */
        public CachePolicy f13045u;

        /* renamed from: v */
        public CachePolicy f13046v;

        /* renamed from: w */
        public CachePolicy f13047w;

        /* renamed from: x */
        public AbstractC18385i0 f13048x;

        /* renamed from: y */
        public AbstractC18385i0 f13049y;

        /* renamed from: z */
        public AbstractC18385i0 f13050z;

        public a(Context context) {
            this.f13025a = context;
            this.f13026b = AbstractC3824h.m16524b();
            this.f13027c = null;
            this.f13028d = null;
            this.f13029e = null;
            this.f13030f = null;
            this.f13031g = null;
            this.f13032h = null;
            if (Build.VERSION.SDK_INT >= 26) {
                this.f13033i = null;
            }
            this.f13034j = null;
            this.f13035k = null;
            this.f13036l = null;
            this.f13037m = CollectionsKt.emptyList();
            this.f13038n = null;
            this.f13039o = null;
            this.f13040p = null;
            this.f13041q = true;
            this.f13042r = null;
            this.f13043s = null;
            this.f13044t = true;
            this.f13045u = null;
            this.f13046v = null;
            this.f13047w = null;
            this.f13048x = null;
            this.f13049y = null;
            this.f13050z = null;
            this.f13010A = null;
            this.f13011B = null;
            this.f13012C = null;
            this.f13013D = null;
            this.f13014E = null;
            this.f13015F = null;
            this.f13016G = null;
            this.f13017H = null;
            this.f13018I = null;
            this.f13019J = null;
            this.f13020K = null;
            this.f13021L = null;
            this.f13022M = null;
            this.f13023N = null;
            this.f13024O = null;
        }

        /* renamed from: a */
        public final C3795g m16432a() {
            Context context = this.f13025a;
            Object obj = this.f13027c;
            if (obj == null) {
                obj = C3797i.f13051a;
            }
            Object obj2 = obj;
            InterfaceC19041a interfaceC19041a = this.f13028d;
            b bVar = this.f13029e;
            MemoryCache.Key key = this.f13030f;
            String str = this.f13031g;
            Bitmap.Config configM16355c = this.f13032h;
            if (configM16355c == null) {
                configM16355c = this.f13026b.m16355c();
            }
            Bitmap.Config config = configM16355c;
            ColorSpace colorSpace = this.f13033i;
            Precision precisionM16365m = this.f13034j;
            if (precisionM16365m == null) {
                precisionM16365m = this.f13026b.m16365m();
            }
            Precision precision = precisionM16365m;
            Pair pair = this.f13035k;
            InterfaceC3745i.a aVar = this.f13036l;
            List list = this.f13037m;
            InterfaceC19392b.a aVarM16367o = this.f13038n;
            if (aVarM16367o == null) {
                aVarM16367o = this.f13026b.m16367o();
            }
            InterfaceC19392b.a aVar2 = aVarM16367o;
            C19729s.a aVar3 = this.f13039o;
            C19729s c19729sM16552w = AbstractC3826j.m16552w(aVar3 != null ? aVar3.m63276g() : null);
            Map map = this.f13040p;
            C3804p c3804pM16551v = AbstractC3826j.m16551v(map != null ? C3804p.f13082b.m16474a(map) : null);
            boolean z11 = this.f13041q;
            Boolean bool = this.f13042r;
            boolean zBooleanValue = bool != null ? bool.booleanValue() : this.f13026b.m16353a();
            Boolean bool2 = this.f13043s;
            boolean zBooleanValue2 = bool2 != null ? bool2.booleanValue() : this.f13026b.m16354b();
            boolean z12 = this.f13044t;
            CachePolicy cachePolicyM16362j = this.f13045u;
            if (cachePolicyM16362j == null) {
                cachePolicyM16362j = this.f13026b.m16362j();
            }
            CachePolicy cachePolicy = cachePolicyM16362j;
            CachePolicy cachePolicyM16357e = this.f13046v;
            if (cachePolicyM16357e == null) {
                cachePolicyM16357e = this.f13026b.m16357e();
            }
            CachePolicy cachePolicy2 = cachePolicyM16357e;
            CachePolicy cachePolicyM16363k = this.f13047w;
            if (cachePolicyM16363k == null) {
                cachePolicyM16363k = this.f13026b.m16363k();
            }
            CachePolicy cachePolicy3 = cachePolicyM16363k;
            AbstractC18385i0 abstractC18385i0M16361i = this.f13048x;
            if (abstractC18385i0M16361i == null) {
                abstractC18385i0M16361i = this.f13026b.m16361i();
            }
            AbstractC18385i0 abstractC18385i0 = abstractC18385i0M16361i;
            AbstractC18385i0 abstractC18385i0M16360h = this.f13049y;
            if (abstractC18385i0M16360h == null) {
                abstractC18385i0M16360h = this.f13026b.m16360h();
            }
            AbstractC18385i0 abstractC18385i02 = abstractC18385i0M16360h;
            AbstractC18385i0 abstractC18385i0M16356d = this.f13050z;
            if (abstractC18385i0M16356d == null) {
                abstractC18385i0M16356d = this.f13026b.m16356d();
            }
            AbstractC18385i0 abstractC18385i03 = abstractC18385i0M16356d;
            AbstractC18385i0 abstractC18385i0M16366n = this.f13010A;
            if (abstractC18385i0M16366n == null) {
                abstractC18385i0M16366n = this.f13026b.m16366n();
            }
            AbstractC18385i0 abstractC18385i04 = abstractC18385i0M16366n;
            Lifecycle lifecycleM16438g = this.f13019J;
            if (lifecycleM16438g == null && (lifecycleM16438g = this.f13022M) == null) {
                lifecycleM16438g = m16438g();
            }
            Lifecycle lifecycle = lifecycleM16438g;
            InterfaceC3814h interfaceC3814hM16440i = this.f13020K;
            if (interfaceC3814hM16440i == null && (interfaceC3814hM16440i = this.f13023N) == null) {
                interfaceC3814hM16440i = m16440i();
            }
            InterfaceC3814h interfaceC3814h = interfaceC3814hM16440i;
            Scale scaleM16439h = this.f13021L;
            if (scaleM16439h == null && (scaleM16439h = this.f13024O) == null) {
                scaleM16439h = m16439h();
            }
            Scale scale = scaleM16439h;
            C3800l.a aVar4 = this.f13011B;
            return new C3795g(context, obj2, interfaceC19041a, bVar, key, str, config, colorSpace, precision, pair, aVar, list, aVar2, c19729sM16552w, c3804pM16551v, z11, zBooleanValue, zBooleanValue2, z12, cachePolicy, cachePolicy2, cachePolicy3, abstractC18385i0, abstractC18385i02, abstractC18385i03, abstractC18385i04, lifecycle, interfaceC3814h, scale, AbstractC3826j.m16550u(aVar4 != null ? aVar4.m16463a() : null), this.f13012C, this.f13013D, this.f13014E, this.f13015F, this.f13016G, this.f13017H, this.f13018I, new C3790b(this.f13019J, this.f13020K, this.f13021L, this.f13048x, this.f13049y, this.f13050z, this.f13010A, this.f13038n, this.f13034j, this.f13032h, this.f13042r, this.f13043s, this.f13045u, this.f13046v, this.f13047w), this.f13026b, null);
        }

        /* renamed from: b */
        public final a m16433b(Object obj) {
            this.f13027c = obj;
            return this;
        }

        /* renamed from: c */
        public final a m16434c(C3789a c3789a) {
            this.f13026b = c3789a;
            m16436e();
            return this;
        }

        /* renamed from: d */
        public final a m16435d(int i11) {
            this.f13015F = Integer.valueOf(i11);
            this.f13016G = null;
            return this;
        }

        /* renamed from: e */
        public final void m16436e() {
            this.f13024O = null;
        }

        /* renamed from: f */
        public final void m16437f() {
            this.f13022M = null;
            this.f13023N = null;
            this.f13024O = null;
        }

        /* renamed from: g */
        public final Lifecycle m16438g() {
            InterfaceC19041a interfaceC19041a = this.f13028d;
            Lifecycle lifecycleM16516c = AbstractC3820d.m16516c(interfaceC19041a instanceof InterfaceC19042b ? ((InterfaceC19042b) interfaceC19041a).getView().getContext() : this.f13025a);
            return lifecycleM16516c == null ? C3794f.f12969b : lifecycleM16516c;
        }

        /* renamed from: h */
        public final Scale m16439h() {
            View view;
            InterfaceC3814h interfaceC3814h = this.f13020K;
            View view2 = null;
            ViewSizeResolver viewSizeResolver = interfaceC3814h instanceof ViewSizeResolver ? (ViewSizeResolver) interfaceC3814h : null;
            if (viewSizeResolver == null || (view = viewSizeResolver.getView()) == null) {
                InterfaceC19041a interfaceC19041a = this.f13028d;
                InterfaceC19042b interfaceC19042b = interfaceC19041a instanceof InterfaceC19042b ? (InterfaceC19042b) interfaceC19041a : null;
                if (interfaceC19042b != null) {
                    view2 = interfaceC19042b.getView();
                }
            } else {
                view2 = view;
            }
            return view2 instanceof ImageView ? AbstractC3826j.m16542m((ImageView) view2) : Scale.FIT;
        }

        /* renamed from: i */
        public final InterfaceC3814h m16440i() {
            ImageView.ScaleType scaleType;
            InterfaceC19041a interfaceC19041a = this.f13028d;
            if (!(interfaceC19041a instanceof InterfaceC19042b)) {
                return new C3810d(this.f13025a);
            }
            View view = ((InterfaceC19042b) interfaceC19041a).getView();
            return ((view instanceof ImageView) && ((scaleType = ((ImageView) view).getScaleType()) == ImageView.ScaleType.CENTER || scaleType == ImageView.ScaleType.MATRIX)) ? AbstractC3815i.m16492a(C3813g.f13098d) : AbstractC3816j.m16494b(view, false, 2, null);
        }

        /* renamed from: j */
        public final a m16441j(ImageView imageView) {
            return m16442k(new ImageViewTarget(imageView));
        }

        /* renamed from: k */
        public final a m16442k(InterfaceC19041a interfaceC19041a) {
            this.f13028d = interfaceC19041a;
            m16437f();
            return this;
        }

        public a(C3795g c3795g, Context context) {
            this.f13025a = context;
            this.f13026b = c3795g.m16421p();
            this.f13027c = c3795g.m16418m();
            this.f13028d = c3795g.m16407M();
            this.f13029e = c3795g.m16395A();
            this.f13030f = c3795g.m16396B();
            this.f13031g = c3795g.m16423r();
            this.f13032h = c3795g.m16422q().m16370c();
            if (Build.VERSION.SDK_INT >= 26) {
                this.f13033i = c3795g.m16416k();
            }
            this.f13034j = c3795g.m16422q().m16378k();
            this.f13035k = c3795g.m16428w();
            this.f13036l = c3795g.m16420o();
            this.f13037m = c3795g.m16409O();
            this.f13038n = c3795g.m16422q().m16382o();
            this.f13039o = c3795g.m16429x().m63266k();
            this.f13040p = MapsKt.toMutableMap(c3795g.m16406L().m16473a());
            this.f13041q = c3795g.m16412g();
            this.f13042r = c3795g.m16422q().m16368a();
            this.f13043s = c3795g.m16422q().m16369b();
            this.f13044t = c3795g.m16403I();
            this.f13045u = c3795g.m16422q().m16376i();
            this.f13046v = c3795g.m16422q().m16372e();
            this.f13047w = c3795g.m16422q().m16377j();
            this.f13048x = c3795g.m16422q().m16374g();
            this.f13049y = c3795g.m16422q().m16373f();
            this.f13050z = c3795g.m16422q().m16371d();
            this.f13010A = c3795g.m16422q().m16381n();
            this.f13011B = c3795g.m16399E().m16461f();
            this.f13012C = c3795g.m16401G();
            this.f13013D = c3795g.f12976F;
            this.f13014E = c3795g.f12977G;
            this.f13015F = c3795g.f12978H;
            this.f13016G = c3795g.f12979I;
            this.f13017H = c3795g.f12980J;
            this.f13018I = c3795g.f12981K;
            this.f13019J = c3795g.m16422q().m16375h();
            this.f13020K = c3795g.m16422q().m16380m();
            this.f13021L = c3795g.m16422q().m16379l();
            if (c3795g.m16417l() == context) {
                this.f13022M = c3795g.m16431z();
                this.f13023N = c3795g.m16405K();
                this.f13024O = c3795g.m16404J();
            } else {
                this.f13022M = null;
                this.f13023N = null;
                this.f13024O = null;
            }
        }
    }
}
