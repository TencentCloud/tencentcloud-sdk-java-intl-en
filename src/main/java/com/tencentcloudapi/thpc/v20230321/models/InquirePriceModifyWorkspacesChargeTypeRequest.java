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

public class InquirePriceModifyWorkspacesChargeTypeRequest extends AbstractModel {

    /**
    * <p>List of workspace IDs. The billing mode of workspaces in each request must be the same.</p>
    */
    @SerializedName("SpaceIds")
    @Expose
    private String [] SpaceIds;

    /**
    * <p>Target billing mode to convert to. Currently, only `PREPAID` (converting from pay-as-you-go to monthly subscription) is supported.</p>
    */
    @SerializedName("SpaceChargeType")
    @Expose
    private String SpaceChargeType;

    /**
    * <p>Whether to only perform parameter and resource precheck. `true`: Do not initiate price inquiry, order grouping, or formal order placement; `false`: Perform the corresponding operations. Default value: `false`.</p>
    */
    @SerializedName("DryRun")
    @Expose
    private Boolean DryRun;

    /**
    * <p>Prepaid parameters. `Period` and `RenewFlag` are optional fields. If not specified, the backend uses the default values `Period=1` and `RenewFlag=NOTIFY_AND_MANUAL_RENEW`.</p>
    */
    @SerializedName("SpaceChargePrepaid")
    @Expose
    private SpaceChargePrepaid SpaceChargePrepaid;

    /**
     * Get <p>List of workspace IDs. The billing mode of workspaces in each request must be the same.</p> 
     * @return SpaceIds <p>List of workspace IDs. The billing mode of workspaces in each request must be the same.</p>
     */
    public String [] getSpaceIds() {
        return this.SpaceIds;
    }

    /**
     * Set <p>List of workspace IDs. The billing mode of workspaces in each request must be the same.</p>
     * @param SpaceIds <p>List of workspace IDs. The billing mode of workspaces in each request must be the same.</p>
     */
    public void setSpaceIds(String [] SpaceIds) {
        this.SpaceIds = SpaceIds;
    }

    /**
     * Get <p>Target billing mode to convert to. Currently, only `PREPAID` (converting from pay-as-you-go to monthly subscription) is supported.</p> 
     * @return SpaceChargeType <p>Target billing mode to convert to. Currently, only `PREPAID` (converting from pay-as-you-go to monthly subscription) is supported.</p>
     */
    public String getSpaceChargeType() {
        return this.SpaceChargeType;
    }

    /**
     * Set <p>Target billing mode to convert to. Currently, only `PREPAID` (converting from pay-as-you-go to monthly subscription) is supported.</p>
     * @param SpaceChargeType <p>Target billing mode to convert to. Currently, only `PREPAID` (converting from pay-as-you-go to monthly subscription) is supported.</p>
     */
    public void setSpaceChargeType(String SpaceChargeType) {
        this.SpaceChargeType = SpaceChargeType;
    }

    /**
     * Get <p>Whether to only perform parameter and resource precheck. `true`: Do not initiate price inquiry, order grouping, or formal order placement; `false`: Perform the corresponding operations. Default value: `false`.</p> 
     * @return DryRun <p>Whether to only perform parameter and resource precheck. `true`: Do not initiate price inquiry, order grouping, or formal order placement; `false`: Perform the corresponding operations. Default value: `false`.</p>
     */
    public Boolean getDryRun() {
        return this.DryRun;
    }

    /**
     * Set <p>Whether to only perform parameter and resource precheck. `true`: Do not initiate price inquiry, order grouping, or formal order placement; `false`: Perform the corresponding operations. Default value: `false`.</p>
     * @param DryRun <p>Whether to only perform parameter and resource precheck. `true`: Do not initiate price inquiry, order grouping, or formal order placement; `false`: Perform the corresponding operations. Default value: `false`.</p>
     */
    public void setDryRun(Boolean DryRun) {
        this.DryRun = DryRun;
    }

    /**
     * Get <p>Prepaid parameters. `Period` and `RenewFlag` are optional fields. If not specified, the backend uses the default values `Period=1` and `RenewFlag=NOTIFY_AND_MANUAL_RENEW`.</p> 
     * @return SpaceChargePrepaid <p>Prepaid parameters. `Period` and `RenewFlag` are optional fields. If not specified, the backend uses the default values `Period=1` and `RenewFlag=NOTIFY_AND_MANUAL_RENEW`.</p>
     */
    public SpaceChargePrepaid getSpaceChargePrepaid() {
        return this.SpaceChargePrepaid;
    }

    /**
     * Set <p>Prepaid parameters. `Period` and `RenewFlag` are optional fields. If not specified, the backend uses the default values `Period=1` and `RenewFlag=NOTIFY_AND_MANUAL_RENEW`.</p>
     * @param SpaceChargePrepaid <p>Prepaid parameters. `Period` and `RenewFlag` are optional fields. If not specified, the backend uses the default values `Period=1` and `RenewFlag=NOTIFY_AND_MANUAL_RENEW`.</p>
     */
    public void setSpaceChargePrepaid(SpaceChargePrepaid SpaceChargePrepaid) {
        this.SpaceChargePrepaid = SpaceChargePrepaid;
    }

    public InquirePriceModifyWorkspacesChargeTypeRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public InquirePriceModifyWorkspacesChargeTypeRequest(InquirePriceModifyWorkspacesChargeTypeRequest source) {
        if (source.SpaceIds != null) {
            this.SpaceIds = new String[source.SpaceIds.length];
            for (int i = 0; i < source.SpaceIds.length; i++) {
                this.SpaceIds[i] = new String(source.SpaceIds[i]);
            }
        }
        if (source.SpaceChargeType != null) {
            this.SpaceChargeType = new String(source.SpaceChargeType);
        }
        if (source.DryRun != null) {
            this.DryRun = new Boolean(source.DryRun);
        }
        if (source.SpaceChargePrepaid != null) {
            this.SpaceChargePrepaid = new SpaceChargePrepaid(source.SpaceChargePrepaid);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArraySimple(map, prefix + "SpaceIds.", this.SpaceIds);
        this.setParamSimple(map, prefix + "SpaceChargeType", this.SpaceChargeType);
        this.setParamSimple(map, prefix + "DryRun", this.DryRun);
        this.setParamObj(map, prefix + "SpaceChargePrepaid.", this.SpaceChargePrepaid);

    }
}

