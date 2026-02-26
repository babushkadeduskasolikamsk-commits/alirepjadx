package com.bumptech.glide.load.model;

import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8337b;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import p197ev.C14301e;
import p197ev.InterfaceC14297a;

/* loaded from: classes.dex */
public class StreamEncoder implements InterfaceC14297a {
    private static final String TAG = "StreamEncoder";
    private final InterfaceC8337b byteArrayPool;

    public StreamEncoder(InterfaceC8337b interfaceC8337b) {
        this.byteArrayPool = interfaceC8337b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v8 */
    @Override // p197ev.InterfaceC14297a
    public boolean encode(@NonNull InputStream inputStream, @NonNull File file, @NonNull C14301e c14301e) throws Throwable {
        byte[] bArr = (byte[]) this.byteArrayPool.mo31449b(65536, byte[].class);
        boolean z11 = false;
        ?? r12 = 0;
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                while (true) {
                    try {
                        int i11 = inputStream.read(bArr);
                        r12 = -1;
                        if (i11 == -1) {
                            break;
                        }
                        fileOutputStream2.write(bArr, 0, i11);
                    } catch (IOException unused) {
                        fileOutputStream = fileOutputStream2;
                        Log.isLoggable(TAG, 3);
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException unused2) {
                            }
                        }
                        this.byteArrayPool.put(bArr);
                        r12 = fileOutputStream;
                        return z11;
                    } catch (Throwable th2) {
                        th = th2;
                        r12 = fileOutputStream2;
                        if (r12 != 0) {
                            try {
                                r12.close();
                            } catch (IOException unused3) {
                            }
                        }
                        this.byteArrayPool.put(bArr);
                        throw th;
                    }
                }
                fileOutputStream2.close();
                try {
                    fileOutputStream2.close();
                } catch (IOException unused4) {
                }
                this.byteArrayPool.put(bArr);
                z11 = true;
            } catch (IOException unused5) {
            }
            return z11;
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
