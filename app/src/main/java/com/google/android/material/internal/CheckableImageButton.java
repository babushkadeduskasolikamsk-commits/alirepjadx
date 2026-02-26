package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.Checkable;
import androidx.annotation.RestrictTo;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.core.view.C1665a;
import androidx.core.view.ViewCompat;
import androidx.customview.view.AbsSavedState;
import p007a3.C0105y;
import p378l0.AbstractC18815a;

@RestrictTo
/* loaded from: classes5.dex */
public class CheckableImageButton extends AppCompatImageButton implements Checkable {

    /* renamed from: g */
    public static final int[] f33599g = {R.attr.state_checked};

    /* renamed from: d */
    public boolean f33600d;

    /* renamed from: e */
    public boolean f33601e;

    /* renamed from: f */
    public boolean f33602f;

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C10930a();

        /* renamed from: c */
        public boolean f33603c;

        /* renamed from: com.google.android.material.internal.CheckableImageButton$SavedState$a */
        public class C10930a implements Parcelable.ClassLoaderCreator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i11) {
                return new SavedState[i11];
            }
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        /* renamed from: b */
        private void m38943b(Parcel parcel) {
            this.f33603c = parcel.readInt() == 1;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            super.writeToParcel(parcel, i11);
            parcel.writeInt(this.f33603c ? 1 : 0);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            m38943b(parcel);
        }
    }

    /* renamed from: com.google.android.material.internal.CheckableImageButton$a */
    public class C10931a extends C1665a {
        public C10931a() {
        }

        @Override // androidx.core.view.C1665a
        /* renamed from: f */
        public void mo7530f(View view, AccessibilityEvent accessibilityEvent) {
            super.mo7530f(view, accessibilityEvent);
            accessibilityEvent.setChecked(CheckableImageButton.this.isChecked());
        }

        @Override // androidx.core.view.C1665a
        /* renamed from: g */
        public void mo7531g(View view, C0105y c0105y) {
            super.mo7531g(view, c0105y);
            c0105y.m327m0(CheckableImageButton.this.m38942a());
            c0105y.m329n0(CheckableImageButton.this.isChecked());
        }
    }

    public CheckableImageButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC18815a.f54447B);
    }

    /* renamed from: a */
    public boolean m38942a() {
        return this.f33601e;
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f33600d;
    }

    @Override // android.widget.ImageView, android.view.View
    public int[] onCreateDrawableState(int i11) {
        if (!this.f33600d) {
            return super.onCreateDrawableState(i11);
        }
        int[] iArr = f33599g;
        return View.mergeDrawableStates(super.onCreateDrawableState(i11 + iArr.length), iArr);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.m7910a());
        setChecked(savedState.f33603c);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f33603c = this.f33600d;
        return savedState;
    }

    public void setCheckable(boolean z11) {
        if (this.f33601e != z11) {
            this.f33601e = z11;
            sendAccessibilityEvent(0);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z11) {
        if (!this.f33601e || this.f33600d == z11) {
            return;
        }
        this.f33600d = z11;
        refreshDrawableState();
        sendAccessibilityEvent(2048);
    }

    public void setPressable(boolean z11) {
        this.f33602f = z11;
    }

    @Override // android.view.View
    public void setPressed(boolean z11) {
        if (this.f33602f) {
            super.setPressed(z11);
        }
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setChecked(!this.f33600d);
    }

    public CheckableImageButton(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f33601e = true;
        this.f33602f = true;
        ViewCompat.m7196A0(this, new C10931a());
    }
}
