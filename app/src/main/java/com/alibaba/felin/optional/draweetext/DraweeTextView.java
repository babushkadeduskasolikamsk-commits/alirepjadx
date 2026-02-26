package com.alibaba.felin.optional.draweetext;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Spanned;
import android.util.AttributeSet;
import android.widget.TextView;

/* loaded from: classes4.dex */
public class DraweeTextView extends TextView {

    /* renamed from: a */
    public boolean f15574a;

    /* renamed from: b */
    public boolean f15575b;

    public DraweeTextView(Context context) {
        super(context);
    }

    private DraweeSpan[] getImages() {
        try {
            if (this.f15574a && length() > 0) {
                return (DraweeSpan[]) ((Spanned) getText()).getSpans(0, length(), DraweeSpan.class);
            }
        } catch (Exception unused) {
        }
        return new DraweeSpan[0];
    }

    /* renamed from: a */
    public final void m18572a() {
        DraweeSpan[] images = getImages();
        if (images.length <= 0) {
            this.f15575b = true;
        } else {
            DraweeSpan draweeSpan = images[0];
            throw null;
        }
    }

    /* renamed from: b */
    public final void m18573b() {
        DraweeSpan[] images = getImages();
        if (images.length <= 0) {
            this.f15575b = false;
        } else {
            DraweeSpan draweeSpan = images[0];
            throw null;
        }
    }

    @Override // android.widget.TextView, android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        if (this.f15574a) {
            invalidate();
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m18572a();
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m18573b();
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        m18572a();
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        m18573b();
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        boolean z11 = this.f15575b;
        if (this.f15574a && z11) {
            m18573b();
            this.f15574a = false;
        }
        if (charSequence instanceof Spanned) {
            this.f15574a = ((DraweeSpan[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), DraweeSpan.class)).length > 0;
        }
        super.setText(charSequence, bufferType);
        if (this.f15574a && z11) {
            m18572a();
        }
    }

    public DraweeTextView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
