package androidx.work;

import java.util.List;

/* renamed from: androidx.work.i */
/* loaded from: classes.dex */
public abstract class AbstractC2930i {

    /* renamed from: a */
    public static final String f10620a = AbstractC2995m.m14049i("InputMerger");

    /* renamed from: a */
    public static AbstractC2930i m13796a(String str) {
        try {
            return (AbstractC2930i) Class.forName(str).getDeclaredConstructor(null).newInstance(null);
        } catch (Exception e11) {
            AbstractC2995m.m14047e().mo14053d(f10620a, "Trouble instantiating + " + str, e11);
            return null;
        }
    }

    /* renamed from: b */
    public abstract C2926e mo13701b(List list);
}
