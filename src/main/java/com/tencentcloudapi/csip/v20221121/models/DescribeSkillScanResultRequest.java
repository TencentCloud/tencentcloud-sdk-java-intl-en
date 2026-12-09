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

public class DescribeSkillScanResultRequest extends AbstractModel {

    /**
    * <p>SHA256 Hash of the ZIP file.<br>Parameter format: sha256:&lt;64-bit hex&gt;</p>
    */
    @SerializedName("ContentHash")
    @Expose
    private String ContentHash;

    /**
    * <p>Specifies the engine version number.<br>For valid values, see the response of the CreateSkillScan API.</p>
    */
    @SerializedName("EngineVersion")
    @Expose
    private Long EngineVersion;

    /**
    * <p>Validity period of the signed report URL.<br>Unit: hour.<br>Default value: 8760 (1 year).<br>Note: This parameter takes effect on the returned ReportURL.</p>
    */
    @SerializedName("ReportURLExpireHours")
    @Expose
    private Long ReportURLExpireHours;

    /**
     * Get <p>SHA256 Hash of the ZIP file.<br>Parameter format: sha256:&lt;64-bit hex&gt;</p> 
     * @return ContentHash <p>SHA256 Hash of the ZIP file.<br>Parameter format: sha256:&lt;64-bit hex&gt;</p>
     */
    public String getContentHash() {
        return this.ContentHash;
    }

    /**
     * Set <p>SHA256 Hash of the ZIP file.<br>Parameter format: sha256:&lt;64-bit hex&gt;</p>
     * @param ContentHash <p>SHA256 Hash of the ZIP file.<br>Parameter format: sha256:&lt;64-bit hex&gt;</p>
     */
    public void setContentHash(String ContentHash) {
        this.ContentHash = ContentHash;
    }

    /**
     * Get <p>Specifies the engine version number.<br>For valid values, see the response of the CreateSkillScan API.</p> 
     * @return EngineVersion <p>Specifies the engine version number.<br>For valid values, see the response of the CreateSkillScan API.</p>
     */
    public Long getEngineVersion() {
        return this.EngineVersion;
    }

    /**
     * Set <p>Specifies the engine version number.<br>For valid values, see the response of the CreateSkillScan API.</p>
     * @param EngineVersion <p>Specifies the engine version number.<br>For valid values, see the response of the CreateSkillScan API.</p>
     */
    public void setEngineVersion(Long EngineVersion) {
        this.EngineVersion = EngineVersion;
    }

    /**
     * Get <p>Validity period of the signed report URL.<br>Unit: hour.<br>Default value: 8760 (1 year).<br>Note: This parameter takes effect on the returned ReportURL.</p> 
     * @return ReportURLExpireHours <p>Validity period of the signed report URL.<br>Unit: hour.<br>Default value: 8760 (1 year).<br>Note: This parameter takes effect on the returned ReportURL.</p>
     */
    public Long getReportURLExpireHours() {
        return this.ReportURLExpireHours;
    }

    /**
     * Set <p>Validity period of the signed report URL.<br>Unit: hour.<br>Default value: 8760 (1 year).<br>Note: This parameter takes effect on the returned ReportURL.</p>
     * @param ReportURLExpireHours <p>Validity period of the signed report URL.<br>Unit: hour.<br>Default value: 8760 (1 year).<br>Note: This parameter takes effect on the returned ReportURL.</p>
     */
    public void setReportURLExpireHours(Long ReportURLExpireHours) {
        this.ReportURLExpireHours = ReportURLExpireHours;
    }

    public DescribeSkillScanResultRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeSkillScanResultRequest(DescribeSkillScanResultRequest source) {
        if (source.ContentHash != null) {
            this.ContentHash = new String(source.ContentHash);
        }
        if (source.EngineVersion != null) {
            this.EngineVersion = new Long(source.EngineVersion);
        }
        if (source.ReportURLExpireHours != null) {
            this.ReportURLExpireHours = new Long(source.ReportURLExpireHours);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ContentHash", this.ContentHash);
        this.setParamSimple(map, prefix + "EngineVersion", this.EngineVersion);
        this.setParamSimple(map, prefix + "ReportURLExpireHours", this.ReportURLExpireHours);

    }
}

