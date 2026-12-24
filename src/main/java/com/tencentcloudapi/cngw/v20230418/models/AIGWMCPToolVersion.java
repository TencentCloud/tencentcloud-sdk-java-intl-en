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
package com.tencentcloudapi.cngw.v20230418.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class AIGWMCPToolVersion extends AbstractModel {

    /**
    * <p>Creation time.</p>
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * <p>Creator.</p>
    */
    @SerializedName("Creator")
    @Expose
    private String Creator;

    /**
    * <p>Whether it is effective.</p>
    */
    @SerializedName("IsActive")
    @Expose
    private Boolean IsActive;

    /**
    * <p>Total parameters.</p>
    */
    @SerializedName("TotalParam")
    @Expose
    private Long TotalParam;

    /**
    * <p>Version number.</p>
    */
    @SerializedName("Version")
    @Expose
    private String Version;

    /**
     * Get <p>Creation time.</p> 
     * @return CreateTime <p>Creation time.</p>
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set <p>Creation time.</p>
     * @param CreateTime <p>Creation time.</p>
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get <p>Creator.</p> 
     * @return Creator <p>Creator.</p>
     */
    public String getCreator() {
        return this.Creator;
    }

    /**
     * Set <p>Creator.</p>
     * @param Creator <p>Creator.</p>
     */
    public void setCreator(String Creator) {
        this.Creator = Creator;
    }

    /**
     * Get <p>Whether it is effective.</p> 
     * @return IsActive <p>Whether it is effective.</p>
     */
    public Boolean getIsActive() {
        return this.IsActive;
    }

    /**
     * Set <p>Whether it is effective.</p>
     * @param IsActive <p>Whether it is effective.</p>
     */
    public void setIsActive(Boolean IsActive) {
        this.IsActive = IsActive;
    }

    /**
     * Get <p>Total parameters.</p> 
     * @return TotalParam <p>Total parameters.</p>
     */
    public Long getTotalParam() {
        return this.TotalParam;
    }

    /**
     * Set <p>Total parameters.</p>
     * @param TotalParam <p>Total parameters.</p>
     */
    public void setTotalParam(Long TotalParam) {
        this.TotalParam = TotalParam;
    }

    /**
     * Get <p>Version number.</p> 
     * @return Version <p>Version number.</p>
     */
    public String getVersion() {
        return this.Version;
    }

    /**
     * Set <p>Version number.</p>
     * @param Version <p>Version number.</p>
     */
    public void setVersion(String Version) {
        this.Version = Version;
    }

    public AIGWMCPToolVersion() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWMCPToolVersion(AIGWMCPToolVersion source) {
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.Creator != null) {
            this.Creator = new String(source.Creator);
        }
        if (source.IsActive != null) {
            this.IsActive = new Boolean(source.IsActive);
        }
        if (source.TotalParam != null) {
            this.TotalParam = new Long(source.TotalParam);
        }
        if (source.Version != null) {
            this.Version = new String(source.Version);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "Creator", this.Creator);
        this.setParamSimple(map, prefix + "IsActive", this.IsActive);
        this.setParamSimple(map, prefix + "TotalParam", this.TotalParam);
        this.setParamSimple(map, prefix + "Version", this.Version);

    }
}

