package com.alibaba.felin.core.seekbar;

import android.R;
import android.content.res.TypedArray;
import android.graphics.Point;
import android.graphics.PointF;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
import android.widget.SeekBar;
import android.widget.TextView;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import p620t9.AbstractC21816i;
import p620t9.AbstractC21818k;
import p620t9.AbstractC21819l;

/* loaded from: classes4.dex */
public abstract class FelinProgressHintDelegate implements SeekBar.OnSeekBarChangeListener {

    /* renamed from: p */
    public static final InterfaceC4368g f15052p = new C4366e();

    /* renamed from: a */
    public SeekBar f15053a;

    /* renamed from: b */
    public PopupWindow f15054b;

    /* renamed from: c */
    public View f15055c;

    /* renamed from: d */
    public TextView f15056d;

    /* renamed from: e */
    public int f15057e;

    /* renamed from: f */
    public int f15058f;

    /* renamed from: g */
    public boolean f15059g;

    /* renamed from: h */
    public boolean f15060h;

    /* renamed from: i */
    public int f15061i;

    /* renamed from: j */
    public int f15062j;

    /* renamed from: k */
    public InterfaceC4368g f15063k;

    /* renamed from: n */
    public boolean f15066n;

    /* renamed from: l */
    public C4367f f15064l = new C4367f(null);

    /* renamed from: m */
    public Handler f15065m = new Handler();

    /* renamed from: o */
    public View.OnTouchListener f15067o = new ViewOnTouchListenerC4364c();

    @Retention(RetentionPolicy.SOURCE)
    public @interface PopupStyle {
    }

    /* renamed from: com.alibaba.felin.core.seekbar.FelinProgressHintDelegate$a */
    public class ViewTreeObserverOnGlobalLayoutListenerC4362a implements ViewTreeObserver.OnGlobalLayoutListener {
        public ViewTreeObserverOnGlobalLayoutListenerC4362a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (FelinProgressHintDelegate.this.f15053a.getVisibility() != 0) {
                FelinProgressHintDelegate.this.m18299k();
            } else {
                FelinProgressHintDelegate.this.m18294f();
            }
        }
    }

    /* renamed from: com.alibaba.felin.core.seekbar.FelinProgressHintDelegate$b */
    public class ViewOnAttachStateChangeListenerC4363b implements View.OnAttachStateChangeListener {

        /* renamed from: a */
        public final /* synthetic */ ViewTreeObserver.OnGlobalLayoutListener f15069a;

        public ViewOnAttachStateChangeListenerC4363b(ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
            this.f15069a = onGlobalLayoutListener;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            FelinProgressHintDelegate felinProgressHintDelegate = FelinProgressHintDelegate.this;
            felinProgressHintDelegate.f15053a.setOnSeekBarChangeListener(felinProgressHintDelegate.f15064l);
            FelinProgressHintDelegate.this.f15053a.getViewTreeObserver().addOnGlobalLayoutListener(this.f15069a);
            FelinProgressHintDelegate.m18291c(FelinProgressHintDelegate.this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            FelinProgressHintDelegate.this.f15053a.getViewTreeObserver().removeOnGlobalLayoutListener(this.f15069a);
            FelinProgressHintDelegate.this.m18299k();
        }
    }

    /* renamed from: com.alibaba.felin.core.seekbar.FelinProgressHintDelegate$c */
    public class ViewOnTouchListenerC4364c implements View.OnTouchListener {
        public ViewOnTouchListenerC4364c() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            PointF pointFMo18298j = FelinProgressHintDelegate.this.mo18298j(motionEvent);
            return FelinProgressHintDelegate.this.f15053a.dispatchTouchEvent(MotionEvent.obtain(motionEvent.getDownTime(), motionEvent.getEventTime(), motionEvent.getAction(), pointFMo18298j.x, pointFMo18298j.y, motionEvent.getMetaState()));
        }
    }

    /* renamed from: com.alibaba.felin.core.seekbar.FelinProgressHintDelegate$d */
    public class RunnableC4365d implements Runnable {
        public RunnableC4365d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FelinProgressHintDelegate.this.m18306r();
        }
    }

    /* renamed from: com.alibaba.felin.core.seekbar.FelinProgressHintDelegate$e */
    public static class C4366e implements InterfaceC4368g {
        @Override // com.alibaba.felin.core.seekbar.FelinProgressHintDelegate.InterfaceC4368g
        /* renamed from: a */
        public String mo18307a(SeekBar seekBar, int i11) {
            return String.valueOf(i11);
        }
    }

    /* renamed from: com.alibaba.felin.core.seekbar.FelinProgressHintDelegate$f */
    public static class C4367f implements SeekBar.OnSeekBarChangeListener {

        /* renamed from: a */
        public SeekBar.OnSeekBarChangeListener f15073a;

        /* renamed from: b */
        public SeekBar.OnSeekBarChangeListener f15074b;

        public C4367f() {
        }

        /* renamed from: a */
        public void m18308a(SeekBar.OnSeekBarChangeListener onSeekBarChangeListener) {
            this.f15074b = onSeekBarChangeListener;
        }

        /* renamed from: b */
        public void m18309b(SeekBar.OnSeekBarChangeListener onSeekBarChangeListener) {
            this.f15073a = onSeekBarChangeListener;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i11, boolean z11) {
            SeekBar.OnSeekBarChangeListener onSeekBarChangeListener = this.f15073a;
            if (onSeekBarChangeListener != null) {
                onSeekBarChangeListener.onProgressChanged(seekBar, i11, z11);
            }
            SeekBar.OnSeekBarChangeListener onSeekBarChangeListener2 = this.f15074b;
            if (onSeekBarChangeListener2 != null) {
                onSeekBarChangeListener2.onProgressChanged(seekBar, i11, z11);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
            SeekBar.OnSeekBarChangeListener onSeekBarChangeListener = this.f15073a;
            if (onSeekBarChangeListener != null) {
                onSeekBarChangeListener.onStartTrackingTouch(seekBar);
            }
            SeekBar.OnSeekBarChangeListener onSeekBarChangeListener2 = this.f15074b;
            if (onSeekBarChangeListener2 != null) {
                onSeekBarChangeListener2.onStartTrackingTouch(seekBar);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            SeekBar.OnSeekBarChangeListener onSeekBarChangeListener = this.f15073a;
            if (onSeekBarChangeListener != null) {
                onSeekBarChangeListener.onStopTrackingTouch(seekBar);
            }
            SeekBar.OnSeekBarChangeListener onSeekBarChangeListener2 = this.f15074b;
            if (onSeekBarChangeListener2 != null) {
                onSeekBarChangeListener2.onStopTrackingTouch(seekBar);
            }
        }

        public /* synthetic */ C4367f(ViewTreeObserverOnGlobalLayoutListenerC4362a viewTreeObserverOnGlobalLayoutListenerC4362a) {
            this();
        }
    }

    /* renamed from: com.alibaba.felin.core.seekbar.FelinProgressHintDelegate$g */
    public interface InterfaceC4368g {
        /* renamed from: a */
        String mo18307a(SeekBar seekBar, int i11);
    }

    /* renamed from: com.alibaba.felin.core.seekbar.FelinProgressHintDelegate$h */
    public interface InterfaceC4369h {
    }

    public FelinProgressHintDelegate(SeekBar seekBar, AttributeSet attributeSet, int i11) {
        TypedArray typedArrayObtainStyledAttributes = seekBar.getContext().obtainStyledAttributes(attributeSet, AbstractC21819l.f64764s1, i11, AbstractC21818k.f64464a);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(AbstractC21819l.f64792w1, AbstractC21816i.f64452k);
        int dimension = (int) typedArrayObtainStyledAttributes.getDimension(AbstractC21819l.f64799x1, 0.0f);
        int i12 = typedArrayObtainStyledAttributes.getInt(AbstractC21819l.f64806y1, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(AbstractC21819l.f64778u1, AbstractC21818k.f64465b);
        boolean z11 = typedArrayObtainStyledAttributes.getBoolean(AbstractC21819l.f64771t1, false);
        boolean z12 = typedArrayObtainStyledAttributes.getBoolean(AbstractC21819l.f64785v1, false);
        typedArrayObtainStyledAttributes.recycle();
        m18300l(seekBar, resourceId, dimension, z11, z12, i12, resourceId2, f15052p);
    }

    /* renamed from: c */
    public static /* synthetic */ InterfaceC4369h m18291c(FelinProgressHintDelegate felinProgressHintDelegate) {
        felinProgressHintDelegate.getClass();
        return null;
    }

    /* renamed from: e */
    public final void m18293e() {
        this.f15053a.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC4363b(new ViewTreeObserverOnGlobalLayoutListenerC4362a()));
        this.f15064l.m18309b(this);
    }

    /* renamed from: f */
    public final void m18294f() {
        m18303o(this.f15059g);
        m18304p(this.f15060h);
    }

    /* renamed from: g */
    public abstract Point mo18295g();

    /* renamed from: h */
    public abstract Point mo18296h();

    /* renamed from: i */
    public int m18297i(int i11) {
        return (int) ((i11 * ((this.f15053a.getWidth() - this.f15053a.getPaddingLeft()) - this.f15053a.getPaddingRight())) / this.f15053a.getMax());
    }

    /* renamed from: j */
    public abstract PointF mo18298j(MotionEvent motionEvent);

    /* renamed from: k */
    public void m18299k() {
        this.f15065m.removeCallbacksAndMessages(null);
        if (this.f15054b.isShowing()) {
            this.f15054b.dismiss();
        }
    }

    /* renamed from: l */
    public final void m18300l(SeekBar seekBar, int i11, int i12, boolean z11, boolean z12, int i13, int i14, InterfaceC4368g interfaceC4368g) {
        this.f15053a = seekBar;
        this.f15057e = i11;
        this.f15058f = i12;
        this.f15059g = z11;
        this.f15060h = z12;
        this.f15061i = i13;
        this.f15062j = i14;
        this.f15063k = interfaceC4368g;
        m18301m();
        m18293e();
    }

    /* renamed from: m */
    public final void m18301m() {
        String strValueOf;
        InterfaceC4368g interfaceC4368g = this.f15063k;
        if (interfaceC4368g != null) {
            SeekBar seekBar = this.f15053a;
            strValueOf = interfaceC4368g.mo18307a(seekBar, seekBar.getProgress());
        } else {
            strValueOf = null;
        }
        View viewInflate = ((LayoutInflater) this.f15053a.getContext().getSystemService("layout_inflater")).inflate(this.f15057e, (ViewGroup) null);
        this.f15055c = viewInflate;
        viewInflate.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        TextView textView = (TextView) this.f15055c.findViewById(R.id.text1);
        this.f15056d = textView;
        if (strValueOf == null) {
            strValueOf = String.valueOf(this.f15053a.getProgress());
        }
        textView.setText(strValueOf);
        PopupWindow popupWindow = new PopupWindow(this.f15055c, -2, -2, false);
        this.f15054b = popupWindow;
        popupWindow.setAnimationStyle(this.f15062j);
    }

    /* renamed from: n */
    public SeekBar.OnSeekBarChangeListener m18302n(SeekBar.OnSeekBarChangeListener onSeekBarChangeListener) {
        if (onSeekBarChangeListener instanceof C4367f) {
            this.f15064l = (C4367f) onSeekBarChangeListener;
        } else {
            this.f15064l.m18308a(onSeekBarChangeListener);
        }
        return this.f15064l;
    }

    /* renamed from: o */
    public void m18303o(boolean z11) {
        this.f15059g = z11;
        if (!z11) {
            if (this.f15066n) {
                return;
            }
            m18299k();
        } else {
            m18305q();
            C4367f c4367f = this.f15064l;
            SeekBar seekBar = this.f15053a;
            c4367f.onProgressChanged(seekBar, seekBar.getProgress(), false);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i11, boolean z11) {
        InterfaceC4368g interfaceC4368g = this.f15063k;
        String strMo18307a = interfaceC4368g != null ? interfaceC4368g.mo18307a(this.f15053a, i11) : null;
        TextView textView = this.f15056d;
        if (strMo18307a == null) {
            strMo18307a = String.valueOf(i11);
        }
        textView.setText(strMo18307a);
        if (this.f15061i == 0) {
            Point pointMo18296h = mo18296h();
            this.f15054b.update(this.f15053a, pointMo18296h.x, pointMo18296h.y, -1, -1);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
        this.f15066n = true;
        m18306r();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        this.f15066n = false;
        if (this.f15059g) {
            return;
        }
        m18299k();
    }

    /* renamed from: p */
    public void m18304p(boolean z11) {
        this.f15060h = z11;
        View view = this.f15055c;
        if (view != null) {
            view.setOnTouchListener(z11 ? this.f15067o : null);
        }
    }

    /* renamed from: q */
    public void m18305q() {
        this.f15065m.removeCallbacksAndMessages(null);
        this.f15065m.post(new RunnableC4365d());
    }

    /* renamed from: r */
    public final void m18306r() {
        int i11 = this.f15061i;
        Point pointMo18295g = i11 != 0 ? i11 != 1 ? null : mo18295g() : mo18296h();
        this.f15054b.showAtLocation(this.f15053a, 0, 0, 0);
        this.f15054b.update(this.f15053a, pointMo18295g.x, pointMo18295g.y, -1, -1);
    }
}
