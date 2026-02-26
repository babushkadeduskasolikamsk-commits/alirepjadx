package ua0;

import java.util.List;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KType;

/* renamed from: ua0.x0 */
/* loaded from: classes3.dex */
public final class C22186x0 implements KType {

    /* renamed from: a */
    public final KType f65826a;

    public C22186x0(KType origin) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        this.f65826a = origin;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        KType kType = this.f65826a;
        C22186x0 c22186x0 = obj instanceof C22186x0 ? (C22186x0) obj : null;
        if (!Intrinsics.areEqual(kType, c22186x0 != null ? c22186x0.f65826a : null)) {
            return false;
        }
        KClassifier classifier = getClassifier();
        if (classifier instanceof KClass) {
            KType kType2 = obj instanceof KType ? (KType) obj : null;
            KClassifier classifier2 = kType2 != null ? kType2.getClassifier() : null;
            if (classifier2 != null && (classifier2 instanceof KClass)) {
                return Intrinsics.areEqual(JvmClassMappingKt.getJavaClass((KClass) classifier), JvmClassMappingKt.getJavaClass((KClass) classifier2));
            }
        }
        return false;
    }

    @Override // kotlin.reflect.KAnnotatedElement
    public List getAnnotations() {
        return this.f65826a.getAnnotations();
    }

    @Override // kotlin.reflect.KType
    public List getArguments() {
        return this.f65826a.getArguments();
    }

    @Override // kotlin.reflect.KType
    public KClassifier getClassifier() {
        return this.f65826a.getClassifier();
    }

    public int hashCode() {
        return this.f65826a.hashCode();
    }

    @Override // kotlin.reflect.KType
    public boolean isMarkedNullable() {
        return this.f65826a.isMarkedNullable();
    }

    public String toString() {
        return "KTypeWrapper: " + this.f65826a;
    }
}
