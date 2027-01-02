/* 
 *  Copyright © 2025-2026 Eduardo Vindas Cordoba.
 *  
 *  This Source Code Form is subject to the terms of the Mozilla Public
 *  License, v. 2.0. If a copy of the MPL was not distributed with this
 *  file, You can obtain one at https://mozilla.org/MPL/2.0/.
 * 
 */
package com.aeongames.edi.utils.visual.link.ext;
import com.aeongames.edi.utils.pojo.ListenableProperty;
import com.aeongames.edi.utils.visual.Panels.ImagePanel;
import com.aeongames.edi.utils.visual.link.BaseBiDirectionalBind;
import java.awt.image.BufferedImage;

import javax.swing.JLabel;

/**
 * 
 * @author Eduardo
 */
public class ImagePanelBinding extends BaseBiDirectionalBind<BufferedImage, ImagePanel>{
    
    /**
     * Creates a Instance of {@link BaseBiDirectionalBind} that check for the
     * objects on the parameters are not null and then Bounds them.
     *
     * @see BaseBiDirectionalBind#BaseBiDirectionalBind(javax.swing.JComponent,
     * com.aeongames.edi.utils.Pojo.ListenableProperty)
     * @param component the {@link JLabel} to Bind
     * @param pojo the {@link ListenableProperty} to bind
     */
    public ImagePanelBinding(ImagePanel component, ListenableProperty<BufferedImage> pojo) {
        super(component, pojo);        
        bindUIListener();
    }

    /**
     * {@inheritDoc }
     */
    @Override
    protected final void bindUIListener() {
       //we cannot use the property change listener as it will not work with this panel.
    }

    /**
     * {@inheritDoc }
     */
    @Override
    public final void unbindUIListener() {
        //not needed 
    }

    /**
     * not used
     */
    @Override
    public synchronized BufferedImage getUIValue() {
        return null;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected synchronized void setTheUIValue(BufferedImage newValue) {
        getUIComponent().setImage(newValue);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected boolean allowNullUpdate() {
        return true;//null are AOK here. 
    }
}
