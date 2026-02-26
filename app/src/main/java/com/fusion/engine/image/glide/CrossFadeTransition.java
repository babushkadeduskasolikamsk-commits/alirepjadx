package com.fusion.engine.image.glide;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import com.fusion.engine.image.drawable.CrossFadeTransitionDrawable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p591rv.InterfaceC21305d;

/* loaded from: classes.dex */
public final class CrossFadeTransition implements InterfaceC21305d {

    /* renamed from: a */
    public static final CrossFadeTransition f26802a = new CrossFadeTransition();

    @Override // p591rv.InterfaceC21305d
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public boolean mo32747a(final Drawable current, final InterfaceC21305d.a adapter) {
        Intrinsics.checkNotNullParameter(current, "current");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Drawable drawableMo65601c = adapter.mo65601c();
        if (drawableMo65601c == null) {
            drawableMo65601c = new ColorDrawable(0);
        }
        final CrossFadeTransitionDrawable crossFadeTransitionDrawable = new CrossFadeTransitionDrawable(drawableMo65601c, current);
        crossFadeTransitionDrawable.setStateChangedListener(new Function1<CrossFadeTransitionDrawable.State, Unit>() { // from class: com.fusion.engine.image.glide.CrossFadeTransition$transition$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(CrossFadeTransitionDrawable.State state) {
                invoke2(state);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull CrossFadeTransitionDrawable.State state) {
                Intrinsics.checkNotNullParameter(state, "state");
                if (state != CrossFadeTransitionDrawable.State.DONE) {
                    return;
                }
                adapter.mo65600b(current);
                Object obj = current;
                if (obj instanceof Animatable) {
                    ((Animatable) obj).start();
                }
                crossFadeTransitionDrawable.setStateChangedListener(null);
            }
        });
        crossFadeTransitionDrawable.m32745b();
        adapter.mo65600b(crossFadeTransitionDrawable);
        return true;
    }
}
