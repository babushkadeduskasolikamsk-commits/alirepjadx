package t90;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import fusion.p228ds.structure.atoms.ShimmerShape;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.ListIterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import y90.AbstractC23167a;

/* renamed from: t90.b */
/* loaded from: classes3.dex */
public final class C21821b extends Drawable {

    /* renamed from: g */
    public static final a f64819g;

    /* renamed from: h */
    public static final ValueAnimator f64820h;

    /* renamed from: i */
    public static final HashMap f64821i;

    /* renamed from: j */
    public static final List f64822j;

    /* renamed from: a */
    public final Paint f64823a = new Paint();

    /* renamed from: b */
    public final Rect f64824b = new Rect();

    /* renamed from: c */
    public float f64825c = 1.0f;

    /* renamed from: d */
    public final RectF f64826d = new RectF();

    /* renamed from: e */
    public ShimmerShape f64827e;

    /* renamed from: f */
    public int f64828f;

    /* renamed from: t90.b$a */
    public static final class a implements ValueAnimator.AnimatorUpdateListener {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final float m69726a() {
            Object animatedValue = C21821b.f64820h.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            return ((Float) animatedValue).floatValue();
        }

        /* renamed from: b */
        public final synchronized LinearGradient m69727b(b key) {
            LinearGradient linearGradient;
            Intrinsics.checkNotNullParameter(key, "key");
            WeakReference weakReference = (WeakReference) C21821b.f64821i.get(key);
            if (weakReference != null && (linearGradient = (LinearGradient) weakReference.get()) != null) {
                return linearGradient;
            }
            LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, key.m69731c(), 0.0f, new int[]{key.m69729a(), key.m69730b(), key.m69730b(), key.m69729a()}, new float[]{0.25f, 0.499f, 0.501f, 0.75f}, Shader.TileMode.CLAMP);
            C21821b.f64821i.put(key, new WeakReference(linearGradient2));
            return linearGradient2;
        }

        /* renamed from: c */
        public final void m69728c(C21821b dr2) {
            Intrinsics.checkNotNullParameter(dr2, "dr");
            C21821b.f64822j.add(new WeakReference(dr2));
            C21821b.f64820h.start();
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            ListIterator listIterator = C21821b.f64822j.listIterator();
            while (listIterator.hasNext()) {
                C21821b c21821b = (C21821b) ((WeakReference) listIterator.next()).get();
                if (c21821b != null) {
                    c21821b.m69725h();
                } else {
                    listIterator.remove();
                }
            }
            if (C21821b.f64822j.isEmpty()) {
                C21821b.f64820h.cancel();
            }
        }

        public a() {
        }
    }

    /* renamed from: t90.b$b */
    public static final class b {

        /* renamed from: a */
        public final int f64829a;

        /* renamed from: b */
        public final int f64830b;

        /* renamed from: c */
        public final int f64831c;

        /* renamed from: d */
        public final int f64832d;

        public b(int i11, int i12, int i13, int i14) {
            this.f64829a = i11;
            this.f64830b = i12;
            this.f64831c = i13;
            this.f64832d = i14;
        }

        /* renamed from: a */
        public final int m69729a() {
            return this.f64832d;
        }

        /* renamed from: b */
        public final int m69730b() {
            return this.f64831c;
        }

        /* renamed from: c */
        public final int m69731c() {
            return this.f64829a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f64829a == bVar.f64829a && this.f64830b == bVar.f64830b && this.f64831c == bVar.f64831c && this.f64832d == bVar.f64832d;
        }

        public int hashCode() {
            return (((((this.f64829a * 31) + this.f64830b) * 31) + this.f64831c) * 31) + this.f64832d;
        }

        public String toString() {
            return "ShaderKey(width=" + this.f64829a + ", height=" + this.f64830b + ", foregroundColor=" + this.f64831c + ", backgroundColor=" + this.f64832d + ")";
        }
    }

    /* renamed from: t90.b$c */
    public /* synthetic */ class c {

        /* renamed from: a */
        public static final /* synthetic */ int[] f64833a;

        static {
            int[] iArr = new int[ShimmerShape.values().length];
            try {
                iArr[ShimmerShape.Circle.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ShimmerShape.Block.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ShimmerShape.Parent.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f64833a = iArr;
        }
    }

    static {
        a aVar = new a(null);
        f64819g = aVar;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(-1.0f, 1.0f);
        valueAnimatorOfFloat.setRepeatMode(1);
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setDuration(1600L);
        valueAnimatorOfFloat.addUpdateListener(aVar);
        f64820h = valueAnimatorOfFloat;
        f64821i = new HashMap();
        f64822j = new ArrayList();
    }

    public C21821b() {
        f64819g.m69728c(this);
        this.f64827e = ShimmerShape.Block;
        this.f64828f = -1;
    }

    /* renamed from: f */
    public static final float m69722f(int i11, Context context) {
        return i11 / context.getResources().getDisplayMetrics().density;
    }

    /* renamed from: g */
    public static final double m69723g(double d11, Context context) {
        return d11 * context.getResources().getDisplayMetrics().density;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        canvas.save();
        this.f64826d.set(getBounds());
        Rect rect = this.f64824b;
        canvas.translate(rect.left, rect.top);
        RectF rectF = this.f64826d;
        Rect rect2 = this.f64824b;
        rectF.offset(-rect2.left, -rect2.top);
        float fM69726a = f64819g.m69726a() * this.f64824b.width();
        canvas.translate(fM69726a, 0.0f);
        this.f64826d.offset(-fM69726a, 0.0f);
        int i11 = c.f64833a[this.f64827e.ordinal()];
        if (i11 == 1) {
            canvas.drawOval(this.f64826d, this.f64823a);
        } else if (i11 == 2) {
            RectF rectF2 = this.f64826d;
            float f11 = this.f64825c;
            canvas.drawRoundRect(rectF2, f11, f11, this.f64823a);
        } else if (i11 == 3) {
            canvas.drawRect(this.f64826d, this.f64823a);
        }
        canvas.restore();
    }

    /* renamed from: e */
    public final void m69724e(Context context, Rect rootRect) {
        int i11;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rootRect, "rootRect");
        this.f64824b.set(rootRect);
        this.f64825c = (float) m69723g(AbstractC23167a.m73434a(m69722f(Math.max(rootRect.width(), rootRect.height()), context)), context);
        int i12 = c.f64833a[this.f64827e.ordinal()];
        if (i12 == 1 || i12 == 2) {
            i11 = -1117450;
        } else {
            if (i12 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            i11 = 0;
        }
        this.f64823a.setShader(f64819g.m69727b(new b(rootRect.width(), rootRect.height(), this.f64828f, i11)));
    }

    public final int getColor() {
        return this.f64828f;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -1;
    }

    @NotNull
    public final ShimmerShape getShape() {
        return this.f64827e;
    }

    /* renamed from: h */
    public final void m69725h() {
        invalidateSelf();
    }

    public final void setColor(int i11) {
        this.f64828f = i11;
        invalidateSelf();
    }

    public final void setShape(@NotNull ShimmerShape value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f64827e = value;
        invalidateSelf();
    }

    @NotNull
    public final Drawable getDrawable() {
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i11) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter colorFilter) {
    }
}
