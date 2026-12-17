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
package com.tencentcloudapi.makers.v20261113.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class BindKVNamespaceToProjectRequest extends AbstractModel {

    /**
    * <p>Site ID. It must be explicitly specified and contain at least one non-whitespace character.</p>
    */
    @SerializedName("ZoneId")
    @Expose
    private String ZoneId;

    /**
    * <p>ID of the KV namespace under the site. It must contain at least one non-whitespace character.</p>
    */
    @SerializedName("NamespaceId")
    @Expose
    private String NamespaceId;

    /**
    * <p>ID of the project under the same site. It must contain at least one non-whitespace character.</p>
    */
    @SerializedName("ProjectId")
    @Expose
    private String ProjectId;

    /**
    * <p>Binding variable name, 1–63 letters, digits, or underscores. It cannot start with a digit. The exact name MAKERS_KV_CACHE is reserved for cache (case-sensitive).</p>
    */
    @SerializedName("VarName")
    @Expose
    private String VarName;

    /**
     * Get <p>Site ID. It must be explicitly specified and contain at least one non-whitespace character.</p> 
     * @return ZoneId <p>Site ID. It must be explicitly specified and contain at least one non-whitespace character.</p>
     */
    public String getZoneId() {
        return this.ZoneId;
    }

    /**
     * Set <p>Site ID. It must be explicitly specified and contain at least one non-whitespace character.</p>
     * @param ZoneId <p>Site ID. It must be explicitly specified and contain at least one non-whitespace character.</p>
     */
    public void setZoneId(String ZoneId) {
        this.ZoneId = ZoneId;
    }

    /**
     * Get <p>ID of the KV namespace under the site. It must contain at least one non-whitespace character.</p> 
     * @return NamespaceId <p>ID of the KV namespace under the site. It must contain at least one non-whitespace character.</p>
     */
    public String getNamespaceId() {
        return this.NamespaceId;
    }

    /**
     * Set <p>ID of the KV namespace under the site. It must contain at least one non-whitespace character.</p>
     * @param NamespaceId <p>ID of the KV namespace under the site. It must contain at least one non-whitespace character.</p>
     */
    public void setNamespaceId(String NamespaceId) {
        this.NamespaceId = NamespaceId;
    }

    /**
     * Get <p>ID of the project under the same site. It must contain at least one non-whitespace character.</p> 
     * @return ProjectId <p>ID of the project under the same site. It must contain at least one non-whitespace character.</p>
     */
    public String getProjectId() {
        return this.ProjectId;
    }

    /**
     * Set <p>ID of the project under the same site. It must contain at least one non-whitespace character.</p>
     * @param ProjectId <p>ID of the project under the same site. It must contain at least one non-whitespace character.</p>
     */
    public void setProjectId(String ProjectId) {
        this.ProjectId = ProjectId;
    }

    /**
     * Get <p>Binding variable name, 1–63 letters, digits, or underscores. It cannot start with a digit. The exact name MAKERS_KV_CACHE is reserved for cache (case-sensitive).</p> 
     * @return VarName <p>Binding variable name, 1–63 letters, digits, or underscores. It cannot start with a digit. The exact name MAKERS_KV_CACHE is reserved for cache (case-sensitive).</p>
     */
    public String getVarName() {
        return this.VarName;
    }

    /**
     * Set <p>Binding variable name, 1–63 letters, digits, or underscores. It cannot start with a digit. The exact name MAKERS_KV_CACHE is reserved for cache (case-sensitive).</p>
     * @param VarName <p>Binding variable name, 1–63 letters, digits, or underscores. It cannot start with a digit. The exact name MAKERS_KV_CACHE is reserved for cache (case-sensitive).</p>
     */
    public void setVarName(String VarName) {
        this.VarName = VarName;
    }

    public BindKVNamespaceToProjectRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public BindKVNamespaceToProjectRequest(BindKVNamespaceToProjectRequest source) {
        if (source.ZoneId != null) {
            this.ZoneId = new String(source.ZoneId);
        }
        if (source.NamespaceId != null) {
            this.NamespaceId = new String(source.NamespaceId);
        }
        if (source.ProjectId != null) {
            this.ProjectId = new String(source.ProjectId);
        }
        if (source.VarName != null) {
            this.VarName = new String(source.VarName);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ZoneId", this.ZoneId);
        this.setParamSimple(map, prefix + "NamespaceId", this.NamespaceId);
        this.setParamSimple(map, prefix + "ProjectId", this.ProjectId);
        this.setParamSimple(map, prefix + "VarName", this.VarName);

    }
}

