package com.aliexpress.aer.aernetwork.core;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m57991d2 = {"Lcom/aliexpress/aer/aernetwork/core/Method;", "", "method", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "GET", "POST", "PUT", "DELETE", "PATCH", "OPTIONS", "aernetwork_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public final class Method {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Method[] $VALUES;
    public static final Method GET = new Method("GET", 0, "GET");
    public static final Method POST = new Method("POST", 1, "POST");
    public static final Method PUT = new Method("PUT", 2, "PUT");
    public static final Method DELETE = new Method("DELETE", 3, "DELETE");
    public static final Method PATCH = new Method("PATCH", 4, "PATCH");
    public static final Method OPTIONS = new Method("OPTIONS", 5, "OPTIONS");

    private static final /* synthetic */ Method[] $values() {
        return new Method[]{GET, POST, PUT, DELETE, PATCH, OPTIONS};
    }

    static {
        Method[] methodArr$values = $values();
        $VALUES = methodArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(methodArr$values);
    }

    private Method(String str, int i11, String str2) {
    }

    @NotNull
    public static EnumEntries<Method> getEntries() {
        return $ENTRIES;
    }

    public static Method valueOf(String str) {
        return (Method) Enum.valueOf(Method.class, str);
    }

    public static Method[] values() {
        return (Method[]) $VALUES.clone();
    }
}
