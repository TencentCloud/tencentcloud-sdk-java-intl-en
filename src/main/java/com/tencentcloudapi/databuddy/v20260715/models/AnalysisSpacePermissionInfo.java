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

public class AnalysisSpacePermissionInfo extends AbstractModel {

    /**
    * Coarse-grained permission. Valid values: USE=use permission, EDIT=edit permission, MANAGE=manage permission.
    */
    @SerializedName("Permission")
    @Expose
    private String Permission;

    /**
    * List of fine-grained permission points (currently an empty array).
    */
    @SerializedName("AuthList")
    @Expose
    private String [] AuthList;

    /**
     * Get Coarse-grained permission. Valid values: USE=use permission, EDIT=edit permission, MANAGE=manage permission. 
     * @return Permission Coarse-grained permission. Valid values: USE=use permission, EDIT=edit permission, MANAGE=manage permission.
     */
    public String getPermission() {
        return this.Permission;
    }

    /**
     * Set Coarse-grained permission. Valid values: USE=use permission, EDIT=edit permission, MANAGE=manage permission.
     * @param Permission Coarse-grained permission. Valid values: USE=use permission, EDIT=edit permission, MANAGE=manage permission.
     */
    public void setPermission(String Permission) {
        this.Permission = Permission;
    }

    /**
     * Get List of fine-grained permission points (currently an empty array). 
     * @return AuthList List of fine-grained permission points (currently an empty array).
     */
    public String [] getAuthList() {
        return this.AuthList;
    }

    /**
     * Set List of fine-grained permission points (currently an empty array).
     * @param AuthList List of fine-grained permission points (currently an empty array).
     */
    public void setAuthList(String [] AuthList) {
        this.AuthList = AuthList;
    }

    public AnalysisSpacePermissionInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AnalysisSpacePermissionInfo(AnalysisSpacePermissionInfo source) {
        if (source.Permission != null) {
            this.Permission = new String(source.Permission);
        }
        if (source.AuthList != null) {
            this.AuthList = new String[source.AuthList.length];
            for (int i = 0; i < source.AuthList.length; i++) {
                this.AuthList[i] = new String(source.AuthList[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Permission", this.Permission);
        this.setParamArraySimple(map, prefix + "AuthList.", this.AuthList);

    }
}

