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
package com.tencentcloudapi.databuddy.v20260715.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class RemoveConsoleUsersRsp extends AbstractModel {

    /**
    * <p>Indicates whether the request has been processed. It is true even if some operations fail. For individual results, refer to SuccessUins/FailItems.</p>
    */
    @SerializedName("Status")
    @Expose
    private Boolean Status;

    /**
    * <p>List of UINs of users that are successfully deleted.</p>
    */
    @SerializedName("SuccessUins")
    @Expose
    private String [] SuccessUins;

    /**
    * <p>List of failed items (Item is the user UIN, and FailReason is the failure reason).</p>
    */
    @SerializedName("FailItems")
    @Expose
    private CommonFailItem [] FailItems;

    /**
     * Get <p>Indicates whether the request has been processed. It is true even if some operations fail. For individual results, refer to SuccessUins/FailItems.</p> 
     * @return Status <p>Indicates whether the request has been processed. It is true even if some operations fail. For individual results, refer to SuccessUins/FailItems.</p>
     */
    public Boolean getStatus() {
        return this.Status;
    }

    /**
     * Set <p>Indicates whether the request has been processed. It is true even if some operations fail. For individual results, refer to SuccessUins/FailItems.</p>
     * @param Status <p>Indicates whether the request has been processed. It is true even if some operations fail. For individual results, refer to SuccessUins/FailItems.</p>
     */
    public void setStatus(Boolean Status) {
        this.Status = Status;
    }

    /**
     * Get <p>List of UINs of users that are successfully deleted.</p> 
     * @return SuccessUins <p>List of UINs of users that are successfully deleted.</p>
     */
    public String [] getSuccessUins() {
        return this.SuccessUins;
    }

    /**
     * Set <p>List of UINs of users that are successfully deleted.</p>
     * @param SuccessUins <p>List of UINs of users that are successfully deleted.</p>
     */
    public void setSuccessUins(String [] SuccessUins) {
        this.SuccessUins = SuccessUins;
    }

    /**
     * Get <p>List of failed items (Item is the user UIN, and FailReason is the failure reason).</p> 
     * @return FailItems <p>List of failed items (Item is the user UIN, and FailReason is the failure reason).</p>
     */
    public CommonFailItem [] getFailItems() {
        return this.FailItems;
    }

    /**
     * Set <p>List of failed items (Item is the user UIN, and FailReason is the failure reason).</p>
     * @param FailItems <p>List of failed items (Item is the user UIN, and FailReason is the failure reason).</p>
     */
    public void setFailItems(CommonFailItem [] FailItems) {
        this.FailItems = FailItems;
    }

    public RemoveConsoleUsersRsp() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public RemoveConsoleUsersRsp(RemoveConsoleUsersRsp source) {
        if (source.Status != null) {
            this.Status = new Boolean(source.Status);
        }
        if (source.SuccessUins != null) {
            this.SuccessUins = new String[source.SuccessUins.length];
            for (int i = 0; i < source.SuccessUins.length; i++) {
                this.SuccessUins[i] = new String(source.SuccessUins[i]);
            }
        }
        if (source.FailItems != null) {
            this.FailItems = new CommonFailItem[source.FailItems.length];
            for (int i = 0; i < source.FailItems.length; i++) {
                this.FailItems[i] = new CommonFailItem(source.FailItems[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamArraySimple(map, prefix + "SuccessUins.", this.SuccessUins);
        this.setParamArrayObj(map, prefix + "FailItems.", this.FailItems);

    }
}

