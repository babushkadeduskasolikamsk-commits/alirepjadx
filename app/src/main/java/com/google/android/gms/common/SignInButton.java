package com.google.android.gms.common;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.dynamic.RemoteCreator;
import d00.C13914n0;
import d00.C13929t;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import p798yz.AbstractC23282d;

/* loaded from: classes5.dex */
public final class SignInButton extends FrameLayout implements View.OnClickListener {

    /* renamed from: a */
    public int f28110a;

    /* renamed from: b */
    public int f28111b;

    /* renamed from: c */
    public View f28112c;

    /* renamed from: d */
    public View.OnClickListener f28113d;

    @Retention(RetentionPolicy.SOURCE)
    public @interface ButtonSize {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ColorScheme {
    }

    public SignInButton(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f28113d = null;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, AbstractC23282d.f69309b, 0, 0);
        try {
            this.f28110a = typedArrayObtainStyledAttributes.getInt(AbstractC23282d.f69310c, 0);
            this.f28111b = typedArrayObtainStyledAttributes.getInt(AbstractC23282d.f69311d, 2);
            typedArrayObtainStyledAttributes.recycle();
            m33991a(this.f28110a, this.f28111b);
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    /* renamed from: a */
    public void m33991a(int i11, int i12) {
        this.f28110a = i11;
        this.f28111b = i12;
        m33992b(getContext());
    }

    /* renamed from: b */
    public final void m33992b(Context context) {
        View view = this.f28112c;
        if (view != null) {
            removeView(view);
        }
        try {
            this.f28112c = C13914n0.m49348c(context, this.f28110a, this.f28111b);
        } catch (RemoteCreator.RemoteCreatorException unused) {
            int i11 = this.f28110a;
            int i12 = this.f28111b;
            C13929t c13929t = new C13929t(context, null);
            c13929t.m49365a(context.getResources(), i11, i12);
            this.f28112c = c13929t;
        }
        addView(this.f28112c);
        this.f28112c.setEnabled(isEnabled());
        this.f28112c.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        View.OnClickListener onClickListener = this.f28113d;
        if (onClickListener == null || view != this.f28112c) {
            return;
        }
        onClickListener.onClick(this);
    }

    public void setColorScheme(int i11) {
        m33991a(this.f28110a, i11);
    }

    @Override // android.view.View
    public void setEnabled(boolean z11) {
        super.setEnabled(z11);
        this.f28112c.setEnabled(z11);
    }

    @Override // android.view.View
    public void setOnClickListener(@Nullable View.OnClickListener onClickListener) {
        this.f28113d = onClickListener;
        View view = this.f28112c;
        if (view != null) {
            view.setOnClickListener(this);
        }
    }

    @Deprecated
    public void setScopes(@NonNull Scope[] scopeArr) {
        m33991a(this.f28110a, this.f28111b);
    }

    public void setSize(int i11) {
        m33991a(i11, this.f28111b);
    }
}
