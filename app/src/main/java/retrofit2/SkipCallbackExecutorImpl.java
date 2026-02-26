package retrofit2;

import java.lang.annotation.Annotation;

/* loaded from: classes6.dex */
final class SkipCallbackExecutorImpl implements SkipCallbackExecutor {

    /* renamed from: x */
    public static final SkipCallbackExecutor f61380x = new SkipCallbackExecutorImpl();

    /* renamed from: a */
    public static Annotation[] m66513a(Annotation[] annotationArr) {
        if (AbstractC20803x.m66634l(annotationArr, SkipCallbackExecutor.class)) {
            return annotationArr;
        }
        Annotation[] annotationArr2 = new Annotation[annotationArr.length + 1];
        annotationArr2[0] = f61380x;
        System.arraycopy(annotationArr, 0, annotationArr2, 1, annotationArr.length);
        return annotationArr2;
    }

    @Override // java.lang.annotation.Annotation
    public Class annotationType() {
        return SkipCallbackExecutor.class;
    }

    @Override // java.lang.annotation.Annotation
    public boolean equals(Object obj) {
        return obj instanceof SkipCallbackExecutor;
    }

    @Override // java.lang.annotation.Annotation
    public int hashCode() {
        return 0;
    }

    @Override // java.lang.annotation.Annotation
    public String toString() {
        return "@" + SkipCallbackExecutor.class.getName() + "()";
    }
}
