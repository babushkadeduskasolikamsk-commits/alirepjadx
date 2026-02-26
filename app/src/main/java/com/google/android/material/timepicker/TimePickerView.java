package com.google.android.material.timepicker;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Checkable;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.chip.Chip;
import k10.AbstractC17639g;
import k10.AbstractC17641i;

/* loaded from: classes5.dex */
class TimePickerView extends ConstraintLayout {

    /* renamed from: A */
    public final ClockFaceView f34725A;

    /* renamed from: B */
    public final MaterialButtonToggleGroup f34726B;

    /* renamed from: C */
    public final View.OnClickListener f34727C;

    /* renamed from: x */
    public final Chip f34728x;

    /* renamed from: y */
    public final Chip f34729y;

    /* renamed from: z */
    public final ClockHandView f34730z;

    /* renamed from: com.google.android.material.timepicker.TimePickerView$a */
    public class ViewOnClickListenerC11110a implements View.OnClickListener {
        public ViewOnClickListenerC11110a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TimePickerView.m40355B(TimePickerView.this);
        }
    }

    /* renamed from: com.google.android.material.timepicker.TimePickerView$b */
    public class C11111b extends GestureDetector.SimpleOnGestureListener {
        public C11111b() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            TimePickerView.m40356C(TimePickerView.this);
            return false;
        }
    }

    /* renamed from: com.google.android.material.timepicker.TimePickerView$c */
    public class ViewOnTouchListenerC11112c implements View.OnTouchListener {

        /* renamed from: a */
        public final /* synthetic */ GestureDetector f34733a;

        public ViewOnTouchListenerC11112c(GestureDetector gestureDetector) {
            this.f34733a = gestureDetector;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (((Checkable) view).isChecked()) {
                return this.f34733a.onTouchEvent(motionEvent);
            }
            return false;
        }
    }

    /* renamed from: com.google.android.material.timepicker.TimePickerView$d */
    public interface InterfaceC11113d {
    }

    /* renamed from: com.google.android.material.timepicker.TimePickerView$e */
    public interface InterfaceC11114e {
    }

    public TimePickerView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: B */
    public static /* synthetic */ InterfaceC11114e m40355B(TimePickerView timePickerView) {
        timePickerView.getClass();
        return null;
    }

    /* renamed from: C */
    public static /* synthetic */ InterfaceC11113d m40356C(TimePickerView timePickerView) {
        timePickerView.getClass();
        return null;
    }

    /* renamed from: D */
    public final void m40357D() {
        this.f34728x.setTag(AbstractC17639g.f51084j0, 12);
        this.f34729y.setTag(AbstractC17639g.f51084j0, 10);
        this.f34728x.setOnClickListener(this.f34727C);
        this.f34729y.setOnClickListener(this.f34727C);
        this.f34728x.setAccessibilityClassName("android.view.View");
        this.f34729y.setAccessibilityClassName("android.view.View");
    }

    /* renamed from: E */
    public final void m40358E() {
        ViewOnTouchListenerC11112c viewOnTouchListenerC11112c = new ViewOnTouchListenerC11112c(new GestureDetector(getContext(), new C11111b()));
        this.f34728x.setOnTouchListener(viewOnTouchListenerC11112c);
        this.f34729y.setOnTouchListener(viewOnTouchListenerC11112c);
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i11) {
        super.onVisibilityChanged(view, i11);
        if (view == this && i11 == 0) {
            this.f34729y.sendAccessibilityEvent(8);
        }
    }

    public TimePickerView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f34727C = new ViewOnClickListenerC11110a();
        LayoutInflater.from(context).inflate(AbstractC17641i.f51146t, this);
        this.f34725A = (ClockFaceView) findViewById(AbstractC17639g.f51085k);
        MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) findViewById(AbstractC17639g.f51091n);
        this.f34726B = materialButtonToggleGroup;
        materialButtonToggleGroup.m38269b(new MaterialButtonToggleGroup.InterfaceC10832d() { // from class: com.google.android.material.timepicker.d
            @Override // com.google.android.material.button.MaterialButtonToggleGroup.InterfaceC10832d
            /* renamed from: a */
            public final void mo38294a(MaterialButtonToggleGroup materialButtonToggleGroup2, int i12, boolean z11) {
                this.f34738a.getClass();
            }
        });
        this.f34728x = (Chip) findViewById(AbstractC17639g.f51097q);
        this.f34729y = (Chip) findViewById(AbstractC17639g.f51093o);
        this.f34730z = (ClockHandView) findViewById(AbstractC17639g.f51087l);
        m40358E();
        m40357D();
    }
}
