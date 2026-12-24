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
package com.tencentcloudapi.csip.v20221121.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class SkillScanStat extends AbstractModel {

    /**
    * <p>Number of unresolved alerts from skill scan</p>
    */
    @SerializedName("AlertCount")
    @Expose
    private Long AlertCount;

    /**
    * <p>Number of new alerts today, counted by the time when alerts are first generated</p>
    */
    @SerializedName("AlertNewCount")
    @Expose
    private Long AlertNewCount;

    /**
    * <p>Total number of AI Agent hosts</p>
    */
    @SerializedName("AssetCount")
    @Expose
    private Long AssetCount;

    /**
     * Get <p>Number of unresolved alerts from skill scan</p> 
     * @return AlertCount <p>Number of unresolved alerts from skill scan</p>
     */
    public Long getAlertCount() {
        return this.AlertCount;
    }

    /**
     * Set <p>Number of unresolved alerts from skill scan</p>
     * @param AlertCount <p>Number of unresolved alerts from skill scan</p>
     */
    public void setAlertCount(Long AlertCount) {
        this.AlertCount = AlertCount;
    }

    /**
     * Get <p>Number of new alerts today, counted by the time when alerts are first generated</p> 
     * @return AlertNewCount <p>Number of new alerts today, counted by the time when alerts are first generated</p>
     */
    public Long getAlertNewCount() {
        return this.AlertNewCount;
    }

    /**
     * Set <p>Number of new alerts today, counted by the time when alerts are first generated</p>
     * @param AlertNewCount <p>Number of new alerts today, counted by the time when alerts are first generated</p>
     */
    public void setAlertNewCount(Long AlertNewCount) {
        this.AlertNewCount = AlertNewCount;
    }

    /**
     * Get <p>Total number of AI Agent hosts</p> 
     * @return AssetCount <p>Total number of AI Agent hosts</p>
     */
    public Long getAssetCount() {
        return this.AssetCount;
    }

    /**
     * Set <p>Total number of AI Agent hosts</p>
     * @param AssetCount <p>Total number of AI Agent hosts</p>
     */
    public void setAssetCount(Long AssetCount) {
        this.AssetCount = AssetCount;
    }

    public SkillScanStat() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public SkillScanStat(SkillScanStat source) {
        if (source.AlertCount != null) {
            this.AlertCount = new Long(source.AlertCount);
        }
        if (source.AlertNewCount != null) {
            this.AlertNewCount = new Long(source.AlertNewCount);
        }
        if (source.AssetCount != null) {
            this.AssetCount = new Long(source.AssetCount);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "AlertCount", this.AlertCount);
        this.setParamSimple(map, prefix + "AlertNewCount", this.AlertNewCount);
        this.setParamSimple(map, prefix + "AssetCount", this.AssetCount);

    }
}

