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

public class DynamicRangeInfo extends AbstractModel {

    /**
    * <p>Dynamic range information of the image.</p><p>Valid values:</p><ul><li>SDR: Standard Dynamic Range</li><li>HDR: High Dynamic Range</li><li>Unknown: The dynamic range of the video cannot be determined, for example, no recognizable HDR/SDR attributes are detected or detection fails.</li></ul>
    */
    @SerializedName("Type")
    @Expose
    private String Type;

    /**
    * <p>High dynamic range type. This parameter is valid only when Type is HDR. Currently supported values:</p><li>hdr10: hdr10 standard</li><li>hlg: hlg standard</li>
    */
    @SerializedName("HDRType")
    @Expose
    private String HDRType;

    /**
     * Get <p>Dynamic range information of the image.</p><p>Valid values:</p><ul><li>SDR: Standard Dynamic Range</li><li>HDR: High Dynamic Range</li><li>Unknown: The dynamic range of the video cannot be determined, for example, no recognizable HDR/SDR attributes are detected or detection fails.</li></ul> 
     * @return Type <p>Dynamic range information of the image.</p><p>Valid values:</p><ul><li>SDR: Standard Dynamic Range</li><li>HDR: High Dynamic Range</li><li>Unknown: The dynamic range of the video cannot be determined, for example, no recognizable HDR/SDR attributes are detected or detection fails.</li></ul>
     */
    public String getType() {
        return this.Type;
    }

    /**
     * Set <p>Dynamic range information of the image.</p><p>Valid values:</p><ul><li>SDR: Standard Dynamic Range</li><li>HDR: High Dynamic Range</li><li>Unknown: The dynamic range of the video cannot be determined, for example, no recognizable HDR/SDR attributes are detected or detection fails.</li></ul>
     * @param Type <p>Dynamic range information of the image.</p><p>Valid values:</p><ul><li>SDR: Standard Dynamic Range</li><li>HDR: High Dynamic Range</li><li>Unknown: The dynamic range of the video cannot be determined, for example, no recognizable HDR/SDR attributes are detected or detection fails.</li></ul>
     */
    public void setType(String Type) {
        this.Type = Type;
    }

    /**
     * Get <p>High dynamic range type. This parameter is valid only when Type is HDR. Currently supported values:</p><li>hdr10: hdr10 standard</li><li>hlg: hlg standard</li> 
     * @return HDRType <p>High dynamic range type. This parameter is valid only when Type is HDR. Currently supported values:</p><li>hdr10: hdr10 standard</li><li>hlg: hlg standard</li>
     */
    public String getHDRType() {
        return this.HDRType;
    }

    /**
     * Set <p>High dynamic range type. This parameter is valid only when Type is HDR. Currently supported values:</p><li>hdr10: hdr10 standard</li><li>hlg: hlg standard</li>
     * @param HDRType <p>High dynamic range type. This parameter is valid only when Type is HDR. Currently supported values:</p><li>hdr10: hdr10 standard</li><li>hlg: hlg standard</li>
     */
    public void setHDRType(String HDRType) {
        this.HDRType = HDRType;
    }

    public DynamicRangeInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DynamicRangeInfo(DynamicRangeInfo source) {
        if (source.Type != null) {
            this.Type = new String(source.Type);
        }
        if (source.HDRType != null) {
            this.HDRType = new String(source.HDRType);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamSimple(map, prefix + "HDRType", this.HDRType);

    }
}

