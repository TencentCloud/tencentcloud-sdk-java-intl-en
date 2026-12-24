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

public class CNAPIGwAIServiceSource extends AbstractModel {

    /**
    * <p>Service source.</p>
    */
    @SerializedName("SourceName")
    @Expose
    private String SourceName;

    /**
    * <p>Service ID.</p>
    */
    @SerializedName("SourceId")
    @Expose
    private String SourceId;

    /**
    * <p>Source type.</p>
    */
    @SerializedName("SourceType")
    @Expose
    private String SourceType;

    /**
    * <p>Source product.</p>
    */
    @SerializedName("SourceProduct")
    @Expose
    private String SourceProduct;

    /**
    * <p>Source configuration information.</p>
    */
    @SerializedName("SourceInfo")
    @Expose
    private CNAPIGwAIServiceSourceInfo SourceInfo;

    /**
    * <p>Description.</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>Creation time.</p>
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * <p>Update time.</p>
    */
    @SerializedName("UpdateTime")
    @Expose
    private String UpdateTime;

    /**
    * <p>Connection detection version.</p>
    */
    @SerializedName("ProbeVersion")
    @Expose
    private String ProbeVersion;

    /**
     * Get <p>Service source.</p> 
     * @return SourceName <p>Service source.</p>
     */
    public String getSourceName() {
        return this.SourceName;
    }

    /**
     * Set <p>Service source.</p>
     * @param SourceName <p>Service source.</p>
     */
    public void setSourceName(String SourceName) {
        this.SourceName = SourceName;
    }

    /**
     * Get <p>Service ID.</p> 
     * @return SourceId <p>Service ID.</p>
     */
    public String getSourceId() {
        return this.SourceId;
    }

    /**
     * Set <p>Service ID.</p>
     * @param SourceId <p>Service ID.</p>
     */
    public void setSourceId(String SourceId) {
        this.SourceId = SourceId;
    }

    /**
     * Get <p>Source type.</p> 
     * @return SourceType <p>Source type.</p>
     */
    public String getSourceType() {
        return this.SourceType;
    }

    /**
     * Set <p>Source type.</p>
     * @param SourceType <p>Source type.</p>
     */
    public void setSourceType(String SourceType) {
        this.SourceType = SourceType;
    }

    /**
     * Get <p>Source product.</p> 
     * @return SourceProduct <p>Source product.</p>
     */
    public String getSourceProduct() {
        return this.SourceProduct;
    }

    /**
     * Set <p>Source product.</p>
     * @param SourceProduct <p>Source product.</p>
     */
    public void setSourceProduct(String SourceProduct) {
        this.SourceProduct = SourceProduct;
    }

    /**
     * Get <p>Source configuration information.</p> 
     * @return SourceInfo <p>Source configuration information.</p>
     */
    public CNAPIGwAIServiceSourceInfo getSourceInfo() {
        return this.SourceInfo;
    }

    /**
     * Set <p>Source configuration information.</p>
     * @param SourceInfo <p>Source configuration information.</p>
     */
    public void setSourceInfo(CNAPIGwAIServiceSourceInfo SourceInfo) {
        this.SourceInfo = SourceInfo;
    }

    /**
     * Get <p>Description.</p> 
     * @return Description <p>Description.</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>Description.</p>
     * @param Description <p>Description.</p>
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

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
     * Get <p>Update time.</p> 
     * @return UpdateTime <p>Update time.</p>
     */
    public String getUpdateTime() {
        return this.UpdateTime;
    }

    /**
     * Set <p>Update time.</p>
     * @param UpdateTime <p>Update time.</p>
     */
    public void setUpdateTime(String UpdateTime) {
        this.UpdateTime = UpdateTime;
    }

    /**
     * Get <p>Connection detection version.</p> 
     * @return ProbeVersion <p>Connection detection version.</p>
     */
    public String getProbeVersion() {
        return this.ProbeVersion;
    }

    /**
     * Set <p>Connection detection version.</p>
     * @param ProbeVersion <p>Connection detection version.</p>
     */
    public void setProbeVersion(String ProbeVersion) {
        this.ProbeVersion = ProbeVersion;
    }

    public CNAPIGwAIServiceSource() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CNAPIGwAIServiceSource(CNAPIGwAIServiceSource source) {
        if (source.SourceName != null) {
            this.SourceName = new String(source.SourceName);
        }
        if (source.SourceId != null) {
            this.SourceId = new String(source.SourceId);
        }
        if (source.SourceType != null) {
            this.SourceType = new String(source.SourceType);
        }
        if (source.SourceProduct != null) {
            this.SourceProduct = new String(source.SourceProduct);
        }
        if (source.SourceInfo != null) {
            this.SourceInfo = new CNAPIGwAIServiceSourceInfo(source.SourceInfo);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.UpdateTime != null) {
            this.UpdateTime = new String(source.UpdateTime);
        }
        if (source.ProbeVersion != null) {
            this.ProbeVersion = new String(source.ProbeVersion);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "SourceName", this.SourceName);
        this.setParamSimple(map, prefix + "SourceId", this.SourceId);
        this.setParamSimple(map, prefix + "SourceType", this.SourceType);
        this.setParamSimple(map, prefix + "SourceProduct", this.SourceProduct);
        this.setParamObj(map, prefix + "SourceInfo.", this.SourceInfo);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "UpdateTime", this.UpdateTime);
        this.setParamSimple(map, prefix + "ProbeVersion", this.ProbeVersion);

    }
}

