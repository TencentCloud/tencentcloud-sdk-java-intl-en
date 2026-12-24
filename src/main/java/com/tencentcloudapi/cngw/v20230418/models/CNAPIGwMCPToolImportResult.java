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

public class CNAPIGwMCPToolImportResult extends AbstractModel {

    /**
    * <p>Reason for the import failure.</p>
    */
    @SerializedName("FailedMessage")
    @Expose
    private String FailedMessage;

    /**
    * <p>Request method.</p>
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
    * <p>Import result.</p><p>Enumeration values:</p><ul><li>Waiting: Pending import</li><li>Success: Imported successfully</li><li>Failed: Failed to import</li></ul>
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * <p>Full backend address of the Tool of the virtual MCP Server.</p>
    */
    @SerializedName("UpstreamUrl")
    @Expose
    private String UpstreamUrl;

    /**
     * Get <p>Reason for the import failure.</p> 
     * @return FailedMessage <p>Reason for the import failure.</p>
     */
    public String getFailedMessage() {
        return this.FailedMessage;
    }

    /**
     * Set <p>Reason for the import failure.</p>
     * @param FailedMessage <p>Reason for the import failure.</p>
     */
    public void setFailedMessage(String FailedMessage) {
        this.FailedMessage = FailedMessage;
    }

    /**
     * Get <p>Request method.</p> 
     * @return Method <p>Request method.</p>
     */
    public String getMethod() {
        return this.Method;
    }

    /**
     * Set <p>Request method.</p>
     * @param Method <p>Request method.</p>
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
     * Get <p>Import result.</p><p>Enumeration values:</p><ul><li>Waiting: Pending import</li><li>Success: Imported successfully</li><li>Failed: Failed to import</li></ul> 
     * @return Status <p>Import result.</p><p>Enumeration values:</p><ul><li>Waiting: Pending import</li><li>Success: Imported successfully</li><li>Failed: Failed to import</li></ul>
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>Import result.</p><p>Enumeration values:</p><ul><li>Waiting: Pending import</li><li>Success: Imported successfully</li><li>Failed: Failed to import</li></ul>
     * @param Status <p>Import result.</p><p>Enumeration values:</p><ul><li>Waiting: Pending import</li><li>Success: Imported successfully</li><li>Failed: Failed to import</li></ul>
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get <p>Full backend address of the Tool of the virtual MCP Server.</p> 
     * @return UpstreamUrl <p>Full backend address of the Tool of the virtual MCP Server.</p>
     */
    public String getUpstreamUrl() {
        return this.UpstreamUrl;
    }

    /**
     * Set <p>Full backend address of the Tool of the virtual MCP Server.</p>
     * @param UpstreamUrl <p>Full backend address of the Tool of the virtual MCP Server.</p>
     */
    public void setUpstreamUrl(String UpstreamUrl) {
        this.UpstreamUrl = UpstreamUrl;
    }

    public CNAPIGwMCPToolImportResult() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CNAPIGwMCPToolImportResult(CNAPIGwMCPToolImportResult source) {
        if (source.FailedMessage != null) {
            this.FailedMessage = new String(source.FailedMessage);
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
        if (source.UpstreamUrl != null) {
            this.UpstreamUrl = new String(source.UpstreamUrl);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "FailedMessage", this.FailedMessage);
        this.setParamSimple(map, prefix + "Method", this.Method);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Path", this.Path);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "UpstreamUrl", this.UpstreamUrl);

    }
}

