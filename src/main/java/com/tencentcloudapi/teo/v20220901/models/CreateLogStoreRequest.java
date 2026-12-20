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
package com.tencentcloudapi.teo.v20220901.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CreateLogStoreRequest extends AbstractModel {

    /**
    * <p>ID of the site to which the log store belongs.</p>
    */
    @SerializedName("ZoneId")
    @Expose
    private String ZoneId;

    /**
    * <p>Log type. Valid values:</p><ul><li>l7-access-logs: Layer-7 access logs;</li><li>web-attack: Managed rule logs.</li></ul><p></p>
    */
    @SerializedName("LogType")
    @Expose
    private String LogType;

    /**
    * <p>Data region. Valid values:</p><ul><li>mainland: Chinese mainland;</li><li>overseas: Global (excluding the Chinese mainland).</li></ul><p></p>
    */
    @SerializedName("Area")
    @Expose
    private String Area;

    /**
    * <p>Retention period of logs in the log store, in the unit of days. Valid values:</p><ul><li>31;</li><li>183;</li><li>365.</li></ul><p></p>
    */
    @SerializedName("RetentionDays")
    @Expose
    private Long RetentionDays;

    /**
     * Get <p>ID of the site to which the log store belongs.</p> 
     * @return ZoneId <p>ID of the site to which the log store belongs.</p>
     */
    public String getZoneId() {
        return this.ZoneId;
    }

    /**
     * Set <p>ID of the site to which the log store belongs.</p>
     * @param ZoneId <p>ID of the site to which the log store belongs.</p>
     */
    public void setZoneId(String ZoneId) {
        this.ZoneId = ZoneId;
    }

    /**
     * Get <p>Log type. Valid values:</p><ul><li>l7-access-logs: Layer-7 access logs;</li><li>web-attack: Managed rule logs.</li></ul><p></p> 
     * @return LogType <p>Log type. Valid values:</p><ul><li>l7-access-logs: Layer-7 access logs;</li><li>web-attack: Managed rule logs.</li></ul><p></p>
     */
    public String getLogType() {
        return this.LogType;
    }

    /**
     * Set <p>Log type. Valid values:</p><ul><li>l7-access-logs: Layer-7 access logs;</li><li>web-attack: Managed rule logs.</li></ul><p></p>
     * @param LogType <p>Log type. Valid values:</p><ul><li>l7-access-logs: Layer-7 access logs;</li><li>web-attack: Managed rule logs.</li></ul><p></p>
     */
    public void setLogType(String LogType) {
        this.LogType = LogType;
    }

    /**
     * Get <p>Data region. Valid values:</p><ul><li>mainland: Chinese mainland;</li><li>overseas: Global (excluding the Chinese mainland).</li></ul><p></p> 
     * @return Area <p>Data region. Valid values:</p><ul><li>mainland: Chinese mainland;</li><li>overseas: Global (excluding the Chinese mainland).</li></ul><p></p>
     */
    public String getArea() {
        return this.Area;
    }

    /**
     * Set <p>Data region. Valid values:</p><ul><li>mainland: Chinese mainland;</li><li>overseas: Global (excluding the Chinese mainland).</li></ul><p></p>
     * @param Area <p>Data region. Valid values:</p><ul><li>mainland: Chinese mainland;</li><li>overseas: Global (excluding the Chinese mainland).</li></ul><p></p>
     */
    public void setArea(String Area) {
        this.Area = Area;
    }

    /**
     * Get <p>Retention period of logs in the log store, in the unit of days. Valid values:</p><ul><li>31;</li><li>183;</li><li>365.</li></ul><p></p> 
     * @return RetentionDays <p>Retention period of logs in the log store, in the unit of days. Valid values:</p><ul><li>31;</li><li>183;</li><li>365.</li></ul><p></p>
     */
    public Long getRetentionDays() {
        return this.RetentionDays;
    }

    /**
     * Set <p>Retention period of logs in the log store, in the unit of days. Valid values:</p><ul><li>31;</li><li>183;</li><li>365.</li></ul><p></p>
     * @param RetentionDays <p>Retention period of logs in the log store, in the unit of days. Valid values:</p><ul><li>31;</li><li>183;</li><li>365.</li></ul><p></p>
     */
    public void setRetentionDays(Long RetentionDays) {
        this.RetentionDays = RetentionDays;
    }

    public CreateLogStoreRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateLogStoreRequest(CreateLogStoreRequest source) {
        if (source.ZoneId != null) {
            this.ZoneId = new String(source.ZoneId);
        }
        if (source.LogType != null) {
            this.LogType = new String(source.LogType);
        }
        if (source.Area != null) {
            this.Area = new String(source.Area);
        }
        if (source.RetentionDays != null) {
            this.RetentionDays = new Long(source.RetentionDays);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ZoneId", this.ZoneId);
        this.setParamSimple(map, prefix + "LogType", this.LogType);
        this.setParamSimple(map, prefix + "Area", this.Area);
        this.setParamSimple(map, prefix + "RetentionDays", this.RetentionDays);

    }
}

