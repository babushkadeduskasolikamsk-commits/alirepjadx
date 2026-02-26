package com.taobao.securityjni;

import android.content.Context;
import android.content.res.AssetManager;
import androidx.annotation.NonNull;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* loaded from: classes5.dex */
public class SGJpgProcess {
    private static String[] DEFAULT_FILES = {"res/drawable/yw_1222.jpg", "res/drawable/yw_1222_mwua.jpg", "res/drawable/yw_1222_sharetoken.jpg"};
    private static String FINISHED_FILE_NAME = "SGJpgProcessFinished";
    private static String JPG_DIR_PREFIX = "jpgs_";
    private static String JPG_PREFIX = "yw_1222";
    private static String ROOT_FOLDER = "SGLib";
    private static final String TAG = "SG_Compatible";
    private static Method sOpenNonAssetMethod;
    private static boolean sOpenNonAssetMethodFetched;
    private Context ctx;

    public SGJpgProcess(Context context) {
        this.ctx = context;
    }

    private boolean deleteDir(File file) {
        if (file == null) {
            return false;
        }
        if (file.isDirectory()) {
            String[] list = file.list();
            for (int i11 = 0; list != null && i11 < list.length; i11++) {
                if (!deleteDir(new File(file, list[i11]))) {
                    return false;
                }
            }
        }
        return file.delete();
    }

    private void fetchOpenNonAssetMethod() throws NoSuchMethodException, SecurityException {
        if (sOpenNonAssetMethodFetched) {
            return;
        }
        try {
            Method declaredMethod = AssetManager.class.getDeclaredMethod("openNonAsset", String.class);
            sOpenNonAssetMethod = declaredMethod;
            declaredMethod.setAccessible(true);
        } catch (NoSuchMethodException unused) {
        }
        sOpenNonAssetMethodFetched = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0028, code lost:
    
        r4 = r2.processName;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x002a, code lost:
    
        if (r4 == null) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x002c, code lost:
    
        return r4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String getProcessName(android.content.Context r4) {
        /*
            java.lang.String r0 = ""
            int r1 = android.os.Process.myPid()     // Catch: java.lang.Throwable -> L2d
            if (r4 == 0) goto L2d
            java.lang.String r2 = "activity"
            java.lang.Object r4 = r4.getSystemService(r2)     // Catch: java.lang.Throwable -> L2d
            android.app.ActivityManager r4 = (android.app.ActivityManager) r4     // Catch: java.lang.Throwable -> L2d
            java.util.List r4 = r4.getRunningAppProcesses()     // Catch: java.lang.Throwable -> L2d
            java.util.Iterator r4 = r4.iterator()     // Catch: java.lang.Throwable -> L2d
        L18:
            boolean r2 = r4.hasNext()     // Catch: java.lang.Throwable -> L2d
            if (r2 == 0) goto L2d
            java.lang.Object r2 = r4.next()     // Catch: java.lang.Throwable -> L2d
            android.app.ActivityManager$RunningAppProcessInfo r2 = (android.app.ActivityManager.RunningAppProcessInfo) r2     // Catch: java.lang.Throwable -> L2d
            int r3 = r2.pid     // Catch: java.lang.Throwable -> L2d
            if (r3 != r1) goto L18
            java.lang.String r4 = r2.processName     // Catch: java.lang.Throwable -> L2d
            if (r4 == 0) goto L2d
            return r4
        L2d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.taobao.securityjni.SGJpgProcess.getProcessName(android.content.Context):java.lang.String");
    }

    private boolean isMainProcess() {
        try {
            return getProcessName(this.ctx).equals(this.ctx.getPackageName());
        } catch (Exception unused) {
            return false;
        }
    }

    private boolean isPathSecurityValid(String str) {
        return !Pattern.compile("\\S*(\\.\\.)+(%)*\\S*").matcher(str).find();
    }

    private boolean unzipByAssetManager(String str, String str2, String[] strArr) throws Throwable {
        int iIndexOf;
        FileOutputStream fileOutputStream;
        int iAvailable;
        BufferedOutputStream bufferedOutputStream;
        for (String str3 : strArr) {
            if (isPathSecurityValid(str3) && (iIndexOf = str3.indexOf(str2)) >= 0) {
                try {
                    InputStream inputStreamOpenNonAsset = openNonAsset(this.ctx.getAssets(), str3);
                    if (inputStreamOpenNonAsset == null) {
                        return false;
                    }
                    String strSubstring = str3.substring(iIndexOf);
                    BufferedOutputStream bufferedOutputStream2 = null;
                    try {
                        iAvailable = inputStreamOpenNonAsset.available();
                        fileOutputStream = new FileOutputStream(new File(str, strSubstring));
                        try {
                            bufferedOutputStream = new BufferedOutputStream(fileOutputStream);
                        } catch (Exception unused) {
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (Exception unused2) {
                        fileOutputStream = null;
                    } catch (Throwable th3) {
                        th = th3;
                        fileOutputStream = null;
                    }
                    try {
                        byte[] bArr = new byte[iAvailable];
                        int i11 = 0;
                        while (i11 < iAvailable) {
                            int i12 = inputStreamOpenNonAsset.read(bArr);
                            if (i12 == -1) {
                                break;
                            }
                            bufferedOutputStream.write(bArr, 0, i12);
                            i11 += i12;
                        }
                        if (i11 != iAvailable) {
                            try {
                                bufferedOutputStream.flush();
                                bufferedOutputStream.close();
                                fileOutputStream.close();
                            } catch (Exception unused3) {
                            }
                            return false;
                        }
                        try {
                            bufferedOutputStream.flush();
                            bufferedOutputStream.close();
                            fileOutputStream.close();
                        } catch (Exception unused4) {
                            return false;
                        }
                    } catch (Exception unused5) {
                        bufferedOutputStream2 = bufferedOutputStream;
                        try {
                            bufferedOutputStream2.flush();
                            bufferedOutputStream2.close();
                            fileOutputStream.close();
                        } catch (Exception unused6) {
                        }
                        return false;
                    } catch (Throwable th4) {
                        th = th4;
                        bufferedOutputStream2 = bufferedOutputStream;
                        try {
                            bufferedOutputStream2.flush();
                            bufferedOutputStream2.close();
                            fileOutputStream.close();
                            throw th;
                        } catch (Exception unused7) {
                            return false;
                        }
                    }
                } catch (Exception unused8) {
                    if (str3.indexOf("sharetoken") == -1) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    private boolean unzipByPrefix(String str, String str2, String str3, String[] strArr) throws Throwable {
        ZipEntry entry;
        int iIndexOf;
        FileOutputStream fileOutputStream;
        if (strArr != null) {
            try {
                if (strArr.length > 0) {
                    ZipFile zipFile = new ZipFile(str);
                    for (String str4 : strArr) {
                        if (isPathSecurityValid(str4) && (entry = zipFile.getEntry(str4)) != null && (iIndexOf = str4.indexOf(str3)) >= 0) {
                            InputStream inputStream = zipFile.getInputStream(entry);
                            int size = (int) entry.getSize();
                            String strSubstring = str4.substring(iIndexOf);
                            BufferedOutputStream bufferedOutputStream = null;
                            try {
                                fileOutputStream = new FileOutputStream(new File(str2, strSubstring));
                                try {
                                    BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(fileOutputStream, size);
                                    try {
                                        byte[] bArr = new byte[size];
                                        int i11 = 0;
                                        while (i11 < size) {
                                            int i12 = inputStream.read(bArr);
                                            if (i12 == -1) {
                                                break;
                                            }
                                            bufferedOutputStream2.write(bArr, 0, i12);
                                            i11 += i12;
                                        }
                                        if (i11 != size) {
                                            try {
                                                bufferedOutputStream2.flush();
                                                bufferedOutputStream2.close();
                                                fileOutputStream.close();
                                            } catch (Exception unused) {
                                            }
                                            return false;
                                        }
                                        try {
                                            bufferedOutputStream2.flush();
                                            bufferedOutputStream2.close();
                                            fileOutputStream.close();
                                        } catch (Exception unused2) {
                                        }
                                    } catch (Exception unused3) {
                                        bufferedOutputStream = bufferedOutputStream2;
                                        try {
                                            bufferedOutputStream.flush();
                                            bufferedOutputStream.close();
                                            fileOutputStream.close();
                                        } catch (Exception unused4) {
                                        }
                                        return false;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        bufferedOutputStream = bufferedOutputStream2;
                                        try {
                                            bufferedOutputStream.flush();
                                            bufferedOutputStream.close();
                                            fileOutputStream.close();
                                        } catch (Exception unused5) {
                                        }
                                        throw th;
                                    }
                                } catch (Exception unused6) {
                                } catch (Throwable th3) {
                                    th = th3;
                                }
                            } catch (Exception unused7) {
                                fileOutputStream = null;
                            } catch (Throwable th4) {
                                th = th4;
                                fileOutputStream = null;
                            }
                        }
                    }
                    return true;
                }
            } catch (IOException unused8) {
            }
        }
        return false;
    }

    private boolean writeEmptyFile(File file) throws Throwable {
        FileOutputStream fileOutputStream = null;
        try {
            if (file == null) {
                throw null;
            }
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file.getAbsolutePath());
                try {
                    fileOutputStream2.close();
                    try {
                        fileOutputStream2.close();
                    } catch (IOException unused) {
                    }
                    return true;
                } catch (IOException e11) {
                    e = e11;
                    fileOutputStream = fileOutputStream2;
                    e.printStackTrace();
                    try {
                        fileOutputStream.close();
                        return false;
                    } catch (IOException unused2) {
                        return false;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream = fileOutputStream2;
                    try {
                        fileOutputStream.close();
                    } catch (IOException unused3) {
                    }
                    throw th;
                }
            } catch (IOException e12) {
                e = e12;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public InputStream openNonAsset(@NonNull AssetManager assetManager, @NonNull String str) throws NoSuchMethodException, SecurityException {
        fetchOpenNonAssetMethod();
        Method method = sOpenNonAssetMethod;
        if (method == null) {
            return null;
        }
        try {
            return (InputStream) method.invoke(assetManager, str);
        } catch (IllegalAccessException unused) {
            return null;
        } catch (InvocationTargetException e11) {
            throw new RuntimeException(e11.getCause());
        }
    }

    public boolean unzipFinished() {
        return unzipFinished(DEFAULT_FILES);
    }

    public boolean unzipFinished(String[] strArr) {
        try {
            if (this.ctx != null && isMainProcess()) {
                String absolutePath = this.ctx.getDir(ROOT_FOLDER, 0).getAbsolutePath();
                String str = this.ctx.getApplicationInfo().sourceDir;
                String str2 = null;
                if (str != null) {
                    File file = new File(str);
                    if (file.exists()) {
                        str2 = absolutePath + "/app_" + (file.lastModified() / 1000);
                    }
                    File file2 = new File(str2);
                    if (!file2.exists()) {
                        file2.mkdir();
                    }
                    str2 = str2 + "/pre_unzip_jpgs";
                    File file3 = new File(str2);
                    if (!file3.exists()) {
                        file3.mkdir();
                    }
                }
                File file4 = new File(str2, FINISHED_FILE_NAME);
                if (file4.exists()) {
                    return true;
                }
                if (unzipByAssetManager(str2, JPG_PREFIX, strArr) || unzipByPrefix(str, str2, JPG_PREFIX, strArr)) {
                    return writeEmptyFile(file4);
                }
                return false;
            }
            return false;
        } catch (Exception e11) {
            e11.printStackTrace();
            return false;
        }
    }
}
