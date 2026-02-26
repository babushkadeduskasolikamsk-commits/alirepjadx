package io.appmetrica.analytics.network.impl;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.p369io.CloseableKt;

/* renamed from: io.appmetrica.analytics.network.impl.e */
/* loaded from: classes6.dex */
public abstract class AbstractC16805e {
    /* renamed from: a */
    public static byte[] m55675a(int i11, Function0 function0) {
        try {
            InputStream inputStream = (InputStream) function0.invoke();
            if (inputStream != null) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        try {
                            byte[] bArr = new byte[8192];
                            int i12 = 0;
                            while (true) {
                                int i13 = inputStream.read(bArr);
                                if (-1 == i13 || i12 > i11) {
                                    break;
                                }
                                if (i13 > 0) {
                                    byteArrayOutputStream.write(bArr, 0, i13);
                                    i12 += i13;
                                }
                            }
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            CloseableKt.closeFinally(byteArrayOutputStream, null);
                            CloseableKt.closeFinally(inputStream, null);
                            return byteArray;
                        } finally {
                        }
                    } catch (Throwable unused) {
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(byteArrayOutputStream, null);
                        CloseableKt.closeFinally(inputStream, null);
                    }
                } finally {
                }
            }
        } catch (Throwable unused2) {
        }
        return new byte[0];
    }

    /* renamed from: a */
    public static final Map m55674a(Map map) {
        return Collections.unmodifiableMap(new HashMap(map));
    }
}
