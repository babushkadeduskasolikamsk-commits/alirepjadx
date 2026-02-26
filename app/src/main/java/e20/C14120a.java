package e20;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.shape.C11020a;
import com.google.android.material.shape.MaterialShapeDrawable;
import g20.InterfaceC14705n;
import p613t2.InterfaceC21673b;

/* renamed from: e20.a */
/* loaded from: classes5.dex */
public class C14120a extends Drawable implements InterfaceC14705n, InterfaceC21673b {

    /* renamed from: a */
    public b f41718a;

    @Override // android.graphics.drawable.Drawable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public C14120a mutate() {
        this.f41718a = new b(this.f41718a);
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        b bVar = this.f41718a;
        if (bVar.f41720b) {
            bVar.f41719a.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    @Nullable
    public Drawable.ConstantState getConstantState() {
        return this.f41718a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f41718a.f41719a.getOpacity();
    }

    @Override // g20.InterfaceC14705n
    @NonNull
    public C11020a getShapeAppearanceModel() {
        return this.f41718a.f41719a.getShapeAppearanceModel();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f41718a.f41719a.setBounds(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        boolean zOnStateChange = super.onStateChange(iArr);
        if (this.f41718a.f41719a.setState(iArr)) {
            zOnStateChange = true;
        }
        boolean zM49898f = AbstractC14121b.m49898f(iArr);
        b bVar = this.f41718a;
        if (bVar.f41720b == zM49898f) {
            return zOnStateChange;
        }
        bVar.f41720b = zM49898f;
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i11) {
        this.f41718a.f41719a.setAlpha(i11);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter colorFilter) {
        this.f41718a.f41719a.setColorFilter(colorFilter);
    }

    @Override // g20.InterfaceC14705n
    public void setShapeAppearanceModel(@NonNull C11020a c11020a) {
        this.f41718a.f41719a.setShapeAppearanceModel(c11020a);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(@ColorInt int i11) {
        this.f41718a.f41719a.setTint(i11);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(@Nullable ColorStateList colorStateList) {
        this.f41718a.f41719a.setTintList(colorStateList);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(@Nullable PorterDuff.Mode mode) {
        this.f41718a.f41719a.setTintMode(mode);
    }

    public C14120a(C11020a c11020a) {
        this(new b(new MaterialShapeDrawable(c11020a)));
    }

    /* renamed from: e20.a$b */
    public static final class b extends Drawable.ConstantState {

        /* renamed from: a */
        public MaterialShapeDrawable f41719a;

        /* renamed from: b */
        public boolean f41720b;

        public b(MaterialShapeDrawable materialShapeDrawable) {
            this.f41719a = materialShapeDrawable;
            this.f41720b = false;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C14120a newDrawable() {
            return new C14120a(new b(this));
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        public b(b bVar) {
            this.f41719a = (MaterialShapeDrawable) bVar.f41719a.getConstantState().newDrawable();
            this.f41720b = bVar.f41720b;
        }
    }

    public C14120a(b bVar) {
        this.f41718a = bVar;
    }
}
