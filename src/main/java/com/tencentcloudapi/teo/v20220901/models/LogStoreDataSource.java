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

public class LogStoreDataSource extends AbstractModel {

    /**
    * <p>ID of the site to which the real-time log shipping task belongs.</p>
    */
    @SerializedName("ZoneId")
    @Expose
    private String ZoneId;

    /**
    * <p>ID of the real-time log shipping task that writes to this log store.</p>
    */
    @SerializedName("RealtimeLogDeliveryTaskId")
    @Expose
    private String RealtimeLogDeliveryTaskId;

    /**
     * Get <p>ID of the site to which the real-time log shipping task belongs.</p> 
     * @return ZoneId <p>ID of the site to which the real-time log shipping task belongs.</p>
     */
    public String getZoneId() {
        return this.ZoneId;
    }

    /**
     * Set <p>ID of the site to which the real-time log shipping task belongs.</p>
     * @param ZoneId <p>ID of the site to which the real-time log shipping task belongs.</p>
     */
    public void setZoneId(String ZoneId) {
        this.ZoneId = ZoneId;
    }

    /**
     * Get <p>ID of the real-time log shipping task that writes to this log store.</p> 
     * @return RealtimeLogDeliveryTaskId <p>ID of the real-time log shipping task that writes to this log store.</p>
     */
    public String getRealtimeLogDeliveryTaskId() {
        return this.RealtimeLogDeliveryTaskId;
    }

    /**
     * Set <p>ID of the real-time log shipping task that writes to this log store.</p>
     * @param RealtimeLogDeliveryTaskId <p>ID of the real-time log shipping task that writes to this log store.</p>
     */
    public void setRealtimeLogDeliveryTaskId(String RealtimeLogDeliveryTaskId) {
        this.RealtimeLogDeliveryTaskId = RealtimeLogDeliveryTaskId;
    }

    public LogStoreDataSource() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public LogStoreDataSource(LogStoreDataSource source) {
        if (source.ZoneId != null) {
            this.ZoneId = new String(source.ZoneId);
        }
        if (source.RealtimeLogDeliveryTaskId != null) {
            this.RealtimeLogDeliveryTaskId = new String(source.RealtimeLogDeliveryTaskId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ZoneId", this.ZoneId);
        this.setParamSimple(map, prefix + "RealtimeLogDeliveryTaskId", this.RealtimeLogDeliveryTaskId);

    }
}

