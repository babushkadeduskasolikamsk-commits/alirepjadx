package fusion.p228ds.atom;

import android.R;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.Property;
import android.view.View;
import com.fusion.engine.utils.AbstractC8659c;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: fusion.ds.atom.i */
/* loaded from: classes4.dex */
public final class C14600i extends View {

    /* renamed from: d */
    public static final a f43135d = new a(null);

    /* renamed from: e */
    public static final int[] f43136e = {R.attr.state_checked};

    /* renamed from: a */
    public final b f43137a;

    /* renamed from: b */
    public Drawable f43138b;

    /* renamed from: c */
    public boolean f43139c;

    /* renamed from: fusion.ds.atom.i$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: fusion.ds.atom.i$b */
    public static final class b {

        /* renamed from: a */
        public final C14600i f43140a;

        /* renamed from: b */
        public float f43141b;

        /* renamed from: c */
        public final a f43142c;

        /* renamed from: d */
        public final ObjectAnimator f43143d;

        /* renamed from: fusion.ds.atom.i$b$a */
        public static final class a extends Property {
            public a(Class cls) {
                super(cls, "position");
            }

            @Override // android.util.Property
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Float get(C14600i view) {
                Intrinsics.checkNotNullParameter(view, "view");
                return Float.valueOf(b.this.m51297c());
            }

            /* renamed from: b */
            public void m51299b(C14600i view, float f11) {
                Intrinsics.checkNotNullParameter(view, "view");
                b.this.f43141b = f11;
                view.invalidate();
            }

            @Override // android.util.Property
            public /* bridge */ /* synthetic */ void set(Object obj, Object obj2) {
                m51299b((C14600i) obj, ((Number) obj2).floatValue());
            }
        }

        public b(C14600i view) {
            Intrinsics.checkNotNullParameter(view, "view");
            this.f43140a = view;
            a aVar = new a(Float.TYPE);
            this.f43142c = aVar;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, aVar, 0.0f, 1.0f);
            objectAnimatorOfFloat.setDuration(250L);
            this.f43143d = objectAnimatorOfFloat;
        }

        /* renamed from: b */
        public final void m51296b(boolean z11) {
            if (!this.f43140a.isAttachedToWindow() || !this.f43140a.isLaidOut()) {
                this.f43141b = z11 ? 1.0f : 0.0f;
            } else if (z11) {
                this.f43143d.start();
            } else {
                this.f43143d.reverse();
            }
        }

        /* renamed from: c */
        public final float m51297c() {
            return this.f43141b;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14600i(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f43137a = new b(this);
    }

    /* renamed from: a */
    public final void m51294a(String str, ColorStateList colorStateList) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Drawable drawableM32795b = AbstractC8659c.m32795b(context, str);
        if (drawableM32795b != null) {
            drawableM32795b.setTintList(colorStateList);
        } else {
            drawableM32795b = null;
        }
        this.f43138b = drawableM32795b;
    }

    @Override // android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f43138b;
        if (drawable != null && drawable.isStateful() && drawable.setState(getDrawableState())) {
            invalidate();
        }
    }

    @Override // android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f43138b;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public int[] onCreateDrawableState(int i11) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i11 + 1);
        if (this.f43139c) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f43136e);
        }
        Intrinsics.checkNotNull(iArrOnCreateDrawableState);
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        Drawable drawable = this.f43138b;
        if (drawable != null) {
            int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
            float paddingLeft = getPaddingLeft() + ((((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - measuredHeight) * this.f43137a.m51297c());
            int paddingTop = getPaddingTop();
            drawable.setBounds((int) paddingLeft, paddingTop, (int) (measuredHeight + paddingLeft), paddingTop + measuredHeight);
            drawable.draw(canvas);
        }
    }

    public final void setSwitched(boolean z11) {
        boolean z12 = this.f43139c;
        this.f43139c = z11;
        refreshDrawableState();
        if (z12 != z11) {
            this.f43137a.m51296b(z11);
        }
    }
}
