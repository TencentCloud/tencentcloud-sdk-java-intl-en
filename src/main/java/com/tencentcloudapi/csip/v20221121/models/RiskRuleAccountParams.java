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

public class RiskRuleAccountParams extends AbstractModel {

    /**
    * <p>User AppID.</p>
    */
    @SerializedName("AppID")
    @Expose
    private Long AppID;

    /**
    * <p>Custom configuration parameter information.</p>
    */
    @SerializedName("Params")
    @Expose
    private String Params;

    /**
    * <p>Indicates whether it is configured.</p>
    */
    @SerializedName("IsCustomized")
    @Expose
    private Boolean IsCustomized;

    /**
    * <p>Invalid parameter key.</p>
    */
    @SerializedName("InvalidKeys")
    @Expose
    private String [] InvalidKeys;

    /**
    * <p>Latest update time.</p>
    */
    @SerializedName("UpdateTime")
    @Expose
    private String UpdateTime;

    /**
     * Get <p>User AppID.</p> 
     * @return AppID <p>User AppID.</p>
     */
    public Long getAppID() {
        return this.AppID;
    }

    /**
     * Set <p>User AppID.</p>
     * @param AppID <p>User AppID.</p>
     */
    public void setAppID(Long AppID) {
        this.AppID = AppID;
    }

    /**
     * Get <p>Custom configuration parameter information.</p> 
     * @return Params <p>Custom configuration parameter information.</p>
     */
    public String getParams() {
        return this.Params;
    }

    /**
     * Set <p>Custom configuration parameter information.</p>
     * @param Params <p>Custom configuration parameter information.</p>
     */
    public void setParams(String Params) {
        this.Params = Params;
    }

    /**
     * Get <p>Indicates whether it is configured.</p> 
     * @return IsCustomized <p>Indicates whether it is configured.</p>
     */
    public Boolean getIsCustomized() {
        return this.IsCustomized;
    }

    /**
     * Set <p>Indicates whether it is configured.</p>
     * @param IsCustomized <p>Indicates whether it is configured.</p>
     */
    public void setIsCustomized(Boolean IsCustomized) {
        this.IsCustomized = IsCustomized;
    }

    /**
     * Get <p>Invalid parameter key.</p> 
     * @return InvalidKeys <p>Invalid parameter key.</p>
     */
    public String [] getInvalidKeys() {
        return this.InvalidKeys;
    }

    /**
     * Set <p>Invalid parameter key.</p>
     * @param InvalidKeys <p>Invalid parameter key.</p>
     */
    public void setInvalidKeys(String [] InvalidKeys) {
        this.InvalidKeys = InvalidKeys;
    }

    /**
     * Get <p>Latest update time.</p> 
     * @return UpdateTime <p>Latest update time.</p>
     */
    public String getUpdateTime() {
        return this.UpdateTime;
    }

    /**
     * Set <p>Latest update time.</p>
     * @param UpdateTime <p>Latest update time.</p>
     */
    public void setUpdateTime(String UpdateTime) {
        this.UpdateTime = UpdateTime;
    }

    public RiskRuleAccountParams() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public RiskRuleAccountParams(RiskRuleAccountParams source) {
        if (source.AppID != null) {
            this.AppID = new Long(source.AppID);
        }
        if (source.Params != null) {
            this.Params = new String(source.Params);
        }
        if (source.IsCustomized != null) {
            this.IsCustomized = new Boolean(source.IsCustomized);
        }
        if (source.InvalidKeys != null) {
            this.InvalidKeys = new String[source.InvalidKeys.length];
            for (int i = 0; i < source.InvalidKeys.length; i++) {
                this.InvalidKeys[i] = new String(source.InvalidKeys[i]);
            }
        }
        if (source.UpdateTime != null) {
            this.UpdateTime = new String(source.UpdateTime);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "AppID", this.AppID);
        this.setParamSimple(map, prefix + "Params", this.Params);
        this.setParamSimple(map, prefix + "IsCustomized", this.IsCustomized);
        this.setParamArraySimple(map, prefix + "InvalidKeys.", this.InvalidKeys);
        this.setParamSimple(map, prefix + "UpdateTime", this.UpdateTime);

    }
}

