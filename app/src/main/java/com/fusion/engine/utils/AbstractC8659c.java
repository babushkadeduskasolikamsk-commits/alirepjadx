package com.fusion.engine.utils;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.provider.Settings;
import java.io.IOException;
import java.io.InputStream;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p369io.ByteStreamsKt;
import kotlin.p369io.CloseableKt;
import p404m0.AbstractC19008a;
import p690vy.AbstractC22598d;

/* renamed from: com.fusion.engine.utils.c */
/* loaded from: classes.dex */
public abstract class AbstractC8659c {
    /* renamed from: a */
    public static final byte[] m32794a(Context context, String path) throws IOException {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(path, "path");
        try {
            InputStream inputStreamOpen = context.getAssets().open(path);
            try {
                Intrinsics.checkNotNull(inputStreamOpen);
                byte[] bytes = ByteStreamsKt.readBytes(inputStreamOpen);
                CloseableKt.closeFinally(inputStreamOpen, null);
                return bytes;
            } finally {
            }
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static final Drawable m32795b(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Integer numM32796c = m32796c(context, str);
        if (numM32796c != null) {
            return AbstractC19008a.m60966b(context, numM32796c.intValue());
        }
        return null;
    }

    /* renamed from: c */
    public static final Integer m32796c(Context context, String str) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(context, "<this>");
        if (str == null) {
            return null;
        }
        try {
            numValueOf = Integer.valueOf(context.getResources().getIdentifier(str, "drawable", context.getPackageName()));
        } catch (Exception unused) {
        }
        if (numValueOf.intValue() != 0) {
            return numValueOf;
        }
        return null;
    }

    /* renamed from: d */
    public static final boolean m32797d(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return !AbstractC22598d.m72002b(Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f), 0.0f);
    }
}
