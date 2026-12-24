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

public class ModifyRiskRuleParamsRequest extends AbstractModel {

    /**
    * <p>Custom configuration content.</p>
    */
    @SerializedName("Params")
    @Expose
    private String Params;

    /**
    * <p>Rule ID.</p>
    */
    @SerializedName("RuleID")
    @Expose
    private String RuleID;

    /**
    * <p>Member id of the organization account.</p>
    */
    @SerializedName("MemberId")
    @Expose
    private String [] MemberId;

    /**
    * <p>User AppID.</p>
    */
    @SerializedName("UserAppIDs")
    @Expose
    private Long [] UserAppIDs;

    /**
     * Get <p>Custom configuration content.</p> 
     * @return Params <p>Custom configuration content.</p>
     */
    public String getParams() {
        return this.Params;
    }

    /**
     * Set <p>Custom configuration content.</p>
     * @param Params <p>Custom configuration content.</p>
     */
    public void setParams(String Params) {
        this.Params = Params;
    }

    /**
     * Get <p>Rule ID.</p> 
     * @return RuleID <p>Rule ID.</p>
     */
    public String getRuleID() {
        return this.RuleID;
    }

    /**
     * Set <p>Rule ID.</p>
     * @param RuleID <p>Rule ID.</p>
     */
    public void setRuleID(String RuleID) {
        this.RuleID = RuleID;
    }

    /**
     * Get <p>Member id of the organization account.</p> 
     * @return MemberId <p>Member id of the organization account.</p>
     */
    public String [] getMemberId() {
        return this.MemberId;
    }

    /**
     * Set <p>Member id of the organization account.</p>
     * @param MemberId <p>Member id of the organization account.</p>
     */
    public void setMemberId(String [] MemberId) {
        this.MemberId = MemberId;
    }

    /**
     * Get <p>User AppID.</p> 
     * @return UserAppIDs <p>User AppID.</p>
     */
    public Long [] getUserAppIDs() {
        return this.UserAppIDs;
    }

    /**
     * Set <p>User AppID.</p>
     * @param UserAppIDs <p>User AppID.</p>
     */
    public void setUserAppIDs(Long [] UserAppIDs) {
        this.UserAppIDs = UserAppIDs;
    }

    public ModifyRiskRuleParamsRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyRiskRuleParamsRequest(ModifyRiskRuleParamsRequest source) {
        if (source.Params != null) {
            this.Params = new String(source.Params);
        }
        if (source.RuleID != null) {
            this.RuleID = new String(source.RuleID);
        }
        if (source.MemberId != null) {
            this.MemberId = new String[source.MemberId.length];
            for (int i = 0; i < source.MemberId.length; i++) {
                this.MemberId[i] = new String(source.MemberId[i]);
            }
        }
        if (source.UserAppIDs != null) {
            this.UserAppIDs = new Long[source.UserAppIDs.length];
            for (int i = 0; i < source.UserAppIDs.length; i++) {
                this.UserAppIDs[i] = new Long(source.UserAppIDs[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Params", this.Params);
        this.setParamSimple(map, prefix + "RuleID", this.RuleID);
        this.setParamArraySimple(map, prefix + "MemberId.", this.MemberId);
        this.setParamArraySimple(map, prefix + "UserAppIDs.", this.UserAppIDs);

    }
}

