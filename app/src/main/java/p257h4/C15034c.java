package p257h4;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import androidx.collection.C1377a;
import androidx.core.content.res.AbstractC1576a;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p541r2.AbstractC20623i;
import p613t2.AbstractC21672a;

/* renamed from: h4.c */
/* loaded from: classes3.dex */
public class C15034c extends AbstractC15038g implements Animatable {

    /* renamed from: b */
    public c f44473b;

    /* renamed from: c */
    public Context f44474c;

    /* renamed from: d */
    public ArgbEvaluator f44475d;

    /* renamed from: e */
    public d f44476e;

    /* renamed from: f */
    public Animator.AnimatorListener f44477f;

    /* renamed from: g */
    public ArrayList f44478g;

    /* renamed from: h */
    public final Drawable.Callback f44479h;

    /* renamed from: h4.c$a */
    public class a implements Drawable.Callback {
        public a() {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable drawable) {
            C15034c.this.invalidateSelf();
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(Drawable drawable, Runnable runnable, long j11) {
            C15034c.this.scheduleSelf(runnable, j11);
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            C15034c.this.unscheduleSelf(runnable);
        }
    }

    /* renamed from: h4.c$b */
    public class b extends AnimatorListenerAdapter {
        public b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ArrayList arrayList = new ArrayList(C15034c.this.f44478g);
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                ((AbstractC15033b) arrayList.get(i11)).mo38465b(C15034c.this);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            ArrayList arrayList = new ArrayList(C15034c.this.f44478g);
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                ((AbstractC15033b) arrayList.get(i11)).mo38466c(C15034c.this);
            }
        }
    }

    /* renamed from: h4.c$c */
    public static class c extends Drawable.ConstantState {

        /* renamed from: a */
        public int f44482a;

        /* renamed from: b */
        public C15039h f44483b;

        /* renamed from: c */
        public AnimatorSet f44484c;

        /* renamed from: d */
        public ArrayList f44485d;

        /* renamed from: e */
        public C1377a f44486e;

        public c(Context context, c cVar, Drawable.Callback callback, Resources resources) {
            if (cVar != null) {
                this.f44482a = cVar.f44482a;
                C15039h c15039h = cVar.f44483b;
                if (c15039h != null) {
                    Drawable.ConstantState constantState = c15039h.getConstantState();
                    if (resources != null) {
                        this.f44483b = (C15039h) constantState.newDrawable(resources);
                    } else {
                        this.f44483b = (C15039h) constantState.newDrawable();
                    }
                    C15039h c15039h2 = (C15039h) this.f44483b.mutate();
                    this.f44483b = c15039h2;
                    c15039h2.setCallback(callback);
                    this.f44483b.setBounds(cVar.f44483b.getBounds());
                    this.f44483b.setAllowCaching(false);
                }
                ArrayList arrayList = cVar.f44485d;
                if (arrayList != null) {
                    int size = arrayList.size();
                    this.f44485d = new ArrayList(size);
                    this.f44486e = new C1377a(size);
                    for (int i11 = 0; i11 < size; i11++) {
                        Animator animator = (Animator) cVar.f44485d.get(i11);
                        Animator animatorClone = animator.clone();
                        String str = (String) cVar.f44486e.get(animator);
                        animatorClone.setTarget(this.f44483b.m52555d(str));
                        this.f44485d.add(animatorClone);
                        this.f44486e.put(animatorClone, str);
                    }
                    m52528a();
                }
            }
        }

        /* renamed from: a */
        public void m52528a() {
            if (this.f44484c == null) {
                this.f44484c = new AnimatorSet();
            }
            this.f44484c.playTogether(this.f44485d);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f44482a;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            throw new IllegalStateException("No constant state support for SDK < 24.");
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            throw new IllegalStateException("No constant state support for SDK < 24.");
        }
    }

    public C15034c() {
        this(null, null, null);
    }

    /* renamed from: a */
    public static C15034c m52520a(Context context, int i11) throws XmlPullParserException, Resources.NotFoundException, IOException {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            C15034c c15034c = new C15034c(context);
            Drawable drawableM7004f = AbstractC1576a.m7004f(context.getResources(), i11, context.getTheme());
            c15034c.f44490a = drawableM7004f;
            drawableM7004f.setCallback(c15034c.f44479h);
            c15034c.f44476e = new d(c15034c.f44490a.getConstantState());
            return c15034c;
        }
        try {
            XmlResourceParser xml = context.getResources().getXml(i11);
            AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
            do {
                next = xml.next();
                if (next == 2) {
                    break;
                }
            } while (next != 1);
            if (next == 2) {
                return m52521b(context, context.getResources(), xml, attributeSetAsAttributeSet, context.getTheme());
            }
            throw new XmlPullParserException("No start tag found");
        } catch (IOException e11) {
            Log.e("AnimatedVDCompat", "parser error", e11);
            return null;
        } catch (XmlPullParserException e12) {
            Log.e("AnimatedVDCompat", "parser error", e12);
            return null;
        }
    }

    /* renamed from: b */
    public static C15034c m52521b(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        C15034c c15034c = new C15034c(context);
        c15034c.inflate(resources, xmlPullParser, attributeSet, theme);
        return c15034c;
    }

    /* renamed from: d */
    public static void m52522d(AnimatedVectorDrawable animatedVectorDrawable, AbstractC15033b abstractC15033b) {
        animatedVectorDrawable.registerAnimationCallback(abstractC15033b.m52519a());
    }

    /* renamed from: h */
    public static boolean m52523h(AnimatedVectorDrawable animatedVectorDrawable, AbstractC15033b abstractC15033b) {
        return animatedVectorDrawable.unregisterAnimationCallback(abstractC15033b.m52519a());
    }

    private void setupColorAnimator(Animator animator) {
        ArrayList<Animator> childAnimations;
        if ((animator instanceof AnimatorSet) && (childAnimations = ((AnimatorSet) animator).getChildAnimations()) != null) {
            for (int i11 = 0; i11 < childAnimations.size(); i11++) {
                setupColorAnimator(childAnimations.get(i11));
            }
        }
        if (animator instanceof ObjectAnimator) {
            ObjectAnimator objectAnimator = (ObjectAnimator) animator;
            String propertyName = objectAnimator.getPropertyName();
            if ("fillColor".equals(propertyName) || "strokeColor".equals(propertyName)) {
                if (this.f44475d == null) {
                    this.f44475d = new ArgbEvaluator();
                }
                objectAnimator.setEvaluator(this.f44475d);
            }
        }
    }

    @Override // p257h4.AbstractC15038g, android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        Drawable drawable = this.f44490a;
        if (drawable != null) {
            AbstractC21672a.m69430a(drawable, theme);
        }
    }

    /* renamed from: c */
    public void m52524c(AbstractC15033b abstractC15033b) {
        Drawable drawable = this.f44490a;
        if (drawable != null) {
            m52522d((AnimatedVectorDrawable) drawable, abstractC15033b);
            return;
        }
        if (abstractC15033b == null) {
            return;
        }
        if (this.f44478g == null) {
            this.f44478g = new ArrayList();
        }
        if (this.f44478g.contains(abstractC15033b)) {
            return;
        }
        this.f44478g.add(abstractC15033b);
        if (this.f44477f == null) {
            this.f44477f = new b();
        }
        this.f44473b.f44484c.addListener(this.f44477f);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        Drawable drawable = this.f44490a;
        if (drawable != null) {
            return AbstractC21672a.m69431b(drawable);
        }
        return false;
    }

    @Override // p257h4.AbstractC15038g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void clearColorFilter() {
        super.clearColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f44490a;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        this.f44473b.f44483b.draw(canvas);
        if (this.f44473b.f44484c.isStarted()) {
            invalidateSelf();
        }
    }

    /* renamed from: e */
    public final void m52525e() {
        Animator.AnimatorListener animatorListener = this.f44477f;
        if (animatorListener != null) {
            this.f44473b.f44484c.removeListener(animatorListener);
            this.f44477f = null;
        }
    }

    /* renamed from: f */
    public final void m52526f(String str, Animator animator) {
        animator.setTarget(this.f44473b.f44483b.m52555d(str));
        c cVar = this.f44473b;
        if (cVar.f44485d == null) {
            cVar.f44485d = new ArrayList();
            this.f44473b.f44486e = new C1377a();
        }
        this.f44473b.f44485d.add(animator);
        this.f44473b.f44486e.put(animator, str);
    }

    /* renamed from: g */
    public boolean m52527g(AbstractC15033b abstractC15033b) {
        Drawable drawable = this.f44490a;
        if (drawable != null) {
            m52523h((AnimatedVectorDrawable) drawable, abstractC15033b);
        }
        ArrayList arrayList = this.f44478g;
        if (arrayList == null || abstractC15033b == null) {
            return false;
        }
        boolean zRemove = arrayList.remove(abstractC15033b);
        if (this.f44478g.size() == 0) {
            m52525e();
        }
        return zRemove;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawable = this.f44490a;
        return drawable != null ? AbstractC21672a.m69433d(drawable) : this.f44473b.f44483b.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable = this.f44490a;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.f44473b.f44482a;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        Drawable drawable = this.f44490a;
        return drawable != null ? AbstractC21672a.m69434e(drawable) : this.f44473b.f44483b.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.f44490a == null || Build.VERSION.SDK_INT < 24) {
            return null;
        }
        return new d(this.f44490a.getConstantState());
    }

    @Override // p257h4.AbstractC15038g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.f44490a;
        return drawable != null ? drawable.getIntrinsicHeight() : this.f44473b.f44483b.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.f44490a;
        return drawable != null ? drawable.getIntrinsicWidth() : this.f44473b.f44483b.getIntrinsicWidth();
    }

    @Override // p257h4.AbstractC15038g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // p257h4.AbstractC15038g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f44490a;
        return drawable != null ? drawable.getOpacity() : this.f44473b.f44483b.getOpacity();
    }

    @Override // p257h4.AbstractC15038g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    @Override // p257h4.AbstractC15038g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int[] getState() {
        return super.getState();
    }

    @Override // p257h4.AbstractC15038g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Region getTransparentRegion() {
        return super.getTransparentRegion();
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        Drawable drawable = this.f44490a;
        if (drawable != null) {
            AbstractC21672a.m69436g(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if ("animated-vector".equals(name)) {
                    TypedArray typedArrayM65999s = AbstractC20623i.m65999s(resources, theme, attributeSet, AbstractC15032a.f44463e);
                    int resourceId = typedArrayM65999s.getResourceId(0, 0);
                    if (resourceId != 0) {
                        C15039h c15039hM52552b = C15039h.m52552b(resources, resourceId, theme);
                        c15039hM52552b.setAllowCaching(false);
                        c15039hM52552b.setCallback(this.f44479h);
                        C15039h c15039h = this.f44473b.f44483b;
                        if (c15039h != null) {
                            c15039h.setCallback(null);
                        }
                        this.f44473b.f44483b = c15039hM52552b;
                    }
                    typedArrayM65999s.recycle();
                } else if ("target".equals(name)) {
                    TypedArray typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, AbstractC15032a.f44464f);
                    String string = typedArrayObtainAttributes.getString(0);
                    int resourceId2 = typedArrayObtainAttributes.getResourceId(1, 0);
                    if (resourceId2 != 0) {
                        Context context = this.f44474c;
                        if (context == null) {
                            typedArrayObtainAttributes.recycle();
                            throw new IllegalStateException("Context can't be null when inflating animators");
                        }
                        m52526f(string, AbstractC15036e.m52538i(context, resourceId2));
                    }
                    typedArrayObtainAttributes.recycle();
                } else {
                    continue;
                }
            }
            eventType = xmlPullParser.next();
        }
        this.f44473b.m52528a();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        Drawable drawable = this.f44490a;
        return drawable != null ? AbstractC21672a.m69437h(drawable) : this.f44473b.f44483b.isAutoMirrored();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        Drawable drawable = this.f44490a;
        return drawable != null ? ((AnimatedVectorDrawable) drawable).isRunning() : this.f44473b.f44484c.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        Drawable drawable = this.f44490a;
        return drawable != null ? drawable.isStateful() : this.f44473b.f44483b.isStateful();
    }

    @Override // p257h4.AbstractC15038g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        Drawable drawable = this.f44490a;
        if (drawable != null) {
            drawable.mutate();
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        Drawable drawable = this.f44490a;
        if (drawable != null) {
            drawable.setBounds(rect);
        } else {
            this.f44473b.f44483b.setBounds(rect);
        }
    }

    @Override // p257h4.AbstractC15038g, android.graphics.drawable.Drawable
    public boolean onLevelChange(int i11) {
        Drawable drawable = this.f44490a;
        return drawable != null ? drawable.setLevel(i11) : this.f44473b.f44483b.setLevel(i11);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f44490a;
        return drawable != null ? drawable.setState(iArr) : this.f44473b.f44483b.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i11) {
        Drawable drawable = this.f44490a;
        if (drawable != null) {
            drawable.setAlpha(i11);
        } else {
            this.f44473b.f44483b.setAlpha(i11);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z11) {
        Drawable drawable = this.f44490a;
        if (drawable != null) {
            AbstractC21672a.m69439j(drawable, z11);
        } else {
            this.f44473b.f44483b.setAutoMirrored(z11);
        }
    }

    @Override // p257h4.AbstractC15038g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setChangingConfigurations(int i11) {
        super.setChangingConfigurations(i11);
    }

    @Override // p257h4.AbstractC15038g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(int i11, PorterDuff.Mode mode) {
        super.setColorFilter(i11, mode);
    }

    @Override // p257h4.AbstractC15038g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z11) {
        super.setFilterBitmap(z11);
    }

    @Override // p257h4.AbstractC15038g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f11, float f12) {
        super.setHotspot(f11, f12);
    }

    @Override // p257h4.AbstractC15038g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i11, int i12, int i13, int i14) {
        super.setHotspotBounds(i11, i12, i13, i14);
    }

    @Override // p257h4.AbstractC15038g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setState(int[] iArr) {
        return super.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i11) {
        Drawable drawable = this.f44490a;
        if (drawable != null) {
            AbstractC21672a.m69443n(drawable, i11);
        } else {
            this.f44473b.f44483b.setTint(i11);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f44490a;
        if (drawable != null) {
            AbstractC21672a.m69444o(drawable, colorStateList);
        } else {
            this.f44473b.f44483b.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f44490a;
        if (drawable != null) {
            AbstractC21672a.m69445p(drawable, mode);
        } else {
            this.f44473b.f44483b.setTintMode(mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z11, boolean z12) {
        Drawable drawable = this.f44490a;
        if (drawable != null) {
            return drawable.setVisible(z11, z12);
        }
        this.f44473b.f44483b.setVisible(z11, z12);
        return super.setVisible(z11, z12);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        Drawable drawable = this.f44490a;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).start();
        } else {
            if (this.f44473b.f44484c.isStarted()) {
                return;
            }
            this.f44473b.f44484c.start();
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        Drawable drawable = this.f44490a;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).stop();
        } else {
            this.f44473b.f44484c.end();
        }
    }

    public C15034c(Context context) {
        this(context, null, null);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f44490a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f44473b.f44483b.setColorFilter(colorFilter);
        }
    }

    /* renamed from: h4.c$d */
    public static class d extends Drawable.ConstantState {

        /* renamed from: a */
        public final Drawable.ConstantState f44487a;

        public d(Drawable.ConstantState constantState) {
            this.f44487a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.f44487a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f44487a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            C15034c c15034c = new C15034c();
            Drawable drawableNewDrawable = this.f44487a.newDrawable();
            c15034c.f44490a = drawableNewDrawable;
            drawableNewDrawable.setCallback(c15034c.f44479h);
            return c15034c;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            C15034c c15034c = new C15034c();
            Drawable drawableNewDrawable = this.f44487a.newDrawable(resources);
            c15034c.f44490a = drawableNewDrawable;
            drawableNewDrawable.setCallback(c15034c.f44479h);
            return c15034c;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            C15034c c15034c = new C15034c();
            Drawable drawableNewDrawable = this.f44487a.newDrawable(resources, theme);
            c15034c.f44490a = drawableNewDrawable;
            drawableNewDrawable.setCallback(c15034c.f44479h);
            return c15034c;
        }
    }

    public C15034c(Context context, c cVar, Resources resources) {
        this.f44475d = null;
        this.f44477f = null;
        this.f44478g = null;
        a aVar = new a();
        this.f44479h = aVar;
        this.f44474c = context;
        if (cVar != null) {
            this.f44473b = cVar;
        } else {
            this.f44473b = new c(context, cVar, aVar, resources);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        inflate(resources, xmlPullParser, attributeSet, null);
    }
}
