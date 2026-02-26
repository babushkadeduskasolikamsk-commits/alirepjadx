package p271hi;

import androidx.core.view.ViewGroupKt;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import java.lang.reflect.Field;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;

/* renamed from: hi.i */
/* loaded from: classes.dex */
public abstract class AbstractC15145i {
    /* renamed from: a */
    public static final Object m52883a(ViewPager2 viewPager2, int i11) {
        Intrinsics.checkNotNullParameter(viewPager2, "<this>");
        try {
            Result.Companion companion = Result.INSTANCE;
            Object objFirstOrNull = SequencesKt.firstOrNull(ViewGroupKt.m7411a(viewPager2));
            RecyclerView recyclerView = objFirstOrNull instanceof RecyclerView ? (RecyclerView) objFirstOrNull : null;
            if (recyclerView != null) {
                Field declaredField = RecyclerView.class.getDeclaredField("W");
                declaredField.setAccessible(true);
                Object obj = declaredField.get(recyclerView);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
                declaredField.set(recyclerView, Integer.valueOf(((Integer) obj).intValue() * i11));
            }
            return Result.m74317constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m74317constructorimpl(ResultKt.createFailure(th2));
        }
    }

    /* renamed from: b */
    public static /* synthetic */ Object m52884b(ViewPager2 viewPager2, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = 3;
        }
        return m52883a(viewPager2, i11);
    }
}
