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

public class TaskFailedReason extends AbstractModel {

    /**
    * <p>User AppID.</p>
    */
    @SerializedName("AppID")
    @Expose
    private Long AppID;

    /**
    * <p>User nickname.</p>
    */
    @SerializedName("Nickname")
    @Expose
    private String Nickname;

    /**
    * <p>Failure reason.</p>
    */
    @SerializedName("Reason")
    @Expose
    private String Reason;

    /**
     * Get <p>User AppID.</p> 
     * @return AppID <p>User AppID.</p>
     */
    public Long getAppID() {
        return this.AppID;
    }

    /**
     * Set <p>User AppID.</p>
     * @param AppID <p>User AppID.</p>
     */
    public void setAppID(Long AppID) {
        this.AppID = AppID;
    }

    /**
     * Get <p>User nickname.</p> 
     * @return Nickname <p>User nickname.</p>
     */
    public String getNickname() {
        return this.Nickname;
    }

    /**
     * Set <p>User nickname.</p>
     * @param Nickname <p>User nickname.</p>
     */
    public void setNickname(String Nickname) {
        this.Nickname = Nickname;
    }

    /**
     * Get <p>Failure reason.</p> 
     * @return Reason <p>Failure reason.</p>
     */
    public String getReason() {
        return this.Reason;
    }

    /**
     * Set <p>Failure reason.</p>
     * @param Reason <p>Failure reason.</p>
     */
    public void setReason(String Reason) {
        this.Reason = Reason;
    }

    public TaskFailedReason() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public TaskFailedReason(TaskFailedReason source) {
        if (source.AppID != null) {
            this.AppID = new Long(source.AppID);
        }
        if (source.Nickname != null) {
            this.Nickname = new String(source.Nickname);
        }
        if (source.Reason != null) {
            this.Reason = new String(source.Reason);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "AppID", this.AppID);
        this.setParamSimple(map, prefix + "Nickname", this.Nickname);
        this.setParamSimple(map, prefix + "Reason", this.Reason);

    }
}

