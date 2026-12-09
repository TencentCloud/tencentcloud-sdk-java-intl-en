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

public class ModifyWorkspacesAttributeRequest extends AbstractModel {

    /**
    * List of workspaces
    */
    @SerializedName("SpaceIds")
    @Expose
    private String [] SpaceIds;

    /**
    * New workspace name. It can be any name, but cannot exceed 60 characters.
    */
    @SerializedName("SpaceName")
    @Expose
    private String SpaceName;

    /**
     * Get List of workspaces 
     * @return SpaceIds List of workspaces
     */
    public String [] getSpaceIds() {
        return this.SpaceIds;
    }

    /**
     * Set List of workspaces
     * @param SpaceIds List of workspaces
     */
    public void setSpaceIds(String [] SpaceIds) {
        this.SpaceIds = SpaceIds;
    }

    /**
     * Get New workspace name. It can be any name, but cannot exceed 60 characters. 
     * @return SpaceName New workspace name. It can be any name, but cannot exceed 60 characters.
     */
    public String getSpaceName() {
        return this.SpaceName;
    }

    /**
     * Set New workspace name. It can be any name, but cannot exceed 60 characters.
     * @param SpaceName New workspace name. It can be any name, but cannot exceed 60 characters.
     */
    public void setSpaceName(String SpaceName) {
        this.SpaceName = SpaceName;
    }

    public ModifyWorkspacesAttributeRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyWorkspacesAttributeRequest(ModifyWorkspacesAttributeRequest source) {
        if (source.SpaceIds != null) {
            this.SpaceIds = new String[source.SpaceIds.length];
            for (int i = 0; i < source.SpaceIds.length; i++) {
                this.SpaceIds[i] = new String(source.SpaceIds[i]);
            }
        }
        if (source.SpaceName != null) {
            this.SpaceName = new String(source.SpaceName);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArraySimple(map, prefix + "SpaceIds.", this.SpaceIds);
        this.setParamSimple(map, prefix + "SpaceName", this.SpaceName);

    }
}

