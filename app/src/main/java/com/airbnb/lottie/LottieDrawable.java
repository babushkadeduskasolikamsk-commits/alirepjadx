package com.airbnb.lottie;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.airbnb.lottie.configurations.reducemotion.ReducedMotionMode;
import com.airbnb.lottie.model.Font;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.Marker;
import com.airbnb.lottie.model.layer.CompositionLayer;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.KotlinVersion;
import p450o6.C19577a;
import p602s6.C21445a;
import p602s6.C21446b;
import p638u6.AbstractC22041v;
import p669v6.AbstractC22411d;
import p669v6.AbstractC22416i;
import p669v6.AbstractC22418k;
import p669v6.ChoreographerFrameCallbackC22414g;
import p669v6.ThreadFactoryC22412e;
import p699w6.C22681c;

/* loaded from: classes3.dex */
public class LottieDrawable extends Drawable implements Drawable.Callback, Animatable {

    /* renamed from: X */
    public static final boolean f13365X;

    /* renamed from: Y */
    public static final List f13366Y;

    /* renamed from: Z */
    public static final Executor f13367Z;

    /* renamed from: A */
    public final Matrix f13368A;

    /* renamed from: B */
    public Bitmap f13369B;

    /* renamed from: C */
    public Canvas f13370C;

    /* renamed from: D */
    public Rect f13371D;

    /* renamed from: E */
    public RectF f13372E;

    /* renamed from: F */
    public Paint f13373F;

    /* renamed from: G */
    public Rect f13374G;

    /* renamed from: H */
    public Rect f13375H;

    /* renamed from: I */
    public RectF f13376I;

    /* renamed from: J */
    public RectF f13377J;

    /* renamed from: K */
    public Matrix f13378K;

    /* renamed from: L */
    public float[] f13379L;

    /* renamed from: M */
    public Matrix f13380M;

    /* renamed from: N */
    public boolean f13381N;

    /* renamed from: O */
    public AsyncUpdates f13382O;

    /* renamed from: P */
    public final ValueAnimator.AnimatorUpdateListener f13383P;

    /* renamed from: Q */
    public final Semaphore f13384Q;

    /* renamed from: R */
    public Handler f13385R;

    /* renamed from: S */
    public Runnable f13386S;

    /* renamed from: V */
    public final Runnable f13387V;

    /* renamed from: W */
    public float f13388W;

    /* renamed from: a */
    public C3983i f13389a;

    /* renamed from: b */
    public final ChoreographerFrameCallbackC22414g f13390b;

    /* renamed from: c */
    public boolean f13391c;

    /* renamed from: d */
    public boolean f13392d;

    /* renamed from: e */
    public boolean f13393e;

    /* renamed from: f */
    public OnVisibleAction f13394f;

    /* renamed from: g */
    public final ArrayList f13395g;

    /* renamed from: h */
    public C21446b f13396h;

    /* renamed from: i */
    public String f13397i;

    /* renamed from: j */
    public C21445a f13398j;

    /* renamed from: k */
    public Map f13399k;

    /* renamed from: l */
    public String f13400l;

    /* renamed from: m */
    public AbstractC3967a f13401m;

    /* renamed from: n */
    public AbstractC4022t0 f13402n;

    /* renamed from: o */
    public final C3982h0 f13403o;

    /* renamed from: p */
    public boolean f13404p;

    /* renamed from: q */
    public boolean f13405q;

    /* renamed from: r */
    public CompositionLayer f13406r;

    /* renamed from: s */
    public int f13407s;

    /* renamed from: t */
    public boolean f13408t;

    /* renamed from: u */
    public boolean f13409u;

    /* renamed from: v */
    public boolean f13410v;

    /* renamed from: w */
    public boolean f13411w;

    /* renamed from: x */
    public boolean f13412x;

    /* renamed from: y */
    public RenderMode f13413y;

    /* renamed from: z */
    public boolean f13414z;

    public enum OnVisibleAction {
        NONE,
        PLAY,
        RESUME
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface RepeatMode {
    }

    /* renamed from: com.airbnb.lottie.LottieDrawable$a */
    public interface InterfaceC3966a {
        /* renamed from: a */
        void mo16666a(C3983i c3983i);
    }

    static {
        f13365X = Build.VERSION.SDK_INT <= 25;
        f13366Y = Arrays.asList("reduced motion", "reduced_motion", "reduced-motion", "reducedmotion");
        f13367Z = new ThreadPoolExecutor(0, 2, 35L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new ThreadFactoryC22412e());
    }

    public LottieDrawable() {
        ChoreographerFrameCallbackC22414g choreographerFrameCallbackC22414g = new ChoreographerFrameCallbackC22414g();
        this.f13390b = choreographerFrameCallbackC22414g;
        this.f13391c = true;
        this.f13392d = false;
        this.f13393e = false;
        this.f13394f = OnVisibleAction.NONE;
        this.f13395g = new ArrayList();
        this.f13403o = new C3982h0();
        this.f13404p = false;
        this.f13405q = true;
        this.f13407s = KotlinVersion.MAX_COMPONENT_VALUE;
        this.f13412x = false;
        this.f13413y = RenderMode.AUTOMATIC;
        this.f13414z = false;
        this.f13368A = new Matrix();
        this.f13379L = new float[9];
        this.f13381N = false;
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: com.airbnb.lottie.b0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                LottieDrawable.m16622g(this.f13417a, valueAnimator);
            }
        };
        this.f13383P = animatorUpdateListener;
        this.f13384Q = new Semaphore(1);
        this.f13387V = new Runnable() { // from class: com.airbnb.lottie.c0
            @Override // java.lang.Runnable
            public final void run() {
                LottieDrawable.m16626k(this.f13419a);
            }
        };
        this.f13388W = -3.4028235E38f;
        choreographerFrameCallbackC22414g.addUpdateListener(animatorUpdateListener);
    }

    /* renamed from: g */
    public static /* synthetic */ void m16622g(LottieDrawable lottieDrawable, ValueAnimator valueAnimator) {
        if (lottieDrawable.getAsyncUpdatesEnabled()) {
            lottieDrawable.invalidateSelf();
            return;
        }
        CompositionLayer compositionLayer = lottieDrawable.f13406r;
        if (compositionLayer != null) {
            compositionLayer.setProgress(lottieDrawable.f13390b.m71496o());
        }
    }

    @Nullable
    private Context getContext() {
        Drawable.Callback callback = getCallback();
        if (callback != null && (callback instanceof View)) {
            return ((View) callback).getContext();
        }
        return null;
    }

    private C21445a getFontAssetManager() {
        if (getCallback() == null) {
            return null;
        }
        if (this.f13398j == null) {
            C21445a c21445a = new C21445a(getCallback(), this.f13401m);
            this.f13398j = c21445a;
            String str = this.f13400l;
            if (str != null) {
                c21445a.m68873c(str);
            }
        }
        return this.f13398j;
    }

    private C21446b getImageAssetManager() {
        C21446b c21446b = this.f13396h;
        if (c21446b != null && !c21446b.m68877b(getContext())) {
            this.f13396h = null;
        }
        if (this.f13396h == null) {
            this.f13396h = new C21446b(getCallback(), this.f13397i, null, this.f13389a.m16693j());
        }
        return this.f13396h;
    }

    /* renamed from: k */
    public static /* synthetic */ void m16626k(final LottieDrawable lottieDrawable) {
        CompositionLayer compositionLayer = lottieDrawable.f13406r;
        if (compositionLayer == null) {
            return;
        }
        try {
            lottieDrawable.f13384Q.acquire();
            compositionLayer.setProgress(lottieDrawable.f13390b.m71496o());
            if (f13365X && lottieDrawable.f13381N) {
                if (lottieDrawable.f13385R == null) {
                    lottieDrawable.f13385R = new Handler(Looper.getMainLooper());
                    lottieDrawable.f13386S = new Runnable() { // from class: com.airbnb.lottie.x
                        @Override // java.lang.Runnable
                        public final void run() {
                            LottieDrawable.m16629n(this.f13667a);
                        }
                    };
                }
                lottieDrawable.f13385R.post(lottieDrawable.f13386S);
            }
        } catch (InterruptedException unused) {
        } catch (Throwable th2) {
            lottieDrawable.f13384Q.release();
            throw th2;
        }
        lottieDrawable.f13384Q.release();
    }

    /* renamed from: n */
    public static /* synthetic */ void m16629n(LottieDrawable lottieDrawable) {
        Drawable.Callback callback = lottieDrawable.getCallback();
        if (callback != null) {
            callback.invalidateDrawable(lottieDrawable);
        }
    }

    /* renamed from: A */
    public void m16632A(LottieFeatureFlag lottieFeatureFlag, boolean z11) {
        boolean zM16682a = this.f13403o.m16682a(lottieFeatureFlag, z11);
        if (this.f13389a == null || !zM16682a) {
            return;
        }
        m16659t();
    }

    /* renamed from: B */
    public void m16633B() {
        this.f13395g.clear();
        this.f13390b.m71495n();
        if (isVisible()) {
            return;
        }
        this.f13394f = OnVisibleAction.NONE;
    }

    /* renamed from: C */
    public final void m16634C(int i11, int i12) {
        Bitmap bitmap = this.f13369B;
        if (bitmap == null || bitmap.getWidth() < i11 || this.f13369B.getHeight() < i12) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i11, i12, Bitmap.Config.ARGB_8888);
            this.f13369B = bitmapCreateBitmap;
            this.f13370C.setBitmap(bitmapCreateBitmap);
            this.f13381N = true;
            return;
        }
        if (this.f13369B.getWidth() > i11 || this.f13369B.getHeight() > i12) {
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(this.f13369B, 0, 0, i11, i12);
            this.f13369B = bitmapCreateBitmap2;
            this.f13370C.setBitmap(bitmapCreateBitmap2);
            this.f13381N = true;
        }
    }

    /* renamed from: D */
    public final void m16635D() {
        if (this.f13370C != null) {
            return;
        }
        this.f13370C = new Canvas();
        this.f13377J = new RectF();
        this.f13378K = new Matrix();
        this.f13380M = new Matrix();
        this.f13371D = new Rect();
        this.f13372E = new RectF();
        this.f13373F = new C19577a();
        this.f13374G = new Rect();
        this.f13375H = new Rect();
        this.f13376I = new RectF();
    }

    /* renamed from: E */
    public Bitmap m16636E(String str) {
        C21446b imageAssetManager = getImageAssetManager();
        if (imageAssetManager != null) {
            return imageAssetManager.m68876a(str);
        }
        return null;
    }

    /* renamed from: F */
    public C3984i0 m16637F(String str) {
        C3983i c3983i = this.f13389a;
        if (c3983i == null) {
            return null;
        }
        return (C3984i0) c3983i.m16693j().get(str);
    }

    /* renamed from: G */
    public Typeface m16638G(Font font) {
        Map map = this.f13399k;
        if (map != null) {
            String family = font.getFamily();
            if (map.containsKey(family)) {
                return (Typeface) map.get(family);
            }
            String name = font.getName();
            if (map.containsKey(name)) {
                return (Typeface) map.get(name);
            }
            String str = font.getFamily() + "-" + font.getStyle();
            if (map.containsKey(str)) {
                return (Typeface) map.get(str);
            }
        }
        C21445a fontAssetManager = getFontAssetManager();
        if (fontAssetManager != null) {
            return fontAssetManager.m68872b(font);
        }
        return null;
    }

    /* renamed from: H */
    public final boolean m16639H() {
        Drawable.Callback callback = getCallback();
        if (!(callback instanceof View)) {
            return false;
        }
        if (((View) callback).getParent() instanceof ViewGroup) {
            return !((ViewGroup) r0).getClipChildren();
        }
        return false;
    }

    /* renamed from: I */
    public boolean m16640I() {
        ChoreographerFrameCallbackC22414g choreographerFrameCallbackC22414g = this.f13390b;
        if (choreographerFrameCallbackC22414g == null) {
            return false;
        }
        return choreographerFrameCallbackC22414g.isRunning();
    }

    /* renamed from: J */
    public boolean m16641J() {
        if (isVisible()) {
            return this.f13390b.isRunning();
        }
        OnVisibleAction onVisibleAction = this.f13394f;
        return onVisibleAction == OnVisibleAction.PLAY || onVisibleAction == OnVisibleAction.RESUME;
    }

    /* renamed from: K */
    public boolean m16642K() {
        return this.f13410v;
    }

    /* renamed from: L */
    public boolean m16643L() {
        return this.f13411w;
    }

    /* renamed from: M */
    public boolean m16644M(LottieFeatureFlag lottieFeatureFlag) {
        return this.f13403o.m16683b(lottieFeatureFlag);
    }

    /* renamed from: N */
    public void m16645N() {
        this.f13395g.clear();
        this.f13390b.m71503w();
        if (isVisible()) {
            return;
        }
        this.f13394f = OnVisibleAction.NONE;
    }

    /* renamed from: O */
    public void m16646O() {
        if (this.f13406r == null) {
            this.f13395g.add(new InterfaceC3966a() { // from class: com.airbnb.lottie.d0
                @Override // com.airbnb.lottie.LottieDrawable.InterfaceC3966a
                /* renamed from: a */
                public final void mo16666a(C3983i c3983i) {
                    this.f13431a.m16646O();
                }
            });
            return;
        }
        m16662w();
        if (m16658s(getContext()) || getRepeatCount() == 0) {
            if (isVisible()) {
                this.f13390b.m71504x();
                this.f13394f = OnVisibleAction.NONE;
            } else {
                this.f13394f = OnVisibleAction.PLAY;
            }
        }
        if (m16658s(getContext())) {
            return;
        }
        Marker markerForAnimationsDisabled = getMarkerForAnimationsDisabled();
        if (markerForAnimationsDisabled != null) {
            setFrame((int) markerForAnimationsDisabled.startFrame);
        } else {
            setFrame((int) (getSpeed() < 0.0f ? getMinFrame() : getMaxFrame()));
        }
        this.f13390b.m71495n();
        if (isVisible()) {
            return;
        }
        this.f13394f = OnVisibleAction.NONE;
    }

    /* renamed from: P */
    public void m16647P(Animator.AnimatorListener animatorListener) {
        this.f13390b.removeListener(animatorListener);
    }

    /* renamed from: Q */
    public final void m16648Q(Canvas canvas, CompositionLayer compositionLayer) {
        if (this.f13389a == null || compositionLayer == null) {
            return;
        }
        m16635D();
        canvas.getMatrix(this.f13378K);
        canvas.getClipBounds(this.f13371D);
        m16663x(this.f13371D, this.f13372E);
        this.f13378K.mapRect(this.f13372E);
        m16664y(this.f13372E, this.f13371D);
        if (this.f13405q) {
            this.f13377J.set(0.0f, 0.0f, getIntrinsicWidth(), getIntrinsicHeight());
        } else {
            compositionLayer.getBounds(this.f13377J, null, false);
        }
        this.f13378K.mapRect(this.f13377J);
        Rect bounds = getBounds();
        float fWidth = bounds.width() / getIntrinsicWidth();
        float fHeight = bounds.height() / getIntrinsicHeight();
        m16651T(this.f13377J, fWidth, fHeight);
        if (!m16639H()) {
            RectF rectF = this.f13377J;
            Rect rect = this.f13371D;
            rectF.intersect(rect.left, rect.top, rect.right, rect.bottom);
        }
        int iCeil = (int) Math.ceil(this.f13377J.width());
        int iCeil2 = (int) Math.ceil(this.f13377J.height());
        if (iCeil <= 0 || iCeil2 <= 0) {
            return;
        }
        m16634C(iCeil, iCeil2);
        if (this.f13381N) {
            this.f13378K.getValues(this.f13379L);
            float[] fArr = this.f13379L;
            float f11 = fArr[0];
            float f12 = fArr[4];
            this.f13368A.set(this.f13378K);
            this.f13368A.preScale(fWidth, fHeight);
            Matrix matrix = this.f13368A;
            RectF rectF2 = this.f13377J;
            matrix.postTranslate(-rectF2.left, -rectF2.top);
            this.f13368A.postScale(1.0f / f11, 1.0f / f12);
            this.f13369B.eraseColor(0);
            this.f13370C.setMatrix(AbstractC22418k.f66613a);
            this.f13370C.scale(f11, f12);
            compositionLayer.draw(this.f13370C, this.f13368A, this.f13407s, null);
            this.f13378K.invert(this.f13380M);
            this.f13380M.mapRect(this.f13376I, this.f13377J);
            m16664y(this.f13376I, this.f13375H);
        }
        this.f13374G.set(0, 0, iCeil, iCeil2);
        canvas.drawBitmap(this.f13369B, this.f13374G, this.f13375H, this.f13373F);
    }

    /* renamed from: R */
    public List m16649R(KeyPath keyPath) {
        if (this.f13406r == null) {
            AbstractC22411d.m71478c("Cannot resolve KeyPath. Composition is not set yet.");
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        this.f13406r.resolveKeyPath(keyPath, 0, arrayList, new KeyPath(new String[0]));
        return arrayList;
    }

    /* renamed from: S */
    public void m16650S() {
        if (this.f13406r == null) {
            this.f13395g.add(new InterfaceC3966a() { // from class: com.airbnb.lottie.y
                @Override // com.airbnb.lottie.LottieDrawable.InterfaceC3966a
                /* renamed from: a */
                public final void mo16666a(C3983i c3983i) {
                    this.f13668a.m16650S();
                }
            });
            return;
        }
        m16662w();
        if (m16658s(getContext()) || getRepeatCount() == 0) {
            if (isVisible()) {
                this.f13390b.m71483B();
                this.f13394f = OnVisibleAction.NONE;
            } else {
                this.f13394f = OnVisibleAction.RESUME;
            }
        }
        if (m16658s(getContext())) {
            return;
        }
        setFrame((int) (getSpeed() < 0.0f ? getMinFrame() : getMaxFrame()));
        this.f13390b.m71495n();
        if (isVisible()) {
            return;
        }
        this.f13394f = OnVisibleAction.NONE;
    }

    /* renamed from: T */
    public final void m16651T(RectF rectF, float f11, float f12) {
        rectF.set(rectF.left * f11, rectF.top * f12, rectF.right * f11, rectF.bottom * f12);
    }

    /* renamed from: U */
    public boolean m16652U(C3983i c3983i) {
        if (this.f13389a == c3983i) {
            return false;
        }
        this.f13381N = true;
        m16661v();
        this.f13389a = c3983i;
        m16659t();
        this.f13390b.m71485D(c3983i);
        setProgress(this.f13390b.getAnimatedFraction());
        Iterator it = new ArrayList(this.f13395g).iterator();
        while (it.hasNext()) {
            InterfaceC3966a interfaceC3966a = (InterfaceC3966a) it.next();
            if (interfaceC3966a != null) {
                interfaceC3966a.mo16666a(c3983i);
            }
            it.remove();
        }
        this.f13395g.clear();
        c3983i.m16705v(this.f13408t);
        m16662w();
        Drawable.Callback callback = getCallback();
        if (callback instanceof ImageView) {
            ImageView imageView = (ImageView) callback;
            imageView.setImageDrawable(null);
            imageView.setImageDrawable(this);
        }
        return true;
    }

    /* renamed from: V */
    public void m16653V(final int i11, final int i12) {
        if (this.f13389a == null) {
            this.f13395g.add(new InterfaceC3966a() { // from class: com.airbnb.lottie.w
                @Override // com.airbnb.lottie.LottieDrawable.InterfaceC3966a
                /* renamed from: a */
                public final void mo16666a(C3983i c3983i) {
                    this.f13664a.m16653V(i11, i12);
                }
            });
        } else {
            this.f13390b.m71488G(i11, i12 + 0.99f);
        }
    }

    /* renamed from: W */
    public final boolean m16654W() {
        C3983i c3983i = this.f13389a;
        if (c3983i == null) {
            return false;
        }
        float f11 = this.f13388W;
        float fM71496o = this.f13390b.m71496o();
        this.f13388W = fM71496o;
        return Math.abs(fM71496o - f11) * c3983i.m16687d() >= 50.0f;
    }

    /* renamed from: X */
    public boolean m16655X() {
        return this.f13399k == null && this.f13402n == null && this.f13389a.m16686c().m5538p() > 0;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        CompositionLayer compositionLayer = this.f13406r;
        if (compositionLayer == null) {
            return;
        }
        boolean asyncUpdatesEnabled = getAsyncUpdatesEnabled();
        if (asyncUpdatesEnabled) {
            try {
                this.f13384Q.acquire();
            } catch (InterruptedException unused) {
                if (AbstractC3973d.m16679h()) {
                    AbstractC3973d.m16674c("Drawable#draw");
                }
                if (!asyncUpdatesEnabled) {
                    return;
                }
                this.f13384Q.release();
                if (compositionLayer.getProgress() == this.f13390b.m71496o()) {
                    return;
                }
            } catch (Throwable th2) {
                if (AbstractC3973d.m16679h()) {
                    AbstractC3973d.m16674c("Drawable#draw");
                }
                if (asyncUpdatesEnabled) {
                    this.f13384Q.release();
                    if (compositionLayer.getProgress() != this.f13390b.m71496o()) {
                        f13367Z.execute(this.f13387V);
                    }
                }
                throw th2;
            }
        }
        if (AbstractC3973d.m16679h()) {
            AbstractC3973d.m16673b("Drawable#draw");
        }
        if (asyncUpdatesEnabled && m16654W()) {
            setProgress(this.f13390b.m71496o());
        }
        if (this.f13393e) {
            try {
                if (this.f13414z) {
                    m16648Q(canvas, compositionLayer);
                } else {
                    m16665z(canvas);
                }
            } catch (Throwable th3) {
                AbstractC22411d.m71477b("Lottie crashed in draw!", th3);
            }
        } else if (this.f13414z) {
            m16648Q(canvas, compositionLayer);
        } else {
            m16665z(canvas);
        }
        this.f13381N = false;
        if (AbstractC3973d.m16679h()) {
            AbstractC3973d.m16674c("Drawable#draw");
        }
        if (asyncUpdatesEnabled) {
            this.f13384Q.release();
            if (compositionLayer.getProgress() == this.f13390b.m71496o()) {
                return;
            }
            f13367Z.execute(this.f13387V);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f13407s;
    }

    public AsyncUpdates getAsyncUpdates() {
        AsyncUpdates asyncUpdates = this.f13382O;
        return asyncUpdates != null ? asyncUpdates : AbstractC3973d.m16675d();
    }

    public boolean getAsyncUpdatesEnabled() {
        return getAsyncUpdates() == AsyncUpdates.ENABLED;
    }

    public boolean getClipTextToBoundingBox() {
        return this.f13412x;
    }

    public boolean getClipToCompositionBounds() {
        return this.f13405q;
    }

    public C3983i getComposition() {
        return this.f13389a;
    }

    public int getFrame() {
        return (int) this.f13390b.m71497p();
    }

    @Nullable
    public String getImageAssetsFolder() {
        return this.f13397i;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        C3983i c3983i = this.f13389a;
        if (c3983i == null) {
            return -1;
        }
        return c3983i.m16685b().height();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        C3983i c3983i = this.f13389a;
        if (c3983i == null) {
            return -1;
        }
        return c3983i.m16685b().width();
    }

    public boolean getMaintainOriginalImageBounds() {
        return this.f13404p;
    }

    @RestrictTo
    public Marker getMarkerForAnimationsDisabled() {
        Iterator it = f13366Y.iterator();
        Marker markerM16695l = null;
        while (it.hasNext()) {
            markerM16695l = this.f13389a.m16695l((String) it.next());
            if (markerM16695l != null) {
                break;
            }
        }
        return markerM16695l;
    }

    public float getMaxFrame() {
        return this.f13390b.m71499r();
    }

    public float getMinFrame() {
        return this.f13390b.m71500s();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Nullable
    public C4016q0 getPerformanceTracker() {
        C3983i c3983i = this.f13389a;
        if (c3983i != null) {
            return c3983i.m16697n();
        }
        return null;
    }

    @FloatRange
    public float getProgress() {
        return this.f13390b.m71496o();
    }

    public RenderMode getRenderMode() {
        return this.f13414z ? RenderMode.SOFTWARE : RenderMode.HARDWARE;
    }

    public int getRepeatCount() {
        return this.f13390b.getRepeatCount();
    }

    @SuppressLint({"WrongConstant"})
    public int getRepeatMode() {
        return this.f13390b.getRepeatMode();
    }

    public float getSpeed() {
        return this.f13390b.m71501u();
    }

    @Nullable
    public AbstractC4022t0 getTextDelegate() {
        return this.f13402n;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        Drawable.Callback callback;
        if (this.f13381N) {
            return;
        }
        this.f13381N = true;
        if ((!f13365X || Looper.getMainLooper() == Looper.myLooper()) && (callback = getCallback()) != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return m16640I();
    }

    /* renamed from: q */
    public void m16656q(Animator.AnimatorListener animatorListener) {
        this.f13390b.addListener(animatorListener);
    }

    /* renamed from: r */
    public void m16657r(final KeyPath keyPath, final Object obj, final C22681c c22681c) {
        CompositionLayer compositionLayer = this.f13406r;
        if (compositionLayer == null) {
            this.f13395g.add(new InterfaceC3966a() { // from class: com.airbnb.lottie.u
                @Override // com.airbnb.lottie.LottieDrawable.InterfaceC3966a
                /* renamed from: a */
                public final void mo16666a(C3983i c3983i) {
                    this.f13621a.m16657r(keyPath, obj, c22681c);
                }
            });
            return;
        }
        boolean zIsEmpty = true;
        if (keyPath == KeyPath.COMPOSITION) {
            compositionLayer.addValueCallback(obj, c22681c);
        } else if (keyPath.getResolvedElement() != null) {
            keyPath.getResolvedElement().addValueCallback(obj, c22681c);
        } else {
            List listM16649R = m16649R(keyPath);
            for (int i11 = 0; i11 < listM16649R.size(); i11++) {
                ((KeyPath) listM16649R.get(i11)).getResolvedElement().addValueCallback(obj, c22681c);
            }
            zIsEmpty = true ^ listM16649R.isEmpty();
        }
        if (zIsEmpty) {
            invalidateSelf();
            if (obj == InterfaceC3992m0.f13480E) {
                setProgress(getProgress());
            }
        }
    }

    /* renamed from: s */
    public boolean m16658s(Context context) {
        if (this.f13392d) {
            return true;
        }
        return this.f13391c && AbstractC3973d.m16677f().mo66165a(context) == ReducedMotionMode.STANDARD_MOTION;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j11) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.scheduleDrawable(this, runnable, j11);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(@IntRange int i11) {
        this.f13407s = i11;
        invalidateSelf();
    }

    public void setApplyingOpacityToLayersEnabled(boolean z11) {
        this.f13410v = z11;
    }

    public void setApplyingShadowToLayersEnabled(boolean z11) {
        this.f13411w = z11;
    }

    public void setAsyncUpdates(@Nullable AsyncUpdates asyncUpdates) {
        this.f13382O = asyncUpdates;
    }

    public void setClipTextToBoundingBox(boolean z11) {
        if (z11 != this.f13412x) {
            this.f13412x = z11;
            invalidateSelf();
        }
    }

    public void setClipToCompositionBounds(boolean z11) {
        if (z11 != this.f13405q) {
            this.f13405q = z11;
            CompositionLayer compositionLayer = this.f13406r;
            if (compositionLayer != null) {
                compositionLayer.setClipToCompositionBounds(z11);
            }
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter colorFilter) {
        AbstractC22411d.m71478c("Use addColorFilter instead.");
    }

    public void setDefaultFontFileExtension(String str) {
        this.f13400l = str;
        C21445a fontAssetManager = getFontAssetManager();
        if (fontAssetManager != null) {
            fontAssetManager.m68873c(str);
        }
    }

    public void setFontAssetDelegate(AbstractC3967a abstractC3967a) {
        this.f13401m = abstractC3967a;
        C21445a c21445a = this.f13398j;
        if (c21445a != null) {
            c21445a.m68874d(abstractC3967a);
        }
    }

    public void setFontMap(@Nullable Map<String, Typeface> map) {
        if (map == this.f13399k) {
            return;
        }
        this.f13399k = map;
        invalidateSelf();
    }

    public void setFrame(final int i11) {
        if (this.f13389a == null) {
            this.f13395g.add(new InterfaceC3966a() { // from class: com.airbnb.lottie.g0
                @Override // com.airbnb.lottie.LottieDrawable.InterfaceC3966a
                /* renamed from: a */
                public final void mo16666a(C3983i c3983i) {
                    this.f13440a.setFrame(i11);
                }
            });
        } else {
            this.f13390b.m71486E(i11);
        }
    }

    @Deprecated
    public void setIgnoreDisabledSystemAnimations(boolean z11) {
        this.f13392d = z11;
    }

    public void setImageAssetDelegate(InterfaceC3969b interfaceC3969b) {
        C21446b c21446b = this.f13396h;
        if (c21446b != null) {
            c21446b.m68879d(interfaceC3969b);
        }
    }

    public void setImagesAssetsFolder(@Nullable String str) {
        this.f13397i = str;
    }

    public void setMaintainOriginalImageBounds(boolean z11) {
        this.f13404p = z11;
    }

    public void setMaxFrame(final int i11) {
        if (this.f13389a == null) {
            this.f13395g.add(new InterfaceC3966a() { // from class: com.airbnb.lottie.s
                @Override // com.airbnb.lottie.LottieDrawable.InterfaceC3966a
                /* renamed from: a */
                public final void mo16666a(C3983i c3983i) {
                    this.f13613a.setMaxFrame(i11);
                }
            });
        } else {
            this.f13390b.m71487F(i11 + 0.99f);
        }
    }

    public void setMaxProgress(@FloatRange final float f11) {
        C3983i c3983i = this.f13389a;
        if (c3983i == null) {
            this.f13395g.add(new InterfaceC3966a() { // from class: com.airbnb.lottie.v
                @Override // com.airbnb.lottie.LottieDrawable.InterfaceC3966a
                /* renamed from: a */
                public final void mo16666a(C3983i c3983i2) {
                    this.f13662a.setMaxProgress(f11);
                }
            });
        } else {
            this.f13390b.m71487F(AbstractC22416i.m71516i(c3983i.m16699p(), this.f13389a.m16689f(), f11));
        }
    }

    public void setMinAndMaxFrame(final String str) {
        C3983i c3983i = this.f13389a;
        if (c3983i == null) {
            this.f13395g.add(new InterfaceC3966a() { // from class: com.airbnb.lottie.r
                @Override // com.airbnb.lottie.LottieDrawable.InterfaceC3966a
                /* renamed from: a */
                public final void mo16666a(C3983i c3983i2) {
                    this.f13587a.setMinAndMaxFrame(str);
                }
            });
            return;
        }
        Marker markerM16695l = c3983i.m16695l(str);
        if (markerM16695l != null) {
            int i11 = (int) markerM16695l.startFrame;
            m16653V(i11, ((int) markerM16695l.durationFrames) + i11);
        } else {
            throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
        }
    }

    public void setMinFrame(final int i11) {
        if (this.f13389a == null) {
            this.f13395g.add(new InterfaceC3966a() { // from class: com.airbnb.lottie.t
                @Override // com.airbnb.lottie.LottieDrawable.InterfaceC3966a
                /* renamed from: a */
                public final void mo16666a(C3983i c3983i) {
                    this.f13615a.setMinFrame(i11);
                }
            });
        } else {
            this.f13390b.m71489H(i11);
        }
    }

    public void setMinProgress(final float f11) {
        C3983i c3983i = this.f13389a;
        if (c3983i == null) {
            this.f13395g.add(new InterfaceC3966a() { // from class: com.airbnb.lottie.e0
                @Override // com.airbnb.lottie.LottieDrawable.InterfaceC3966a
                /* renamed from: a */
                public final void mo16666a(C3983i c3983i2) {
                    this.f13434a.setMinProgress(f11);
                }
            });
        } else {
            setMinFrame((int) AbstractC22416i.m71516i(c3983i.m16699p(), this.f13389a.m16689f(), f11));
        }
    }

    public void setOutlineMasksAndMattes(boolean z11) {
        if (this.f13409u == z11) {
            return;
        }
        this.f13409u = z11;
        CompositionLayer compositionLayer = this.f13406r;
        if (compositionLayer != null) {
            compositionLayer.setOutlineMasksAndMattes(z11);
        }
    }

    public void setPerformanceTrackingEnabled(boolean z11) {
        this.f13408t = z11;
        C3983i c3983i = this.f13389a;
        if (c3983i != null) {
            c3983i.m16705v(z11);
        }
    }

    public void setProgress(@FloatRange final float f11) {
        if (this.f13389a == null) {
            this.f13395g.add(new InterfaceC3966a() { // from class: com.airbnb.lottie.f0
                @Override // com.airbnb.lottie.LottieDrawable.InterfaceC3966a
                /* renamed from: a */
                public final void mo16666a(C3983i c3983i) {
                    this.f13436a.setProgress(f11);
                }
            });
            return;
        }
        if (AbstractC3973d.m16679h()) {
            AbstractC3973d.m16673b("Drawable#setProgress");
        }
        this.f13390b.m71486E(this.f13389a.m16691h(f11));
        if (AbstractC3973d.m16679h()) {
            AbstractC3973d.m16674c("Drawable#setProgress");
        }
    }

    public void setRenderMode(RenderMode renderMode) {
        this.f13413y = renderMode;
        m16662w();
    }

    public void setRepeatCount(int i11) {
        this.f13390b.setRepeatCount(i11);
    }

    public void setRepeatMode(int i11) {
        this.f13390b.setRepeatMode(i11);
    }

    public void setSafeMode(boolean z11) {
        this.f13393e = z11;
    }

    public void setSpeed(float f11) {
        this.f13390b.m71490I(f11);
    }

    @Deprecated
    public void setSystemAnimationsAreEnabled(Boolean bool) {
        this.f13391c = bool.booleanValue();
    }

    public void setTextDelegate(AbstractC4022t0 abstractC4022t0) {
        this.f13402n = abstractC4022t0;
    }

    public void setUseCompositionFrameRate(boolean z11) {
        this.f13390b.m71491J(z11);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z11, boolean z12) {
        boolean zIsVisible = isVisible();
        boolean visible = super.setVisible(z11, z12);
        if (z11) {
            OnVisibleAction onVisibleAction = this.f13394f;
            if (onVisibleAction == OnVisibleAction.PLAY) {
                m16646O();
                return visible;
            }
            if (onVisibleAction == OnVisibleAction.RESUME) {
                m16650S();
                return visible;
            }
        } else {
            if (this.f13390b.isRunning()) {
                m16645N();
                this.f13394f = OnVisibleAction.RESUME;
                return visible;
            }
            if (zIsVisible) {
                this.f13394f = OnVisibleAction.NONE;
            }
        }
        return visible;
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        Drawable.Callback callback = getCallback();
        if ((callback instanceof View) && ((View) callback).isInEditMode()) {
            return;
        }
        m16646O();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        m16633B();
    }

    /* renamed from: t */
    public final void m16659t() {
        C3983i c3983i = this.f13389a;
        if (c3983i == null) {
            return;
        }
        CompositionLayer compositionLayer = new CompositionLayer(this, AbstractC22041v.m70277a(c3983i), c3983i.m16694k(), c3983i);
        this.f13406r = compositionLayer;
        if (this.f13409u) {
            compositionLayer.setOutlineMasksAndMattes(true);
        }
        this.f13406r.setClipToCompositionBounds(this.f13405q);
    }

    /* renamed from: u */
    public void m16660u() {
        this.f13395g.clear();
        this.f13390b.cancel();
        if (isVisible()) {
            return;
        }
        this.f13394f = OnVisibleAction.NONE;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.unscheduleDrawable(this, runnable);
    }

    /* renamed from: v */
    public void m16661v() {
        if (this.f13390b.isRunning()) {
            this.f13390b.cancel();
            if (!isVisible()) {
                this.f13394f = OnVisibleAction.NONE;
            }
        }
        this.f13389a = null;
        this.f13406r = null;
        this.f13396h = null;
        this.f13388W = -3.4028235E38f;
        this.f13390b.m71494m();
        invalidateSelf();
    }

    /* renamed from: w */
    public final void m16662w() {
        C3983i c3983i = this.f13389a;
        if (c3983i == null) {
            return;
        }
        this.f13414z = this.f13413y.useSoftwareRendering(Build.VERSION.SDK_INT, c3983i.m16700q(), c3983i.m16696m());
    }

    /* renamed from: x */
    public final void m16663x(Rect rect, RectF rectF) {
        rectF.set(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* renamed from: y */
    public final void m16664y(RectF rectF, Rect rect) {
        rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
    }

    /* renamed from: z */
    public final void m16665z(Canvas canvas) {
        CompositionLayer compositionLayer = this.f13406r;
        C3983i c3983i = this.f13389a;
        if (compositionLayer == null || c3983i == null) {
            return;
        }
        this.f13368A.reset();
        if (!getBounds().isEmpty()) {
            this.f13368A.preTranslate(r2.left, r2.top);
            this.f13368A.preScale(r2.width() / c3983i.m16685b().width(), r2.height() / c3983i.m16685b().height());
        }
        compositionLayer.draw(canvas, this.f13368A, this.f13407s, null);
    }

    public void setMaxFrame(final String str) {
        C3983i c3983i = this.f13389a;
        if (c3983i == null) {
            this.f13395g.add(new InterfaceC3966a() { // from class: com.airbnb.lottie.z
                @Override // com.airbnb.lottie.LottieDrawable.InterfaceC3966a
                /* renamed from: a */
                public final void mo16666a(C3983i c3983i2) {
                    this.f13669a.setMaxFrame(str);
                }
            });
            return;
        }
        Marker markerM16695l = c3983i.m16695l(str);
        if (markerM16695l != null) {
            setMaxFrame((int) (markerM16695l.startFrame + markerM16695l.durationFrames));
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
    }

    public void setMinFrame(final String str) {
        C3983i c3983i = this.f13389a;
        if (c3983i == null) {
            this.f13395g.add(new InterfaceC3966a() { // from class: com.airbnb.lottie.a0
                @Override // com.airbnb.lottie.LottieDrawable.InterfaceC3966a
                /* renamed from: a */
                public final void mo16666a(C3983i c3983i2) {
                    this.f13415a.setMinFrame(str);
                }
            });
            return;
        }
        Marker markerM16695l = c3983i.m16695l(str);
        if (markerM16695l != null) {
            setMinFrame((int) markerM16695l.startFrame);
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
    }
}
