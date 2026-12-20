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

public class ModifyLogStoreRequest extends AbstractModel {

    /**
    * <p>The ID of the site to which the log repository to be modified belongs.</p>
    */
    @SerializedName("ZoneId")
    @Expose
    private String ZoneId;

    /**
    * <p>The ID of the log repository to be modified.</p>
    */
    @SerializedName("LogStoreId")
    @Expose
    private String LogStoreId;

    /**
    * <p>The retention period of logs in the log repository, in the unit of days. Valid values: <ul><li>31; </li><li>183; </li><li>365. </li></ul><strong>Note</strong>: After the log retention period is modified, both existing logs and new logs will be evicted according to the modified retention period, which takes effect in about 24 hours. <strong>You cannot modify the retention period again before the previous modification takes effect. Modify it with caution.</strong></p>
    */
    @SerializedName("RetentionDays")
    @Expose
    private Long RetentionDays;

    /**
     * Get <p>The ID of the site to which the log repository to be modified belongs.</p> 
     * @return ZoneId <p>The ID of the site to which the log repository to be modified belongs.</p>
     */
    public String getZoneId() {
        return this.ZoneId;
    }

    /**
     * Set <p>The ID of the site to which the log repository to be modified belongs.</p>
     * @param ZoneId <p>The ID of the site to which the log repository to be modified belongs.</p>
     */
    public void setZoneId(String ZoneId) {
        this.ZoneId = ZoneId;
    }

    /**
     * Get <p>The ID of the log repository to be modified.</p> 
     * @return LogStoreId <p>The ID of the log repository to be modified.</p>
     */
    public String getLogStoreId() {
        return this.LogStoreId;
    }

    /**
     * Set <p>The ID of the log repository to be modified.</p>
     * @param LogStoreId <p>The ID of the log repository to be modified.</p>
     */
    public void setLogStoreId(String LogStoreId) {
        this.LogStoreId = LogStoreId;
    }

    /**
     * Get <p>The retention period of logs in the log repository, in the unit of days. Valid values: <ul><li>31; </li><li>183; </li><li>365. </li></ul><strong>Note</strong>: After the log retention period is modified, both existing logs and new logs will be evicted according to the modified retention period, which takes effect in about 24 hours. <strong>You cannot modify the retention period again before the previous modification takes effect. Modify it with caution.</strong></p> 
     * @return RetentionDays <p>The retention period of logs in the log repository, in the unit of days. Valid values: <ul><li>31; </li><li>183; </li><li>365. </li></ul><strong>Note</strong>: After the log retention period is modified, both existing logs and new logs will be evicted according to the modified retention period, which takes effect in about 24 hours. <strong>You cannot modify the retention period again before the previous modification takes effect. Modify it with caution.</strong></p>
     */
    public Long getRetentionDays() {
        return this.RetentionDays;
    }

    /**
     * Set <p>The retention period of logs in the log repository, in the unit of days. Valid values: <ul><li>31; </li><li>183; </li><li>365. </li></ul><strong>Note</strong>: After the log retention period is modified, both existing logs and new logs will be evicted according to the modified retention period, which takes effect in about 24 hours. <strong>You cannot modify the retention period again before the previous modification takes effect. Modify it with caution.</strong></p>
     * @param RetentionDays <p>The retention period of logs in the log repository, in the unit of days. Valid values: <ul><li>31; </li><li>183; </li><li>365. </li></ul><strong>Note</strong>: After the log retention period is modified, both existing logs and new logs will be evicted according to the modified retention period, which takes effect in about 24 hours. <strong>You cannot modify the retention period again before the previous modification takes effect. Modify it with caution.</strong></p>
     */
    public void setRetentionDays(Long RetentionDays) {
        this.RetentionDays = RetentionDays;
    }

    public ModifyLogStoreRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyLogStoreRequest(ModifyLogStoreRequest source) {
        if (source.ZoneId != null) {
            this.ZoneId = new String(source.ZoneId);
        }
        if (source.LogStoreId != null) {
            this.LogStoreId = new String(source.LogStoreId);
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
        this.setParamSimple(map, prefix + "LogStoreId", this.LogStoreId);
        this.setParamSimple(map, prefix + "RetentionDays", this.RetentionDays);

    }
}

