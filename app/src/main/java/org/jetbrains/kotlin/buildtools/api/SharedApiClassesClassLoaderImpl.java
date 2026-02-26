package org.jetbrains.kotlin.buildtools.api;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.kotlin.buildtools.internal.ClassLoaderUtilsKt;

@Metadata(m57990d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u001c\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\nH\u0014R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m57991d2 = {"Lorg/jetbrains/kotlin/buildtools/api/SharedApiClassesClassLoaderImpl;", "Ljava/lang/ClassLoader;", "parent", "allowedPackage", "", "(Ljava/lang/ClassLoader;Ljava/lang/String;)V", "loadClass", "Ljava/lang/Class;", "name", "resolve", "", "kotlin-build-tools-api"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
final class SharedApiClassesClassLoaderImpl extends ClassLoader {

    @NotNull
    private final String allowedPackage;

    @NotNull
    private final ClassLoader parent;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharedApiClassesClassLoaderImpl(@NotNull ClassLoader parent, @NotNull String allowedPackage) {
        super(ClassLoaderUtilsKt.getJdkClassesClassLoader());
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(allowedPackage, "allowedPackage");
        this.parent = parent;
        this.allowedPackage = allowedPackage;
    }

    @Override // java.lang.ClassLoader
    @NotNull
    public Class<?> loadClass(@NotNull String name, boolean resolve) throws ClassNotFoundException {
        Intrinsics.checkNotNullParameter(name, "name");
        if (StringsKt.startsWith$default(name, this.allowedPackage, false, 2, (Object) null)) {
            Class<?> clsLoadClass = this.parent.loadClass(name);
            Intrinsics.checkNotNullExpressionValue(clsLoadClass, "{\n            parent.loadClass(name)\n        }");
            return clsLoadClass;
        }
        Class<?> clsLoadClass2 = super.loadClass(name, resolve);
        Intrinsics.checkNotNullExpressionValue(clsLoadClass2, "{\n            super.load…(name, resolve)\n        }");
        return clsLoadClass2;
    }
}
