package com.p125uc.webview.export.cyclone;

import android.content.Context;
import android.util.Log;
import android.util.Pair;
import android.webkit.ValueCallback;
import com.p125uc.webview.export.cyclone.service.UCUnSevenZip;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Stack;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipInputStream;

@Constant
/* loaded from: classes5.dex */
public class UCCyclone {
    private static final String FILE_LIST_PREFIX = "  ";
    static final String LOG_TAG = "cyclone";
    static final boolean RELEASE_BUILD = false;
    private static final String TEMP_DEC_DIR_PREFIX = "temp_dec_";
    public static String dataFolder = "cyclone";
    public static boolean enableDebugLog = true;
    public static ValueCallback<String> loadLibraryCallback = null;
    public static String logExtraTag = "cyclone.";

    @Constant
    public static ConcurrentLinkedQueue<File> sInusedFiles = null;
    public static String serverZipTag = "7z";
    public static ValueCallback<Pair<String, HashMap<String, String>>> statCallback;

    public static class DecFileOrign {
        public static String DecFileOrignFlag = "_dec_ori_";
        public static int Other = 1;
        public static int Sdcard = 2;
        public static int Sdcard_Share_Core = 3;
        public static int Update = 1;
    }

    public enum MessageDigestType {
        MD5,
        SHA1,
        SHA256
    }

    public static void close(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    private static boolean containsFile(ArrayList<File> arrayList, File file) {
        if (file != null && arrayList != null && arrayList.size() != 0) {
            try {
                Iterator<File> it = arrayList.iterator();
                while (it.hasNext()) {
                    if (file.getCanonicalPath().equals(it.next().getCanonicalPath())) {
                        return true;
                    }
                }
            } catch (IOException e11) {
                e11.printStackTrace();
            }
        }
        return false;
    }

    public static void copy(File file, File file2) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                byte[] bArr = new byte[8192];
                while (true) {
                    int i11 = fileInputStream.read(bArr);
                    if (i11 <= 0) {
                        return;
                    } else {
                        fileOutputStream.write(bArr, 0, i11);
                    }
                }
            } finally {
                fileOutputStream.close();
            }
        } finally {
            fileInputStream.close();
        }
    }

    public static void decompress(boolean z11, Context context, String str, String str2, FilenameFilter filenameFilter) throws UCKnownException {
        decompress(z11, context, str, str2, "", filenameFilter);
    }

    public static synchronized boolean decompressIfNeeded(Context context, String str, File file, File file2, FilenameFilter filenameFilter, boolean z11) throws UCKnownException {
        return decompressIfNeeded(context, str, file.getAbsolutePath(), file.length(), file.lastModified(), file, file2, filenameFilter, z11, DecFileOrign.Other);
    }

    public static void deleteFile(File file) throws UCKnownException {
        if (!file.delete()) {
            throw new UCKnownException(1004, String.format("File [%s] delete failed.", file.getAbsolutePath()));
        }
    }

    public static void deleteUnusedFiles(Context context) {
        try {
            File dataFolder2 = getDataFolder(context);
            ConcurrentLinkedQueue<File> concurrentLinkedQueue = sInusedFiles;
            recursiveDelete(dataFolder2, true, concurrentLinkedQueue != null ? (File[]) concurrentLinkedQueue.toArray(new File[5]) : null);
        } catch (Throwable unused) {
        }
        try {
            File[] fileArrListFiles = context.getCacheDir().listFiles(new FilenameFilter() { // from class: com.uc.webview.export.cyclone.UCCyclone.1
                @Override // java.io.FilenameFilter
                public final boolean accept(File file, String str) {
                    return str.startsWith(UCCyclone.TEMP_DEC_DIR_PREFIX);
                }
            });
            if (fileArrListFiles == null || fileArrListFiles.length <= 0) {
                return;
            }
            for (File file : fileArrListFiles) {
                recursiveDelete(file, false, null);
            }
        } catch (Throwable unused2) {
        }
    }

    public static boolean detect7zFromFileName(String str) {
        return str.endsWith(".7z") || str.contains("_7z_") || str.contains("_7z");
    }

    public static boolean detectZipByFileType(String str) throws IOException {
        try {
            close(new ZipFile(str));
            return true;
        } catch (Exception unused) {
            close((ZipFile) null);
            return false;
        } catch (Throwable th2) {
            close((ZipFile) null);
            throw th2;
        }
    }

    public static File expectCreateDirFile(File file) {
        int i11 = 3;
        while (!file.exists() && !file.mkdirs()) {
            int i12 = i11 - 1;
            if (i11 <= 0) {
                throw new UCKnownException(1003, String.format("Directory [%s] mkdir failed.", file.getAbsolutePath()));
            }
            i11 = i12;
        }
        return file;
    }

    public static File expectFile(File file, String str) throws UCKnownException {
        return expectFile(new File(file, str));
    }

    public static void expectMakeDecompressFinished(String str, long j11, long j12, File file, int i11) throws UCKnownException {
        UCKnownException uCKnownException;
        try {
            File decompressStopFlgFile = getDecompressStopFlgFile(str, j11, j12, file, false);
            if (!decompressStopFlgFile.exists() && !decompressStopFlgFile.createNewFile()) {
                throw new Exception("createNewFile return false");
            }
            try {
                File decompressStartFlgFile = getDecompressStartFlgFile(str, j11, j12, file, false);
                if (decompressStartFlgFile.exists() && !decompressStartFlgFile.delete()) {
                    throw new Exception("delete File return false");
                }
                if (i11 == DecFileOrign.Sdcard_Share_Core) {
                    try {
                        File decompressOrignFlgFile = getDecompressOrignFlgFile(str, j11, j12, file, false, i11);
                        if (!decompressOrignFlgFile.exists() && !decompressOrignFlgFile.createNewFile()) {
                            throw new Exception("createNewFile return false");
                        }
                    } finally {
                    }
                }
            } catch (Throwable th2) {
                throw new UCKnownException(1004, th2);
            }
        } finally {
        }
    }

    public static void expectMakeDecompressNotFinished(String str, long j11, long j12, File file) throws UCKnownException {
        try {
            File decompressStartFlgFile = getDecompressStartFlgFile(str, j11, j12, file, false);
            if (!decompressStartFlgFile.exists() && !decompressStartFlgFile.createNewFile()) {
                throw new Exception("createNewFile return false");
            }
        } catch (Throwable th2) {
            throw new UCKnownException(1006, th2);
        }
    }

    public static File genFile(Context context, String str, String str2, String str3, long j11, String str4, byte[][] bArr, Object... objArr) throws Throwable {
        File dataFolder2 = getDataFolder(context);
        if (str != null && str.length() > 0) {
            dataFolder2 = expectCreateDirFile(new File(dataFolder2, str));
        }
        if (str2 == null) {
            str2 = "";
        }
        if (str3 == null) {
            str3 = "";
        }
        String str5 = str2 + String.valueOf(j11) + str3;
        File file = new File(dataFolder2, str5);
        if (!file.canRead()) {
            file.delete();
        }
        long codeLength = getCodeLength(bArr);
        if (!file.exists() || file.length() != codeLength || !str4.equals(hashFileContents(file, MessageDigestType.MD5))) {
            getFile(bArr, file);
            UCLogger uCLoggerCreate = !enableDebugLog ? null : UCLogger.create("d", LOG_TAG);
            if (uCLoggerCreate != null) {
                uCLoggerCreate.print("genFile Extract new " + str5 + " to " + dataFolder2, new Throwable[0]);
            }
        }
        ConcurrentLinkedQueue<File> concurrentLinkedQueue = sInusedFiles;
        if (concurrentLinkedQueue != null) {
            concurrentLinkedQueue.add(file);
        }
        return file;
    }

    private static int getCodeLength(byte[][] bArr) {
        int length = 0;
        for (byte[] bArr2 : bArr) {
            length += bArr2.length;
        }
        return length;
    }

    @Constant
    public static File getDataFolder(Context context) throws UCKnownException {
        UCLogger uCLoggerCreate;
        try {
            if (dataFolder == null) {
                dataFolder = LOG_TAG;
            }
            File dir = context.getDir(dataFolder, 0);
            if (sInusedFiles == null) {
                synchronized (UCCyclone.class) {
                    try {
                        if (sInusedFiles == null) {
                            sInusedFiles = new ConcurrentLinkedQueue<>();
                        }
                    } finally {
                    }
                }
            }
            uCLoggerCreate = enableDebugLog ? UCLogger.create("i", LOG_TAG) : null;
            if (uCLoggerCreate != null) {
                uCLoggerCreate.print("getDataFolder: ok.", new Throwable[0]);
            }
            return dir;
        } catch (Throwable th2) {
            uCLoggerCreate = enableDebugLog ? UCLogger.create("e", LOG_TAG) : null;
            if (uCLoggerCreate != null) {
                uCLoggerCreate.print("getDataFolder: from dir app_* Exception:", th2);
            }
            throw new UCKnownException(1003, th2);
        }
    }

    @Constant
    public static String getDecompressFileHash(File file) {
        return getDecompressSourceHash(file.getAbsolutePath(), file.length(), file.lastModified(), false);
    }

    public static File getDecompressOrignFlgFile(String str, long j11, long j12, File file, boolean z11, int i11) {
        return new File(file, getDecompressSourceHash(str, j11, j12, z11) + DecFileOrign.DecFileOrignFlag + Integer.toString(i11));
    }

    public static String getDecompressSourceHash(String str, long j11, long j12, boolean z11) {
        StringBuilder sb2 = new StringBuilder();
        if (!z11) {
            str = getSourceHash(str);
        }
        sb2.append(str);
        sb2.append("_");
        sb2.append(getSourceHash(j11, j12));
        return sb2.toString();
    }

    public static File getDecompressStartFlgFile(String str, long j11, long j12, File file, boolean z11) {
        return new File(file, getDecompressSourceHash(str, j11, j12, z11) + "_start");
    }

    public static File getDecompressStopFlgFile(String str, long j11, long j12, File file, boolean z11) {
        return new File(file, getDecompressSourceHash(str, j11, j12, z11));
    }

    @Constant
    public static void getFile(byte[][] bArr, File file) throws Throwable {
        BufferedOutputStream bufferedOutputStream = null;
        try {
            expectCreateDirFile(file.getParentFile());
            BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(new FileOutputStream(file));
            try {
                for (byte[] bArr2 : bArr) {
                    bufferedOutputStream2.write(bArr2);
                }
                close(bufferedOutputStream2);
            } catch (Throwable th2) {
                th = th2;
                bufferedOutputStream = bufferedOutputStream2;
                close(bufferedOutputStream);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static String getFileInfo(File file) {
        try {
            long jLastModified = file.lastModified();
            return Log.formatTime(jLastModified) + " " + file.length() + " " + jLastModified + " " + file.getName();
        } catch (Throwable th2) {
            return file.getName() + ", failed:" + Log.getStackTraceString(th2);
        }
    }

    public static long getFolderSize(File file) {
        return getFolderSize(file, -1L);
    }

    public static String getSourceHash(String str) {
        return String.valueOf(str.hashCode()).replace('-', '_');
    }

    public static String hashFileContents(File file, MessageDigestType messageDigestType) throws IOException {
        String str;
        String str2;
        BufferedInputStream bufferedInputStream;
        if (!file.isFile()) {
            return null;
        }
        if (messageDigestType == MessageDigestType.MD5) {
            str = "MD5";
            str2 = "%032x";
        } else if (messageDigestType == MessageDigestType.SHA1) {
            str = "SHA-1";
            str2 = "%040x";
        } else {
            if (messageDigestType != MessageDigestType.SHA256) {
                return null;
            }
            str = "SHA-256";
            str2 = "%064x";
        }
        byte[] bArr = new byte[131072];
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(str);
            bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
            while (true) {
                try {
                    int i11 = bufferedInputStream.read(bArr, 0, 131072);
                    if (i11 == -1) {
                        close(bufferedInputStream);
                        return String.format(Locale.CHINA, str2, new BigInteger(1, messageDigest.digest()));
                    }
                    messageDigest.update(bArr, 0, i11);
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        th.printStackTrace();
                        return null;
                    } finally {
                        close(bufferedInputStream);
                    }
                }
            }
        } catch (Throwable th3) {
            th = th3;
            bufferedInputStream = null;
        }
    }

    public static Object invoke(Class<?> cls, String str, Class[] clsArr, Object[] objArr) throws Exception {
        return invoke(null, cls, str, clsArr, objArr);
    }

    public static boolean isDecompressFinished(File file) {
        String[] strArrSplit = file.getName().split("_");
        if (strArrSplit.length == 2) {
            return isDecompressFinished(file.getParentFile().getName(), Long.valueOf(strArrSplit[0]).longValue(), Long.valueOf(strArrSplit[1]).longValue(), file, true);
        }
        return false;
    }

    public static String listAllDerivedFiles(Context context, String str) {
        StringBuilder sb2 = new StringBuilder();
        File dir = context.getDir(str, 0);
        if (dir == null) {
            sb2.append(str + " get failed");
        } else {
            sb2.append(dir.getAbsolutePath());
            listAllFiles(sb2, dir, FILE_LIST_PREFIX);
        }
        return sb2.toString();
    }

    public static void listAllFiles(StringBuilder sb2, File file) {
        listAllFiles(sb2, file, FILE_LIST_PREFIX);
    }

    public static File optimizedFileFor(String str, String str2) {
        String name = new File(str).getName();
        if (!name.endsWith(".dex")) {
            int iLastIndexOf = name.lastIndexOf(".");
            if (iLastIndexOf < 0) {
                name = name + ".dex";
            } else {
                StringBuilder sb2 = new StringBuilder(iLastIndexOf + 4);
                sb2.append((CharSequence) name, 0, iLastIndexOf);
                sb2.append(".dex");
                name = sb2.toString();
            }
        }
        return new File(str2, name);
    }

    public static void recursiveDelete(File file, boolean z11, Object obj) {
        ArrayList arrayList;
        if (file.exists()) {
            if (obj != null) {
                arrayList = new ArrayList(2);
                if (obj instanceof File) {
                    arrayList.add((File) obj);
                } else {
                    if (!(obj instanceof File[])) {
                        throw new UCKnownException(1010, String.format("File or File[] argument expected, but get [%s].", obj.getClass().getName()));
                    }
                    Collections.addAll(arrayList, (File[]) obj);
                }
            } else {
                arrayList = null;
            }
            UCLogger uCLoggerCreate = !enableDebugLog ? null : UCLogger.create("i", LOG_TAG);
            if (uCLoggerCreate != null) {
                uCLoggerCreate.print("recursiveDelete " + file + AVFSCacheConstants.COMMA_SEP + z11 + AVFSCacheConstants.COMMA_SEP + arrayList, new Throwable[0]);
            }
            ArrayList arrayList2 = new ArrayList(20);
            File[] fileArrListFiles = (z11 && file.isDirectory()) ? file.listFiles() : new File[]{file};
            int i11 = -1;
            do {
                for (File file2 : fileArrListFiles) {
                    if (arrayList == null || !containsFile(arrayList, file2)) {
                        if (!file2.isDirectory()) {
                            if (uCLoggerCreate != null) {
                                uCLoggerCreate.print("recursiveDelete delete file:" + file2.getAbsolutePath(), new Throwable[0]);
                            }
                            file2.delete();
                        } else if (file2.getName().replace(".", "").replace("/", "").replace(" ", "").length() != 0) {
                            arrayList2.add(file2);
                        }
                    }
                }
                i11++;
                fileArrListFiles = i11 < arrayList2.size() ? ((File) arrayList2.get(i11)).listFiles() : null;
                if (fileArrListFiles == null) {
                    break;
                }
            } while (i11 < 256);
            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                File file3 = (File) arrayList2.get(size);
                if (uCLoggerCreate != null) {
                    uCLoggerCreate.print("recursiveDelete delete dir:" + file3.getAbsolutePath(), new Throwable[0]);
                }
                file3.delete();
            }
        }
    }

    @Constant
    public static void stat(String str, HashMap<String, String> map) {
        ValueCallback<Pair<String, HashMap<String, String>>> valueCallback = statCallback;
        if (valueCallback != null) {
            try {
                valueCallback.onReceiveValue(new Pair<>(str, map));
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    public static void decompress(boolean z11, Context context, String str, String str2, String str3, FilenameFilter filenameFilter) throws UCKnownException {
        IOException e11;
        stat("sdk_dec", null);
        try {
            if (z11) {
                UCUnSevenZip uCUnSevenZip = (UCUnSevenZip) UCService.initImpl(UCUnSevenZip.class);
                if (uCUnSevenZip == null) {
                    throw new UCKnownException(ErrorCode.UCSERVICE_IMPL_UNSEVENZIP_IMPL_NOT_FOUND, "Error on 7z decoding: no impl found.");
                }
                int iDeccompress = uCUnSevenZip.deccompress(context, str, str2, str3);
                if (iDeccompress != 0) {
                    String strFailedFilePath = uCUnSevenZip.failedFilePath();
                    if (iDeccompress != 7 || strFailedFilePath == null) {
                        e11 = null;
                    } else {
                        try {
                            if (strFailedFilePath.length() > 0) {
                                new File(strFailedFilePath).createNewFile();
                            }
                            e11 = null;
                        } catch (IOException e12) {
                            e11 = e12;
                        }
                    }
                    String str4 = String.format("Error on 7z decoding: %d freeSize: %dKB 7z len: %dKB exception: %s failed file: %s inputFilePath: %s dirPath: %s", Integer.valueOf(iDeccompress), Long.valueOf(new File(str2).getFreeSpace() / 1024), Long.valueOf(new File(str).length() / 1024), e11, strFailedFilePath, str, str2);
                    Log.e(LOG_TAG, str4);
                    throw new UCKnownException(2001, str4);
                }
            } else {
                stat("sdk_decz", null);
                ZipInputStream zipInputStream = new ZipInputStream(new BufferedInputStream(new FileInputStream(str)));
                BufferedOutputStream bufferedOutputStream = null;
                int i11 = 0;
                int i12 = 0;
                while (true) {
                    try {
                        ZipEntry nextEntry = zipInputStream.getNextEntry();
                        if (nextEntry != null) {
                            byte[] bArr = new byte[4096];
                            String name = nextEntry.getName();
                            if (name.contains("..")) {
                                throw new UCKnownException(2012, String.format("Zip entry [%s] not valid.", name));
                            }
                            if (filenameFilter != null) {
                                File file = new File(name);
                                if (!filenameFilter.accept(file.getParentFile(), file.getName())) {
                                    continue;
                                }
                            }
                            File file2 = new File(str2 + "/" + name);
                            if (!name.endsWith("/") && !name.endsWith("\\")) {
                                expectCreateDirFile(new File(file2.getParent()));
                                BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(new FileOutputStream(file2), 4096);
                                do {
                                    int i13 = zipInputStream.read(bArr, 0, 4096);
                                    if (i13 != -1) {
                                        bufferedOutputStream2.write(bArr, 0, i13);
                                        i11 += i13;
                                    } else {
                                        bufferedOutputStream2.flush();
                                        bufferedOutputStream2.close();
                                        zipInputStream.closeEntry();
                                        i12++;
                                        if (i12 > 1024) {
                                            throw new UCKnownException(2011, "Too many files to unzip.");
                                        }
                                        bufferedOutputStream = bufferedOutputStream2;
                                    }
                                } while (i11 <= 536870912);
                                throw new UCKnownException(2010, "Zip contents is too big.");
                            }
                            expectCreateDirFile(file2);
                        } else {
                            close(zipInputStream);
                            if (bufferedOutputStream == null) {
                                throw new UCKnownException(2002, "No entry exists in zip file. Make sure specify a valid zip file url.");
                            }
                            stat("sdk_decz_s", null);
                        }
                    } catch (Throwable th2) {
                        close(zipInputStream);
                        throw th2;
                    }
                }
            }
            stat("sdk_dec_s", null);
        } catch (Throwable th3) {
            stat("sdk_dec_e", null);
            if (!(th3 instanceof UCKnownException)) {
                throw new UCKnownException(ErrorCode.DECOMPRESS_UNKNOW_ERROR, th3);
            }
            throw th3;
        }
    }

    public static long getFolderSize(File file, long j11) {
        Stack stack = new Stack();
        if (file.exists()) {
            stack.push(file);
        }
        long length = 0;
        while (!stack.empty()) {
            File[] fileArrListFiles = ((File) stack.pop()).listFiles();
            if (fileArrListFiles != null) {
                for (File file2 : fileArrListFiles) {
                    try {
                        String name = file2.getName();
                        if (!name.equals(".") && !name.equals("..") && !name.equals("./") && !name.equals("../")) {
                            if (file2.isDirectory() && file2.exists()) {
                                stack.push(file2);
                            } else if (file2.exists()) {
                                length += file2.length();
                                if (j11 >= 0 && length > j11) {
                                    return length;
                                }
                            } else {
                                continue;
                            }
                        }
                    } catch (Throwable unused) {
                    }
                }
            }
        }
        return length;
    }

    public static String getSourceHash(long j11, long j12) {
        return j11 + "_" + j12;
    }

    @Constant
    public static Object invoke(Object obj, Class<?> cls, String str, Class[] clsArr, Object[] objArr) throws Exception {
        Method method;
        try {
            method = cls.getDeclaredMethod(str, clsArr);
        } catch (Throwable unused) {
            method = cls.getMethod(str, clsArr);
        }
        return invoke(obj, cls, method, objArr);
    }

    private static void listAllFiles(StringBuilder sb2, File file, String str) {
        try {
            if (!file.exists()) {
                sb2.append("\n" + str);
                sb2.append(file.getName());
                sb2.append(" [Not Exists]");
                return;
            }
            if (!file.isDirectory()) {
                sb2.append("\n" + str);
                sb2.append(getFileInfo(file));
                return;
            }
            sb2.append("\n" + str);
            sb2.append(file.getName());
            sb2.append(" [dir]");
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                String str2 = str + FILE_LIST_PREFIX;
                for (File file2 : fileArrListFiles) {
                    if (file2.isDirectory()) {
                        listAllFiles(sb2, file2, str2);
                    } else {
                        sb2.append("\n" + str2);
                        sb2.append(getFileInfo(file2));
                    }
                }
            }
        } catch (Throwable th2) {
            sb2.append("listAllFiles failed:" + Log.getStackTraceString(th2));
        }
    }

    public static void close(ZipFile zipFile) throws IOException {
        if (zipFile != null) {
            try {
                zipFile.close();
            } catch (Exception unused) {
            }
        }
    }

    public static synchronized boolean decompressIfNeeded(Context context, boolean z11, File file, File file2, FilenameFilter filenameFilter, boolean z12) throws UCKnownException {
        return decompressIfNeeded(context, z11, file.getAbsolutePath(), file.length(), file.lastModified(), file, file2, filenameFilter, z12, DecFileOrign.Other);
    }

    public static File expectFile(String str) throws UCKnownException {
        return expectFile(new File(str));
    }

    public static synchronized boolean decompressIfNeeded(Context context, boolean z11, File file, File file2, FilenameFilter filenameFilter, boolean z12, int i11) throws UCKnownException {
        return decompressIfNeeded(context, z11, file.getAbsolutePath(), file.length(), file.lastModified(), file, file2, filenameFilter, z12, i11);
    }

    public static File expectFile(File file) throws UCKnownException {
        if (file.exists()) {
            if (file.canRead()) {
                return file;
            }
            throw new UCKnownException(ErrorCode.FILE_CANNOT_READ, String.format("File [%s] cannot read.", file.getAbsolutePath()));
        }
        throw new UCKnownException(1001, String.format("File [%s] not exists.", file.getAbsolutePath()));
    }

    @Constant
    public static Object invoke(Object obj, Class<?> cls, Method method, Object[] objArr) throws Exception {
        method.setAccessible(true);
        try {
            return method.invoke(obj, objArr);
        } catch (InvocationTargetException e11) {
            Throwable targetException = e11.getTargetException();
            if (!(targetException instanceof Exception)) {
                if (targetException instanceof Error) {
                    throw ((Error) targetException);
                }
                throw new RuntimeException(targetException);
            }
            throw ((Exception) targetException);
        }
    }

    public static synchronized boolean decompressIfNeeded(Context context, boolean z11, String str, long j11, long j12, File file, File file2, FilenameFilter filenameFilter, boolean z12, int i11) throws UCKnownException {
        String str2;
        if (z11) {
            try {
                str2 = serverZipTag;
            } catch (Throwable th2) {
                throw th2;
            }
        } else {
            str2 = "";
        }
        return decompressIfNeeded(context, str2, str, j11, j12, file, file2, filenameFilter, z12, i11);
    }

    public static boolean isDecompressFinished(String str, long j11, long j12, File file, boolean z11) {
        return getDecompressStopFlgFile(str, j11, j12, file, z11).exists() && !getDecompressStartFlgFile(str, j11, j12, file, z11).exists();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x008c A[Catch: all -> 0x0088, TryCatch #0 {all -> 0x0088, blocks: (B:22:0x007b, B:24:0x0081, B:28:0x0095, B:30:0x00b2, B:32:0x00b6, B:34:0x00da, B:36:0x00e9, B:38:0x00ef, B:39:0x00f3, B:42:0x00fa, B:43:0x010b, B:44:0x010c, B:47:0x0113, B:48:0x0127, B:49:0x0128, B:50:0x012b, B:56:0x013e, B:57:0x014f, B:27:0x008c), top: B:65:0x007b, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static synchronized boolean decompressIfNeeded(android.content.Context r12, java.lang.String r13, java.lang.String r14, long r15, long r17, java.io.File r19, java.io.File r20, java.io.FilenameFilter r21, boolean r22, int r23) throws com.p125uc.webview.export.cyclone.UCKnownException {
        /*
            Method dump skipped, instructions count: 370
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p125uc.webview.export.cyclone.UCCyclone.decompressIfNeeded(android.content.Context, java.lang.String, java.lang.String, long, long, java.io.File, java.io.File, java.io.FilenameFilter, boolean, int):boolean");
    }
}
