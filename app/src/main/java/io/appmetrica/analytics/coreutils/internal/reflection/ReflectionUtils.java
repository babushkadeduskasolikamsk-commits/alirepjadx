package io.appmetrica.analytics.coreutils.internal.reflection;

import java.lang.reflect.Constructor;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001J\"\u0010\u0005\u001a\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010\u0002\u0018\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0087\b¢\u0006\u0004\b\u0005\u0010\u0006J-\u0010\u0005\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0007¢\u0006\u0004\b\u0005\u0010\tJ,\u0010\n\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0007\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0007J\u0016\u0010\u000b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00072\u0006\u0010\u0004\u001a\u00020\u0003H\u0007J\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u0003H\u0007¨\u0006\u000e"}, m57991d2 = {"Lio/appmetrica/analytics/coreutils/internal/reflection/ReflectionUtils;", "", "T", "", "className", "loadAndInstantiateClassWithDefaultConstructor", "(Ljava/lang/String;)Ljava/lang/Object;", "Ljava/lang/Class;", "targetType", "(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;", "loadClass", "findClass", "", "detectClassExists", "core-utils_release"}, m57992k = 1, m57993mv = {1, 6, 0})
/* loaded from: classes5.dex */
public final class ReflectionUtils {

    @NotNull
    public static final ReflectionUtils INSTANCE = new ReflectionUtils();

    private ReflectionUtils() {
    }

    @JvmStatic
    public static final boolean detectClassExists(@NotNull String className) {
        return findClass(className) != null;
    }

    @JvmStatic
    @Nullable
    public static final Class<?> findClass(@NotNull String className) {
        try {
            return Class.forName(className, false, ReflectionUtils.class.getClassLoader());
        } catch (Throwable unused) {
            return null;
        }
    }

    @JvmStatic
    @Nullable
    public static final <T> T loadAndInstantiateClassWithDefaultConstructor(@NotNull String className, @NotNull Class<T> targetType) {
        Constructor<T> constructor;
        try {
            Class clsLoadClass = loadClass(className, targetType);
            if (clsLoadClass != null && (constructor = clsLoadClass.getConstructor(null)) != null) {
                return constructor.newInstance(null);
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    @JvmStatic
    @Nullable
    public static final <T> Class<T> loadClass(@NotNull String className, @NotNull Class<T> targetType) {
        try {
            Class<T> cls = (Class<T>) Class.forName(className);
            if (targetType.isAssignableFrom(cls)) {
                return cls;
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    @JvmStatic
    public static final /* synthetic */ <T> T loadAndInstantiateClassWithDefaultConstructor(String className) {
        Intrinsics.reifiedOperationMarker(4, "T");
        return (T) loadAndInstantiateClassWithDefaultConstructor(className, Object.class);
    }
}
