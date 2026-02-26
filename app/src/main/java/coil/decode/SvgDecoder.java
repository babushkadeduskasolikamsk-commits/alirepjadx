package coil.decode;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import androidx.paging.AbstractC2394o;
import coil.ImageLoader;
import coil.decode.InterfaceC3745i;
import coil.fetch.C3776k;
import coil.request.AbstractC3803o;
import coil.request.C3799k;
import coil.size.AbstractC3808b;
import coil.size.C3813g;
import coil.size.Scale;
import coil.util.AbstractC3825i;
import com.caverock.androidsvg.C8541d;
import com.caverock.androidsvg.SVG;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.p369io.CloseableKt;
import kotlinx.coroutines.InterruptibleKt;
import okio.InterfaceC19785g;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes3.dex */
public final class SvgDecoder implements InterfaceC3745i {

    /* renamed from: d */
    public static final C3735a f12754d = new C3735a(null);

    /* renamed from: a */
    public final AbstractC3751o f12755a;

    /* renamed from: b */
    public final C3799k f12756b;

    /* renamed from: c */
    public final boolean f12757c;

    /* renamed from: coil.decode.SvgDecoder$a */
    public static final class C3735a {
        public /* synthetic */ C3735a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C3735a() {
        }
    }

    public SvgDecoder(AbstractC3751o abstractC3751o, C3799k c3799k, boolean z11) {
        this.f12755a = abstractC3751o;
        this.f12756b = c3799k;
        this.f12757c = z11;
    }

    @Override // coil.decode.InterfaceC3745i
    /* renamed from: a */
    public Object mo16133a(Continuation continuation) {
        return InterruptibleKt.m58196c(null, new Function0<C3743g>() { // from class: coil.decode.SvgDecoder$decode$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C3743g invoke() {
                float fM32016h;
                float fM32014f;
                int iRoundToInt;
                int iRoundToInt2;
                InterfaceC19785g interfaceC19785gMo16165b = this.this$0.f12755a.mo16165b();
                try {
                    SVG svgM32004l = SVG.m32004l(interfaceC19785gMo16165b.mo63812c2());
                    CloseableKt.closeFinally(interfaceC19785gMo16165b, null);
                    RectF rectFM32015g = svgM32004l.m32015g();
                    if (!this.this$0.m16144f() || rectFM32015g == null) {
                        fM32016h = svgM32004l.m32016h();
                        fM32014f = svgM32004l.m32014f();
                    } else {
                        fM32016h = rectFM32015g.width();
                        fM32014f = rectFM32015g.height();
                    }
                    SvgDecoder svgDecoder = this.this$0;
                    Pair pairM16143e = svgDecoder.m16143e(fM32016h, fM32014f, svgDecoder.f12756b.m16456n());
                    float fFloatValue = ((Number) pairM16143e.component1()).floatValue();
                    float fFloatValue2 = ((Number) pairM16143e.component2()).floatValue();
                    if (fM32016h <= 0.0f || fM32014f <= 0.0f) {
                        iRoundToInt = MathKt.roundToInt(fFloatValue);
                        iRoundToInt2 = MathKt.roundToInt(fFloatValue2);
                    } else {
                        float fM16155d = C3744h.m16155d(fM32016h, fM32014f, fFloatValue, fFloatValue2, this.this$0.f12756b.m16456n());
                        iRoundToInt = (int) (fM16155d * fM32016h);
                        iRoundToInt2 = (int) (fM16155d * fM32014f);
                    }
                    if (rectFM32015g == null && fM32016h > 0.0f && fM32014f > 0.0f) {
                        svgM32004l.m32027x(0.0f, 0.0f, fM32016h, fM32014f);
                    }
                    svgM32004l.m32028y("100%");
                    svgM32004l.m32026w("100%");
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iRoundToInt, iRoundToInt2, AbstractC3825i.m16529d(this.this$0.f12756b.m16448f()));
                    Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(width, height, config)");
                    String strM16472a = AbstractC3803o.m16472a(this.this$0.f12756b.m16454l());
                    svgM32004l.m32021r(new Canvas(bitmapCreateBitmap), strM16472a != null ? new C8541d().m32236a(strM16472a) : null);
                    return new C3743g(new BitmapDrawable(this.this$0.f12756b.m16449g().getResources(), bitmapCreateBitmap), true);
                } finally {
                }
            }
        }, continuation, 1, null);
    }

    /* renamed from: e */
    public final Pair m16143e(float f11, float f12, Scale scale) {
        if (!AbstractC3808b.m16486a(this.f12756b.m16457o())) {
            C3813g c3813gM16457o = this.f12756b.m16457o();
            return TuplesKt.m57998to(Float.valueOf(AbstractC3825i.m16528c(c3813gM16457o.m16488a(), scale)), Float.valueOf(AbstractC3825i.m16528c(c3813gM16457o.m16489b(), scale)));
        }
        if (f11 <= 0.0f) {
            f11 = 512.0f;
        }
        if (f12 <= 0.0f) {
            f12 = 512.0f;
        }
        return TuplesKt.m57998to(Float.valueOf(f11), Float.valueOf(f12));
    }

    /* renamed from: f */
    public final boolean m16144f() {
        return this.f12757c;
    }

    /* renamed from: coil.decode.SvgDecoder$b */
    public static final class C3736b implements InterfaceC3745i.a {

        /* renamed from: a */
        public final boolean f12758a;

        public C3736b(boolean z11) {
            this.f12758a = z11;
        }

        @Override // coil.decode.InterfaceC3745i.a
        /* renamed from: a */
        public InterfaceC3745i mo16139a(C3776k c3776k, C3799k c3799k, ImageLoader imageLoader) {
            if (m16145b(c3776k)) {
                return new SvgDecoder(c3776k.m16284c(), c3799k, this.f12758a);
            }
            return null;
        }

        /* renamed from: b */
        public final boolean m16145b(C3776k c3776k) {
            return Intrinsics.areEqual(c3776k.m16283b(), "image/svg+xml") || AbstractC3755s.m16176a(C3744h.f12763a, c3776k.m16284c().mo16165b());
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C3736b) && this.f12758a == ((C3736b) obj).f12758a;
        }

        public int hashCode() {
            return AbstractC2394o.m11299a(this.f12758a);
        }

        public /* synthetic */ C3736b(boolean z11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? true : z11);
        }
    }
}
