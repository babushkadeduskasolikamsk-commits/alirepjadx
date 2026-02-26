package com.aliexpress.framework.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Spanned;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.alibaba.felin.optional.draweetext.DraweeSpan;

/* loaded from: classes4.dex */
public class DraweeAppCompatTextView extends AppCompatTextView {

    /* renamed from: h */
    public boolean f24557h;

    /* renamed from: i */
    public boolean f24558i;

    public DraweeAppCompatTextView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }

    private DraweeSpan[] getImages() {
        try {
            if (this.f24557h && length() > 0) {
                return (DraweeSpan[]) ((Spanned) getText()).getSpans(0, length(), DraweeSpan.class);
            }
        } catch (Exception unused) {
        }
        return new DraweeSpan[0];
    }

    @Override // android.widget.TextView, android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        if (this.f24557h) {
            invalidate();
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m29990q();
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m29991r();
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        m29990q();
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        m29991r();
    }

    /* renamed from: q */
    public final void m29990q() {
        DraweeSpan[] images = getImages();
        if (images.length <= 0) {
            this.f24558i = true;
        } else {
            DraweeSpan draweeSpan = images[0];
            throw null;
        }
    }

    /* renamed from: r */
    public final void m29991r() {
        DraweeSpan[] images = getImages();
        if (images.length <= 0) {
            this.f24558i = false;
        } else {
            DraweeSpan draweeSpan = images[0];
            throw null;
        }
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        boolean z11 = this.f24558i;
        if (this.f24557h && z11) {
            m29991r();
            this.f24557h = false;
        }
        if (charSequence instanceof Spanned) {
            this.f24557h = ((DraweeSpan[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), DraweeSpan.class)).length > 0;
        }
        super.setText(charSequence, bufferType);
        if (this.f24557h && z11) {
            m29990q();
        }
    }
}
