package p222fn;

import android.os.Bundle;
import android.widget.RatingBar;
import androidx.fragment.app.Fragment;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: fn.g */
/* loaded from: classes4.dex */
public abstract class AbstractC14518g {
    /* renamed from: a */
    public static final int m51086a(float f11) {
        if (f11 < 1.0f) {
            return -1;
        }
        if (1.0f > f11 || f11 > 5.0f) {
            return 4;
        }
        return ((int) f11) - 1;
    }

    /* renamed from: b */
    public static final void m51087b(RatingBar ratingBar, float f11) {
        if (f11 > ratingBar.getMax() || f11 < 1.0f) {
            f11 = 1.0f;
        }
        ratingBar.setRating(f11);
    }

    /* renamed from: c */
    public static final void m51088c(Fragment fragment, RatingBar ratingBar) {
        String string;
        Float floatOrNull;
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(ratingBar, "ratingBar");
        Bundle bundleM9588h2 = fragment.m9588h2();
        m51087b(ratingBar, (bundleM9588h2 == null || (string = bundleM9588h2.getString("rating")) == null || (floatOrNull = StringsKt.toFloatOrNull(string)) == null) ? 1.0f : floatOrNull.floatValue());
    }
}
