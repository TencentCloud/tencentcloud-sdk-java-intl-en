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
package com.tencentcloudapi.cngw.v20230418.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CNAPIGwMCPTool extends AbstractModel {

    /**
    * <p>Name.</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>Display name.</p>
    */
    @SerializedName("DisplayName")
    @Expose
    private String DisplayName;

    /**
    * <p>Method.</p><p>Enumeration values:</p><ul><li>GET</li><li>POST</li><li>PUT</li><li>DELETE</li><li>PATCH</li></ul>
    */
    @SerializedName("Method")
    @Expose
    private String Method;

    /**
    * <p>Description.</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>Tool id.</p>
    */
    @SerializedName("ToolId")
    @Expose
    private String ToolId;

    /**
    * <p>Message format.</p>
    */
    @SerializedName("ContentType")
    @Expose
    private String ContentType;

    /**
    * <p>Service id.</p>
    */
    @SerializedName("ServiceId")
    @Expose
    private String ServiceId;

    /**
    * <p>Path.</p>
    */
    @SerializedName("Path")
    @Expose
    private String Path;

    /**
    * <p>Parameter.</p>
    */
    @SerializedName("InputParams")
    @Expose
    private CNAPIGwMCPToolParam [] InputParams;

    /**
    * <p>Creation time.</p><p>Format: yyyy-MM-dd hh:mm:ss.</p>
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * <p>Update time.</p><p>Parameter format: yyyy-MM-dd hh:mm:ss</p>
    */
    @SerializedName("UpdateTime")
    @Expose
    private String UpdateTime;

    /**
    * <p>tool status.</p><p>Enumeration values:</p><ul><li>Enable: Enable</li><li>Disable: Disable</li><li>Frozen: Frozen due to insufficient quota</li></ul>
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * <p>Current version number.</p>
    */
    @SerializedName("CurrentVersion")
    @Expose
    private String CurrentVersion;

    /**
    * <p>Tool type.</p>
    */
    @SerializedName("Type")
    @Expose
    private String Type;

    /**
    * <p>Database configuration.</p>
    */
    @SerializedName("DatabaseConfig")
    @Expose
    private AIGWMCPToolDBConfig DatabaseConfig;

    /**
     * Get <p>Name.</p> 
     * @return Name <p>Name.</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>Name.</p>
     * @param Name <p>Name.</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>Display name.</p> 
     * @return DisplayName <p>Display name.</p>
     */
    public String getDisplayName() {
        return this.DisplayName;
    }

    /**
     * Set <p>Display name.</p>
     * @param DisplayName <p>Display name.</p>
     */
    public void setDisplayName(String DisplayName) {
        this.DisplayName = DisplayName;
    }

    /**
     * Get <p>Method.</p><p>Enumeration values:</p><ul><li>GET</li><li>POST</li><li>PUT</li><li>DELETE</li><li>PATCH</li></ul> 
     * @return Method <p>Method.</p><p>Enumeration values:</p><ul><li>GET</li><li>POST</li><li>PUT</li><li>DELETE</li><li>PATCH</li></ul>
     */
    public String getMethod() {
        return this.Method;
    }

    /**
     * Set <p>Method.</p><p>Enumeration values:</p><ul><li>GET</li><li>POST</li><li>PUT</li><li>DELETE</li><li>PATCH</li></ul>
     * @param Method <p>Method.</p><p>Enumeration values:</p><ul><li>GET</li><li>POST</li><li>PUT</li><li>DELETE</li><li>PATCH</li></ul>
     */
    public void setMethod(String Method) {
        this.Method = Method;
    }

    /**
     * Get <p>Description.</p> 
     * @return Description <p>Description.</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>Description.</p>
     * @param Description <p>Description.</p>
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get <p>Tool id.</p> 
     * @return ToolId <p>Tool id.</p>
     */
    public String getToolId() {
        return this.ToolId;
    }

    /**
     * Set <p>Tool id.</p>
     * @param ToolId <p>Tool id.</p>
     */
    public void setToolId(String ToolId) {
        this.ToolId = ToolId;
    }

    /**
     * Get <p>Message format.</p> 
     * @return ContentType <p>Message format.</p>
     */
    public String getContentType() {
        return this.ContentType;
    }

    /**
     * Set <p>Message format.</p>
     * @param ContentType <p>Message format.</p>
     */
    public void setContentType(String ContentType) {
        this.ContentType = ContentType;
    }

    /**
     * Get <p>Service id.</p> 
     * @return ServiceId <p>Service id.</p>
     */
    public String getServiceId() {
        return this.ServiceId;
    }

    /**
     * Set <p>Service id.</p>
     * @param ServiceId <p>Service id.</p>
     */
    public void setServiceId(String ServiceId) {
        this.ServiceId = ServiceId;
    }

    /**
     * Get <p>Path.</p> 
     * @return Path <p>Path.</p>
     */
    public String getPath() {
        return this.Path;
    }

    /**
     * Set <p>Path.</p>
     * @param Path <p>Path.</p>
     */
    public void setPath(String Path) {
        this.Path = Path;
    }

    /**
     * Get <p>Parameter.</p> 
     * @return InputParams <p>Parameter.</p>
     */
    public CNAPIGwMCPToolParam [] getInputParams() {
        return this.InputParams;
    }

    /**
     * Set <p>Parameter.</p>
     * @param InputParams <p>Parameter.</p>
     */
    public void setInputParams(CNAPIGwMCPToolParam [] InputParams) {
        this.InputParams = InputParams;
    }

    /**
     * Get <p>Creation time.</p><p>Format: yyyy-MM-dd hh:mm:ss.</p> 
     * @return CreateTime <p>Creation time.</p><p>Format: yyyy-MM-dd hh:mm:ss.</p>
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set <p>Creation time.</p><p>Format: yyyy-MM-dd hh:mm:ss.</p>
     * @param CreateTime <p>Creation time.</p><p>Format: yyyy-MM-dd hh:mm:ss.</p>
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get <p>Update time.</p><p>Parameter format: yyyy-MM-dd hh:mm:ss</p> 
     * @return UpdateTime <p>Update time.</p><p>Parameter format: yyyy-MM-dd hh:mm:ss</p>
     */
    public String getUpdateTime() {
        return this.UpdateTime;
    }

    /**
     * Set <p>Update time.</p><p>Parameter format: yyyy-MM-dd hh:mm:ss</p>
     * @param UpdateTime <p>Update time.</p><p>Parameter format: yyyy-MM-dd hh:mm:ss</p>
     */
    public void setUpdateTime(String UpdateTime) {
        this.UpdateTime = UpdateTime;
    }

    /**
     * Get <p>tool status.</p><p>Enumeration values:</p><ul><li>Enable: Enable</li><li>Disable: Disable</li><li>Frozen: Frozen due to insufficient quota</li></ul> 
     * @return Status <p>tool status.</p><p>Enumeration values:</p><ul><li>Enable: Enable</li><li>Disable: Disable</li><li>Frozen: Frozen due to insufficient quota</li></ul>
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>tool status.</p><p>Enumeration values:</p><ul><li>Enable: Enable</li><li>Disable: Disable</li><li>Frozen: Frozen due to insufficient quota</li></ul>
     * @param Status <p>tool status.</p><p>Enumeration values:</p><ul><li>Enable: Enable</li><li>Disable: Disable</li><li>Frozen: Frozen due to insufficient quota</li></ul>
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get <p>Current version number.</p> 
     * @return CurrentVersion <p>Current version number.</p>
     */
    public String getCurrentVersion() {
        return this.CurrentVersion;
    }

    /**
     * Set <p>Current version number.</p>
     * @param CurrentVersion <p>Current version number.</p>
     */
    public void setCurrentVersion(String CurrentVersion) {
        this.CurrentVersion = CurrentVersion;
    }

    /**
     * Get <p>Tool type.</p> 
     * @return Type <p>Tool type.</p>
     */
    public String getType() {
        return this.Type;
    }

    /**
     * Set <p>Tool type.</p>
     * @param Type <p>Tool type.</p>
     */
    public void setType(String Type) {
        this.Type = Type;
    }

    /**
     * Get <p>Database configuration.</p> 
     * @return DatabaseConfig <p>Database configuration.</p>
     */
    public AIGWMCPToolDBConfig getDatabaseConfig() {
        return this.DatabaseConfig;
    }

    /**
     * Set <p>Database configuration.</p>
     * @param DatabaseConfig <p>Database configuration.</p>
     */
    public void setDatabaseConfig(AIGWMCPToolDBConfig DatabaseConfig) {
        this.DatabaseConfig = DatabaseConfig;
    }

    public CNAPIGwMCPTool() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CNAPIGwMCPTool(CNAPIGwMCPTool source) {
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.DisplayName != null) {
            this.DisplayName = new String(source.DisplayName);
        }
        if (source.Method != null) {
            this.Method = new String(source.Method);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.ToolId != null) {
            this.ToolId = new String(source.ToolId);
        }
        if (source.ContentType != null) {
            this.ContentType = new String(source.ContentType);
        }
        if (source.ServiceId != null) {
            this.ServiceId = new String(source.ServiceId);
        }
        if (source.Path != null) {
            this.Path = new String(source.Path);
        }
        if (source.InputParams != null) {
            this.InputParams = new CNAPIGwMCPToolParam[source.InputParams.length];
            for (int i = 0; i < source.InputParams.length; i++) {
                this.InputParams[i] = new CNAPIGwMCPToolParam(source.InputParams[i]);
            }
        }
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.UpdateTime != null) {
            this.UpdateTime = new String(source.UpdateTime);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.CurrentVersion != null) {
            this.CurrentVersion = new String(source.CurrentVersion);
        }
        if (source.Type != null) {
            this.Type = new String(source.Type);
        }
        if (source.DatabaseConfig != null) {
            this.DatabaseConfig = new AIGWMCPToolDBConfig(source.DatabaseConfig);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "DisplayName", this.DisplayName);
        this.setParamSimple(map, prefix + "Method", this.Method);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "ToolId", this.ToolId);
        this.setParamSimple(map, prefix + "ContentType", this.ContentType);
        this.setParamSimple(map, prefix + "ServiceId", this.ServiceId);
        this.setParamSimple(map, prefix + "Path", this.Path);
        this.setParamArrayObj(map, prefix + "InputParams.", this.InputParams);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "UpdateTime", this.UpdateTime);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "CurrentVersion", this.CurrentVersion);
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamObj(map, prefix + "DatabaseConfig.", this.DatabaseConfig);

    }
}

