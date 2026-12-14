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

public class CreateEnvironmentRequest extends AbstractModel {

    /**
    * <p>Makers site ID</p>
    */
    @SerializedName("ZoneId")
    @Expose
    private String ZoneId;

    /**
    * <p>Project ID</p>
    */
    @SerializedName("ProjectId")
    @Expose
    private String ProjectId;

    /**
    * <p>Environment name, 2 to 32 characters</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>Environment identifier, 2 to 32 characters. Only letters, digits, and hyphens are supported, and it must start and end with a letter or digit. It must be unique within the project (case-insensitive). If not passed, it is automatically generated from Name</p>
    */
    @SerializedName("Slug")
    @Expose
    private String Slug;

    /**
    * <p>List of associated Git branch rules. glob wildcards are supported, and each rule can be up to 255 characters. The rules cannot overlap with branch rules of other environments in the project. If not passed, the default is empty</p>
    */
    @SerializedName("Branches")
    @Expose
    private String [] Branches;

    /**
    * <p>Whether to automatically deploy when associated branches are pushed. Default value: false</p>
    */
    @SerializedName("AutoDeploy")
    @Expose
    private Boolean AutoDeploy;

    /**
    * <p>Environment-specific environment variables. After creation, the scope is fixed to the current environment</p>
    */
    @SerializedName("EnvVars")
    @Expose
    private EnvironmentVariableInput [] EnvVars;

    /**
     * Get <p>Makers site ID</p> 
     * @return ZoneId <p>Makers site ID</p>
     */
    public String getZoneId() {
        return this.ZoneId;
    }

    /**
     * Set <p>Makers site ID</p>
     * @param ZoneId <p>Makers site ID</p>
     */
    public void setZoneId(String ZoneId) {
        this.ZoneId = ZoneId;
    }

    /**
     * Get <p>Project ID</p> 
     * @return ProjectId <p>Project ID</p>
     */
    public String getProjectId() {
        return this.ProjectId;
    }

    /**
     * Set <p>Project ID</p>
     * @param ProjectId <p>Project ID</p>
     */
    public void setProjectId(String ProjectId) {
        this.ProjectId = ProjectId;
    }

    /**
     * Get <p>Environment name, 2 to 32 characters</p> 
     * @return Name <p>Environment name, 2 to 32 characters</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>Environment name, 2 to 32 characters</p>
     * @param Name <p>Environment name, 2 to 32 characters</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>Environment identifier, 2 to 32 characters. Only letters, digits, and hyphens are supported, and it must start and end with a letter or digit. It must be unique within the project (case-insensitive). If not passed, it is automatically generated from Name</p> 
     * @return Slug <p>Environment identifier, 2 to 32 characters. Only letters, digits, and hyphens are supported, and it must start and end with a letter or digit. It must be unique within the project (case-insensitive). If not passed, it is automatically generated from Name</p>
     */
    public String getSlug() {
        return this.Slug;
    }

    /**
     * Set <p>Environment identifier, 2 to 32 characters. Only letters, digits, and hyphens are supported, and it must start and end with a letter or digit. It must be unique within the project (case-insensitive). If not passed, it is automatically generated from Name</p>
     * @param Slug <p>Environment identifier, 2 to 32 characters. Only letters, digits, and hyphens are supported, and it must start and end with a letter or digit. It must be unique within the project (case-insensitive). If not passed, it is automatically generated from Name</p>
     */
    public void setSlug(String Slug) {
        this.Slug = Slug;
    }

    /**
     * Get <p>List of associated Git branch rules. glob wildcards are supported, and each rule can be up to 255 characters. The rules cannot overlap with branch rules of other environments in the project. If not passed, the default is empty</p> 
     * @return Branches <p>List of associated Git branch rules. glob wildcards are supported, and each rule can be up to 255 characters. The rules cannot overlap with branch rules of other environments in the project. If not passed, the default is empty</p>
     */
    public String [] getBranches() {
        return this.Branches;
    }

    /**
     * Set <p>List of associated Git branch rules. glob wildcards are supported, and each rule can be up to 255 characters. The rules cannot overlap with branch rules of other environments in the project. If not passed, the default is empty</p>
     * @param Branches <p>List of associated Git branch rules. glob wildcards are supported, and each rule can be up to 255 characters. The rules cannot overlap with branch rules of other environments in the project. If not passed, the default is empty</p>
     */
    public void setBranches(String [] Branches) {
        this.Branches = Branches;
    }

    /**
     * Get <p>Whether to automatically deploy when associated branches are pushed. Default value: false</p> 
     * @return AutoDeploy <p>Whether to automatically deploy when associated branches are pushed. Default value: false</p>
     */
    public Boolean getAutoDeploy() {
        return this.AutoDeploy;
    }

    /**
     * Set <p>Whether to automatically deploy when associated branches are pushed. Default value: false</p>
     * @param AutoDeploy <p>Whether to automatically deploy when associated branches are pushed. Default value: false</p>
     */
    public void setAutoDeploy(Boolean AutoDeploy) {
        this.AutoDeploy = AutoDeploy;
    }

    /**
     * Get <p>Environment-specific environment variables. After creation, the scope is fixed to the current environment</p> 
     * @return EnvVars <p>Environment-specific environment variables. After creation, the scope is fixed to the current environment</p>
     */
    public EnvironmentVariableInput [] getEnvVars() {
        return this.EnvVars;
    }

    /**
     * Set <p>Environment-specific environment variables. After creation, the scope is fixed to the current environment</p>
     * @param EnvVars <p>Environment-specific environment variables. After creation, the scope is fixed to the current environment</p>
     */
    public void setEnvVars(EnvironmentVariableInput [] EnvVars) {
        this.EnvVars = EnvVars;
    }

    public CreateEnvironmentRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateEnvironmentRequest(CreateEnvironmentRequest source) {
        if (source.ZoneId != null) {
            this.ZoneId = new String(source.ZoneId);
        }
        if (source.ProjectId != null) {
            this.ProjectId = new String(source.ProjectId);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Slug != null) {
            this.Slug = new String(source.Slug);
        }
        if (source.Branches != null) {
            this.Branches = new String[source.Branches.length];
            for (int i = 0; i < source.Branches.length; i++) {
                this.Branches[i] = new String(source.Branches[i]);
            }
        }
        if (source.AutoDeploy != null) {
            this.AutoDeploy = new Boolean(source.AutoDeploy);
        }
        if (source.EnvVars != null) {
            this.EnvVars = new EnvironmentVariableInput[source.EnvVars.length];
            for (int i = 0; i < source.EnvVars.length; i++) {
                this.EnvVars[i] = new EnvironmentVariableInput(source.EnvVars[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ZoneId", this.ZoneId);
        this.setParamSimple(map, prefix + "ProjectId", this.ProjectId);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Slug", this.Slug);
        this.setParamArraySimple(map, prefix + "Branches.", this.Branches);
        this.setParamSimple(map, prefix + "AutoDeploy", this.AutoDeploy);
        this.setParamArrayObj(map, prefix + "EnvVars.", this.EnvVars);

    }
}

