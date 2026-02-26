package com.google.common.collect;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Map;
import java.util.Set;

/* renamed from: com.google.common.collect.p0 */
/* loaded from: classes5.dex */
public abstract class AbstractC11616p0 {
    /* renamed from: a */
    public static Object[] m41522a(Object[] objArr, int i11, int i12, Object[] objArr2) {
        return Arrays.copyOfRange(objArr, i11, i12, objArr2.getClass());
    }

    /* renamed from: b */
    public static Object[] m41523b(Object[] objArr, int i11) {
        return (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i11);
    }

    /* renamed from: c */
    public static Map m41524c(int i11) {
        return CompactHashMap.createWithExpectedSize(i11);
    }

    /* renamed from: d */
    public static Set m41525d(int i11) {
        return CompactHashSet.createWithExpectedSize(i11);
    }

    /* renamed from: e */
    public static Map m41526e(int i11) {
        return CompactLinkedHashMap.createWithExpectedSize(i11);
    }

    /* renamed from: f */
    public static Set m41527f(int i11) {
        return CompactLinkedHashSet.createWithExpectedSize(i11);
    }

    /* renamed from: g */
    public static Set m41528g() {
        return CompactHashSet.create();
    }

    /* renamed from: h */
    public static Map m41529h() {
        return CompactHashMap.create();
    }

    /* renamed from: i */
    public static MapMaker m41530i(MapMaker mapMaker) {
        return mapMaker.m41128l();
    }
}
