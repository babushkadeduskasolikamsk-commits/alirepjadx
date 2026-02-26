package p326j9;

import android.os.Environment;
import android.os.StatFs;
import android.util.Log;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/* renamed from: j9.x */
/* loaded from: classes4.dex */
public abstract class AbstractC17474x {
    /* renamed from: a */
    public static String m57103a() throws IOException {
        String line = null;
        try {
            FileReader fileReader = new FileReader("/proc/cpuinfo");
            try {
                BufferedReader bufferedReader = new BufferedReader(fileReader, 1024);
                line = bufferedReader.readLine();
                bufferedReader.close();
                fileReader.close();
            } catch (IOException e11) {
                Log.e("SystemUtils", "Could not read from file /proc/cpuinfo :" + e11.toString());
            }
        } catch (Exception e12) {
            Log.e("SystemUtils", "BaseParameter-Could not open file /proc/cpuinfo :" + e12.toString());
        }
        return line != null ? line.substring(line.indexOf(58) + 1).trim() : "";
    }

    /* renamed from: b */
    public static double m57104b() {
        return (new StatFs(Environment.getRootDirectory().getPath()).getAvailableBytes() / 1024.0d) / 1024.0d;
    }
}
