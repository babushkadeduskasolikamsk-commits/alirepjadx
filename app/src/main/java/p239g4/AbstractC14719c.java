package p239g4;

import android.animation.ObjectAnimator;
import android.animation.TypeConverter;
import android.graphics.Path;
import android.util.Property;

/* renamed from: g4.c */
/* loaded from: classes3.dex */
public abstract class AbstractC14719c {
    /* renamed from: a */
    public static ObjectAnimator m51835a(Object obj, Property property, Path path) {
        return ObjectAnimator.ofObject(obj, (Property<Object, V>) property, (TypeConverter) null, path);
    }
}
