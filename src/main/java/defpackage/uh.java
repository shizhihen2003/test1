package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.util.Size;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public class uh implements qr1 {
    public final List a;

    public uh(sl slVar) {
        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) slVar.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        if (streamConfigurationMap == null) {
            b41.c("CamcorderProfileResolutionQuirk", "StreamConfigurationMap is null");
        }
        Size[] outputSizes = streamConfigurationMap != null ? streamConfigurationMap.getOutputSizes(34) : null;
        List listAsList = outputSizes != null ? Arrays.asList((Size[]) outputSizes.clone()) : Collections.emptyList();
        this.a = listAsList;
        b41.a("CamcorderProfileResolutionQuirk", "mSupportedResolutions = " + listAsList);
    }

    public static boolean b(sl slVar) {
        Integer num = (Integer) slVar.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        return num != null && num.intValue() == 2;
    }

    public List a() {
        return new ArrayList(this.a);
    }
}
