package com.p117my.tracker.obfuscated;

import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeSet;

/* renamed from: com.my.tracker.obfuscated.y */
/* loaded from: classes5.dex */
public final class C12739y {
    /* renamed from: a */
    public static void m46497a(int i11, Map<String, String> map, ByteArrayOutputStream byteArrayOutputStream, OutputStream outputStream) {
        if (map == null || map.isEmpty()) {
            return;
        }
        Iterator it = new TreeSet(map.keySet()).iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            byteArrayOutputStream.reset();
            for (int i12 : InterfaceC12700o0.f38280w) {
                if (i12 == 1) {
                    C12704p0.m46360a(1, str, byteArrayOutputStream);
                } else if (i12 == 2) {
                    C12704p0.m46360a(2, map.get(str), byteArrayOutputStream);
                }
            }
            if (byteArrayOutputStream.size() > 0) {
                C12704p0.m46358a(i11, byteArrayOutputStream, outputStream);
            }
        }
    }
}
