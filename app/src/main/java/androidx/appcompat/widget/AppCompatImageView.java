package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

/* loaded from: classes.dex */
public class AppCompatImageView extends ImageView {

    /* renamed from: a */
    public final C0640d f1971a;

    /* renamed from: b */
    public final C0654k f1972b;

    /* renamed from: c */
    public boolean f1973c;

    public AppCompatImageView(Context context) {
        this(context, null);
    }

    @Override // android.widget.ImageView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        C0640d c0640d = this.f1971a;
        if (c0640d != null) {
            c0640d.m2183b();
        }
        C0654k c0654k = this.f1972b;
        if (c0654k != null) {
            c0654k.m2308c();
        }
    }

    @Nullable
    @RestrictTo
    public ColorStateList getSupportBackgroundTintList() {
        C0640d c0640d = this.f1971a;
        if (c0640d != null) {
            return c0640d.m2184c();
        }
        return null;
    }

    @Nullable
    @RestrictTo
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0640d c0640d = this.f1971a;
        if (c0640d != null) {
            return c0640d.m2185d();
        }
        return null;
    }

    @Nullable
    @RestrictTo
    public ColorStateList getSupportImageTintList() {
        C0654k c0654k = this.f1972b;
        if (c0654k != null) {
            return c0654k.m2309d();
        }
        return null;
    }

    @Nullable
    @RestrictTo
    public PorterDuff.Mode getSupportImageTintMode() {
        C0654k c0654k = this.f1972b;
        if (c0654k != null) {
            return c0654k.m2310e();
        }
        return null;
    }

    @Override // android.widget.ImageView, android.view.View
    public boolean hasOverlappingRendering() {
        return this.f1972b.m2311f() && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(@Nullable Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0640d c0640d = this.f1971a;
        if (c0640d != null) {
            c0640d.m2187f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(@DrawableRes int i11) {
        super.setBackgroundResource(i11);
        C0640d c0640d = this.f1971a;
        if (c0640d != null) {
            c0640d.m2188g(i11);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        C0654k c0654k = this.f1972b;
        if (c0654k != null) {
            c0654k.m2308c();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(@Nullable Drawable drawable) {
        C0654k c0654k = this.f1972b;
        if (c0654k != null && drawable != null && !this.f1973c) {
            c0654k.m2313h(drawable);
        }
        super.setImageDrawable(drawable);
        C0654k c0654k2 = this.f1972b;
        if (c0654k2 != null) {
            c0654k2.m2308c();
            if (this.f1973c) {
                return;
            }
            this.f1972b.m2307b();
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i11) {
        super.setImageLevel(i11);
        this.f1973c = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(@DrawableRes int i11) {
        C0654k c0654k = this.f1972b;
        if (c0654k != null) {
            c0654k.m2314i(i11);
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(@Nullable Uri uri) {
        super.setImageURI(uri);
        C0654k c0654k = this.f1972b;
        if (c0654k != null) {
            c0654k.m2308c();
        }
    }

    @RestrictTo
    public void setSupportBackgroundTintList(@Nullable ColorStateList colorStateList) {
        C0640d c0640d = this.f1971a;
        if (c0640d != null) {
            c0640d.m2190i(colorStateList);
        }
    }

    @RestrictTo
    public void setSupportBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        C0640d c0640d = this.f1971a;
        if (c0640d != null) {
            c0640d.m2191j(mode);
        }
    }

    @RestrictTo
    public void setSupportImageTintList(@Nullable ColorStateList colorStateList) {
        C0654k c0654k = this.f1972b;
        if (c0654k != null) {
            c0654k.m2315j(colorStateList);
        }
    }

    @RestrictTo
    public void setSupportImageTintMode(@Nullable PorterDuff.Mode mode) {
        C0654k c0654k = this.f1972b;
        if (c0654k != null) {
            c0654k.m2316k(mode);
        }
    }

    public AppCompatImageView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AppCompatImageView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(C0657l0.m2331b(context), attributeSet, i11);
        this.f1973c = false;
        AbstractC0655k0.m2318a(this, getContext());
        C0640d c0640d = new C0640d(this);
        this.f1971a = c0640d;
        c0640d.m2186e(attributeSet, i11);
        C0654k c0654k = new C0654k(this);
        this.f1972b = c0654k;
        c0654k.m2312g(attributeSet, i11);
    }
}
