/*
 * Copyright (c) 2017-2025 Tencent. All Rights Reserved.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *    http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.tencentcloudapi.vod.v20180717.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ProcessImageAsyncInputExtendedParameter extends AbstractModel {

    /**
    * <p>Prompt for the input model.</p>
    */
    @SerializedName("Prompts")
    @Expose
    private String [] Prompts;

    /**
    * <p>Erase mask. White areas are erased, and black areas are retained.<br>Valid only in the general object and person erasure template.</p>
    */
    @SerializedName("MaskInfo")
    @Expose
    private ImageMaskInfo MaskInfo;

    /**
     * Get <p>Prompt for the input model.</p> 
     * @return Prompts <p>Prompt for the input model.</p>
     */
    public String [] getPrompts() {
        return this.Prompts;
    }

    /**
     * Set <p>Prompt for the input model.</p>
     * @param Prompts <p>Prompt for the input model.</p>
     */
    public void setPrompts(String [] Prompts) {
        this.Prompts = Prompts;
    }

    /**
     * Get <p>Erase mask. White areas are erased, and black areas are retained.<br>Valid only in the general object and person erasure template.</p> 
     * @return MaskInfo <p>Erase mask. White areas are erased, and black areas are retained.<br>Valid only in the general object and person erasure template.</p>
     */
    public ImageMaskInfo getMaskInfo() {
        return this.MaskInfo;
    }

    /**
     * Set <p>Erase mask. White areas are erased, and black areas are retained.<br>Valid only in the general object and person erasure template.</p>
     * @param MaskInfo <p>Erase mask. White areas are erased, and black areas are retained.<br>Valid only in the general object and person erasure template.</p>
     */
    public void setMaskInfo(ImageMaskInfo MaskInfo) {
        this.MaskInfo = MaskInfo;
    }

    public ProcessImageAsyncInputExtendedParameter() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ProcessImageAsyncInputExtendedParameter(ProcessImageAsyncInputExtendedParameter source) {
        if (source.Prompts != null) {
            this.Prompts = new String[source.Prompts.length];
            for (int i = 0; i < source.Prompts.length; i++) {
                this.Prompts[i] = new String(source.Prompts[i]);
            }
        }
        if (source.MaskInfo != null) {
            this.MaskInfo = new ImageMaskInfo(source.MaskInfo);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArraySimple(map, prefix + "Prompts.", this.Prompts);
        this.setParamObj(map, prefix + "MaskInfo.", this.MaskInfo);

    }
}

