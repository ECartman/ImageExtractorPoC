/* 
 *  Copyright © 2025-2026 Eduardo Vindas Cordoba.
 *  
 *  This Source Code Form is subject to the terms of the Mozilla Public
 *  License, v. 2.0. If a copy of the MPL was not distributed with this
 *  file, You can obtain one at https://mozilla.org/MPL/2.0/.
 * 
 */

/**
 * this defines a Module-Info for this application package. 
 * given this is NOT a library we will ONLY export the UI Frame class. 
 */
module com.aeongames.imgext {
    requires java.base;
    requires transitive java.desktop;
    requires transitive java.datatransfer;
    requires transitive java.logging;
    requires transitive java.management;
    requires transitive com.aeongames.edi.utils;
    requires transitive com.aeongames.edi.utils.pojo;
    exports com.aeongames.imgext.app;
}
