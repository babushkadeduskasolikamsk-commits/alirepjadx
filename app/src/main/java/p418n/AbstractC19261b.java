package p418n;

import android.app.Application;
import android.content.Context;
import android.taobao.windvane.jsbridge.utils.WVUtils;
import android.text.TextUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import p235g0.AbstractC14660a;
import p235g0.AbstractC14671l;

/* renamed from: n.b */
/* loaded from: classes.dex */
public abstract class AbstractC19261b {
    /* renamed from: a */
    public static boolean m61821a(File file, File file2) {
        return m61822b(file, file2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x009d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00a7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:? A[SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean m61822b(java.io.File r3, java.io.File r4, byte[] r5) throws java.lang.Throwable {
        /*
            r0 = 0
            r1 = 0
            boolean r2 = r3.exists()     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> L2d
            if (r2 != 0) goto L31
            boolean r4 = p235g0.AbstractC14671l.m51726h()     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> L2d
            if (r4 == 0) goto L30
            java.lang.String r4 = "FileManager"
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> L2d
            r5.<init>()     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> L2d
            java.lang.String r2 = "src file not exist, "
            r5.append(r2)     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> L2d
            java.io.File r3 = r3.getAbsoluteFile()     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> L2d
            r5.append(r3)     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> L2d
            java.lang.String r3 = r5.toString()     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> L2d
            p235g0.AbstractC14671l.m51739u(r4, r3)     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> L2d
            goto L30
        L29:
            r3 = move-exception
            r4 = r1
            goto L9b
        L2d:
            r3 = move-exception
            r4 = r1
            goto L82
        L30:
            return r0
        L31:
            boolean r2 = r4.exists()     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> L2d
            if (r2 != 0) goto L3a
            r4.createNewFile()     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> L2d
        L3a:
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> L2d
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> L2d
            java.io.FileOutputStream r3 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L7c java.lang.Exception -> L7f
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L7c java.lang.Exception -> L7f
            if (r5 == 0) goto L58
            int r4 = r5.length     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L52
            r1 = 10
            if (r4 >= r1) goto L5c
            goto L58
        L4c:
            r4 = move-exception
            r1 = r4
            r4 = r3
            r3 = r1
        L50:
            r1 = r2
            goto L9b
        L52:
            r4 = move-exception
            r1 = r4
            r4 = r3
            r3 = r1
        L56:
            r1 = r2
            goto L82
        L58:
            r4 = 2048(0x800, float:2.87E-42)
            byte[] r5 = new byte[r4]     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L52
        L5c:
            int r4 = r2.read(r5)     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L52
            r1 = -1
            if (r4 == r1) goto L67
            r3.write(r5, r0, r4)     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L52
            goto L5c
        L67:
            r3.flush()     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L52
            r2.close()     // Catch: java.io.IOException -> L6e
            goto L72
        L6e:
            r4 = move-exception
            r4.printStackTrace()
        L72:
            r3.close()     // Catch: java.io.IOException -> L76
            goto L7a
        L76:
            r3 = move-exception
            r3.printStackTrace()
        L7a:
            r3 = 1
            return r3
        L7c:
            r3 = move-exception
            r4 = r1
            goto L50
        L7f:
            r3 = move-exception
            r4 = r1
            goto L56
        L82:
            r3.printStackTrace()     // Catch: java.lang.Throwable -> L9a
            if (r1 == 0) goto L8f
            r1.close()     // Catch: java.io.IOException -> L8b
            goto L8f
        L8b:
            r3 = move-exception
            r3.printStackTrace()
        L8f:
            if (r4 == 0) goto L99
            r4.close()     // Catch: java.io.IOException -> L95
            goto L99
        L95:
            r3 = move-exception
            r3.printStackTrace()
        L99:
            return r0
        L9a:
            r3 = move-exception
        L9b:
            if (r1 == 0) goto La5
            r1.close()     // Catch: java.io.IOException -> La1
            goto La5
        La1:
            r5 = move-exception
            r5.printStackTrace()
        La5:
            if (r4 == 0) goto Laf
            r4.close()     // Catch: java.io.IOException -> Lab
            goto Laf
        Lab:
            r4 = move-exception
            r4.printStackTrace()
        Laf:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p418n.AbstractC19261b.m61822b(java.io.File, java.io.File, byte[]):boolean");
    }

    /* renamed from: c */
    public static boolean m61823c(String str, String str2) {
        String strM61828h = m61828h(str);
        String strM61828h2 = m61828h(str2);
        new File(strM61828h2).mkdirs();
        File[] fileArrListFiles = new File(strM61828h).listFiles();
        byte[] bArr = new byte[2048];
        if (fileArrListFiles == null) {
            return false;
        }
        for (int i11 = 0; i11 < fileArrListFiles.length; i11++) {
            if (fileArrListFiles[i11].isFile()) {
                if (!m61822b(fileArrListFiles[i11], new File(new File(strM61828h2).getAbsolutePath() + File.separator + fileArrListFiles[i11].getName()), bArr)) {
                    return false;
                }
            }
            if (fileArrListFiles[i11].isDirectory()) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(strM61828h);
                String str3 = File.separator;
                sb2.append(str3);
                sb2.append(fileArrListFiles[i11].getName());
                if (!m61823c(sb2.toString(), strM61828h2 + str3 + fileArrListFiles[i11].getName())) {
                    return false;
                }
            }
        }
        return true;
    }

    /* renamed from: d */
    public static String m61824d(Application application, String str, String str2, boolean z11) {
        StringBuilder sb2;
        String strM61826f = null;
        if (z11) {
            File externalCacheDir = application.getExternalCacheDir();
            if (externalCacheDir != null) {
                sb2 = new StringBuilder();
                sb2.append(externalCacheDir.getAbsolutePath());
                sb2.append(File.separator);
            } else {
                File fileM51664a = AbstractC14660a.m51664a(application);
                if (fileM51664a != null) {
                    sb2 = new StringBuilder();
                    sb2.append(fileM51664a.getAbsolutePath());
                    sb2.append(File.separator);
                } else {
                    sb2 = null;
                }
            }
            if (!TextUtils.isEmpty(str) && sb2 != null) {
                sb2.append(str);
                sb2.append(File.separator);
                sb2.append(str2);
                strM61826f = sb2.toString();
            }
        }
        if (strM61826f == null) {
            strM61826f = m61826f(application, str, str2);
        }
        AbstractC14671l.m51719a("FileManager", "createBaseDir path:" + strM61826f);
        return strM61826f;
    }

    /* renamed from: e */
    public static File m61825e(Context context, String str) {
        String absolutePath = context.getFilesDir().getAbsolutePath();
        if (!TextUtils.isEmpty(str)) {
            absolutePath = absolutePath + File.separator + str;
        }
        File file = new File(absolutePath);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    /* renamed from: f */
    public static String m61826f(Application application, String str, String str2) {
        if (application.getFilesDir() == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(application.getCacheDir().getAbsolutePath());
        if (!TextUtils.isEmpty(str)) {
            sb2.append(File.separator);
            sb2.append(str);
        }
        sb2.append(File.separator);
        sb2.append(str2);
        String string = sb2.toString();
        AbstractC14671l.m51719a("FileManager", "createInnerCacheStorage path:" + string);
        return string;
    }

    /* renamed from: g */
    public static String m61827g(Application application, String str, String str2) {
        if (application.getFilesDir() == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(application.getFilesDir().getAbsolutePath());
        if (!TextUtils.isEmpty(str)) {
            sb2.append(File.separator);
            sb2.append(str);
        }
        sb2.append(File.separator);
        sb2.append(str2);
        String string = sb2.toString();
        AbstractC14671l.m51719a("FileManager", "createInnerfileStorage path:" + string);
        return string;
    }

    /* renamed from: h */
    public static String m61828h(String str) {
        String strReplaceAll = str.replaceAll(WVUtils.URL_SEPARATOR, "/");
        return strReplaceAll.endsWith("/") ? strReplaceAll.substring(0, strReplaceAll.length() - 1) : strReplaceAll;
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x0242 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:141:? A[SYNTHETIC] */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m61829i(java.lang.String r19, java.lang.String r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 634
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p418n.AbstractC19261b.m61829i(java.lang.String, java.lang.String):java.lang.String");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.util.zip.ZipInputStream] */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.lang.StringBuilder] */
    /* renamed from: j */
    public static boolean m61830j(InputStream inputStream, String str) throws Throwable {
        ?? r42;
        ZipInputStream zipInputStream;
        if (inputStream == null || str == null) {
            return false;
        }
        boolean zEndsWith = str.endsWith("/");
        boolean z11 = zEndsWith;
        if (!zEndsWith) {
            ?? sb2 = new StringBuilder();
            sb2.append(str);
            sb2.append("/");
            str = sb2.toString();
            z11 = sb2;
        }
        FileOutputStream fileOutputStream = null;
        try {
            try {
                ZipInputStream zipInputStream2 = new ZipInputStream(inputStream);
                try {
                    byte[] bArr = new byte[1024];
                    StringBuffer stringBuffer = new StringBuffer(200);
                    while (true) {
                        ZipEntry nextEntry = zipInputStream2.getNextEntry();
                        if (nextEntry == null) {
                            break;
                        }
                        stringBuffer.append(nextEntry.getName());
                        if (!stringBuffer.toString().contains("../")) {
                            File file = new File(str + stringBuffer.toString());
                            stringBuffer.delete(0, stringBuffer.length());
                            if (nextEntry.isDirectory()) {
                                file.mkdirs();
                            } else {
                                if (!file.getParentFile().exists()) {
                                    file.getParentFile().mkdirs();
                                }
                                FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                                while (true) {
                                    try {
                                        int i11 = zipInputStream2.read(bArr, 0, 1024);
                                        if (i11 <= 0) {
                                            break;
                                        }
                                        fileOutputStream2.write(bArr, 0, i11);
                                    } catch (Exception e11) {
                                        e = e11;
                                        fileOutputStream = fileOutputStream2;
                                        zipInputStream = zipInputStream2;
                                        AbstractC14671l.m51722d("FileManager", "unzip: IOException:" + e.getMessage());
                                        if (fileOutputStream != null) {
                                            try {
                                                fileOutputStream.close();
                                            } catch (IOException e12) {
                                                AbstractC14671l.m51722d("FileManager", "close Stream Exception:" + e12.getMessage());
                                                return false;
                                            }
                                        }
                                        if (zipInputStream != null) {
                                            zipInputStream.close();
                                        }
                                        inputStream.close();
                                        return false;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        fileOutputStream = fileOutputStream2;
                                        r42 = zipInputStream2;
                                        if (fileOutputStream != null) {
                                            try {
                                                fileOutputStream.close();
                                            } catch (IOException e13) {
                                                AbstractC14671l.m51722d("FileManager", "close Stream Exception:" + e13.getMessage());
                                                throw th;
                                            }
                                        }
                                        if (r42 != 0) {
                                            r42.close();
                                        }
                                        inputStream.close();
                                        throw th;
                                    }
                                }
                                fileOutputStream2.close();
                                fileOutputStream = fileOutputStream2;
                            }
                        }
                    }
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e14) {
                            AbstractC14671l.m51722d("FileManager", "close Stream Exception:" + e14.getMessage());
                            return true;
                        }
                    }
                    zipInputStream2.close();
                    inputStream.close();
                    return true;
                } catch (Exception e15) {
                    e = e15;
                    zipInputStream = zipInputStream2;
                }
            } catch (Exception e16) {
                e = e16;
                zipInputStream = null;
            } catch (Throwable th3) {
                th = th3;
                r42 = 0;
            }
        } catch (Throwable th4) {
            th = th4;
            r42 = z11;
        }
    }

    /* renamed from: k */
    public static boolean m61831k(String str, String str2) {
        if (str != null && str2 != null) {
            try {
                return m61830j(new FileInputStream(str), str2);
            } catch (FileNotFoundException e11) {
                e11.printStackTrace();
            }
        }
        return false;
    }
}
