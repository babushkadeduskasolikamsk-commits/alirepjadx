package androidx.room.util;

import android.os.Build;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.channels.ReadableByteChannel;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;

/* renamed from: androidx.room.util.d */
/* loaded from: classes3.dex */
public abstract class AbstractC2746d {
    /* renamed from: a */
    public static final void m13027a(ReadableByteChannel input, FileChannel output) throws Throwable {
        ReadableByteChannel readableByteChannel;
        FileChannel fileChannel;
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(output, "output");
        try {
            try {
                if (Build.VERSION.SDK_INT <= 23) {
                    readableByteChannel = input;
                    fileChannel = output;
                    InputStream inputStreamNewInputStream = Channels.newInputStream(readableByteChannel);
                    OutputStream outputStreamNewOutputStream = Channels.newOutputStream(fileChannel);
                    byte[] bArr = new byte[4096];
                    while (true) {
                        int i11 = inputStreamNewInputStream.read(bArr);
                        if (i11 <= 0) {
                            break;
                        } else {
                            outputStreamNewOutputStream.write(bArr, 0, i11);
                        }
                    }
                } else {
                    readableByteChannel = input;
                    fileChannel = output;
                    fileChannel.transferFrom(readableByteChannel, 0L, LongCompanionObject.MAX_VALUE);
                }
                fileChannel.force(false);
                readableByteChannel.close();
                fileChannel.close();
            } catch (Throwable th2) {
                th = th2;
                Throwable th3 = th;
                readableByteChannel.close();
                fileChannel.close();
                throw th3;
            }
        } catch (Throwable th4) {
            th = th4;
            readableByteChannel = input;
            fileChannel = output;
        }
    }
}
