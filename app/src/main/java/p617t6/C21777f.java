package p617t6;

import android.util.Pair;
import com.airbnb.lottie.network.FileExtension;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import p669v6.AbstractC22411d;

/* renamed from: t6.f */
/* loaded from: classes3.dex */
public class C21777f {

    /* renamed from: a */
    public final InterfaceC21775d f64210a;

    public C21777f(InterfaceC21775d interfaceC21775d) {
        this.f64210a = interfaceC21775d;
    }

    /* renamed from: b */
    public static String m69632b(String str, FileExtension fileExtension, boolean z11) {
        String strTempExtension = z11 ? fileExtension.tempExtension() : fileExtension.extension;
        String strReplaceAll = str.replaceAll("\\W+", "");
        int length = 242 - strTempExtension.length();
        if (strReplaceAll.length() > length) {
            strReplaceAll = m69633d(strReplaceAll, length);
        }
        return "lottie_cache_" + strReplaceAll + strTempExtension;
    }

    /* renamed from: d */
    public static String m69633d(String str, int i11) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(str.getBytes());
            StringBuilder sb2 = new StringBuilder();
            for (byte b11 : bArrDigest) {
                sb2.append(String.format("%02x", Byte.valueOf(b11)));
            }
            return sb2.toString();
        } catch (NoSuchAlgorithmException unused) {
            return str.substring(0, i11);
        }
    }

    /* renamed from: a */
    public Pair m69634a(String str) {
        try {
            File fileM69635c = m69635c(str);
            if (fileM69635c == null) {
                return null;
            }
            FileInputStream fileInputStream = new FileInputStream(fileM69635c);
            FileExtension fileExtension = fileM69635c.getAbsolutePath().endsWith(".zip") ? FileExtension.ZIP : fileM69635c.getAbsolutePath().endsWith(".gz") ? FileExtension.GZIP : FileExtension.JSON;
            AbstractC22411d.m71476a("Cache hit for " + str + " at " + fileM69635c.getAbsolutePath());
            return new Pair(fileExtension, fileInputStream);
        } catch (FileNotFoundException unused) {
            return null;
        }
    }

    /* renamed from: c */
    public final File m69635c(String str) {
        File file = new File(m69636e(), m69632b(str, FileExtension.JSON, false));
        if (file.exists()) {
            return file;
        }
        File file2 = new File(m69636e(), m69632b(str, FileExtension.ZIP, false));
        if (file2.exists()) {
            return file2;
        }
        File file3 = new File(m69636e(), m69632b(str, FileExtension.GZIP, false));
        if (file3.exists()) {
            return file3;
        }
        return null;
    }

    /* renamed from: e */
    public final File m69636e() {
        File fileMo16671a = this.f64210a.mo16671a();
        if (fileMo16671a.isFile()) {
            fileMo16671a.delete();
        }
        if (!fileMo16671a.exists()) {
            fileMo16671a.mkdirs();
        }
        return fileMo16671a;
    }

    /* renamed from: f */
    public void m69637f(String str, FileExtension fileExtension) {
        File file = new File(m69636e(), m69632b(str, fileExtension, true));
        File file2 = new File(file.getAbsolutePath().replace(".temp", ""));
        boolean zRenameTo = file.renameTo(file2);
        AbstractC22411d.m71476a("Copying temp file to real file (" + file2 + ")");
        if (zRenameTo) {
            return;
        }
        AbstractC22411d.m71478c("Unable to rename cache file " + file.getAbsolutePath() + " to " + file2.getAbsolutePath() + ".");
    }

    /* renamed from: g */
    public File m69638g(String str, InputStream inputStream, FileExtension fileExtension) throws IOException {
        File file = new File(m69636e(), m69632b(str, fileExtension, true));
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i11 = inputStream.read(bArr);
                    if (i11 == -1) {
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        return file;
                    }
                    fileOutputStream.write(bArr, 0, i11);
                }
            } catch (Throwable th2) {
                fileOutputStream.close();
                throw th2;
            }
        } finally {
            inputStream.close();
        }
    }
}
