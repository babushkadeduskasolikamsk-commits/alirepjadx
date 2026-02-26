package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RatingBar;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import p378l0.AbstractC18815a;

/* loaded from: classes3.dex */
public class AppCompatRatingBar extends RatingBar {

    /* renamed from: a */
    public final C0656l f1984a;

    public AppCompatRatingBar(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC18815a.f54452G);
    }

    @Override // android.widget.RatingBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public synchronized void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        Bitmap bitmapM2325b = this.f1984a.m2325b();
        if (bitmapM2325b != null) {
            setMeasuredDimension(View.resolveSizeAndState(bitmapM2325b.getWidth() * getNumStars(), i11, 0), getMeasuredHeight());
        }
    }

    public AppCompatRatingBar(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        AbstractC0655k0.m2318a(this, getContext());
        C0656l c0656l = new C0656l(this);
        this.f1984a = c0656l;
        c0656l.mo2326c(attributeSet, i11);
    }
}
