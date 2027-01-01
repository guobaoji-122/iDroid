// SPDX-License-Identifier: GPL-3.0-or-later

package dev.idroid.panel;

import android.os.Build;

/**
 * Xiaomi 14 Ultra (codename aurora; 24031PN0DC in China, 24030PN60G elsewhere): Snapdragon
 * 8 Gen 3 (SM8650), Adreno 750, a 3200x1440 panel, four 50 MP rear cameras (23 mm main,
 * 12 mm ultra wide, 75 mm 3.2x telephoto, 120 mm 5x periscope) and a 32 MP front camera.
 *
 * <p>This fork's device profile: everything special to the phone is kept here (and at the
 * places that call it) so the diff to upstream iDroid stays small and other phones keep
 * upstream's behaviour.
 */
final class Xiaomi14Ultra {
    private static final String CODENAME = "aurora";
    private static final String MODEL_CN = "24031PN0DC";
    private static final String MODEL_GLOBAL = "24030PN60G";

    private Xiaomi14Ultra() { }

    /** Whether this is a Xiaomi 14 Ultra. */
    static boolean is() {
        return CODENAME.equalsIgnoreCase(Build.DEVICE)
                || MODEL_CN.equalsIgnoreCase(Build.MODEL)
                || MODEL_GLOBAL.equalsIgnoreCase(Build.MODEL);
    }
}
