package android.taobao.windvane.cache;

import com.adjust.sdk.Constants;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import p235g0.AbstractC14671l;
import p764y.C23082f;

/* renamed from: android.taobao.windvane.cache.e */
/* loaded from: classes3.dex */
public abstract class AbstractC0292e {
    /* renamed from: a */
    public static C0291d m926a(String str) {
        if (str.length() > 60 && str.charAt(13) == '~' && str.charAt(27) == '~' && str.charAt(60) == '~') {
            C0291d c0291d = new C0291d();
            String[] strArrSplit = str.split("~");
            if (7 != strArrSplit.length) {
                return null;
            }
            try {
                c0291d.f723a = Long.parseLong(strArrSplit[0]);
                try {
                    c0291d.f724b = Long.parseLong(strArrSplit[1]);
                    c0291d.f725c = strArrSplit[2];
                    c0291d.f727e = strArrSplit[3];
                    c0291d.f726d = strArrSplit[4];
                    c0291d.f728f = strArrSplit[5];
                    c0291d.f729g = strArrSplit[6];
                    return c0291d;
                } catch (NumberFormatException e11) {
                    e11.printStackTrace();
                    return null;
                }
            } catch (NumberFormatException e12) {
                e12.printStackTrace();
            }
        }
        return null;
    }

    /* renamed from: b */
    public static C0291d m927b(byte[] bArr, int i11, int i12) {
        try {
            return m926a(new String(bArr, i11, i12, Constants.ENCODING));
        } catch (UnsupportedEncodingException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: c */
    public static void m928c(C0291d c0291d, FileChannel fileChannel) throws IOException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        byte[] bArrM924a = c0291d.m924a();
        if (bArrM924a == null) {
            return;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArrM924a.length + 1);
        byteBufferAllocate.put(bArrM924a);
        byteBufferAllocate.put((byte) 10);
        byteBufferAllocate.position(0);
        try {
            fileChannel.write(byteBufferAllocate, c0291d.f730h);
        } catch (IOException e11) {
            AbstractC14671l.m51722d("FileInfoParser", "refreshFileInfo: write error. " + e11.getMessage());
        }
        if (AbstractC14671l.m51726h()) {
            AbstractC14671l.m51719a("FileInfoParser", "refreshFileInfo time cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
        }
    }

    /* renamed from: d */
    public static C0291d m929d(int i11, C0291d c0291d, FileChannel fileChannel) throws IOException {
        if (AbstractC14671l.m51726h()) {
            AbstractC14671l.m51719a("FileInfoParser", "updateFileInfo filename:" + c0291d.f725c + "operation:" + i11);
        }
        if (i11 == 1) {
            m928c(c0291d, fileChannel);
            return c0291d;
        }
        if (i11 == 2) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (c0291d.f723a == 0) {
                c0291d.f723a = jCurrentTimeMillis + C23082f.UPDATE_MAX_AGE;
            }
            m928c(c0291d, fileChannel);
            return c0291d;
        }
        if (i11 == 3) {
            c0291d.f731i = false;
            m928c(c0291d, fileChannel);
            return c0291d;
        }
        if (i11 != 4) {
            return c0291d;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (c0291d.f723a == 0) {
            c0291d.f723a = jCurrentTimeMillis2 + C23082f.UPDATE_MAX_AGE;
        }
        try {
            c0291d.f730h = fileChannel.size();
        } catch (IOException e11) {
            AbstractC14671l.m51722d("FileInfoParser", "updateFileInfo setPos error:" + c0291d.f725c + ". fChannel.size():" + e11.getMessage());
        }
        m928c(c0291d, fileChannel);
        return c0291d;
    }
}
