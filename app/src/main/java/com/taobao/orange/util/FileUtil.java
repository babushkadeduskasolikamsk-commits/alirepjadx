package com.taobao.orange.util;

import com.p125uc.webview.export.internal.interfaces.IWaStat;
import com.taobao.orange.GlobalOrange;
import com.taobao.orange.OConstant;
import com.taobao.orange.model.CheckDO;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.PrintStream;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes.dex */
public class FileUtil {
    public static final String ORANGE_DIR = "orange_config";
    private static final String TAG = "FileUtil";
    private static File targetDir = getTargetDir();
    public static AtomicInteger persistCount = new AtomicInteger(0);
    public static AtomicInteger restoreCount = new AtomicInteger(0);
    public static AtomicLong persistTime = new AtomicLong(0);
    public static AtomicLong restoreTime = new AtomicLong(0);
    public static AtomicLong ioTime = new AtomicLong(0);

    private static void cleanDir(File file) {
        if (file != null && file.exists() && file.isDirectory()) {
            for (File file2 : file.listFiles()) {
                if (file2.isFile()) {
                    file2.delete();
                } else if (file2.isDirectory()) {
                    cleanDir(file2);
                }
            }
        }
    }

    public static void clearCacheFile() {
        OLog.m46633i(TAG, "clearCacheFile", new Object[0]);
        cleanDir(targetDir);
    }

    public static void deleteConfigFile(String str) {
        File file = new File(targetDir, str);
        if (file.exists()) {
            boolean zDelete = file.delete();
            if (OLog.isPrintLog(1)) {
                OLog.m46630d(TAG, "deleteConfigFile", "filename", str, IWaStat.KEY_VERIFY_RESULT, Boolean.valueOf(zDelete));
            }
        }
    }

    public static File getOrangeConfigDir() {
        return targetDir;
    }

    private static File getTargetDir() {
        File file = null;
        try {
            File file2 = new File(new File(GlobalOrange.context.getFilesDir(), ORANGE_DIR), GlobalOrange.env.getDes());
            try {
                if (file2.exists() && file2.isFile() && !file2.delete()) {
                    OLog.m46636w(TAG, "getTargetDir target dir delete fail", new Object[0]);
                }
                if (!file2.exists() && !file2.mkdirs()) {
                    OLog.m46636w(TAG, "getTargetDir mkdirs fail", new Object[0]);
                    OrangeMonitor.commitFail(OConstant.MONITOR_MODULE, OConstant.POINT_EXCEPTION, "getTargetDir", OConstant.CODE_POINT_EXP_GET_TARGET_DIR, "getTargetDir mkdirs fail");
                }
                OLog.m46630d(TAG, "getTargetDir", file2.getAbsolutePath());
                return file2;
            } catch (Throwable th2) {
                th = th2;
                file = file2;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                th.printStackTrace(new PrintStream(byteArrayOutputStream));
                OrangeMonitor.commitFail(OConstant.MONITOR_MODULE, OConstant.POINT_EXCEPTION, "0", OConstant.CODE_POINT_EXP_GET_TARGET_DIR, byteArrayOutputStream.toString());
                return file;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static void persistObject(Object obj, String str) {
        File fileCreateTempFile;
        ObjectOutputStream objectOutputStream;
        FileOutputStream fileOutputStream;
        if (OLog.isPrintLog(1)) {
            OLog.m46630d(TAG, "persistObject", "filename", str);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        FileOutputStream fileOutputStream2 = null;
        try {
            fileCreateTempFile = File.createTempFile(str, ".tmp", targetDir);
            try {
                fileOutputStream = new FileOutputStream(fileCreateTempFile);
                try {
                    objectOutputStream = new ObjectOutputStream(new BufferedOutputStream(fileOutputStream));
                } catch (Throwable th2) {
                    th = th2;
                    objectOutputStream = null;
                }
            } catch (Throwable th3) {
                th = th3;
                objectOutputStream = null;
            }
        } catch (Throwable th4) {
            th = th4;
            fileCreateTempFile = null;
            objectOutputStream = null;
        }
        try {
            objectOutputStream.writeObject(obj);
            objectOutputStream.flush();
        } catch (Throwable th5) {
            th = th5;
            fileOutputStream2 = fileOutputStream;
            try {
                OLog.m46631e(TAG, "persistObject", th, new Object[0]);
                OrangeUtils.close(objectOutputStream);
                OrangeUtils.close(fileOutputStream2);
                if (fileCreateTempFile != null) {
                    try {
                        if (fileCreateTempFile.exists() && !fileCreateTempFile.delete()) {
                            OLog.m46636w(TAG, "persistObject temp file delete fail", new Object[0]);
                        }
                    } catch (Throwable th6) {
                        OLog.m46631e(TAG, "persistObject temp file delete cause exception", th6, new Object[0]);
                    }
                }
                OrangeMonitor.commitCount(OConstant.MONITOR_PRIVATE_MODULE, OConstant.POINT_PERSIST_FAIL_COUNTS, str, 1.0d);
                return;
            } catch (Throwable th7) {
                OrangeUtils.close(objectOutputStream);
                OrangeUtils.close(fileOutputStream2);
                if (fileCreateTempFile != null) {
                    try {
                        if (fileCreateTempFile.exists() && !fileCreateTempFile.delete()) {
                            OLog.m46636w(TAG, "persistObject temp file delete fail", new Object[0]);
                        }
                    } catch (Throwable th8) {
                        OLog.m46631e(TAG, "persistObject temp file delete cause exception", th8, new Object[0]);
                    }
                }
                throw th7;
            }
        }
        if (!fileCreateTempFile.renameTo(new File(targetDir, str))) {
            OLog.m46636w(TAG, "persistObject rename fail", str);
            OrangeUtils.close(objectOutputStream);
            OrangeUtils.close(fileOutputStream);
            try {
                if (fileCreateTempFile.exists() && !fileCreateTempFile.delete()) {
                    OLog.m46636w(TAG, "persistObject temp file delete fail", new Object[0]);
                }
            } catch (Throwable th9) {
                OLog.m46631e(TAG, "persistObject temp file delete cause exception", th9, new Object[0]);
            }
            OrangeMonitor.commitCount(OConstant.MONITOR_PRIVATE_MODULE, OConstant.POINT_PERSIST_FAIL_COUNTS, str, 1.0d);
            return;
        }
        if (!OrangeMonitor.mPerformanceInfoRecordDone) {
            persistCount.incrementAndGet();
            persistTime.addAndGet(System.currentTimeMillis() - jCurrentTimeMillis);
            ioTime.addAndGet(System.currentTimeMillis() - jCurrentTimeMillis);
        }
        OrangeUtils.close(objectOutputStream);
        OrangeUtils.close(fileOutputStream);
        try {
            if (!fileCreateTempFile.exists() || fileCreateTempFile.delete()) {
                return;
            }
            OLog.m46636w(TAG, "persistObject temp file delete fail", new Object[0]);
        } catch (Throwable th10) {
            OLog.m46631e(TAG, "persistObject temp file delete cause exception", th10, new Object[0]);
        }
    }

    public static <T extends CheckDO> T restoreObject(String str) throws Throwable {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        ObjectInputStream objectInputStream;
        if (OLog.isPrintLog(1)) {
            OLog.m46630d(TAG, "restoreObject", "filename", str);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ObjectInputStream objectInputStream2 = null;
        try {
            File file = new File(targetDir, str);
            if (!file.exists()) {
                if (OLog.isPrintLog(3)) {
                    OLog.m46636w(TAG, "restoreObject not exists", "filename", str);
                }
                OrangeUtils.close(null);
                OrangeUtils.close(null);
                return null;
            }
            fileInputStream = new FileInputStream(file);
            try {
                ObjectInputStream objectInputStream3 = new ObjectInputStream(new BufferedInputStream(fileInputStream));
                try {
                    T t11 = (T) objectInputStream3.readObject();
                    if (!t11.checkValid()) {
                        throw new RuntimeException("check not vaild:" + str);
                    }
                    if (!OrangeMonitor.mPerformanceInfoRecordDone) {
                        restoreCount.incrementAndGet();
                        restoreTime.addAndGet(System.currentTimeMillis() - jCurrentTimeMillis);
                        ioTime.addAndGet(System.currentTimeMillis() - jCurrentTimeMillis);
                    }
                    OrangeUtils.close(objectInputStream3);
                    OrangeUtils.close(fileInputStream);
                    return t11;
                } catch (Exception e11) {
                    fileInputStream2 = fileInputStream;
                    e = e11;
                    objectInputStream = objectInputStream3;
                    try {
                        OLog.m46631e(TAG, "restoreObject", e, new Object[0]);
                        OrangeUtils.close(objectInputStream);
                        OrangeUtils.close(fileInputStream2);
                        OrangeMonitor.commitCount(OConstant.MONITOR_PRIVATE_MODULE, OConstant.POINT_RESTORE_FAIL_COUNTS, str, 1.0d);
                        return null;
                    } catch (Throwable th2) {
                        th = th2;
                        fileInputStream = fileInputStream2;
                        objectInputStream2 = objectInputStream;
                        OrangeUtils.close(objectInputStream2);
                        OrangeUtils.close(fileInputStream);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    objectInputStream2 = objectInputStream3;
                    OrangeUtils.close(objectInputStream2);
                    OrangeUtils.close(fileInputStream);
                    throw th;
                }
            } catch (Exception e12) {
                fileInputStream2 = fileInputStream;
                e = e12;
                objectInputStream = null;
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Exception e13) {
            e = e13;
            fileInputStream2 = null;
            objectInputStream = null;
        } catch (Throwable th5) {
            th = th5;
            fileInputStream = null;
        }
    }
}
