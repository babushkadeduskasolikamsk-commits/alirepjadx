package com.yandex.runtime.bindings;

import java.lang.Enum;

/* loaded from: classes4.dex */
public class EnumHandler<T extends Enum<T>> implements ArchivingHandler<T> {
    private Class<T> enumClass;
    private final boolean isOptional;

    public EnumHandler(Class<T> cls) {
        this(false, cls);
    }

    public EnumHandler(boolean z11, Class<T> cls) {
        this.isOptional = z11;
        this.enumClass = cls;
    }

    @Override // com.yandex.runtime.bindings.ArchivingHandler
    public T add(T t11, Archive archive) {
        return (T) archive.add((Archive) t11, this.isOptional, (Class<Archive>) this.enumClass);
    }
}
