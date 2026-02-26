package com.taobao.tao.log;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes5.dex */
public class TLogUtils {
    public static String DATE_TO_STRING_SHORT_PATTERN = "yyyyMMdd";

    public static boolean checkNetworkIsWifi(Context context) {
        return ((ConnectivityManager) context.getSystemService("connectivity")).getNetworkInfo(1).getState() == NetworkInfo.State.CONNECTED;
    }

    public static boolean cleanDir(File file) {
        if (!file.exists()) {
            return false;
        }
        if (!file.isDirectory()) {
            return file.delete();
        }
        File[] fileArrListFiles = file.listFiles();
        boolean zCleanDir = true;
        if (fileArrListFiles != null && fileArrListFiles.length > 0) {
            for (File file2 : fileArrListFiles) {
                zCleanDir &= cleanDir(file2);
            }
        }
        return zCleanDir;
    }

    public static LogLevel convertLogLevel(String str) {
        return "ERROR".equalsIgnoreCase(str) ? LogLevel.E : "WARN".equalsIgnoreCase(str) ? LogLevel.W : "INFO".equalsIgnoreCase(str) ? LogLevel.I : "DEBUG".equalsIgnoreCase(str) ? LogLevel.D : "VERBOSE".equalsIgnoreCase(str) ? LogLevel.V : LogLevel.L;
    }

    public static String[] getDays(Integer num) {
        if (num.intValue() == 0) {
            return null;
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            int iIntValue = num.intValue();
            Long[] lArr = new Long[iIntValue];
            String[] strArr = new String[num.intValue()];
            for (int i11 = 0; i11 < num.intValue(); i11++) {
                lArr[i11] = Long.valueOf(jCurrentTimeMillis - (i11 * 86400000));
            }
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(DATE_TO_STRING_SHORT_PATTERN);
            for (int i12 = 0; i12 < iIntValue; i12++) {
                strArr[i12] = simpleDateFormat.format(new Date(lArr[i12].longValue()));
            }
            return strArr;
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    public static List<String> getFilePath(String str, Integer num) {
        ArrayList arrayList = null;
        if (TextUtils.isEmpty(str) || TLogInitializer.getInstance().getFileDir() == null) {
            return null;
        }
        File file = new File(TLogInitializer.getInstance().getFileDir());
        if (file.exists()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null || fileArrListFiles.length == 0) {
                return null;
            }
            arrayList = new ArrayList();
            for (int i11 = 0; i11 < fileArrListFiles.length; i11++) {
                String name = fileArrListFiles[i11].getName();
                if (!name.endsWith("mmap2")) {
                    if (name.equals(str)) {
                        arrayList.add(fileArrListFiles[i11].getAbsolutePath());
                    } else if (name.endsWith(str)) {
                        String dataInName = parseDataInName(name);
                        if (dataInName == null || arrayList.size() <= 0) {
                            arrayList.add(fileArrListFiles[i11].getAbsolutePath());
                        } else {
                            int size = arrayList.size();
                            int i12 = 0;
                            while (true) {
                                if (i12 >= size) {
                                    break;
                                }
                                String dataInName2 = parseDataInName(new File((String) arrayList.get(i12)).getName());
                                if (dataInName2 != null) {
                                    if (dataInName.compareTo(dataInName2) <= 0) {
                                        arrayList.add(i12, fileArrListFiles[i11].getAbsolutePath());
                                        break;
                                    }
                                    if (i12 == size - 1) {
                                        arrayList.add(fileArrListFiles[i11].getAbsolutePath());
                                        break;
                                    }
                                }
                                i12++;
                            }
                        }
                    }
                }
            }
        }
        if (num.intValue() > 0 && arrayList != null && arrayList.size() > num.intValue()) {
            int size2 = arrayList.size() - num.intValue();
            for (int i13 = 0; i13 < size2; i13++) {
                arrayList.remove(0);
            }
        }
        return arrayList;
    }

    public static String getNetWorkType(Context context) {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            return "NOT_NETWORK";
        }
        int type = activeNetworkInfo.getType();
        if (type == 1) {
            return "WIFI";
        }
        if (type != 0) {
            return null;
        }
        switch (activeNetworkInfo.getSubtype()) {
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
                return "2G";
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 15:
                return "3G";
            case 13:
                return "4G";
            default:
                return null;
        }
    }

    public static Map<String, LogLevel> makeModule(String str) {
        String[] strArrSplit;
        if (TextUtils.isEmpty(str) || str.equalsIgnoreCase(TLogConstant.TLOG_MODULE_OFF) || (strArrSplit = str.split(",")) == null) {
            return null;
        }
        HashMap map = new HashMap();
        for (String str2 : strArrSplit) {
            String[] strArrSplit2 = str2.split("@");
            if (strArrSplit2 != null && strArrSplit2.length > 0) {
                if (strArrSplit2.length == 1) {
                    map.put(strArrSplit2[0].toLowerCase(), LogLevel.E);
                } else if (strArrSplit2.length == 2) {
                    map.put(strArrSplit2[0].toLowerCase(), convertLogLevel(strArrSplit2[1]));
                }
            }
        }
        return map;
    }

    public static String parseDataInName(String str) {
        String str2;
        int iIndexOf;
        String[] strArrSplit = str.split("_");
        if (strArrSplit != null && strArrSplit.length == 3) {
            return strArrSplit[1];
        }
        if (strArrSplit == null || strArrSplit.length != 2 || (iIndexOf = (str2 = strArrSplit[1]).indexOf(".")) == -1) {
            return null;
        }
        return str2.substring(0, iIndexOf);
    }

    public static List<String> getFilePath(String str, int i11, String[] strArr) {
        ArrayList arrayList = null;
        if (TextUtils.isEmpty(str) || TLogInitializer.getInstance().getFileDir() == null) {
            return null;
        }
        File file = new File(TLogInitializer.getInstance().getFileDir());
        if (file.exists()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null || fileArrListFiles.length == 0) {
                return null;
            }
            arrayList = new ArrayList();
            for (int i12 = 0; i12 < fileArrListFiles.length; i12++) {
                String name = fileArrListFiles[i12].getName();
                if (!name.endsWith("mmap2")) {
                    if (name.equals(str)) {
                        arrayList.add(fileArrListFiles[i12].getAbsolutePath());
                    } else if (name.startsWith(str)) {
                        if (strArr != null) {
                            for (String str2 : strArr) {
                                if (name.contains(str2)) {
                                    arrayList.add(fileArrListFiles[i12].getAbsolutePath());
                                }
                            }
                        } else {
                            String dataInName = parseDataInName(name);
                            if (dataInName != null && arrayList.size() > 0) {
                                int size = arrayList.size();
                                int i13 = 0;
                                while (true) {
                                    if (i13 >= size) {
                                        break;
                                    }
                                    String dataInName2 = parseDataInName(new File((String) arrayList.get(i13)).getName());
                                    if (dataInName2 != null) {
                                        if (dataInName.compareTo(dataInName2) <= 0) {
                                            arrayList.add(i13, fileArrListFiles[i12].getAbsolutePath());
                                            break;
                                        }
                                        if (i13 == size - 1) {
                                            arrayList.add(fileArrListFiles[i12].getAbsolutePath());
                                            break;
                                        }
                                    }
                                    i13++;
                                }
                            } else {
                                arrayList.add(fileArrListFiles[i12].getAbsolutePath());
                            }
                        }
                    }
                }
            }
        }
        if (i11 > 0 && arrayList != null && arrayList.size() > i11) {
            int size2 = arrayList.size() - i11;
            for (int i14 = 0; i14 < size2; i14++) {
                arrayList.remove(0);
            }
        }
        return arrayList;
    }
}
