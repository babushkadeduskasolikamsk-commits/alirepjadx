package io.appmetrica.analytics.coreutils.internal.p305io;

import androidx.annotation.Nullable;
import io.appmetrica.analytics.coreapi.internal.p303io.Compressor;
import java.io.IOException;

/* loaded from: classes5.dex */
public class GZIPCompressor implements Compressor {
    @Override // io.appmetrica.analytics.coreapi.internal.p303io.Compressor
    @Nullable
    public byte[] compress(@Nullable byte[] bArr) throws IOException {
        if (bArr == null) {
            return null;
        }
        return GZIPUtils.gzipBytes(bArr);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.p303io.Compressor
    @Nullable
    public byte[] uncompress(@Nullable byte[] bArr) throws IOException {
        if (bArr == null) {
            return null;
        }
        return GZIPUtils.unGzipBytes(bArr);
    }
}
