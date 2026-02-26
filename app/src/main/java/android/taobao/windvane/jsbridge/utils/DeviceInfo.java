package android.taobao.windvane.jsbridge.utils;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.content.Context;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class DeviceInfo {
    private static final FileFilter CPU_FILTER = new C0395a();
    public static final int DEVICEINFO_UNKNOWN = -1;

    /* renamed from: android.taobao.windvane.jsbridge.utils.DeviceInfo$a */
    public static class C0395a implements FileFilter {
        @Override // java.io.FileFilter
        public boolean accept(File file) {
            String name = file.getName();
            if (!name.startsWith("cpu")) {
                return false;
            }
            for (int i11 = 3; i11 < name.length(); i11++) {
                if (name.charAt(i11) < '0' || name.charAt(i11) > '9') {
                    return false;
                }
            }
            return true;
        }
    }

    private static int extractValue(byte[] bArr, int i11) {
        byte b11;
        byte b12;
        while (i11 < bArr.length && (b11 = bArr[i11]) != 10) {
            if (b11 >= 48 && b11 <= 57) {
                int i12 = i11 + 1;
                while (i12 < bArr.length && (b12 = bArr[i12]) >= 48 && b12 <= 57) {
                    i12++;
                }
                return Integer.parseInt(new String(bArr, 0, i11, i12 - i11));
            }
            i11++;
        }
        return -1;
    }

    public static int getCPUMaxFreqKHz() throws IOException {
        int i11 = -1;
        for (int i12 = 0; i12 < getNumberOfCPUCores(); i12++) {
            try {
                File file = new File("/sys/devices/system/cpu/cpu" + i12 + "/cpufreq/cpuinfo_max_freq");
                if (file.exists()) {
                    byte[] bArr = new byte[128];
                    FileInputStream fileInputStream = new FileInputStream(file);
                    try {
                        fileInputStream.read(bArr);
                        int i13 = 0;
                        while (true) {
                            byte b11 = bArr[i13];
                            if (b11 < 48 || b11 > 57 || i13 >= 128) {
                                break;
                            }
                            i13++;
                        }
                        int i14 = Integer.parseInt(new String(bArr, 0, i13));
                        if (i14 > i11) {
                            i11 = i14;
                        }
                    } catch (NumberFormatException unused) {
                    } catch (Throwable th2) {
                        fileInputStream.close();
                        throw th2;
                    }
                    fileInputStream.close();
                }
            } catch (IOException unused2) {
                return -1;
            }
        }
        if (i11 == -1) {
            FileInputStream fileInputStream2 = new FileInputStream("/proc/cpuinfo");
            try {
                int fileForValue = parseFileForValue("cpu MHz", fileInputStream2) * 1000;
                if (fileForValue > i11) {
                    i11 = fileForValue;
                }
            } finally {
                fileInputStream2.close();
            }
        }
        return i11;
    }

    private static ArrayList<Long> getCpuTime() throws IOException, NumberFormatException {
        ArrayList<Long> arrayList = new ArrayList<>();
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile("/proc/stat", "r");
            while (true) {
                String line = randomAccessFile.readLine();
                if (line == null || !line.startsWith("cpu")) {
                    break;
                }
                String[] strArrSplit = line.split("\\s+");
                long j11 = Long.parseLong(strArrSplit[4]);
                arrayList.add(Long.valueOf(Long.parseLong(strArrSplit[1]) + Long.parseLong(strArrSplit[2]) + Long.parseLong(strArrSplit[3]) + Long.parseLong(strArrSplit[4]) + Long.parseLong(strArrSplit[6]) + Long.parseLong(strArrSplit[5]) + Long.parseLong(strArrSplit[7])));
                arrayList.add(Long.valueOf(j11));
            }
            randomAccessFile.close();
        } catch (Exception unused) {
        }
        return arrayList;
    }

    public static long getFreeMemorySize(Context context) {
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
        return memoryInfo.availMem;
    }

    public static int getNumberOfCPUCores() {
        try {
            return new File("/sys/devices/system/cpu/").listFiles(CPU_FILTER).length;
        } catch (NullPointerException | SecurityException unused) {
            return -1;
        }
    }

    public static float getProcessCpuRate() throws InterruptedException, IOException, NumberFormatException {
        ArrayList<Long> cpuTime = getCpuTime();
        if (cpuTime != null && cpuTime.size() >= 2) {
            float fLongValue = cpuTime.get(0).longValue();
            float fLongValue2 = cpuTime.get(1).longValue();
            try {
                Thread.sleep(360L);
            } catch (Exception unused) {
            }
            ArrayList<Long> cpuTime2 = getCpuTime();
            if (cpuTime2 != null && cpuTime2.size() >= 2) {
                float fLongValue3 = cpuTime2.get(0).longValue();
                return ((fLongValue3 - cpuTime2.get(1).longValue()) - (fLongValue - fLongValue2)) / (fLongValue3 - fLongValue);
            }
        }
        return 0.0f;
    }

    @TargetApi(16)
    public static long getTotalMemory(Context context) {
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
        return memoryInfo.totalMem;
    }

    private static int parseFileForValue(String str, FileInputStream fileInputStream) throws IOException {
        byte[] bArr = new byte[1024];
        try {
            int i11 = fileInputStream.read(bArr);
            int i12 = 0;
            while (i12 < i11) {
                byte b11 = bArr[i12];
                if (b11 == 10 || i12 == 0) {
                    if (b11 == 10) {
                        i12++;
                    }
                    for (int i13 = i12; i13 < i11; i13++) {
                        int i14 = i13 - i12;
                        if (bArr[i13] != str.charAt(i14)) {
                            break;
                        }
                        if (i14 == str.length() - 1) {
                            return extractValue(bArr, i13);
                        }
                    }
                }
                i12++;
            }
            return -1;
        } catch (IOException | NumberFormatException unused) {
            return -1;
        }
    }

    public long getTotalMemory() throws IOException {
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/meminfo"), 8192);
            String strTrim = "";
            while (true) {
                String line = bufferedReader.readLine();
                if (line != null) {
                    if (line.contains("MemTotal")) {
                        strTrim = line.split(StringUtils.PROCESS_POSTFIX_DELIMITER)[1].trim();
                    }
                } else {
                    bufferedReader.close();
                    return Long.parseLong(strTrim.split(" ")[0].trim());
                }
            }
        } catch (IOException unused) {
            return 0L;
        }
    }
}
