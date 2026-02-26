package com.airbnb.lottie;

import android.animation.Animator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import androidx.appcompat.widget.AppCompatImageView;
import com.airbnb.lottie.model.KeyPath;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import p315j$.util.Objects;
import p404m0.AbstractC19008a;
import p669v6.AbstractC22411d;
import p669v6.AbstractC22418k;
import p699w6.C22681c;

/* loaded from: classes3.dex */
public class LottieAnimationView extends AppCompatImageView {

    /* renamed from: q */
    public static final InterfaceC3986j0 f13342q = new InterfaceC3986j0() { // from class: com.airbnb.lottie.f
        @Override // com.airbnb.lottie.InterfaceC3986j0
        public final void onResult(Object obj) {
            LottieAnimationView.m16587d((Throwable) obj);
        }
    };

    /* renamed from: d */
    public final InterfaceC3986j0 f13343d;

    /* renamed from: e */
    public final InterfaceC3986j0 f13344e;

    /* renamed from: f */
    public InterfaceC3986j0 f13345f;

    /* renamed from: g */
    public int f13346g;

    /* renamed from: h */
    public final LottieDrawable f13347h;

    /* renamed from: i */
    public String f13348i;

    /* renamed from: j */
    public int f13349j;

    /* renamed from: k */
    public boolean f13350k;

    /* renamed from: l */
    public boolean f13351l;

    /* renamed from: m */
    public boolean f13352m;

    /* renamed from: n */
    public final Set f13353n;

    /* renamed from: o */
    public final Set f13354o;

    /* renamed from: p */
    public C4004p0 f13355p;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C3963a();

        /* renamed from: a */
        public String f13356a;

        /* renamed from: b */
        public int f13357b;

        /* renamed from: c */
        public float f13358c;

        /* renamed from: d */
        public boolean f13359d;

        /* renamed from: e */
        public String f13360e;

        /* renamed from: f */
        public int f13361f;

        /* renamed from: g */
        public int f13362g;

        /* renamed from: com.airbnb.lottie.LottieAnimationView$SavedState$a */
        public class C3963a implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i11) {
                return new SavedState[i11];
            }
        }

        public /* synthetic */ SavedState(Parcel parcel, AbstractC3981h abstractC3981h) {
            this(parcel);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            super.writeToParcel(parcel, i11);
            parcel.writeString(this.f13356a);
            parcel.writeFloat(this.f13358c);
            parcel.writeInt(this.f13359d ? 1 : 0);
            parcel.writeString(this.f13360e);
            parcel.writeInt(this.f13361f);
            parcel.writeInt(this.f13362g);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.f13356a = parcel.readString();
            this.f13358c = parcel.readFloat();
            this.f13359d = parcel.readInt() == 1;
            this.f13360e = parcel.readString();
            this.f13361f = parcel.readInt();
            this.f13362g = parcel.readInt();
        }
    }

    public enum UserActionTaken {
        SET_ANIMATION,
        SET_PROGRESS,
        SET_REPEAT_MODE,
        SET_REPEAT_COUNT,
        SET_IMAGE_ASSETS,
        PLAY_OPTION
    }

    /* renamed from: com.airbnb.lottie.LottieAnimationView$a */
    public static class C3964a implements InterfaceC3986j0 {

        /* renamed from: a */
        public final WeakReference f13363a;

        public C3964a(LottieAnimationView lottieAnimationView) {
            this.f13363a = new WeakReference(lottieAnimationView);
        }

        @Override // com.airbnb.lottie.InterfaceC3986j0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onResult(Throwable th2) {
            LottieAnimationView lottieAnimationView = (LottieAnimationView) this.f13363a.get();
            if (lottieAnimationView == null) {
                return;
            }
            if (lottieAnimationView.f13346g != 0) {
                lottieAnimationView.setImageResource(lottieAnimationView.f13346g);
            }
            (lottieAnimationView.f13345f == null ? LottieAnimationView.f13342q : lottieAnimationView.f13345f).onResult(th2);
        }
    }

    /* renamed from: com.airbnb.lottie.LottieAnimationView$b */
    public static class C3965b implements InterfaceC3986j0 {

        /* renamed from: a */
        public final WeakReference f13364a;

        public C3965b(LottieAnimationView lottieAnimationView) {
            this.f13364a = new WeakReference(lottieAnimationView);
        }

        @Override // com.airbnb.lottie.InterfaceC3986j0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onResult(C3983i c3983i) {
            LottieAnimationView lottieAnimationView = (LottieAnimationView) this.f13364a.get();
            if (lottieAnimationView == null) {
                return;
            }
            lottieAnimationView.setComposition(c3983i);
        }
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f13343d = new C3965b(this);
        this.f13344e = new C3964a(this);
        this.f13346g = 0;
        this.f13347h = new LottieDrawable();
        this.f13350k = false;
        this.f13351l = false;
        this.f13352m = true;
        this.f13353n = new HashSet();
        this.f13354o = new HashSet();
        m16603r(attributeSet, i11);
    }

    /* renamed from: c */
    public static /* synthetic */ C4000n0 m16586c(LottieAnimationView lottieAnimationView, String str) {
        return lottieAnimationView.f13352m ? AbstractC4015q.m16796l(lottieAnimationView.getContext(), str) : AbstractC4015q.m16797m(lottieAnimationView.getContext(), str, null);
    }

    /* renamed from: d */
    public static /* synthetic */ void m16587d(Throwable th2) {
        if (!AbstractC22418k.m71530k(th2)) {
            throw new IllegalStateException("Unable to parse composition", th2);
        }
        AbstractC22411d.m71479d("Unable to load composition.", th2);
    }

    /* renamed from: e */
    public static /* synthetic */ C4000n0 m16588e(LottieAnimationView lottieAnimationView, int i11) {
        return lottieAnimationView.f13352m ? AbstractC4015q.m16808x(lottieAnimationView.getContext(), i11) : AbstractC4015q.m16809y(lottieAnimationView.getContext(), i11, null);
    }

    private void setCompositionTask(C4004p0 c4004p0) {
        C4000n0 c4000n0M16722e = c4004p0.m16722e();
        LottieDrawable lottieDrawable = this.f13347h;
        if (c4000n0M16722e != null && lottieDrawable == getDrawable() && lottieDrawable.getComposition() == c4000n0M16722e.m16717b()) {
            return;
        }
        this.f13353n.add(UserActionTaken.SET_ANIMATION);
        m16599n();
        m16598m();
        this.f13355p = c4004p0.m16721d(this.f13343d).m16720c(this.f13344e);
    }

    /* renamed from: A */
    public final void m16592A() {
        boolean zM16604s = m16604s();
        setImageDrawable(null);
        setImageDrawable(this.f13347h);
        if (zM16604s) {
            this.f13347h.m16650S();
        }
    }

    /* renamed from: B */
    public final void m16593B(float f11, boolean z11) {
        if (z11) {
            this.f13353n.add(UserActionTaken.SET_PROGRESS);
        }
        this.f13347h.setProgress(f11);
    }

    public AsyncUpdates getAsyncUpdates() {
        return this.f13347h.getAsyncUpdates();
    }

    public boolean getAsyncUpdatesEnabled() {
        return this.f13347h.getAsyncUpdatesEnabled();
    }

    public boolean getClipTextToBoundingBox() {
        return this.f13347h.getClipTextToBoundingBox();
    }

    public boolean getClipToCompositionBounds() {
        return this.f13347h.getClipToCompositionBounds();
    }

    @Nullable
    public C3983i getComposition() {
        Drawable drawable = getDrawable();
        LottieDrawable lottieDrawable = this.f13347h;
        if (drawable == lottieDrawable) {
            return lottieDrawable.getComposition();
        }
        return null;
    }

    public long getDuration() {
        C3983i composition = getComposition();
        if (composition != null) {
            return (long) composition.m16687d();
        }
        return 0L;
    }

    public int getFrame() {
        return this.f13347h.getFrame();
    }

    @Nullable
    public String getImageAssetsFolder() {
        return this.f13347h.getImageAssetsFolder();
    }

    public boolean getMaintainOriginalImageBounds() {
        return this.f13347h.getMaintainOriginalImageBounds();
    }

    public float getMaxFrame() {
        return this.f13347h.getMaxFrame();
    }

    public float getMinFrame() {
        return this.f13347h.getMinFrame();
    }

    @Nullable
    public C4016q0 getPerformanceTracker() {
        return this.f13347h.getPerformanceTracker();
    }

    @FloatRange
    public float getProgress() {
        return this.f13347h.getProgress();
    }

    public RenderMode getRenderMode() {
        return this.f13347h.getRenderMode();
    }

    public int getRepeatCount() {
        return this.f13347h.getRepeatCount();
    }

    public int getRepeatMode() {
        return this.f13347h.getRepeatMode();
    }

    public float getSpeed() {
        return this.f13347h.getSpeed();
    }

    /* renamed from: i */
    public void m16594i(Animator.AnimatorListener animatorListener) {
        this.f13347h.m16656q(animatorListener);
    }

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
        Drawable drawable = getDrawable();
        if ((drawable instanceof LottieDrawable) && ((LottieDrawable) drawable).getRenderMode() == RenderMode.SOFTWARE) {
            this.f13347h.invalidateSelf();
        }
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable drawable2 = getDrawable();
        LottieDrawable lottieDrawable = this.f13347h;
        if (drawable2 == lottieDrawable) {
            super.invalidateDrawable(lottieDrawable);
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    /* renamed from: j */
    public boolean m16595j(InterfaceC3990l0 interfaceC3990l0) {
        C3983i composition = getComposition();
        if (composition != null) {
            interfaceC3990l0.mo16714a(composition);
        }
        return this.f13354o.add(interfaceC3990l0);
    }

    /* renamed from: k */
    public void m16596k(KeyPath keyPath, Object obj, C22681c c22681c) {
        this.f13347h.m16657r(keyPath, obj, c22681c);
    }

    /* renamed from: l */
    public void m16597l() {
        this.f13351l = false;
        this.f13353n.add(UserActionTaken.PLAY_OPTION);
        this.f13347h.m16660u();
    }

    /* renamed from: m */
    public final void m16598m() {
        C4004p0 c4004p0 = this.f13355p;
        if (c4004p0 != null) {
            c4004p0.m16728k(this.f13343d);
            this.f13355p.m16727j(this.f13344e);
        }
    }

    /* renamed from: n */
    public final void m16599n() {
        this.f13347h.m16661v();
    }

    /* renamed from: o */
    public void m16600o(boolean z11) {
        this.f13347h.m16632A(LottieFeatureFlag.MergePathsApi19, z11);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isInEditMode() || !this.f13351l) {
            return;
        }
        this.f13347h.m16646O();
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        int i11;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f13348i = savedState.f13356a;
        Set set = this.f13353n;
        UserActionTaken userActionTaken = UserActionTaken.SET_ANIMATION;
        if (!set.contains(userActionTaken) && !TextUtils.isEmpty(this.f13348i)) {
            setAnimation(this.f13348i);
        }
        this.f13349j = savedState.f13357b;
        if (!this.f13353n.contains(userActionTaken) && (i11 = this.f13349j) != 0) {
            setAnimation(i11);
        }
        if (!this.f13353n.contains(UserActionTaken.SET_PROGRESS)) {
            m16593B(savedState.f13358c, false);
        }
        if (!this.f13353n.contains(UserActionTaken.PLAY_OPTION) && savedState.f13359d) {
            m16606u();
        }
        if (!this.f13353n.contains(UserActionTaken.SET_IMAGE_ASSETS)) {
            setImageAssetsFolder(savedState.f13360e);
        }
        if (!this.f13353n.contains(UserActionTaken.SET_REPEAT_MODE)) {
            setRepeatMode(savedState.f13361f);
        }
        if (this.f13353n.contains(UserActionTaken.SET_REPEAT_COUNT)) {
            return;
        }
        setRepeatCount(savedState.f13362g);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f13356a = this.f13348i;
        savedState.f13357b = this.f13349j;
        savedState.f13358c = this.f13347h.getProgress();
        savedState.f13359d = this.f13347h.m16641J();
        savedState.f13360e = this.f13347h.getImageAssetsFolder();
        savedState.f13361f = this.f13347h.getRepeatMode();
        savedState.f13362g = this.f13347h.getRepeatCount();
        return savedState;
    }

    /* renamed from: p */
    public final C4004p0 m16601p(final String str) {
        return isInEditMode() ? new C4004p0(new Callable() { // from class: com.airbnb.lottie.e
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return LottieAnimationView.m16586c(this.f13432a, str);
            }
        }, true) : this.f13352m ? AbstractC4015q.m16794j(getContext(), str) : AbstractC4015q.m16795k(getContext(), str, null);
    }

    /* renamed from: q */
    public final C4004p0 m16602q(final int i11) {
        return isInEditMode() ? new C4004p0(new Callable() { // from class: com.airbnb.lottie.g
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return LottieAnimationView.m16588e(this.f13438a, i11);
            }
        }, true) : this.f13352m ? AbstractC4015q.m16806v(getContext(), i11) : AbstractC4015q.m16807w(getContext(), i11, null);
    }

    /* renamed from: r */
    public final void m16603r(AttributeSet attributeSet, int i11) {
        String string;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, AbstractC4018r0.f13589a, i11, 0);
        this.f13352m = typedArrayObtainStyledAttributes.getBoolean(AbstractC4018r0.f13594f, true);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(AbstractC4018r0.f13606r);
        boolean zHasValue2 = typedArrayObtainStyledAttributes.hasValue(AbstractC4018r0.f13601m);
        boolean zHasValue3 = typedArrayObtainStyledAttributes.hasValue(AbstractC4018r0.f13611w);
        if (zHasValue && zHasValue2) {
            throw new IllegalArgumentException("lottie_rawRes and lottie_fileName cannot be used at the same time. Please use only one at once.");
        }
        if (zHasValue) {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(AbstractC4018r0.f13606r, 0);
            if (resourceId != 0) {
                setAnimation(resourceId);
            }
        } else if (zHasValue2) {
            String string2 = typedArrayObtainStyledAttributes.getString(AbstractC4018r0.f13601m);
            if (string2 != null) {
                setAnimation(string2);
            }
        } else if (zHasValue3 && (string = typedArrayObtainStyledAttributes.getString(AbstractC4018r0.f13611w)) != null) {
            setAnimationFromUrl(string);
        }
        setFallbackResource(typedArrayObtainStyledAttributes.getResourceId(AbstractC4018r0.f13600l, 0));
        if (typedArrayObtainStyledAttributes.getBoolean(AbstractC4018r0.f13593e, false)) {
            this.f13351l = true;
        }
        if (typedArrayObtainStyledAttributes.getBoolean(AbstractC4018r0.f13604p, false)) {
            this.f13347h.setRepeatCount(-1);
        }
        if (typedArrayObtainStyledAttributes.hasValue(AbstractC4018r0.f13609u)) {
            setRepeatMode(typedArrayObtainStyledAttributes.getInt(AbstractC4018r0.f13609u, 1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(AbstractC4018r0.f13608t)) {
            setRepeatCount(typedArrayObtainStyledAttributes.getInt(AbstractC4018r0.f13608t, -1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(AbstractC4018r0.f13610v)) {
            setSpeed(typedArrayObtainStyledAttributes.getFloat(AbstractC4018r0.f13610v, 1.0f));
        }
        if (typedArrayObtainStyledAttributes.hasValue(AbstractC4018r0.f13596h)) {
            setClipToCompositionBounds(typedArrayObtainStyledAttributes.getBoolean(AbstractC4018r0.f13596h, true));
        }
        if (typedArrayObtainStyledAttributes.hasValue(AbstractC4018r0.f13595g)) {
            setClipTextToBoundingBox(typedArrayObtainStyledAttributes.getBoolean(AbstractC4018r0.f13595g, false));
        }
        if (typedArrayObtainStyledAttributes.hasValue(AbstractC4018r0.f13598j)) {
            setDefaultFontFileExtension(typedArrayObtainStyledAttributes.getString(AbstractC4018r0.f13598j));
        }
        setImageAssetsFolder(typedArrayObtainStyledAttributes.getString(AbstractC4018r0.f13603o));
        m16593B(typedArrayObtainStyledAttributes.getFloat(AbstractC4018r0.f13605q, 0.0f), typedArrayObtainStyledAttributes.hasValue(AbstractC4018r0.f13605q));
        m16600o(typedArrayObtainStyledAttributes.getBoolean(AbstractC4018r0.f13599k, false));
        setApplyingOpacityToLayersEnabled(typedArrayObtainStyledAttributes.getBoolean(AbstractC4018r0.f13590b, false));
        setApplyingShadowToLayersEnabled(typedArrayObtainStyledAttributes.getBoolean(AbstractC4018r0.f13591c, true));
        if (typedArrayObtainStyledAttributes.hasValue(AbstractC4018r0.f13597i)) {
            m16596k(new KeyPath("**"), InterfaceC3992m0.f13486K, new C22681c(new C4020s0(AbstractC19008a.m60965a(getContext(), typedArrayObtainStyledAttributes.getResourceId(AbstractC4018r0.f13597i, -1)).getDefaultColor())));
        }
        if (typedArrayObtainStyledAttributes.hasValue(AbstractC4018r0.f13607s)) {
            int i12 = AbstractC4018r0.f13607s;
            RenderMode renderMode = RenderMode.AUTOMATIC;
            int iOrdinal = typedArrayObtainStyledAttributes.getInt(i12, renderMode.ordinal());
            if (iOrdinal >= RenderMode.values().length) {
                iOrdinal = renderMode.ordinal();
            }
            setRenderMode(RenderMode.values()[iOrdinal]);
        }
        if (typedArrayObtainStyledAttributes.hasValue(AbstractC4018r0.f13592d)) {
            int i13 = AbstractC4018r0.f13592d;
            AsyncUpdates asyncUpdates = AsyncUpdates.AUTOMATIC;
            int iOrdinal2 = typedArrayObtainStyledAttributes.getInt(i13, asyncUpdates.ordinal());
            if (iOrdinal2 >= RenderMode.values().length) {
                iOrdinal2 = asyncUpdates.ordinal();
            }
            setAsyncUpdates(AsyncUpdates.values()[iOrdinal2]);
        }
        setIgnoreDisabledSystemAnimations(typedArrayObtainStyledAttributes.getBoolean(AbstractC4018r0.f13602n, false));
        if (typedArrayObtainStyledAttributes.hasValue(AbstractC4018r0.f13612x)) {
            setUseCompositionFrameRate(typedArrayObtainStyledAttributes.getBoolean(AbstractC4018r0.f13612x, false));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* renamed from: s */
    public boolean m16604s() {
        return this.f13347h.m16640I();
    }

    public void setAnimation(@RawRes int i11) {
        this.f13349j = i11;
        this.f13348i = null;
        setCompositionTask(m16602q(i11));
    }

    @Deprecated
    public void setAnimationFromJson(String str) {
        m16611z(str, null);
    }

    public void setAnimationFromUrl(String str) {
        setCompositionTask(this.f13352m ? AbstractC4015q.m16810z(getContext(), str) : AbstractC4015q.m16775A(getContext(), str, null));
    }

    public void setApplyingOpacityToLayersEnabled(boolean z11) {
        this.f13347h.setApplyingOpacityToLayersEnabled(z11);
    }

    public void setApplyingShadowToLayersEnabled(boolean z11) {
        this.f13347h.setApplyingShadowToLayersEnabled(z11);
    }

    public void setAsyncUpdates(AsyncUpdates asyncUpdates) {
        this.f13347h.setAsyncUpdates(asyncUpdates);
    }

    public void setCacheComposition(boolean z11) {
        this.f13352m = z11;
    }

    public void setClipTextToBoundingBox(boolean z11) {
        this.f13347h.setClipTextToBoundingBox(z11);
    }

    public void setClipToCompositionBounds(boolean z11) {
        this.f13347h.setClipToCompositionBounds(z11);
    }

    public void setComposition(@NonNull C3983i c3983i) {
        if (AbstractC3973d.f13420a) {
            Objects.toString(c3983i);
        }
        this.f13347h.setCallback(this);
        this.f13350k = true;
        boolean zM16652U = this.f13347h.m16652U(c3983i);
        if (this.f13351l) {
            this.f13347h.m16646O();
        }
        this.f13350k = false;
        if (getDrawable() != this.f13347h || zM16652U) {
            if (!zM16652U) {
                m16592A();
            }
            onVisibilityChanged(this, getVisibility());
            requestLayout();
            Iterator it = this.f13354o.iterator();
            while (it.hasNext()) {
                ((InterfaceC3990l0) it.next()).mo16714a(c3983i);
            }
        }
    }

    public void setDefaultFontFileExtension(String str) {
        this.f13347h.setDefaultFontFileExtension(str);
    }

    public void setFailureListener(@Nullable InterfaceC3986j0 interfaceC3986j0) {
        this.f13345f = interfaceC3986j0;
    }

    public void setFallbackResource(@DrawableRes int i11) {
        this.f13346g = i11;
    }

    public void setFontAssetDelegate(AbstractC3967a abstractC3967a) {
        this.f13347h.setFontAssetDelegate(abstractC3967a);
    }

    public void setFontMap(@Nullable Map<String, Typeface> map) {
        this.f13347h.setFontMap(map);
    }

    public void setFrame(int i11) {
        this.f13347h.setFrame(i11);
    }

    @Deprecated
    public void setIgnoreDisabledSystemAnimations(boolean z11) {
        this.f13347h.setIgnoreDisabledSystemAnimations(z11);
    }

    public void setImageAssetDelegate(InterfaceC3969b interfaceC3969b) {
        this.f13347h.setImageAssetDelegate(interfaceC3969b);
    }

    public void setImageAssetsFolder(String str) {
        this.f13347h.setImagesAssetsFolder(str);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        this.f13349j = 0;
        this.f13348i = null;
        m16598m();
        super.setImageBitmap(bitmap);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        this.f13349j = 0;
        this.f13348i = null;
        m16598m();
        super.setImageDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i11) {
        this.f13349j = 0;
        this.f13348i = null;
        m16598m();
        super.setImageResource(i11);
    }

    public void setMaintainOriginalImageBounds(boolean z11) {
        this.f13347h.setMaintainOriginalImageBounds(z11);
    }

    public void setMaxFrame(int i11) {
        this.f13347h.setMaxFrame(i11);
    }

    public void setMaxProgress(@FloatRange float f11) {
        this.f13347h.setMaxProgress(f11);
    }

    public void setMinAndMaxFrame(String str) {
        this.f13347h.setMinAndMaxFrame(str);
    }

    public void setMinFrame(int i11) {
        this.f13347h.setMinFrame(i11);
    }

    public void setMinProgress(float f11) {
        this.f13347h.setMinProgress(f11);
    }

    public void setOutlineMasksAndMattes(boolean z11) {
        this.f13347h.setOutlineMasksAndMattes(z11);
    }

    public void setPerformanceTrackingEnabled(boolean z11) {
        this.f13347h.setPerformanceTrackingEnabled(z11);
    }

    public void setProgress(@FloatRange float f11) {
        m16593B(f11, true);
    }

    public void setRenderMode(RenderMode renderMode) {
        this.f13347h.setRenderMode(renderMode);
    }

    public void setRepeatCount(int i11) {
        this.f13353n.add(UserActionTaken.SET_REPEAT_COUNT);
        this.f13347h.setRepeatCount(i11);
    }

    public void setRepeatMode(int i11) {
        this.f13353n.add(UserActionTaken.SET_REPEAT_MODE);
        this.f13347h.setRepeatMode(i11);
    }

    public void setSafeMode(boolean z11) {
        this.f13347h.setSafeMode(z11);
    }

    public void setSpeed(float f11) {
        this.f13347h.setSpeed(f11);
    }

    public void setTextDelegate(AbstractC4022t0 abstractC4022t0) {
        this.f13347h.setTextDelegate(abstractC4022t0);
    }

    public void setUseCompositionFrameRate(boolean z11) {
        this.f13347h.setUseCompositionFrameRate(z11);
    }

    /* renamed from: t */
    public void m16605t() {
        this.f13351l = false;
        this.f13347h.m16645N();
    }

    /* renamed from: u */
    public void m16606u() {
        this.f13353n.add(UserActionTaken.PLAY_OPTION);
        this.f13347h.m16646O();
    }

    @Override // android.view.View
    public void unscheduleDrawable(Drawable drawable) {
        LottieDrawable lottieDrawable;
        if (!this.f13350k && drawable == (lottieDrawable = this.f13347h) && lottieDrawable.m16640I()) {
            m16605t();
        } else if (!this.f13350k && (drawable instanceof LottieDrawable)) {
            LottieDrawable lottieDrawable2 = (LottieDrawable) drawable;
            if (lottieDrawable2.m16640I()) {
                lottieDrawable2.m16645N();
            }
        }
        super.unscheduleDrawable(drawable);
    }

    /* renamed from: v */
    public void m16607v(Animator.AnimatorListener animatorListener) {
        this.f13347h.m16647P(animatorListener);
    }

    /* renamed from: w */
    public boolean m16608w(InterfaceC3990l0 interfaceC3990l0) {
        return this.f13354o.remove(interfaceC3990l0);
    }

    /* renamed from: x */
    public void m16609x() {
        this.f13353n.add(UserActionTaken.PLAY_OPTION);
        this.f13347h.m16650S();
    }

    /* renamed from: y */
    public void m16610y(InputStream inputStream, String str) {
        setCompositionTask(AbstractC4015q.m16799o(inputStream, str));
    }

    /* renamed from: z */
    public void m16611z(String str, String str2) {
        m16610y(new ByteArrayInputStream(str.getBytes()), str2);
    }

    public void setMaxFrame(String str) {
        this.f13347h.setMaxFrame(str);
    }

    public void setMinFrame(String str) {
        this.f13347h.setMinFrame(str);
    }

    public void setAnimation(String str) {
        this.f13348i = str;
        this.f13349j = 0;
        setCompositionTask(m16601p(str));
    }
}
