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

public class CNAPIGwMCPToolPreview extends AbstractModel {

    /**
    * <p>ContentType of MCP Tool input parameters.</p><p>Enumeration values:</p><ul><li>application/json: json format</li><li>application/x-www-form-urlencoded: form format</li></ul>
    */
    @SerializedName("ContentType")
    @Expose
    private String ContentType;

    /**
    * <p>Description of the MCP Tool.</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>Parameters of the MCP Tool.</p>
    */
    @SerializedName("InputParams")
    @Expose
    private CNAPIGwMCPToolParam [] InputParams;

    /**
    * <p>Request method of the MCP Tool.</p>
    */
    @SerializedName("Method")
    @Expose
    private String Method;

    /**
    * <p>MCP Tool name.</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>Request path of the MCP Tool.</p>
    */
    @SerializedName("Path")
    @Expose
    private String Path;

    /**
    * <p>Status of the MCP Tool.</p><p>Enumeration values:</p><ul><li>Valid: importable</li><li>Invalid: not importable</li></ul>
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * <p>Reason why the import is not possible.</p>
    */
    @SerializedName("StatusMessage")
    @Expose
    private String StatusMessage;

    /**
    * <p>Full url path of the tools of the virtual MCP Server.</p>
    */
    @SerializedName("UpstreamUrl")
    @Expose
    private String UpstreamUrl;

    /**
     * Get <p>ContentType of MCP Tool input parameters.</p><p>Enumeration values:</p><ul><li>application/json: json format</li><li>application/x-www-form-urlencoded: form format</li></ul> 
     * @return ContentType <p>ContentType of MCP Tool input parameters.</p><p>Enumeration values:</p><ul><li>application/json: json format</li><li>application/x-www-form-urlencoded: form format</li></ul>
     */
    public String getContentType() {
        return this.ContentType;
    }

    /**
     * Set <p>ContentType of MCP Tool input parameters.</p><p>Enumeration values:</p><ul><li>application/json: json format</li><li>application/x-www-form-urlencoded: form format</li></ul>
     * @param ContentType <p>ContentType of MCP Tool input parameters.</p><p>Enumeration values:</p><ul><li>application/json: json format</li><li>application/x-www-form-urlencoded: form format</li></ul>
     */
    public void setContentType(String ContentType) {
        this.ContentType = ContentType;
    }

    /**
     * Get <p>Description of the MCP Tool.</p> 
     * @return Description <p>Description of the MCP Tool.</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>Description of the MCP Tool.</p>
     * @param Description <p>Description of the MCP Tool.</p>
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get <p>Parameters of the MCP Tool.</p> 
     * @return InputParams <p>Parameters of the MCP Tool.</p>
     */
    public CNAPIGwMCPToolParam [] getInputParams() {
        return this.InputParams;
    }

    /**
     * Set <p>Parameters of the MCP Tool.</p>
     * @param InputParams <p>Parameters of the MCP Tool.</p>
     */
    public void setInputParams(CNAPIGwMCPToolParam [] InputParams) {
        this.InputParams = InputParams;
    }

    /**
     * Get <p>Request method of the MCP Tool.</p> 
     * @return Method <p>Request method of the MCP Tool.</p>
     */
    public String getMethod() {
        return this.Method;
    }

    /**
     * Set <p>Request method of the MCP Tool.</p>
     * @param Method <p>Request method of the MCP Tool.</p>
     */
    public void setMethod(String Method) {
        this.Method = Method;
    }

    /**
     * Get <p>MCP Tool name.</p> 
     * @return Name <p>MCP Tool name.</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>MCP Tool name.</p>
     * @param Name <p>MCP Tool name.</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>Request path of the MCP Tool.</p> 
     * @return Path <p>Request path of the MCP Tool.</p>
     */
    public String getPath() {
        return this.Path;
    }

    /**
     * Set <p>Request path of the MCP Tool.</p>
     * @param Path <p>Request path of the MCP Tool.</p>
     */
    public void setPath(String Path) {
        this.Path = Path;
    }

    /**
     * Get <p>Status of the MCP Tool.</p><p>Enumeration values:</p><ul><li>Valid: importable</li><li>Invalid: not importable</li></ul> 
     * @return Status <p>Status of the MCP Tool.</p><p>Enumeration values:</p><ul><li>Valid: importable</li><li>Invalid: not importable</li></ul>
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>Status of the MCP Tool.</p><p>Enumeration values:</p><ul><li>Valid: importable</li><li>Invalid: not importable</li></ul>
     * @param Status <p>Status of the MCP Tool.</p><p>Enumeration values:</p><ul><li>Valid: importable</li><li>Invalid: not importable</li></ul>
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get <p>Reason why the import is not possible.</p> 
     * @return StatusMessage <p>Reason why the import is not possible.</p>
     */
    public String getStatusMessage() {
        return this.StatusMessage;
    }

    /**
     * Set <p>Reason why the import is not possible.</p>
     * @param StatusMessage <p>Reason why the import is not possible.</p>
     */
    public void setStatusMessage(String StatusMessage) {
        this.StatusMessage = StatusMessage;
    }

    /**
     * Get <p>Full url path of the tools of the virtual MCP Server.</p> 
     * @return UpstreamUrl <p>Full url path of the tools of the virtual MCP Server.</p>
     */
    public String getUpstreamUrl() {
        return this.UpstreamUrl;
    }

    /**
     * Set <p>Full url path of the tools of the virtual MCP Server.</p>
     * @param UpstreamUrl <p>Full url path of the tools of the virtual MCP Server.</p>
     */
    public void setUpstreamUrl(String UpstreamUrl) {
        this.UpstreamUrl = UpstreamUrl;
    }

    public CNAPIGwMCPToolPreview() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CNAPIGwMCPToolPreview(CNAPIGwMCPToolPreview source) {
        if (source.ContentType != null) {
            this.ContentType = new String(source.ContentType);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.InputParams != null) {
            this.InputParams = new CNAPIGwMCPToolParam[source.InputParams.length];
            for (int i = 0; i < source.InputParams.length; i++) {
                this.InputParams[i] = new CNAPIGwMCPToolParam(source.InputParams[i]);
            }
        }
        if (source.Method != null) {
            this.Method = new String(source.Method);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Path != null) {
            this.Path = new String(source.Path);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.StatusMessage != null) {
            this.StatusMessage = new String(source.StatusMessage);
        }
        if (source.UpstreamUrl != null) {
            this.UpstreamUrl = new String(source.UpstreamUrl);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ContentType", this.ContentType);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamArrayObj(map, prefix + "InputParams.", this.InputParams);
        this.setParamSimple(map, prefix + "Method", this.Method);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Path", this.Path);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "StatusMessage", this.StatusMessage);
        this.setParamSimple(map, prefix + "UpstreamUrl", this.UpstreamUrl);

    }
}

