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
package com.tencentcloudapi.thpc.v20230321.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class SpaceChargePrepaid extends AbstractModel {

    /**
    * Purchase duration of the instance, in months. Valid values: 1, 2, 3, 12, 24, and 36. Default value: 1.
    */
    @SerializedName("Period")
    @Expose
    private Long Period;

    /**
    * Auto-renewal flag. Valid values:

NOTIFY_AND_AUTO_RENEW: Notify on expiration and auto-renew

NOTIFY_AND_MANUAL_RENEW: Notify on expiration without auto-renewal

DISABLE_NOTIFY_AND_MANUAL_RENEW: No notification on expiration and no auto-renewal


Default value: NOTIFY_AND_MANUAL_RENEW. If this parameter is set to NOTIFY_AND_AUTO_RENEW, the instance will be automatically renewed on a monthly basis upon expiration if the account balance is sufficient.
    */
    @SerializedName("RenewFlag")
    @Expose
    private String RenewFlag;

    /**
     * Get Purchase duration of the instance, in months. Valid values: 1, 2, 3, 12, 24, and 36. Default value: 1. 
     * @return Period Purchase duration of the instance, in months. Valid values: 1, 2, 3, 12, 24, and 36. Default value: 1.
     */
    public Long getPeriod() {
        return this.Period;
    }

    /**
     * Set Purchase duration of the instance, in months. Valid values: 1, 2, 3, 12, 24, and 36. Default value: 1.
     * @param Period Purchase duration of the instance, in months. Valid values: 1, 2, 3, 12, 24, and 36. Default value: 1.
     */
    public void setPeriod(Long Period) {
        this.Period = Period;
    }

    /**
     * Get Auto-renewal flag. Valid values:

NOTIFY_AND_AUTO_RENEW: Notify on expiration and auto-renew

NOTIFY_AND_MANUAL_RENEW: Notify on expiration without auto-renewal

DISABLE_NOTIFY_AND_MANUAL_RENEW: No notification on expiration and no auto-renewal


Default value: NOTIFY_AND_MANUAL_RENEW. If this parameter is set to NOTIFY_AND_AUTO_RENEW, the instance will be automatically renewed on a monthly basis upon expiration if the account balance is sufficient. 
     * @return RenewFlag Auto-renewal flag. Valid values:

NOTIFY_AND_AUTO_RENEW: Notify on expiration and auto-renew

NOTIFY_AND_MANUAL_RENEW: Notify on expiration without auto-renewal

DISABLE_NOTIFY_AND_MANUAL_RENEW: No notification on expiration and no auto-renewal


Default value: NOTIFY_AND_MANUAL_RENEW. If this parameter is set to NOTIFY_AND_AUTO_RENEW, the instance will be automatically renewed on a monthly basis upon expiration if the account balance is sufficient.
     */
    public String getRenewFlag() {
        return this.RenewFlag;
    }

    /**
     * Set Auto-renewal flag. Valid values:

NOTIFY_AND_AUTO_RENEW: Notify on expiration and auto-renew

NOTIFY_AND_MANUAL_RENEW: Notify on expiration without auto-renewal

DISABLE_NOTIFY_AND_MANUAL_RENEW: No notification on expiration and no auto-renewal


Default value: NOTIFY_AND_MANUAL_RENEW. If this parameter is set to NOTIFY_AND_AUTO_RENEW, the instance will be automatically renewed on a monthly basis upon expiration if the account balance is sufficient.
     * @param RenewFlag Auto-renewal flag. Valid values:

NOTIFY_AND_AUTO_RENEW: Notify on expiration and auto-renew

NOTIFY_AND_MANUAL_RENEW: Notify on expiration without auto-renewal

DISABLE_NOTIFY_AND_MANUAL_RENEW: No notification on expiration and no auto-renewal


Default value: NOTIFY_AND_MANUAL_RENEW. If this parameter is set to NOTIFY_AND_AUTO_RENEW, the instance will be automatically renewed on a monthly basis upon expiration if the account balance is sufficient.
     */
    public void setRenewFlag(String RenewFlag) {
        this.RenewFlag = RenewFlag;
    }

    public SpaceChargePrepaid() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public SpaceChargePrepaid(SpaceChargePrepaid source) {
        if (source.Period != null) {
            this.Period = new Long(source.Period);
        }
        if (source.RenewFlag != null) {
            this.RenewFlag = new String(source.RenewFlag);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Period", this.Period);
        this.setParamSimple(map, prefix + "RenewFlag", this.RenewFlag);

    }
}

