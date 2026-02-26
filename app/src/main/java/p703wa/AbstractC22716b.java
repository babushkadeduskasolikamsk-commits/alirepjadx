package p703wa;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.alibaba.felin.optional.pulltorefresh.PullToRefreshBase$Mode;
import com.alibaba.felin.optional.pulltorefresh.PullToRefreshBase$Orientation;
import p549ra.AbstractC20717g;
import p549ra.AbstractC20718h;
import p549ra.AbstractC20719i;
import p549ra.AbstractC20721k;

/* renamed from: wa.b */
/* loaded from: classes4.dex */
public abstract class AbstractC22716b extends FrameLayout {

    /* renamed from: m */
    public static final Interpolator f67499m = new LinearInterpolator();

    /* renamed from: a */
    public FrameLayout f67500a;

    /* renamed from: b */
    public final ImageView f67501b;

    /* renamed from: c */
    public final ImageView f67502c;

    /* renamed from: d */
    public final ProgressBar f67503d;

    /* renamed from: e */
    public boolean f67504e;

    /* renamed from: f */
    public final TextView f67505f;

    /* renamed from: g */
    public final TextView f67506g;

    /* renamed from: h */
    public final PullToRefreshBase$Mode f67507h;

    /* renamed from: i */
    public final PullToRefreshBase$Orientation f67508i;

    /* renamed from: j */
    public CharSequence f67509j;

    /* renamed from: k */
    public CharSequence f67510k;

    /* renamed from: l */
    public CharSequence f67511l;

    /* renamed from: wa.b$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f67512a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f67513b;

        static {
            int[] iArr = new int[PullToRefreshBase$Mode.values().length];
            f67513b = iArr;
            try {
                iArr[PullToRefreshBase$Mode.PULL_FROM_END.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f67513b[PullToRefreshBase$Mode.PULL_FROM_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[PullToRefreshBase$Orientation.values().length];
            f67512a = iArr2;
            try {
                iArr2[PullToRefreshBase$Orientation.HORIZONTAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f67512a[PullToRefreshBase$Orientation.VERTICAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public AbstractC22716b(Context context, PullToRefreshBase$Mode pullToRefreshBase$Mode, PullToRefreshBase$Orientation pullToRefreshBase$Orientation, TypedArray typedArray) {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        Drawable drawable;
        super(context);
        this.f67507h = pullToRefreshBase$Mode;
        this.f67508i = pullToRefreshBase$Orientation;
        if (a.f67512a[pullToRefreshBase$Orientation.ordinal()] != 1) {
            LayoutInflater.from(context).inflate(AbstractC20718h.f61067p, this);
        } else {
            LayoutInflater.from(context).inflate(AbstractC20718h.f61066o, this);
        }
        FrameLayout frameLayout = (FrameLayout) findViewById(AbstractC20717g.f61034i);
        this.f67500a = frameLayout;
        this.f67505f = (TextView) frameLayout.findViewById(AbstractC20717g.f61046u);
        this.f67503d = (ProgressBar) this.f67500a.findViewById(AbstractC20717g.f61044s);
        this.f67506g = (TextView) this.f67500a.findViewById(AbstractC20717g.f61045t);
        this.f67501b = (ImageView) this.f67500a.findViewById(AbstractC20717g.f61042q);
        this.f67502c = (ImageView) this.f67500a.findViewById(AbstractC20717g.f61043r);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f67500a.getLayoutParams();
        int[] iArr = a.f67513b;
        if (iArr[pullToRefreshBase$Mode.ordinal()] != 1) {
            layoutParams.gravity = pullToRefreshBase$Orientation == PullToRefreshBase$Orientation.VERTICAL ? 80 : 5;
            this.f67509j = context.getString(AbstractC20719i.f61072e);
            this.f67510k = context.getString(AbstractC20719i.f61073f);
            this.f67511l = context.getString(AbstractC20719i.f61074g);
        } else {
            layoutParams.gravity = pullToRefreshBase$Orientation == PullToRefreshBase$Orientation.VERTICAL ? 48 : 3;
            this.f67509j = context.getString(AbstractC20719i.f61069b);
            this.f67510k = context.getString(AbstractC20719i.f61070c);
            this.f67511l = context.getString(AbstractC20719i.f61071d);
        }
        if (typedArray.hasValue(AbstractC20721k.f61084B2) && (drawable = typedArray.getDrawable(AbstractC20721k.f61084B2)) != null) {
            AbstractC22719e.m72332a(this, drawable);
        }
        if (typedArray.hasValue(AbstractC20721k.f61092D2)) {
            TypedValue typedValue = new TypedValue();
            typedArray.getValue(AbstractC20721k.f61092D2, typedValue);
            setTextAppearance(typedValue.data);
        }
        if (typedArray.hasValue(AbstractC20721k.f61104G2)) {
            TypedValue typedValue2 = new TypedValue();
            typedArray.getValue(AbstractC20721k.f61104G2, typedValue2);
            setSubTextAppearance(typedValue2.data);
        }
        if (typedArray.hasValue(AbstractC20721k.f61096E2) && (colorStateList2 = typedArray.getColorStateList(AbstractC20721k.f61096E2)) != null) {
            setTextColor(colorStateList2);
        }
        if (typedArray.hasValue(AbstractC20721k.f61088C2) && (colorStateList = typedArray.getColorStateList(AbstractC20721k.f61088C2)) != null) {
            setSubTextColor(colorStateList);
        }
        Drawable drawable2 = typedArray.hasValue(AbstractC20721k.f61284w2) ? typedArray.getDrawable(AbstractC20721k.f61284w2) : null;
        if (iArr[pullToRefreshBase$Mode.ordinal()] != 1) {
            if (typedArray.hasValue(AbstractC20721k.f61296z2)) {
                drawable2 = typedArray.getDrawable(AbstractC20721k.f61296z2);
            } else if (typedArray.hasValue(AbstractC20721k.f61080A2)) {
                AbstractC22718d.m72331a("ptrDrawableTop", "ptrDrawableStart");
                drawable2 = typedArray.getDrawable(AbstractC20721k.f61080A2);
            }
        } else if (typedArray.hasValue(AbstractC20721k.f61292y2)) {
            drawable2 = typedArray.getDrawable(AbstractC20721k.f61292y2);
        } else if (typedArray.hasValue(AbstractC20721k.f61288x2)) {
            AbstractC22718d.m72331a("ptrDrawableBottom", "ptrDrawableEnd");
            drawable2 = typedArray.getDrawable(AbstractC20721k.f61288x2);
        }
        setLoadingDrawable(drawable2 == null ? context.getResources().getDrawable(getDefaultDrawableResId()) : drawable2);
        m72329b();
    }

    private void setSubHeaderText(CharSequence charSequence) {
        if (this.f67506g != null) {
            if (TextUtils.isEmpty(charSequence)) {
                this.f67506g.setVisibility(8);
                return;
            }
            this.f67506g.setText(charSequence);
            if (8 == this.f67506g.getVisibility()) {
                this.f67506g.setVisibility(0);
            }
        }
    }

    private void setSubTextAppearance(int i11) {
        TextView textView = this.f67506g;
        if (textView != null) {
            textView.setTextAppearance(getContext(), i11);
        }
    }

    private void setSubTextColor(ColorStateList colorStateList) {
        TextView textView = this.f67506g;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    private void setTextAppearance(int i11) {
        TextView textView = this.f67505f;
        if (textView != null) {
            textView.setTextAppearance(getContext(), i11);
        }
        TextView textView2 = this.f67506g;
        if (textView2 != null) {
            textView2.setTextAppearance(getContext(), i11);
        }
    }

    private void setTextColor(ColorStateList colorStateList) {
        TextView textView = this.f67505f;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
        TextView textView2 = this.f67506g;
        if (textView2 != null) {
            textView2.setTextColor(colorStateList);
        }
    }

    /* renamed from: a */
    public abstract void mo72327a(Drawable drawable);

    /* renamed from: b */
    public final void m72329b() {
        TextView textView = this.f67505f;
        if (textView != null) {
            textView.setText(this.f67509j);
        }
        this.f67501b.setVisibility(0);
        if (this.f67504e) {
            ((AnimationDrawable) this.f67501b.getDrawable()).stop();
        } else {
            mo72328c();
        }
        TextView textView2 = this.f67506g;
        if (textView2 != null) {
            if (TextUtils.isEmpty(textView2.getText())) {
                this.f67506g.setVisibility(8);
            } else {
                this.f67506g.setVisibility(0);
            }
        }
    }

    /* renamed from: c */
    public abstract void mo72328c();

    public final int getContentSize() {
        return a.f67512a[this.f67508i.ordinal()] != 1 ? this.f67500a.getHeight() : this.f67500a.getWidth();
    }

    public abstract int getDefaultDrawableResId();

    public final void setHeight(int i11) {
        getLayoutParams().height = i11;
        requestLayout();
    }

    public void setLastUpdatedLabel(CharSequence charSequence) {
        setSubHeaderText(charSequence);
    }

    public final void setLoadingDrawable(Drawable drawable) {
        this.f67501b.setImageDrawable(drawable);
        this.f67504e = drawable instanceof AnimationDrawable;
        mo72327a(drawable);
    }

    public final void setLoadingDrawableRight(Drawable drawable) {
        ImageView imageView = this.f67502c;
        if (imageView != null) {
            imageView.setImageDrawable(drawable);
        }
    }

    public void setPullLabel(CharSequence charSequence) {
        this.f67509j = charSequence;
    }

    public void setRefreshingLabel(CharSequence charSequence) {
        this.f67510k = charSequence;
    }

    public void setReleaseLabel(CharSequence charSequence) {
        this.f67511l = charSequence;
    }

    public void setTextTypeface(Typeface typeface) {
        this.f67505f.setTypeface(typeface);
    }

    public final void setWidth(int i11) {
        getLayoutParams().width = i11;
        requestLayout();
    }
}
