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
package com.tencentcloudapi.live.v20180801.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeLiveTranscodeTemplatesRequest extends AbstractModel {

    /**
    * Transcoding template type. Default value: 0.
0: Standard transcoding template.
1: Adaptive bitrate transcoding template.
    */
    @SerializedName("TemplateType")
    @Expose
    private Long TemplateType;

    /**
     * Get Transcoding template type. Default value: 0.
0: Standard transcoding template.
1: Adaptive bitrate transcoding template. 
     * @return TemplateType Transcoding template type. Default value: 0.
0: Standard transcoding template.
1: Adaptive bitrate transcoding template.
     */
    public Long getTemplateType() {
        return this.TemplateType;
    }

    /**
     * Set Transcoding template type. Default value: 0.
0: Standard transcoding template.
1: Adaptive bitrate transcoding template.
     * @param TemplateType Transcoding template type. Default value: 0.
0: Standard transcoding template.
1: Adaptive bitrate transcoding template.
     */
    public void setTemplateType(Long TemplateType) {
        this.TemplateType = TemplateType;
    }

    public DescribeLiveTranscodeTemplatesRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeLiveTranscodeTemplatesRequest(DescribeLiveTranscodeTemplatesRequest source) {
        if (source.TemplateType != null) {
            this.TemplateType = new Long(source.TemplateType);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TemplateType", this.TemplateType);

    }
}

