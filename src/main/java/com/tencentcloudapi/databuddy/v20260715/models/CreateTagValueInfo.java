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
package com.tencentcloudapi.databuddy.v20260715.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CreateTagValueInfo extends AbstractModel {

    /**
    * Tag value content (required).
    */
    @SerializedName("TagValue")
    @Expose
    private String TagValue;

    /**
    * Tag value weight (optional, positive integer, default: 1). A smaller value indicates a higher ranking. If this parameter is not specified or a value less than or equal to 0 is specified, the default value 1 is used.
    */
    @SerializedName("Weight")
    @Expose
    private Long Weight;

    /**
     * Get Tag value content (required). 
     * @return TagValue Tag value content (required).
     */
    public String getTagValue() {
        return this.TagValue;
    }

    /**
     * Set Tag value content (required).
     * @param TagValue Tag value content (required).
     */
    public void setTagValue(String TagValue) {
        this.TagValue = TagValue;
    }

    /**
     * Get Tag value weight (optional, positive integer, default: 1). A smaller value indicates a higher ranking. If this parameter is not specified or a value less than or equal to 0 is specified, the default value 1 is used. 
     * @return Weight Tag value weight (optional, positive integer, default: 1). A smaller value indicates a higher ranking. If this parameter is not specified or a value less than or equal to 0 is specified, the default value 1 is used.
     */
    public Long getWeight() {
        return this.Weight;
    }

    /**
     * Set Tag value weight (optional, positive integer, default: 1). A smaller value indicates a higher ranking. If this parameter is not specified or a value less than or equal to 0 is specified, the default value 1 is used.
     * @param Weight Tag value weight (optional, positive integer, default: 1). A smaller value indicates a higher ranking. If this parameter is not specified or a value less than or equal to 0 is specified, the default value 1 is used.
     */
    public void setWeight(Long Weight) {
        this.Weight = Weight;
    }

    public CreateTagValueInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateTagValueInfo(CreateTagValueInfo source) {
        if (source.TagValue != null) {
            this.TagValue = new String(source.TagValue);
        }
        if (source.Weight != null) {
            this.Weight = new Long(source.Weight);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TagValue", this.TagValue);
        this.setParamSimple(map, prefix + "Weight", this.Weight);

    }
}

