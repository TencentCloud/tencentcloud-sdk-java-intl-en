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

public class PermissionFailItem extends AbstractModel {

    /**
    * Failed authorization item.
    */
    @SerializedName("Grant")
    @Expose
    private PermissionGrantItem Grant;

    /**
    * Failure cause.
    */
    @SerializedName("FailReason")
    @Expose
    private String FailReason;

    /**
     * Get Failed authorization item. 
     * @return Grant Failed authorization item.
     */
    public PermissionGrantItem getGrant() {
        return this.Grant;
    }

    /**
     * Set Failed authorization item.
     * @param Grant Failed authorization item.
     */
    public void setGrant(PermissionGrantItem Grant) {
        this.Grant = Grant;
    }

    /**
     * Get Failure cause. 
     * @return FailReason Failure cause.
     */
    public String getFailReason() {
        return this.FailReason;
    }

    /**
     * Set Failure cause.
     * @param FailReason Failure cause.
     */
    public void setFailReason(String FailReason) {
        this.FailReason = FailReason;
    }

    public PermissionFailItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public PermissionFailItem(PermissionFailItem source) {
        if (source.Grant != null) {
            this.Grant = new PermissionGrantItem(source.Grant);
        }
        if (source.FailReason != null) {
            this.FailReason = new String(source.FailReason);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamObj(map, prefix + "Grant.", this.Grant);
        this.setParamSimple(map, prefix + "FailReason", this.FailReason);

    }
}

