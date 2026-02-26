package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.preference.Preference;

/* loaded from: classes3.dex */
public class SeekBarPreference extends Preference {

    /* renamed from: D */
    public int f8709D;

    /* renamed from: E */
    public int f8710E;

    /* renamed from: F */
    public int f8711F;

    /* renamed from: G */
    public int f8712G;

    /* renamed from: H */
    public boolean f8713H;

    /* renamed from: I */
    public SeekBar f8714I;

    /* renamed from: J */
    public TextView f8715J;

    /* renamed from: K */
    public boolean f8716K;

    /* renamed from: L */
    public boolean f8717L;

    /* renamed from: M */
    public boolean f8718M;

    /* renamed from: N */
    public SeekBar.OnSeekBarChangeListener f8719N;

    /* renamed from: O */
    public View.OnKeyListener f8720O;

    public static class SavedState extends Preference.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C2435a();

        /* renamed from: a */
        public int f8721a;

        /* renamed from: b */
        public int f8722b;

        /* renamed from: c */
        public int f8723c;

        /* renamed from: androidx.preference.SeekBarPreference$SavedState$a */
        public static class C2435a implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i11) {
                return new SavedState[i11];
            }
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.f8721a = parcel.readInt();
            this.f8722b = parcel.readInt();
            this.f8723c = parcel.readInt();
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            super.writeToParcel(parcel, i11);
            parcel.writeInt(this.f8721a);
            parcel.writeInt(this.f8722b);
            parcel.writeInt(this.f8723c);
        }
    }

    /* renamed from: androidx.preference.SeekBarPreference$a */
    public class C2436a implements SeekBar.OnSeekBarChangeListener {
        public C2436a() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i11, boolean z11) {
            if (z11) {
                SeekBarPreference seekBarPreference = SeekBarPreference.this;
                if (seekBarPreference.f8718M || !seekBarPreference.f8713H) {
                    seekBarPreference.m11442M(seekBar);
                    return;
                }
            }
            SeekBarPreference seekBarPreference2 = SeekBarPreference.this;
            seekBarPreference2.m11443N(i11 + seekBarPreference2.f8710E);
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
            SeekBarPreference.this.f8713H = true;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            SeekBarPreference.this.f8713H = false;
            int progress = seekBar.getProgress();
            SeekBarPreference seekBarPreference = SeekBarPreference.this;
            if (progress + seekBarPreference.f8710E != seekBarPreference.f8709D) {
                seekBarPreference.m11442M(seekBar);
            }
        }
    }

    /* renamed from: androidx.preference.SeekBarPreference$b */
    public class ViewOnKeyListenerC2437b implements View.OnKeyListener {
        public ViewOnKeyListenerC2437b() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i11, KeyEvent keyEvent) {
            if (keyEvent.getAction() != 0) {
                return false;
            }
            SeekBarPreference seekBarPreference = SeekBarPreference.this;
            if ((!seekBarPreference.f8716K && (i11 == 21 || i11 == 22)) || i11 == 23 || i11 == 66) {
                return false;
            }
            SeekBar seekBar = seekBarPreference.f8714I;
            if (seekBar != null) {
                return seekBar.onKeyDown(i11, keyEvent);
            }
            Log.e("SeekBarPreference", "SeekBar view is null and hence cannot be adjusted.");
            return false;
        }
    }

    public SeekBarPreference(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        this.f8719N = new C2436a();
        this.f8720O = new ViewOnKeyListenerC2437b();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC2447g.f8875o1, i11, i12);
        this.f8710E = typedArrayObtainStyledAttributes.getInt(AbstractC2447g.f8884r1, 0);
        m11439J(typedArrayObtainStyledAttributes.getInt(AbstractC2447g.f8878p1, 100));
        m11440K(typedArrayObtainStyledAttributes.getInt(AbstractC2447g.f8887s1, 0));
        this.f8716K = typedArrayObtainStyledAttributes.getBoolean(AbstractC2447g.f8881q1, true);
        this.f8717L = typedArrayObtainStyledAttributes.getBoolean(AbstractC2447g.f8890t1, false);
        this.f8718M = typedArrayObtainStyledAttributes.getBoolean(AbstractC2447g.f8893u1, false);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* renamed from: J */
    public final void m11439J(int i11) {
        int i12 = this.f8710E;
        if (i11 < i12) {
            i11 = i12;
        }
        if (i11 != this.f8711F) {
            this.f8711F = i11;
            mo11384v();
        }
    }

    /* renamed from: K */
    public final void m11440K(int i11) {
        if (i11 != this.f8712G) {
            this.f8712G = Math.min(this.f8711F - this.f8710E, Math.abs(i11));
            mo11384v();
        }
    }

    /* renamed from: L */
    public final void m11441L(int i11, boolean z11) {
        int i12 = this.f8710E;
        if (i11 < i12) {
            i11 = i12;
        }
        int i13 = this.f8711F;
        if (i11 > i13) {
            i11 = i13;
        }
        if (i11 != this.f8709D) {
            this.f8709D = i11;
            m11443N(i11);
            m11410E(i11);
            if (z11) {
                mo11384v();
            }
        }
    }

    /* renamed from: M */
    public void m11442M(SeekBar seekBar) {
        int progress = this.f8710E + seekBar.getProgress();
        if (progress != this.f8709D) {
            if (m11414a(Integer.valueOf(progress))) {
                m11441L(progress, false);
            } else {
                seekBar.setProgress(this.f8709D - this.f8710E);
                m11443N(this.f8709D);
            }
        }
    }

    /* renamed from: N */
    public void m11443N(int i11) {
        TextView textView = this.f8715J;
        if (textView != null) {
            textView.setText(String.valueOf(i11));
        }
    }

    @Override // androidx.preference.Preference
    /* renamed from: z */
    public Object mo11387z(TypedArray typedArray, int i11) {
        return Integer.valueOf(typedArray.getInt(i11, 0));
    }

    public SeekBarPreference(Context context, AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, 0);
    }

    public SeekBarPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC2443c.f8747h);
    }
}
