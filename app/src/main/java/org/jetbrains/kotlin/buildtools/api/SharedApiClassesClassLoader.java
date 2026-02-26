package org.jetbrains.kotlin.buildtools.api;

import java.util.ServiceLoader;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\r\u0010\u0000\u001a\u00020\u0001H\u0007¢\u0006\u0002\b\u0002\u001a-\u0010\u0003\u001a\u0002H\u0004\"\b\b\u0000\u0010\u0004*\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00040\u00072\u0006\u0010\b\u001a\u00020\u0001H\u0000¢\u0006\u0002\u0010\t¨\u0006\n"}, m57991d2 = {"SharedApiClassesClassLoader", "Ljava/lang/ClassLoader;", "newInstance", "loadImplementation", "T", "", "cls", "Lkotlin/reflect/KClass;", "classLoader", "(Lkotlin/reflect/KClass;Ljava/lang/ClassLoader;)Ljava/lang/Object;", "kotlin-build-tools-api"}, m57992k = 2, m57993mv = {1, 5, 1}, m57995xi = 48)
@JvmName(name = "SharedApiClassesClassLoader")
/* loaded from: classes6.dex */
public final class SharedApiClassesClassLoader {
    @NotNull
    public static final <T> T loadImplementation(@NotNull KClass<T> cls, @NotNull ClassLoader classLoader) {
        Intrinsics.checkNotNullParameter(cls, "cls");
        Intrinsics.checkNotNullParameter(classLoader, "classLoader");
        ServiceLoader implementations = ServiceLoader.load(JvmClassMappingKt.getJavaClass((KClass) cls), classLoader);
        Intrinsics.checkNotNullExpressionValue(implementations, "implementations");
        if (CollectionsKt.firstOrNull(implementations) == null) {
            throw new IllegalStateException(("The classpath contains no implementation for " + cls.getQualifiedName()).toString());
        }
        T t11 = (T) CollectionsKt.singleOrNull(implementations);
        if (t11 != null) {
            return t11;
        }
        throw new IllegalStateException(("The classpath contains more than one implementation for " + cls.getQualifiedName()).toString());
    }

    @JvmName(name = "newInstance")
    @NotNull
    @ExperimentalBuildToolsApi
    public static final ClassLoader newInstance() {
        ClassLoader classLoader = SharedApiClassesClassLoaderImpl.class.getClassLoader();
        Intrinsics.checkNotNullExpressionValue(classLoader, "SharedApiClassesClassLoa…l::class.java.classLoader");
        String name = SharedApiClassesClassLoaderImpl.class.getPackage().getName();
        Intrinsics.checkNotNullExpressionValue(name, "SharedApiClassesClassLoa…class.java.`package`.name");
        return new SharedApiClassesClassLoaderImpl(classLoader, name);
    }
}
