package com.alibaba.felin.core.progress.horizontal;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;

/* renamed from: com.alibaba.felin.core.progress.horizontal.n */
/* loaded from: classes4.dex */
public abstract class AbstractC4345n {
    /* renamed from: a */
    public static int m18257a(int i11, Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{i11});
        try {
            return typedArrayObtainStyledAttributes.getColor(0, 0);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* renamed from: b */
    public static float m18258b(int i11, Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{i11});
        try {
            return typedArrayObtainStyledAttributes.getFloat(0, 0.0f);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* renamed from: c */
    public static PorterDuff.Mode m18259c(int i11, PorterDuff.Mode mode) {
        if (i11 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i11 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i11 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i11) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }
}
