package com.alibaba.felin.core.progress.horizontal;

import android.animation.Animator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Animatable;

/* renamed from: com.alibaba.felin.core.progress.horizontal.c */
/* loaded from: classes4.dex */
public abstract class AbstractC4334c extends AbstractC4342k implements Animatable {

    /* renamed from: i */
    public Animator[] f14944i;

    public AbstractC4334c(Context context) {
        super(context);
    }

    @Override // com.alibaba.felin.core.progress.horizontal.AbstractC4342k, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (m18250e()) {
            invalidateSelf();
        }
    }

    /* renamed from: e */
    public final boolean m18250e() {
        for (Animator animator : this.f14944i) {
            if (animator.isStarted()) {
                return true;
            }
        }
        return false;
    }

    public boolean isRunning() {
        for (Animator animator : this.f14944i) {
            if (animator.isRunning()) {
                return true;
            }
        }
        return false;
    }

    public void start() {
        if (m18250e()) {
            return;
        }
        for (Animator animator : this.f14944i) {
            animator.start();
        }
        invalidateSelf();
    }

    public void stop() {
        for (Animator animator : this.f14944i) {
            animator.end();
        }
    }
}
