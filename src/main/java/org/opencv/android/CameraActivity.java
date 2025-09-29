package org.opencv.android;

import android.app.Activity;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class CameraActivity extends Activity {
    public List a() {
        return new ArrayList();
    }

    public void b() {
        List<CameraBridgeViewBase> listA = a();
        if (listA == null) {
            return;
        }
        for (CameraBridgeViewBase cameraBridgeViewBase : listA) {
            if (cameraBridgeViewBase != null) {
                cameraBridgeViewBase.n();
            }
        }
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        if (i == 200 && iArr.length > 0 && iArr[0] == 0) {
            b();
        }
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        if (checkSelfPermission("android.permission.CAMERA") != 0) {
            requestPermissions(new String[]{"android.permission.CAMERA"}, 200);
        } else {
            b();
        }
    }
}
