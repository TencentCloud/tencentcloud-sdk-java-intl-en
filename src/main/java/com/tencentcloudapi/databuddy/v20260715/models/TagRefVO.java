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

public class TagRefVO extends AbstractModel {

    /**
    * Tag ID.
    */
    @SerializedName("LabelId")
    @Expose
    private String LabelId;

    /**
    * Tag value ID.
    */
    @SerializedName("LabelValueId")
    @Expose
    private String LabelValueId;

    /**
    * Tag name.
    */
    @SerializedName("LabelName")
    @Expose
    private String LabelName;

    /**
    * Tag value.
    */
    @SerializedName("LabelValue")
    @Expose
    private String LabelValue;

    /**
    * Indicates whether it has expired.
    */
    @SerializedName("Stale")
    @Expose
    private Boolean Stale;

    /**
     * Get Tag ID. 
     * @return LabelId Tag ID.
     */
    public String getLabelId() {
        return this.LabelId;
    }

    /**
     * Set Tag ID.
     * @param LabelId Tag ID.
     */
    public void setLabelId(String LabelId) {
        this.LabelId = LabelId;
    }

    /**
     * Get Tag value ID. 
     * @return LabelValueId Tag value ID.
     */
    public String getLabelValueId() {
        return this.LabelValueId;
    }

    /**
     * Set Tag value ID.
     * @param LabelValueId Tag value ID.
     */
    public void setLabelValueId(String LabelValueId) {
        this.LabelValueId = LabelValueId;
    }

    /**
     * Get Tag name. 
     * @return LabelName Tag name.
     */
    public String getLabelName() {
        return this.LabelName;
    }

    /**
     * Set Tag name.
     * @param LabelName Tag name.
     */
    public void setLabelName(String LabelName) {
        this.LabelName = LabelName;
    }

    /**
     * Get Tag value. 
     * @return LabelValue Tag value.
     */
    public String getLabelValue() {
        return this.LabelValue;
    }

    /**
     * Set Tag value.
     * @param LabelValue Tag value.
     */
    public void setLabelValue(String LabelValue) {
        this.LabelValue = LabelValue;
    }

    /**
     * Get Indicates whether it has expired. 
     * @return Stale Indicates whether it has expired.
     */
    public Boolean getStale() {
        return this.Stale;
    }

    /**
     * Set Indicates whether it has expired.
     * @param Stale Indicates whether it has expired.
     */
    public void setStale(Boolean Stale) {
        this.Stale = Stale;
    }

    public TagRefVO() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public TagRefVO(TagRefVO source) {
        if (source.LabelId != null) {
            this.LabelId = new String(source.LabelId);
        }
        if (source.LabelValueId != null) {
            this.LabelValueId = new String(source.LabelValueId);
        }
        if (source.LabelName != null) {
            this.LabelName = new String(source.LabelName);
        }
        if (source.LabelValue != null) {
            this.LabelValue = new String(source.LabelValue);
        }
        if (source.Stale != null) {
            this.Stale = new Boolean(source.Stale);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "LabelId", this.LabelId);
        this.setParamSimple(map, prefix + "LabelValueId", this.LabelValueId);
        this.setParamSimple(map, prefix + "LabelName", this.LabelName);
        this.setParamSimple(map, prefix + "LabelValue", this.LabelValue);
        this.setParamSimple(map, prefix + "Stale", this.Stale);

    }
}

