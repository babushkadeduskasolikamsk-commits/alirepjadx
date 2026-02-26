package p222fn;

import android.view.MotionEvent;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import p299ii.AbstractC15400b;

/* renamed from: fn.d */
/* loaded from: classes4.dex */
public abstract class AbstractC14515d {
    /* renamed from: b */
    public static final void m51074b(final View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setOnTouchListener(new View.OnTouchListener() { // from class: fn.c
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return AbstractC14515d.m51075c(view, view2, motionEvent);
            }
        });
    }

    /* renamed from: c */
    public static final boolean m51075c(View view, View view2, MotionEvent motionEvent) {
        AbstractC15400b.m53465a(view);
        return false;
    }
}
