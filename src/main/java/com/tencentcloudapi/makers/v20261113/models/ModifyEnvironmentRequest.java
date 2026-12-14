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

public class ModifyEnvironmentRequest extends AbstractModel {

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
    * <p>Identifier of the environment to modify (case-insensitive). Built-in environments: Production and Preview</p>
    */
    @SerializedName("Slug")
    @Expose
    private String Slug;

    /**
    * <p>Environment name, 2 to 32 characters. Built-in environments cannot be modified</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>List of associated Git branch rules. glob wildcards are supported, and each rule can contain up to 255 characters. Passing this parameter replaces the entire list, and the rules cannot overlap with those of other environments in the project</p>
    */
    @SerializedName("Branches")
    @Expose
    private String [] Branches;

    /**
    * <p>Indicates whether to deploy automatically when associated branches are pushed. This parameter does not take effect for the Production environment</p>
    */
    @SerializedName("AutoDeploy")
    @Expose
    private Boolean AutoDeploy;

    /**
    * <p>Environment-specific environment variables. If this parameter is not passed, the variables remain unchanged. If it is passed (including an empty array), all variables are replaced: Variables not in the list are deleted, and new keys are added</p>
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
     * Get <p>Identifier of the environment to modify (case-insensitive). Built-in environments: Production and Preview</p> 
     * @return Slug <p>Identifier of the environment to modify (case-insensitive). Built-in environments: Production and Preview</p>
     */
    public String getSlug() {
        return this.Slug;
    }

    /**
     * Set <p>Identifier of the environment to modify (case-insensitive). Built-in environments: Production and Preview</p>
     * @param Slug <p>Identifier of the environment to modify (case-insensitive). Built-in environments: Production and Preview</p>
     */
    public void setSlug(String Slug) {
        this.Slug = Slug;
    }

    /**
     * Get <p>Environment name, 2 to 32 characters. Built-in environments cannot be modified</p> 
     * @return Name <p>Environment name, 2 to 32 characters. Built-in environments cannot be modified</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>Environment name, 2 to 32 characters. Built-in environments cannot be modified</p>
     * @param Name <p>Environment name, 2 to 32 characters. Built-in environments cannot be modified</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>List of associated Git branch rules. glob wildcards are supported, and each rule can contain up to 255 characters. Passing this parameter replaces the entire list, and the rules cannot overlap with those of other environments in the project</p> 
     * @return Branches <p>List of associated Git branch rules. glob wildcards are supported, and each rule can contain up to 255 characters. Passing this parameter replaces the entire list, and the rules cannot overlap with those of other environments in the project</p>
     */
    public String [] getBranches() {
        return this.Branches;
    }

    /**
     * Set <p>List of associated Git branch rules. glob wildcards are supported, and each rule can contain up to 255 characters. Passing this parameter replaces the entire list, and the rules cannot overlap with those of other environments in the project</p>
     * @param Branches <p>List of associated Git branch rules. glob wildcards are supported, and each rule can contain up to 255 characters. Passing this parameter replaces the entire list, and the rules cannot overlap with those of other environments in the project</p>
     */
    public void setBranches(String [] Branches) {
        this.Branches = Branches;
    }

    /**
     * Get <p>Indicates whether to deploy automatically when associated branches are pushed. This parameter does not take effect for the Production environment</p> 
     * @return AutoDeploy <p>Indicates whether to deploy automatically when associated branches are pushed. This parameter does not take effect for the Production environment</p>
     */
    public Boolean getAutoDeploy() {
        return this.AutoDeploy;
    }

    /**
     * Set <p>Indicates whether to deploy automatically when associated branches are pushed. This parameter does not take effect for the Production environment</p>
     * @param AutoDeploy <p>Indicates whether to deploy automatically when associated branches are pushed. This parameter does not take effect for the Production environment</p>
     */
    public void setAutoDeploy(Boolean AutoDeploy) {
        this.AutoDeploy = AutoDeploy;
    }

    /**
     * Get <p>Environment-specific environment variables. If this parameter is not passed, the variables remain unchanged. If it is passed (including an empty array), all variables are replaced: Variables not in the list are deleted, and new keys are added</p> 
     * @return EnvVars <p>Environment-specific environment variables. If this parameter is not passed, the variables remain unchanged. If it is passed (including an empty array), all variables are replaced: Variables not in the list are deleted, and new keys are added</p>
     */
    public EnvironmentVariableInput [] getEnvVars() {
        return this.EnvVars;
    }

    /**
     * Set <p>Environment-specific environment variables. If this parameter is not passed, the variables remain unchanged. If it is passed (including an empty array), all variables are replaced: Variables not in the list are deleted, and new keys are added</p>
     * @param EnvVars <p>Environment-specific environment variables. If this parameter is not passed, the variables remain unchanged. If it is passed (including an empty array), all variables are replaced: Variables not in the list are deleted, and new keys are added</p>
     */
    public void setEnvVars(EnvironmentVariableInput [] EnvVars) {
        this.EnvVars = EnvVars;
    }

    public ModifyEnvironmentRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyEnvironmentRequest(ModifyEnvironmentRequest source) {
        if (source.ZoneId != null) {
            this.ZoneId = new String(source.ZoneId);
        }
        if (source.ProjectId != null) {
            this.ProjectId = new String(source.ProjectId);
        }
        if (source.Slug != null) {
            this.Slug = new String(source.Slug);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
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
        this.setParamSimple(map, prefix + "Slug", this.Slug);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamArraySimple(map, prefix + "Branches.", this.Branches);
        this.setParamSimple(map, prefix + "AutoDeploy", this.AutoDeploy);
        this.setParamArrayObj(map, prefix + "EnvVars.", this.EnvVars);

    }
}

