package mv;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import com.alibaba.wireless.security.SecExceptionCode;
import com.bumptech.glide.ComponentCallbacks2C8299c;
import com.bumptech.glide.gifdecoder.GifDecoder;
import java.nio.ByteBuffer;
import java.util.List;
import mv.C19248g;
import p197ev.InterfaceC14304h;
import p257h4.AbstractC15033b;
import tv.AbstractC21945k;

/* renamed from: mv.c */
/* loaded from: classes.dex */
public class C19244c extends Drawable implements C19248g.b, Animatable {

    /* renamed from: a */
    public final a f56329a;

    /* renamed from: b */
    public boolean f56330b;

    /* renamed from: c */
    public boolean f56331c;

    /* renamed from: d */
    public boolean f56332d;

    /* renamed from: e */
    public boolean f56333e;

    /* renamed from: f */
    public int f56334f;

    /* renamed from: g */
    public int f56335g;

    /* renamed from: h */
    public boolean f56336h;

    /* renamed from: i */
    public Paint f56337i;

    /* renamed from: j */
    public Rect f56338j;

    /* renamed from: k */
    public List f56339k;

    /* renamed from: mv.c$a */
    /* loaded from: classes4.dex */
    public static final class a extends Drawable.ConstantState {

        /* renamed from: a */
        public final C19248g f56340a;

        public a(C19248g c19248g) {
            this.f56340a = c19248g;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return newDrawable();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new C19244c(this);
        }
    }

    public C19244c(Context context, GifDecoder gifDecoder, InterfaceC14304h interfaceC14304h, int i11, int i12, Bitmap bitmap) {
        this(new a(new C19248g(ComponentCallbacks2C8299c.m31203c(context), gifDecoder, i11, i12, interfaceC14304h, bitmap)));
    }

    private Rect getDestRect() {
        if (this.f56338j == null) {
            this.f56338j = new Rect();
        }
        return this.f56338j;
    }

    private Paint getPaint() {
        if (this.f56337i == null) {
            this.f56337i = new Paint(2);
        }
        return this.f56337i;
    }

    @Override // mv.C19248g.b
    /* renamed from: a */
    public void mo61745a() {
        if (m61746b() == null) {
            stop();
            invalidateSelf();
            return;
        }
        invalidateSelf();
        if (getFrameIndex() == getFrameCount() - 1) {
            this.f56334f++;
        }
        int i11 = this.f56335g;
        if (i11 == -1 || this.f56334f < i11) {
            return;
        }
        m61747c();
        stop();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public final Drawable.Callback m61746b() {
        Drawable.Callback callback = getCallback();
        while (callback instanceof Drawable) {
            callback = ((Drawable) callback).getCallback();
        }
        return callback;
    }

    /* renamed from: c */
    public final void m61747c() {
        List list = this.f56339k;
        if (list != null) {
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                ((AbstractC15033b) this.f56339k.get(i11)).mo38465b(this);
            }
        }
    }

    /* renamed from: d */
    public void m61748d() {
        this.f56332d = true;
        this.f56329a.f56340a.m61756a();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f56332d) {
            return;
        }
        if (this.f56336h) {
            Gravity.apply(SecExceptionCode.SEC_ERROR_SET_GLOBAL_USER_DATA, getIntrinsicWidth(), getIntrinsicHeight(), getBounds(), getDestRect());
            this.f56336h = false;
        }
        canvas.drawBitmap(this.f56329a.f56340a.m61758c(), (Rect) null, getDestRect(), getPaint());
    }

    /* renamed from: e */
    public final void m61749e() {
        this.f56334f = 0;
    }

    /* renamed from: f */
    public void m61750f(InterfaceC14304h interfaceC14304h, Bitmap bitmap) {
        this.f56329a.f56340a.m61770q(interfaceC14304h, bitmap);
    }

    /* renamed from: g */
    public final void m61751g() {
        AbstractC21945k.m70050a(!this.f56332d, "You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request.");
        if (this.f56329a.f56340a.m61761f() == 1) {
            invalidateSelf();
        } else {
            if (this.f56330b) {
                return;
            }
            this.f56330b = true;
            this.f56329a.f56340a.m61773t(this);
            invalidateSelf();
        }
    }

    public ByteBuffer getBuffer() {
        return this.f56329a.f56340a.m61757b();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f56329a;
    }

    public Bitmap getFirstFrame() {
        return this.f56329a.f56340a.m61760e();
    }

    public int getFrameCount() {
        return this.f56329a.f56340a.m61761f();
    }

    public int getFrameIndex() {
        return this.f56329a.f56340a.m61759d();
    }

    public InterfaceC14304h getFrameTransformation() {
        return this.f56329a.f56340a.m61762h();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f56329a.f56340a.m61763i();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f56329a.f56340a.m61766m();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -2;
    }

    public int getSize() {
        return this.f56329a.f56340a.m61765l();
    }

    /* renamed from: h */
    public final void m61752h() {
        this.f56330b = false;
        this.f56329a.f56340a.m61774u(this);
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f56330b;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f56336h = true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i11) {
        getPaint().setAlpha(i11);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        getPaint().setColorFilter(colorFilter);
    }

    public void setIsRunning(boolean z11) {
        this.f56330b = z11;
    }

    public void setLoopCount(int i11) {
        if (i11 <= 0 && i11 != -1 && i11 != 0) {
            throw new IllegalArgumentException("Loop count must be greater than 0, or equal to GlideDrawable.LOOP_FOREVER, or equal to GlideDrawable.LOOP_INTRINSIC");
        }
        if (i11 != 0) {
            this.f56335g = i11;
        } else {
            int iM61764j = this.f56329a.f56340a.m61764j();
            this.f56335g = iM61764j != 0 ? iM61764j : -1;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z11, boolean z12) {
        AbstractC21945k.m70050a(!this.f56332d, "Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View's visibility.");
        this.f56333e = z11;
        if (!z11) {
            m61752h();
        } else if (this.f56331c) {
            m61751g();
        }
        return super.setVisible(z11, z12);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.f56331c = true;
        m61749e();
        if (this.f56333e) {
            m61751g();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f56331c = false;
        m61752h();
    }

    public C19244c(a aVar) {
        this.f56333e = true;
        this.f56335g = -1;
        this.f56329a = (a) AbstractC21945k.m70053d(aVar);
    }
}
